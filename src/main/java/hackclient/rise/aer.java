package hackclient.rise;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.util.ResourceLocation;

public class aer implements aeh {
   private static final Map<String, ResourceLocation> aHE = new HashMap<>();
   private static final String aHF = "https://api.mojang.com/users/profiles/minecraft/";
   private static final String[] aHG = new String[]{
      "https://mc-heads.net/avatar/%s/%d", "https://minotar.net/avatar/%s/%d", "https://cravatar.eu/helmavatar/%s/%d.png"
   };
   private static int aHH = 0;

   public static ResourceLocation a(aes var0, String var1, int var2) {
      String var3 = var1 + "_" + var0.name() + "_" + var2;
      if (aHE.containsKey(var3)) {
         return aHE.get(var3);
      } else {
         String var4 = b(var0, var1, var2);
         ResourceLocation var5 = new ResourceLocation("skins/" + var1 + "_" + var0.name() + "_" + var2);
         ThreadDownloadImageData var6 = new ThreadDownloadImageData(null, var4, null, null);
         aHu.Cc().a(var5, var6);
         aHE.put(var3, var5);
         net.minecraft.client.entity.a.a(var5, var1);
         return var5;
      }
   }

   private static String b(aes var0, String var1, int var2) {
      String var3 = aHG[aHH];
      switch (var0) {
         case aHI:
         case aHJ:
         case aHL:
         case aHP:
         default:
            return String.format(var3, var1, var2);
         case aHK:
            if (aHH == 0) {
               return "https://mc-heads.net/bust/" + var1 + "/" + var2;
            }

            return String.format(var3, var1, var2);
         case aHM:
         case aHN:
            if (aHH == 0) {
               return "https://mc-heads.net/body/" + var1 + "/" + var2;
            }

            return String.format(var3, var1, var2);
         case aHO:
            return aHH == 0 ? "https://mc-heads.net/head/" + var1 + "/" + var2 : String.format(var3, var1, var2);
      }
   }

   public static void sI() {
      aHH = (aHH + 1) % aHG.length;
      aHE.clear();
   }

   public static String sJ() {
      return aHG[aHH].split("/")[2];
   }

   public static String bd(String var0) {
      String var1 = be("https://api.mojang.com/users/profiles/minecraft/" + var0);
      JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
      return var2 != null && var2.has("id") ? var2.get("id").getAsString() : null;
   }

   private static String be(String var0) {
      StringBuilder var1 = new StringBuilder();

      try {
         HttpsURLConnection var2 = (HttpsURLConnection)new URL(var0).openConnection();
         var2.setRequestProperty("User-Agent", "Chrome Version 88.0.4324.150");
         var2.connect();
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var2.getInputStream()));

         String var4;
         while ((var4 = var3.readLine()) != null) {
            var1.append(var4).append(System.lineSeparator());
         }

         var3.close();
      } catch (IOException var5) {
      }

      return var1.toString();
   }

   public static String bf(String var0) {
      return null;
   }
}
