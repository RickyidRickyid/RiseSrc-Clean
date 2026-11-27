package net.optifine;

import java.lang.invoke.StringConcatFactory;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class n {
   public static void a(net.minecraft.crash.a var0, net.minecraft.crash.i var1) {
      try {
         Throwable var2 = var0.Ts();
         if (var2 == null) {
            return;
         }

         if (var2.getClass().getName().contains(".fml.client.SplashProgress")) {
            return;
         }

         d(var1);
         if (var2.getClass() == Throwable.class) {
            return;
         }

         net.minecraft.client.settings.a var3 = net.minecraft.src.a.apt();
         if (var3 == null) {
            return;
         }

         if (!var3.ckc) {
            return;
         }

         String var4 = "http://optifine.net/crashReport";
         String var5 = g(var0);
         byte[] var6 = var5.getBytes(StandardCharsets.US_ASCII);
         o var7 = new o();
         HashMap var8 = new HashMap();
         var8.put("OF-Version", net.minecraft.src.a.getVersion());
         var8.put("OF-Summary", h(var0));
         net.optifine.http.b var9 = new net.optifine.http.b("http://optifine.net/crashReport", var8, var6, var7);
         var9.setPriority(10);
         var9.start();
         Thread.sleep(1000L);
      } catch (Exception var10) {
         net.minecraft.src.a.fQ(var10.getClass().getName() + ": " + var10.getMessage());
      }
   }

   private static String g(net.minecraft.crash.a var0) {
      StringBuffer var1 = new StringBuffer();
      var1.append("OptiFineVersion: ").append(net.minecraft.src.a.getVersion()).append("\n");
      var1.append("Summary: ").append(h(var0)).append("\n");
      var1.append("\n");
      var1.append(var0.Tu());
      var1.append("\n");
      return var1.toString();
   }

   private static String h(net.minecraft.crash.a var0) {
      Throwable var1 = var0.Ts();
      if (var1 == null) {
         return "Unknown";
      } else {
         StackTraceElement[] var2 = var1.getStackTrace();
         String var3 = "unknown";
         if (var2.length > 0) {
            var3 = var2[0].toString().trim();
         }

         return var1.getClass().getName() + ": " + var1.getMessage() + " (" + var0.getDescription() + ") [" + var3 + "]";
      }
   }

   public static void d(net.minecraft.crash.i var0) {
      var0.b("OptiFine Version", net.minecraft.src.a.getVersion());
      var0.b("OptiFine Build", net.minecraft.src.a.anC());
      if (net.minecraft.src.a.apt() != null) {
         var0.b("Render Distance Chunks", net.minecraft.src.a.apC() + "");
         var0.b("Mipmaps", net.minecraft.src.a.Pi() + "");
         var0.b("Anisotropic Filtering", net.minecraft.src.a.aoR() + "");
         var0.b("Antialiasing", net.minecraft.src.a.aoT() + "");
         var0.b("Multitexture", net.minecraft.src.a.Mq() + "");
      }

      var0.b("Shaders", ("" + net.optifine.shaders.ah.aHn()));
      var0.b("OpenGlVersion", ("" + net.minecraft.src.a.dri));
      var0.b("OpenGlRenderer", ("" + net.minecraft.src.a.drj));
      var0.b("OpenGlVendor", ("" + net.minecraft.src.a.drk));
      var0.b("CpuCount", net.minecraft.src.a.apv() + "");
   }
}
