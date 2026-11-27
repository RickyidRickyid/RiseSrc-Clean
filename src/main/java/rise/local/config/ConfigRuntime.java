package rise.local.config;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class ConfigRuntime {
   public static final Executor MAIN_THREAD = ConfigRuntime::onMainThread;
   private static volatile OnlineConfigRepository repository;
   private static Path gameDirectory;
   private static volatile long checkedAt;

   public static void configure(Path var0) throws IOException {
      gameDirectory = var0.toAbsolutePath().normalize();
      repository = new OnlineConfigRepository(gameDirectory.resolve("Rise/online-configs"));
      repository.exportAll(gameDirectory.resolve("Rise/configs"));
      installDefaultProfile(gameDirectory, repository);
      Thread var1 = new Thread(() -> {
         try {
            refresh();
         } catch (Exception var1x) {
            System.out.println("[CAS] Using cached configs: " + var1x.getMessage());
         }
      }, "cas-updater");
      var1.setDaemon(true);
      var1.start();
   }

   static boolean installDefaultProfile(Path var0, OnlineConfigRepository var1) throws IOException {
      Path var2 = var0.resolve("Rise/configs/latest.json");
      if (Files.exists(var2)) {
         return false;
      } else {
         String var3 = var1.config("Hypixel1.8");
         Files.createDirectories(var2.getParent());

         try {
            Files.writeString(var2, var3, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
         } catch (FileAlreadyExistsException var5) {
            return false;
         }

         System.out.println("[Config] Initial profile: Hypixel 1.8 (" + var1.catalog().revision().substring(0, 12) + ").");
         return true;
      }
   }

   private static OnlineConfigRepository repo() throws IOException {
      if (repository == null) {
         synchronized (ConfigRuntime.class) {
            if (repository == null) {
               configure(Paths.get(System.getProperty("user.dir")));
            }
         }
      }

      return repository;
   }

   public static synchronized void refresh() throws Exception {
      OnlineConfigRepository var0 = repo();
      OnlineConfigRepository.Catalog var1 = var0.refresh();
      var0.exportAll(gameDirectory.resolve("Rise/configs"));
      checkedAt = System.currentTimeMillis();
      System.out.println("[CAS] " + var1.entries().size() + " configs ready at " + var1.revision().substring(0, 12) + ".");
   }

   public static ArrayList<Object> featuredTuples() {
      ArrayList var0 = new ArrayList();

      try {
         OnlineConfigRepository var1 = repo();
         if (System.currentTimeMillis() - checkedAt > 60000L) {
            try {
               refresh();
            } catch (Exception var5) {
               System.out.println("[CAS] Cached listing: " + var5.getMessage());
            }
         }

         Constructor var2 = Class.forName("hackclient.rise.aki").getConstructor(Object.class, Object.class, Object.class);
         if (var1.catalog() != null) {
            for (OnlineConfigRepository.Entry var4 : var1.catalog().entries()) {
               if (var4.featured()) {
                  var0.add(var2.newInstance(var4.name(), var4.ip(), var4.updated()));
               }
            }
         }
      } catch (Exception var6) {
         System.err.println("[CAS] Cannot list configs: " + var6.getMessage());
      }

      return var0;
   }

   public static String fetchUrl(String var0) {
      try {
         String var1 = var0.substring(var0.lastIndexOf(47) + 1);
         return repo().config(URLDecoder.decode(var1, StandardCharsets.UTF_8));
      } catch (Exception var2) {
         System.err.println("[CAS] Cannot download config: " + var2.getMessage());
         return "";
      }
   }

   public static void sendMessage(String var0) {
      try {
         JSONObject var1 = new JSONObject(var0);
         int var2 = var1.optInt("id", -1);
         if (var2 == 2) {
            applyJson(var1.getString("a"));
         } else if (var2 == 10) {
            String var3 = var1.getString("a");
            Thread var4 = new Thread(() -> {
               try {
                  if (System.currentTimeMillis() - checkedAt > 60000L) {
                     try {
                        refresh();
                     } catch (Exception var2x) {
                     }
                  }

                  applyJson(repo().config(var3));
                  notifyLoaded(var3);
               } catch (Exception var3x) {
                  System.err.println("[CAS] Load failed: " + var3x.getMessage());
                  notifyError(var3x.getMessage());
               }
            }, "cas-loader");
            var4.setDaemon(true);
            var4.start();
         }
      } catch (Exception var5) {
         System.err.println("[Config] Load failed: " + var5.getMessage());
         notifyError(var5.getMessage());
      }
   }

   public static boolean loadFile(Object var0) {
      try {
         File var1 = (File)call(var0, "tt");
         if (!var1.isFile()) {
            return false;
         } else {
            applyJson(Files.readString(var1.toPath(), StandardCharsets.UTF_8));
            if (!var1.getName().equalsIgnoreCase("latest.json")) {
               notifyLoaded(var1.getName().replaceFirst("\\.json$", ""));
            }

            return true;
         }
      } catch (Exception var2) {
         System.err.println("[Config] Cannot load config: " + var2.getMessage());
         return false;
      }
   }

   public static void restoreProfile() {
      try {
         call(call(rise(), "p"), "tW");
      } catch (Exception var1) {
         System.err.println("[Config] Cannot restore the last profile: " + var1.getMessage());
      }
   }

   private static Object call(Object var0, String var1) throws Exception {
      return var0.getClass().getMethod(var1).invoke(var0);
   }

   private static Object rise() throws Exception {
      return Class.forName("hackclient.rise.a").getField("a").get(null);
   }

   private static List<?> modules() throws Exception {
      return (List<?>)call(call(rise(), "g"), "eh");
   }

   public static String[] moduleAliases(Object var0) {
      try {
         return (String[])call(var0, "getAliases");
      } catch (Exception var2) {
         return new String[0];
      }
   }

   public static Map<String, String> aliases() throws Exception {
      HashMap var0 = new HashMap();

      for (Object var2 : modules()) {
         Object var3 = call(var2, "getModuleInfo");
         String[] var4 = (String[])var3.getClass().getMethod("aliases").invoke(var3);
         String var5 = var4[0];

         for (String var9 : var4) {
            var0.put(var9.toLowerCase(Locale.ROOT), var5);
         }

         for (String var13 : moduleAliases(var2)) {
            var0.put(var13.toLowerCase(Locale.ROOT), var5);
         }
      }

      return var0;
   }

   public static String flatten(String var0, Map<String, String> var1, Set<String> var2) throws IOException {
      try {
         JSONObject var3 = new JSONObject(var0);
         StringBuilder var4 = new StringBuilder();
         String var5 = var3.optString("theme");
         if (var2.contains(var5)) {
            var4.append("th_").append(var5);
         }

         var4.append('\n');
         int var6 = 0;

         for (String var8 : var3.keySet()) {
            String var9 = (String)var1.get(var8.toLowerCase(Locale.ROOT));
            JSONObject var10 = var3.optJSONObject(var8);
            if (var9 != null && var10 != null) {
               var6++;
               if (var10.has("state")) {
                  var4.append(var9).append("_e1_").append(var10.getBoolean("state")).append('\n');
               }

               if (var10.has("keyCode")) {
                  var4.append(var9).append("_kc_").append(var10.getInt("keyCode")).append('\n');
               }

               for (String var12 : var10.keySet()) {
                  JSONObject var13 = var10.optJSONObject(var12);
                  if (var13 != null) {
                     String var14 = var12;
                     int var15 = var12.lastIndexOf(" in ");
                     if (var15 >= 0 && var12.endsWith(" Module")) {
                        String var16 = var12.substring(var15 + 4, var12.length() - 7);
                        String var17 = (String)var1.get(var16.toLowerCase(Locale.ROOT));
                        if (var17 != null) {
                           var14 = var12.substring(0, var15 + 4) + var17 + " Module";
                        }
                     }

                     for (String var22 : var13.keySet()) {
                        Object var18 = var13.get(var22);
                        if (!(var18 instanceof JSONObject) && !(var18 instanceof JSONArray) && var18 != JSONObject.NULL) {
                           String var19 = String.valueOf(var18).replace('\n', ' ').replace('\r', ' ');
                           var4.append(var9).append('_').append(var14).append('_').append(var22).append('_').append(var19).append('\n');
                        }
                     }
                  }
               }
            }
         }

         if (var6 == 0) {
            throw new IOException("The config has no modules supported by this client.");
         } else {
            return var4.toString();
         }
      } catch (JSONException var20) {
         throw new IOException("Invalid config JSON.", var20);
      }
   }

   public static void applyJson(String var0) throws Exception {
      Class var1 = Class.forName("hackclient.rise.aef");
      HashSet var2 = new HashSet();

      for (Object var6 : var1.getEnumConstants()) {
         var2.add(((Enum)var6).name());
      }

      String var9 = flatten(var0, aliases(), var2);
      Class var10 = Class.forName("rip.vantage.commons.packet.impl.server.protection.f");
      Object var11 = var10.getConstructor(String.class).newInstance(var9);
      Object var12 = Class.forName("rip.vantage.network.core.a").getMethod("aLC").invoke(null);
      var12 = call(var12, "aLK");

      try {
         var12.getClass().getMethod("a", var10).invoke(var12, var11);
      } catch (InvocationTargetException var8) {
         throw new IOException("Config application failed.", var8.getCause());
      }

      onMainThread(() -> {
         try {
            Object var0x = Class.forName("hackclient.rise.ew").getConstructor().newInstance();
            Object var1x = call(rise(), "e");
            var1x.getClass().getMethod("d", Object.class).invoke(var1x, var0x);
         } catch (Exception var2x) {
            System.err.println("[Config] Refresh event failed: " + var2x.getMessage());
         }
      });
      System.out.println("[Config] Applied module states and values locally.");
   }

   public static boolean containsDelimiter(String var0, CharSequence var1) {
      return var0.contains(var1.toString().replace("\\Q", "").replace("\\E", ""));
   }

   public static String[] splitConfig(String var0, String var1) {
      return var0.split(var1, -1);
   }

   public static void onMainThread(Runnable var0) {
      try {
         Object var1 = Class.forName("net.minecraft.client.d").getMethod("BL").invoke(null);
         Future var2 = (Future)var1.getClass().getMethod("f", Runnable.class).invoke(var1, var0);
         var2.get(30L, TimeUnit.SECONDS);
      } catch (Exception var3) {
         throw new CompletionException(var3);
      }
   }

   private static void notifyLoaded(String var0) {
      notifyUser("Loaded " + var0 + " config");
   }

   private static void notifyError(String var0) {
      notifyUser("Config: " + var0);
   }

   private static void notifyUser(String var0) {
      try {
         onMainThread(() -> {
            try {
               Class.forName("hackclient.rise.cg").getMethod("e", String.class, String.class).invoke(null, "Config", var0);
            } catch (Exception var2x) {
            }
         });
      } catch (Exception var2) {
      }
   }
}
