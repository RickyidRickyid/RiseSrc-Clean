package hackclient.rise;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import net.minecraft.util.ResourceLocation;

public class aho {
   private static boolean aQq = false;

   public static String cf(String var0) {
      return a(var0, a.a.d());
   }

   public static String a(String var0, ahn var1) {
      if (!aQq) {
         vq();
      }

      String var2 = var1.vo().get(var0);
      if (var2 == null) {
         var2 = ahn.aQg.vo().get(var0);
      }

      return var2 == null ? var0 : var2;
   }

   public static void vq() {
      for (ahn var3 : ahn.values()) {
         ResourceLocation var4 = new ResourceLocation("rise/text/" + var3.vn() + ".properties");

         try (
            InputStream var5 = net.minecraft.client.d.BL().Cd().v(var4).getInputStream();
            BufferedReader var6 = new BufferedReader(new InputStreamReader(var5, StandardCharsets.UTF_8));
         ) {
            var3.vo().clear();

            String var7;
            while ((var7 = var6.readLine()) != null) {
               var7 = var7.trim();
               if (!var7.isEmpty() && !var7.startsWith("#")) {
                  int var8 = var7.indexOf(61);
                  if (var8 > 0) {
                     String var9 = var7.substring(0, var8).trim();
                     String var10 = var7.substring(var8 + 1);
                     if (!var9.isEmpty()) {
                        if (var10.contains("\\u")) {
                           var10 = var10.replace("\\u2022", "•");
                        }

                        var3.vo().put(var9, var10);
                     }
                  }
               }
            }
         } catch (Exception var15) {
            System.out.println("Localization exception");
            var15.printStackTrace();
         }
      }

      aQq = true;
   }

   static {
      vq();
   }
}
