package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.be;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class k implements c {
   private static final Logger dWW = LogManager.getLogger();
   protected final File dWX;

   public k(File var1) {
      if (!var1.exists()) {
         var1.mkdirs();
      }

      this.dWX = var1;
   }

   @Override
   public String getName() {
      return "Old Format";
   }

   @Override
   public List<j> ayF() {
      ArrayList var1 = Lists.newArrayList();

      for (int var2 = 0; var2 < 5; var2++) {
         String var3 = "World" + (var2 + 1);
         o var4 = this.gM(var3);
         if (var4 != null) {
            var1.add(new j(var3, "", var4.aAe(), var4.akK(), var4.IR(), false, var4.aAh(), var4.axp()));
         }
      }

      return var1;
   }

   @Override
   public void ayH() {
   }

   @Override
   public o gM(String var1) {
      File var2 = new File(this.dWX, var1);
      if (!var2.exists()) {
         return null;
      } else {
         File var3 = new File(var2, "level.dat");
         if (var3.exists()) {
            try {
               net.minecraft.nbt.n var9 = net.minecraft.nbt.a.f(new FileInputStream(var3));
               net.minecraft.nbt.n var10 = var9.eQ("Data");
               return new o(var10);
            } catch (Exception var7) {
               dWW.error("Exception reading " + var3, (Throwable)var7);
            }
         }

         var3 = new File(var2, "level.dat_old");
         if (var3.exists()) {
            try {
               net.minecraft.nbt.n var4 = net.minecraft.nbt.a.f(new FileInputStream(var3));
               net.minecraft.nbt.n var5 = var4.eQ("Data");
               return new o(var5);
            } catch (Exception var6) {
               dWW.error("Exception reading " + var3, (Throwable)var6);
            }
         }

         return null;
      }
   }

   @Override
   public void Z(String var1, String var2) {
      File var3 = new File(this.dWX, var1);
      if (var3.exists()) {
         File var4 = new File(var3, "level.dat");
         if (var4.exists()) {
            try {
               net.minecraft.nbt.n var5 = net.minecraft.nbt.a.f(new FileInputStream(var4));
               net.minecraft.nbt.n var6 = var5.eQ("Data");
               var6.R("LevelName", var2);
               net.minecraft.nbt.a.a(var5, new FileOutputStream(var4));
            } catch (Exception var7) {
               var7.printStackTrace();
            }
         }
      }
   }

   @Override
   public boolean gN(String var1) {
      File var2 = new File(this.dWX, var1);
      if (var2.exists()) {
         return false;
      } else {
         try {
            var2.mkdir();
            var2.delete();
            return true;
         } catch (Throwable var4) {
            dWW.warn("Couldn't make new level", var4);
            return false;
         }
      }
   }

   @Override
   public boolean gO(String var1) {
      File var2 = new File(this.dWX, var1);
      if (!var2.exists()) {
         return true;
      } else {
         dWW.info("Deleting level " + var1);

         for (int var3 = 1; var3 <= 5; var3++) {
            dWW.info("Attempt " + var3 + "...");
            if (a(var2.listFiles())) {
               break;
            }

            dWW.warn("Unsuccessful in deleting contents.");
            if (var3 < 5) {
               try {
                  Thread.sleep(500L);
               } catch (InterruptedException var5) {
               }
            }
         }

         return var2.delete();
      }
   }

   protected static boolean a(File[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         File var2 = var0[var1];
         dWW.debug("Deleting " + var2);
         if (var2.isDirectory() && !a(var2.listFiles())) {
            dWW.warn("Couldn't delete directory " + var2);
            return false;
         }

         if (!var2.delete()) {
            dWW.warn("Couldn't delete file " + var2);
            return false;
         }
      }

      return true;
   }

   @Override
   public d q(String var1, boolean var2) {
      return new l(this.dWX, var1, var2);
   }

   @Override
   public boolean gH(String var1) {
      return false;
   }

   @Override
   public boolean gI(String var1) {
      return false;
   }

   @Override
   public boolean b(String var1, be var2) {
      return false;
   }

   @Override
   public boolean gP(String var1) {
      File var2 = new File(this.dWX, var1);
      return var2.isDirectory();
   }
}
