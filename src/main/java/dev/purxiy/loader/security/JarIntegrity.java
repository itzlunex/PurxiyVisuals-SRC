package dev.purxiy.loader.security;
import java.security.GeneralSecurityException;
public final class JarIntegrity {
    public static record Claim(String release, String manifestHash) {}
    public static final class Failure extends GeneralSecurityException { public Failure(String s) { super(s); } public String signal() { return getMessage(); } }
    public static record Snapshot(String release, String manifestHash, long size, long modifiedMillis) {}
}
