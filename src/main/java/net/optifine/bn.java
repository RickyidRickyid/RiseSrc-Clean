package net.optifine;

import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.net.HttpURLConnection;
import java.net.URL;

public class bn extends Thread {
   public bn() {
      super("VersionCheck");
   }

   @Override
   public void run() {
      HttpURLConnection var1 = null;

      try {
         net.minecraft.src.a.fQ("Checking for new version");
         URL var2 = new URL("http://optifine.net/version/1.8.9/HD_U.txt");
         var1 = (HttpURLConnection)var2.openConnection();
         if (net.minecraft.src.a.apt().ckc) {
            var1.setRequestProperty("OF-MC-Version", "1.8.9");
            var1.setRequestProperty("OF-MC-Brand", ("" + net.minecraft.client.b.AZ()));
            var1.setRequestProperty("OF-Edition", "HD_U");
            var1.setRequestProperty("OF-Release", "L5");
            var1.setRequestProperty(
               "OF-Java-Version", ("" + System.getProperty("java.version"))
            );
            var1.setRequestProperty("OF-CpuCount", net.minecraft.src.a.apv() + "");
            var1.setRequestProperty(
               "OF-OpenGL-Version", ("" + net.minecraft.src.a.dri)
            );
            var1.setRequestProperty(
               "OF-OpenGL-Vendor", ("" + net.minecraft.src.a.drk)
            );
         }

         var1.setDoInput(true);
         var1.setDoOutput(false);
         var1.connect();

         try {
            InputStream var3 = var1.getInputStream();
            String var4 = net.minecraft.src.a.h(var3);
            var3.close();
            String[] var5 = net.minecraft.src.a.V(var4, "\n\r");
            if (var5.length < 1) {
               return;
            }

            String var6 = var5[0].trim();
            net.minecraft.src.a.fQ("Version found: " + var6);
            if (net.minecraft.src.a.W(var6, "L5") > 0) {
               net.minecraft.src.a.fS(var6);
               return;
            }
         } finally {
            if (var1 != null) {
               var1.disconnect();
            }
         }
      } catch (Exception var11) {
         net.minecraft.src.a.fQ(var11.getClass().getName() + ": " + var11.getMessage());
      }
   }
}
