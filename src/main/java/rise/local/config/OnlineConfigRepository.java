package rise.local.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class OnlineConfigRepository {
   private static final int MAX_BYTES = 4194304;
   private final Path folder;
   private final URI api;
   private final URI raw;
   private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NORMAL).build();
   private volatile OnlineConfigRepository.Catalog catalog;

   public OnlineConfigRepository(Path var1) throws IOException {
      this(
         var1,
         URI.create("https://api.github.com/repos/risellc/RiseOnlineConfigs/"),
         URI.create("https://raw.githubusercontent.com/risellc/RiseOnlineConfigs/")
      );
   }

   OnlineConfigRepository(Path var1, URI var2, URI var3) throws IOException {
      this.folder = var1.toAbsolutePath().normalize();
      this.api = var2;
      this.raw = var3;
      Files.createDirectories(this.folder);
      Path var4 = this.folder.resolve("catalog.json");
      if (Files.isRegularFile(var4)) {
         try {
            this.catalog = parse(Files.readString(var4));
         } catch (Exception var6) {
         }
      }

      if (this.catalog == null) {
         this.seed();
      }
   }

   public Path directory() {
      return this.folder;
   }

   public OnlineConfigRepository.Catalog catalog() {
      return this.catalog;
   }

   private static OnlineConfigRepository.Catalog parse(String var0) throws IOException {
      try {
         JSONObject var1 = new JSONObject(var0);
         String var2 = var1.getString("revision");
         if (!var2.matches("[0-9a-f]{40}")) {
            throw new IOException("Invalid CAS revision.");
         } else {
            ArrayList var3 = new ArrayList();
            JSONArray var4 = var1.getJSONArray("configs");
            HashSet var5 = new HashSet();

            for (int var6 = 0; var6 < var4.length(); var6++) {
               JSONObject var7 = var4.getJSONObject(var6);
               String var8 = var7.getString("file");
               String var9 = var7.getString("sha");
               if (!safeFile(var8) || !var9.matches("[0-9a-f]{40}") || !var5.add(var8.toLowerCase(Locale.ROOT))) {
                  throw new IOException("Invalid CAS catalog entry.");
               }

               var3.add(
                  new OnlineConfigRepository.Entry(
                     var7.getString("name"), var8, var9, var7.optString("ip"), var7.optString("updated"), var7.optBoolean("featured")
                  )
               );
            }

            if (var3.isEmpty()) {
               throw new IOException("The CAS catalog is empty.");
            } else {
               return new OnlineConfigRepository.Catalog(var2, var1.optString("committed_at"), var1.optString("fetched_at"), List.copyOf(var3));
            }
         }
      } catch (JSONException var10) {
         throw new IOException("Invalid CAS catalog.", var10);
      }
   }

   private static boolean safeFile(String var0) {
      return var0.matches("[A-Za-z0-9][A-Za-z0-9 ._-]{0,100}\\.json") && !var0.equalsIgnoreCase("latest.json") && !var0.equalsIgnoreCase("index.json");
   }

   private Path snapshot(OnlineConfigRepository.Catalog var1) {
      return this.folder.resolve("snapshots").resolve(var1.revision());
   }

   private synchronized void seed() throws IOException {
      try (InputStream var1 = this.getClass().getResourceAsStream("/cas-configs/catalog.json")) {
         if (var1 == null) {
            return;
         }

         byte[] var2 = var1.readAllBytes();
         OnlineConfigRepository.Catalog var3 = parse(new String(var2, StandardCharsets.UTF_8));
         Path var4 = this.snapshot(var3);
         Files.createDirectories(var4);

         for (OnlineConfigRepository.Entry var6 : var3.entries()) {
            try (InputStream var7 = this.getClass().getResourceAsStream("/cas-configs/" + var6.file())) {
               if (var7 == null) {
                  throw new IOException("Missing bundled CAS config: " + var6.file());
               }

               byte[] var8 = var7.readAllBytes();
               validate(var8, var6.sha());
               write(var4.resolve(var6.file()), var8);
            }
         }

         write(this.folder.resolve("catalog.json"), var2);
         this.catalog = var3;
      }
   }

   private static byte[] read(InputStream var0) throws IOException {
      byte[] var1 = var0.readNBytes(4194305);
      if (var1.length > 4194304) {
         throw new IOException("CAS response is too large.");
      } else {
         return var1;
      }
   }

   private byte[] get(URI var1) throws IOException, InterruptedException {
      HttpRequest var2 = HttpRequest.newBuilder(var1)
         .timeout(Duration.ofSeconds(15L))
         .header("User-Agent", "RiseLocalLauncher/1.0")
         .header("Accept", "application/vnd.github+json")
         .header("Cache-Control", "no-cache")
         .GET()
         .build();
      HttpResponse var3 = this.http.send(var2, BodyHandlers.ofInputStream());

      byte[] var5;
      try (InputStream var4 = (InputStream)var3.body()) {
         if (var3.statusCode() != 200) {
            throw new IOException("CAS download failed (HTTP " + var3.statusCode() + ").");
         }

         var5 = read(var4);
      }

      return var5;
   }

   private URI source(String var1, String var2) {
      return this.raw.resolve(var1 + "/" + URLEncoder.encode(var2, StandardCharsets.UTF_8).replace("+", "%20"));
   }

   public synchronized OnlineConfigRepository.Catalog refresh() throws IOException, InterruptedException {
      JSONObject var1 = new JSONObject(new String(this.get(this.api.resolve("commits/main")), StandardCharsets.UTF_8));
      String var2 = var1.getString("sha");
      if (!var2.matches("[0-9a-f]{40}")) {
         throw new IOException("Invalid GitHub revision.");
      } else if (this.catalog != null && this.catalog.revision().equals(var2) && this.complete(this.catalog)) {
         return this.catalog;
      } else {
         JSONObject var3 = new JSONObject(new String(this.get(this.api.resolve("git/trees/" + var2)), StandardCharsets.UTF_8));
         if (var3.optBoolean("truncated")) {
            throw new IOException("The GitHub config listing is incomplete.");
         } else {
            JSONArray var4 = new JSONArray(new String(this.get(this.source(var2, "index.json")), StandardCharsets.UTF_8));
            HashMap var5 = new HashMap();

            for (int var6 = 0; var6 < var4.length(); var6++) {
               JSONObject var7 = var4.getJSONObject(var6);
               var5.put(var7.getString("name").toLowerCase(Locale.ROOT) + ".json", var7);
            }

            JSONArray var21 = new JSONArray();
            JSONArray var22 = var3.getJSONArray("tree");

            for (int var8 = 0; var8 < var22.length(); var8++) {
               JSONObject var9 = var22.getJSONObject(var8);
               String var10 = var9.getString("path");
               if (var9.optString("type").equals("blob") && safeFile(var10)) {
                  JSONObject var11 = (JSONObject)var5.get(var10.toLowerCase(Locale.ROOT));
                  var21.put(
                     new JSONObject()
                        .put("name", var11 == null ? var10.substring(0, var10.length() - 5) : var11.getString("name"))
                        .put("file", var10)
                        .put("sha", var9.getString("sha"))
                        .put("ip", var11 == null ? "" : var11.optString("ip"))
                        .put("updated", var11 == null ? "" : var11.optString("last updated"))
                        .put("featured", var11 != null)
                  );
               }
            }

            JSONObject var23 = new JSONObject()
               .put("repository", "risellc/RiseOnlineConfigs")
               .put("revision", var2)
               .put("committed_at", var1.getJSONObject("commit").getJSONObject("committer").getString("date"))
               .put("fetched_at", Instant.now().toString())
               .put("configs", var21);
            OnlineConfigRepository.Catalog var24 = parse(var23.toString());
            Path var25 = this.snapshot(var24);
            Files.createDirectories(var25);
            ExecutorService var26 = Executors.newFixedThreadPool(4);
            ArrayList var12 = new ArrayList();

            try {
               for (OnlineConfigRepository.Entry var14 : var24.entries()) {
                  var12.add(var26.submit(() -> {
                     try {
                        Path var4x = var25.resolve(var14.file());
                        if (!valid(var4x, var14.sha())) {
                           byte[] var5x = this.get(this.source(var24.revision(), var14.file()));
                           validate(var5x, var14.sha());
                           write(var4x, var5x);
                        }
                     } catch (Exception var6x) {
                        throw new CompletionException(var6x);
                     }
                  }));
               }

               for (Future var28 : var12) {
                  try {
                     var28.get();
                  } catch (ExecutionException var19) {
                     throw new IOException("CAS update failed; the previous snapshot remains available.", var19.getCause());
                  }
               }
            } finally {
               var26.shutdownNow();
            }

            write(this.folder.resolve("catalog.json"), var23.toString(2).getBytes(StandardCharsets.UTF_8));
            this.catalog = var24;
            return var24;
         }
      }
   }

   public OnlineConfigRepository.Entry find(String var1) throws IOException {
      OnlineConfigRepository.Catalog var2 = this.catalog;
      if (var2 == null) {
         throw new IOException("No CAS config snapshot is available.");
      } else {
         String var3 = var1.toLowerCase(Locale.ROOT);
         if (var3.startsWith("cas-")) {
            var3 = var3.substring(4);
         }

         if (var3.endsWith(".json")) {
            var3 = var3.substring(0, var3.length() - 5);
         }

         for (OnlineConfigRepository.Entry var5 : var2.entries()) {
            if (var5.name().equalsIgnoreCase(var3) || var5.file().substring(0, var5.file().length() - 5).equalsIgnoreCase(var3)) {
               return var5;
            }
         }

         throw new IOException("CAS config not found: " + var1);
      }
   }

   public String config(String var1) throws IOException {
      OnlineConfigRepository.Entry var2 = this.find(var1);
      Path var3 = this.snapshot(this.catalog).resolve(var2.file());
      if (!valid(var3, var2.sha())) {
         throw new IOException("CAS cache is incomplete: " + var2.name());
      } else {
         return Files.readString(var3, StandardCharsets.UTF_8);
      }
   }

   public Path export(String var1, Path var2) throws IOException {
      OnlineConfigRepository.Entry var3 = this.find(var1);
      Files.createDirectories(var2);
      Path var4 = var2.resolve("CAS-" + var3.file());
      write(var4, this.config(var1).getBytes(StandardCharsets.UTF_8));
      return var4;
   }

   public void exportAll(Path var1) throws IOException {
      OnlineConfigRepository.Catalog var2 = this.catalog;
      if (var2 != null) {
         for (OnlineConfigRepository.Entry var4 : var2.entries()) {
            this.export(var4.name(), var1);
         }
      }
   }

   private boolean complete(OnlineConfigRepository.Catalog var1) {
      for (OnlineConfigRepository.Entry var3 : var1.entries()) {
         if (!valid(this.snapshot(var1).resolve(var3.file()), var3.sha())) {
            return false;
         }
      }

      return true;
   }

   private static boolean valid(Path var0, String var1) {
      try {
         if (Files.isRegularFile(var0) && Files.size(var0) <= 4194304L) {
            validate(Files.readAllBytes(var0), var1);
            return true;
         } else {
            return false;
         }
      } catch (Exception var3) {
         return false;
      }
   }

   private static void validate(byte[] var0, String var1) throws IOException {
      try {
         MessageDigest var2 = MessageDigest.getInstance("SHA-1");
         var2.update(("blob " + var0.length + "\u0000").getBytes(StandardCharsets.UTF_8));
         if (!HexFormat.of().formatHex(var2.digest(var0)).equals(var1)) {
            throw new IOException("CAS config checksum mismatch.");
         } else {
            JSONObject var3 = new JSONObject(new String(var0, StandardCharsets.UTF_8));
            boolean var4 = false;

            for (String var6 : var3.keySet()) {
               if (var3.optJSONObject(var6) != null && (var6.startsWith("module.") || var3.optJSONObject(var6).has("state"))) {
                  var4 = true;
               }
            }

            if (!var4) {
               throw new IOException("Unsupported CAS config format.");
            }
         }
      } catch (NoSuchAlgorithmException | JSONException var7) {
         throw new IOException("Invalid CAS config.", var7);
      }
   }

   private static void write(Path var0, byte[] var1) throws IOException {
      Files.createDirectories(var0.getParent());
      Path var2 = Files.createTempFile(var0.getParent(), "cas-", ".tmp");

      try {
         Files.write(var2, var1);

         try {
            Files.move(var2, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   public static void main(String[] var0) throws Exception {
      OnlineConfigRepository var1 = new OnlineConfigRepository(Paths.get(var0[0]));
      OnlineConfigRepository.Catalog var2 = var1.refresh();
      var1.exportAll(Paths.get(var0[1]));
      System.out
         .println(
            "CAS "
               + var2.revision()
               + ": "
               + var2.entries().size()
               + " configs, "
               + var2.entries().stream().filter(OnlineConfigRepository.Entry::featured).count()
               + " featured."
         );
   }

   public static record Catalog(String revision, String committedAt, String fetchedAt, List<OnlineConfigRepository.Entry> entries) {
   }

   public static record Entry(String name, String file, String sha, String ip, String updated, boolean featured) {
   }
}
