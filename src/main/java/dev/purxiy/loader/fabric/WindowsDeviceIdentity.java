package dev.purxiy.loader.fabric;

import com.sun.jna.platform.win32.Crypt32Util;
import dev.purxiy.loader.auth.DeviceIdentity;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclFileAttributeView;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.EnumSet;
import java.util.List;

final class WindowsDeviceIdentity implements DeviceIdentity {
   private final Path file;
   private PrivateKey privateKey;
   private PublicKey publicKey;
   private boolean closed;

   WindowsDeviceIdentity(Path file) {
      this.file = file;
   }

   private synchronized void load() throws Exception {
      if (this.closed) {
         throw new IllegalStateException("Device identity closed");
      } else if (this.privateKey == null) {
         if (!Files.exists(this.file)) {
            Files.createDirectories(this.file.getParent());
            KeyPair keys = KeyPairGenerator.getInstance("Ed25519").generateKeyPair();
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            DataOutputStream data = new DataOutputStream(bytes);
            byte[] privateBytes = keys.getPrivate().getEncoded();
            byte[] publicBytes = keys.getPublic().getEncoded();
            data.writeInt(1347573828);
            data.writeInt(1);
            data.writeInt(privateBytes.length);
            data.write(privateBytes);
            data.writeInt(publicBytes.length);
            data.write(publicBytes);
            byte[] plain = bytes.toByteArray();

            byte[] encrypted;
            try {
               encrypted = Crypt32Util.cryptProtectData(plain);
            } finally {
               Arrays.fill(plain, (byte)0);
               Arrays.fill(privateBytes, (byte)0);
            }

            Path loadedPrivate = Files.createTempFile(this.file.getParent(), "device-", ".tmp");

            try {
               AclFileAttributeView acl = Files.getFileAttributeView(loadedPrivate, AclFileAttributeView.class);
               if (acl == null) {
                  throw new IOException("Windows credential ACL unavailable");
               }

               acl.setAcl(
                  List.of(
                     AclEntry.newBuilder()
                        .setType(AclEntryType.ALLOW)
                        .setPrincipal(Files.getOwner(loadedPrivate))
                        .setPermissions(EnumSet.allOf(AclEntryPermission.class))
                        .build()
                  )
               );
               Files.write(loadedPrivate, encrypted);

               try {
                  Files.move(loadedPrivate, this.file);
               } catch (FileAlreadyExistsException var32) {
               }
            } finally {
               Arrays.fill(encrypted, (byte)0);
               Files.deleteIfExists(loadedPrivate);
            }
         }

         if (Files.size(this.file) <= 8192L && Files.size(this.file) != 0L) {
            byte[] plain = Crypt32Util.cryptUnprotectData(Files.readAllBytes(this.file));
            byte[] privateBytes = null;

            try (DataInputStream input = new DataInputStream(new ByteArrayInputStream(plain))) {
               if (input.readInt() != 1347573828 || input.readInt() != 1) {
                  throw new IOException("Device credential format");
               }

               int privateSize = input.readInt();
               if (privateSize < 1 || privateSize > 256) {
                  throw new IOException("Private key dimensions");
               }

               privateBytes = input.readNBytes(privateSize);
               int publicSize = input.readInt();
               if (publicSize < 1 || publicSize > 256) {
                  throw new IOException("Public key dimensions");
               }

               byte[] publicBytes = input.readNBytes(publicSize);
               if (privateBytes.length != privateSize || publicBytes.length != publicSize || input.read() != -1) {
                  throw new IOException("Truncated device key");
               }

               KeyFactory factory = KeyFactory.getInstance("Ed25519");
               PrivateKey loadedPrivate = factory.generatePrivate(new PKCS8EncodedKeySpec(privateBytes));
               PublicKey loadedPublic = factory.generatePublic(new X509EncodedKeySpec(publicBytes));
               Signature check = Signature.getInstance("Ed25519");
               check.initSign(loadedPrivate);
               check.update(new byte[]{1, 2, 3});
               byte[] proof = check.sign();
               check.initVerify(loadedPublic);
               check.update(new byte[]{1, 2, 3});
               if (!check.verify(proof)) {
                  throw new GeneralSecurityException("Device key pair mismatch");
               }

               this.privateKey = loadedPrivate;
               this.publicKey = loadedPublic;
            } finally {
               Arrays.fill(plain, (byte)0);
               if (privateBytes != null) {
                  Arrays.fill(privateBytes, (byte)0);
               }
            }
         } else {
            throw new IOException("Device credential dimensions");
         }
      }
   }

   @Override
   public synchronized String publicKey() {
      try {
         this.load();
         return Base64.getEncoder().encodeToString(this.publicKey.getEncoded());
      } catch (Exception var2) {
         throw new IllegalStateException("Device identity unavailable; restore or relink this installation");
      }
   }

   @Override
   public synchronized byte[] sign(byte[] challenge) throws Exception {
      this.load();
      Signature signer = Signature.getInstance("Ed25519");
      signer.initSign(this.privateKey);
      signer.update(challenge);
      return signer.sign();
   }

   @Override
   public synchronized void close() {
      this.closed = true;
      this.privateKey = null;
      this.publicKey = null;
   }
}
