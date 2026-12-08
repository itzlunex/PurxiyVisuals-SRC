package dev.purxiy.loader.auth;
import com.google.gson.JsonObject;
import java.net.URI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class ServerAccount implements AutoCloseable {
    public final URI origin = URI.create("https://purxiy.com");
    public final ExecutorService worker = Executors.newSingleThreadExecutor();
    public JsonObject machine() { return new JsonObject(); }
    public String token() { return "offline"; }
    public JsonObject call(String m, String p, JsonObject b) { return new JsonObject(); }
    @Override public void close() { worker.shutdownNow(); }
}
