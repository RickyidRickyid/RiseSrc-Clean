package net.optifine.shaders;

import com.google.common.base.Joiner;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Enumeration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ae implements m {
   protected File ezE;
   protected ZipFile ezF;
   protected String ezG;

   public ae(String var1, File var2) {
      this.ezE = var2;
      this.ezF = null;
      this.ezG = "";
   }

   @Override
   public void close() {
      if (this.ezF != null) {
         try {
            this.ezF.close();
         } catch (Exception var2) {
         }

         this.ezF = null;
      }
   }

   @Override
   public InputStream iB(String var1) {
      try {
         if (this.ezF == null) {
            this.ezF = new ZipFile(this.ezE);
            this.ezG = this.a(this.ezF);
         }

         String var2 = net.optifine.util.aj.ax(var1, "/");
         if (var2.contains("..")) {
            var2 = this.iL(var2);
         }

         ZipEntry var3 = this.ezF.getEntry(this.ezG + var2);
         return var3 == null ? null : this.ezF.getInputStream(var3);
      } catch (Exception var4) {
         return null;
      }
   }

   private String iL(String var1) {
      ArrayDeque var2 = new ArrayDeque();
      String[] var3 = net.minecraft.src.a.V(var1, "/");

      for (int var4 = 0; var4 < var3.length; var4++) {
         String var5 = var3[var4];
         if (var5.equals("..")) {
            if (var2.isEmpty()) {
               return "";
            }

            var2.removeLast();
         } else {
            var2.add(var5);
         }
      }

      return Joiner.on('/').join(var2);
   }

   private String a(ZipFile var1) {
      ZipEntry var2 = var1.getEntry("shaders/");
      if (var2 != null && var2.isDirectory()) {
         return "";
      } else {
         Pattern var3 = Pattern.compile("([^/]+/)shaders/");
         Enumeration var4 = var1.entries();

         while (var4.hasMoreElements()) {
            ZipEntry var5 = (ZipEntry)var4.nextElement();
            String var6 = var5.getName();
            Matcher var7 = var3.matcher(var6);
            if (var7.matches()) {
               String var8 = var7.group(1);
               if (var8 != null) {
                  if (var8.equals("shaders/")) {
                     return "";
                  }

                  return var8;
               }
            }
         }

         return "";
      }
   }

   @Override
   public boolean iC(String var1) {
      try {
         if (this.ezF == null) {
            this.ezF = new ZipFile(this.ezE);
            this.ezG = this.a(this.ezF);
         }

         String var2 = net.optifine.util.aj.ax(var1, "/");
         ZipEntry var3 = this.ezF.getEntry(this.ezG + var2);
         return var3 != null;
      } catch (IOException var4) {
         return false;
      }
   }

   @Override
   public String getName() {
      return this.ezE.getName();
   }
}
