package hackclient.rise;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public final class afl {
   private static final File aJk = new File(agb.aKM, "alts/localts_config.json");
   private static String cs = "";
   private static String aJl = "";

   private afl() {
   }

   public static void init() {
      load();
   }

   public static void load() {
      if (aJk.exists()) {
         try (BufferedReader var0 = new BufferedReader(new FileReader(aJk))) {
            JsonObject var1 = JsonParser.parseReader(var0).getAsJsonObject();
            if (var1.has("apiKey")) {
               cs = var1.get("apiKey").getAsString();
            }

            if (var1.has("lastProductId")) {
               aJl = var1.get("lastProductId").getAsString();
            }
         } catch (Exception var5) {
            System.err.println("Failed to load Localts config: " + var5.getMessage());
         }
      }
   }

   public static void td() {
      try {
         File var0 = aJk.getParentFile();
         if (!var0.exists()) {
            var0.mkdirs();
         }

         JsonObject var1 = new JsonObject();
         var1.addProperty("apiKey", cs);
         var1.addProperty("lastProductId", aJl);

         try (BufferedWriter var2 = new BufferedWriter(new FileWriter(aJk))) {
            var2.write(var1.toString());
         }
      } catch (Exception var7) {
         System.err.println("Failed to save Localts config: " + var7.getMessage());
      }
   }

   public static String te() {
      return cs;
   }

   public static void bw(String var0) {
      cs = var0 == null ? "" : var0;
      td();
   }

   public static String tf() {
      return aJl;
   }

   public static void bx(String var0) {
      aJl = var0 == null ? "" : var0;
      td();
   }
}
