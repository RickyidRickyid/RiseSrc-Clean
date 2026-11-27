package net.optifine.shaders.config;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.optifine.shaders.ah;

public class d {
   public static InputStream b(InputStream var0, String var1) {
      String var2 = net.minecraft.src.a.a(var0, "ASCII");
      String var3 = jc(var2);
      if (!var3.isEmpty()) {
         var2 = var3 + var2;
         if (ah.eHy) {
            String var4 = var1.replace(':', '/') + ".pre";
            ah.aj(var4, var2);
         }

         var2 = jb(var2);
      }

      if (ah.eHy) {
         String var7 = var1.replace(':', '/');
         ah.aj(var7, var2);
      }

      byte[] var8 = var2.getBytes(StandardCharsets.US_ASCII);
      return new ByteArrayInputStream(var8);
   }

   public static String jb(String var0) {
      StringReader var1 = new StringReader(var0);
      BufferedReader var2 = new BufferedReader(var1);
      e var3 = new e();
      StringBuilder var4 = new StringBuilder();

      while (true) {
         String var5 = var2.readLine();
         if (var5 == null) {
            return var4.toString();
         }

         if (var3.jd(var5) && !e.je(var5)) {
            var4.append(var5);
            var4.append("\n");
         }
      }
   }

   private static String jc(String var0) {
      StringBuilder var1 = new StringBuilder();
      Object var2 = null;
      ArrayList var3 = null;
      StringReader var4 = new StringReader(var0);
      BufferedReader var5 = new BufferedReader(var4);

      while (true) {
         String var6 = var5.readLine();
         if (var6 == null) {
            return var1.toString();
         }

         if (e.je(var6)) {
            if (var1.length() == 0) {
               var1.append(m.aIN());
            }

            if (var3 == null) {
               var3 = new ArrayList<>(Arrays.asList(m.aIM()));
            }

            Iterator var7 = var3.iterator();

            while (var7.hasNext()) {
               l var8 = (l)var7.next();
               if (var6.contains(var8.getName())) {
                  var1.append(var8.aIH());
                  var1.append("\n");
                  var7.remove();
               }
            }
         }
      }
   }

   private static List<o> aId() {
      ArrayList var0 = new ArrayList();
      o[] var1 = ah.aFQ();

      for (int var2 = 0; var2 < var1.length; var2++) {
         o var3 = var1[var2];
         String var4 = var3.aIH();
         if (var4 != null && var4.startsWith("#")) {
            var0.add(var3);
         }
      }

      return var0;
   }
}
