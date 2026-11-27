package net.optifine.shaders;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

public class ac implements m {
   protected File ezE;

   public ac(String var1, File var2) {
      this.ezE = var2;
   }

   @Override
   public void close() {
   }

   @Override
   public InputStream iB(String var1) {
      try {
         String var2 = net.optifine.util.aj.j(var1, "/", "/");
         File var3 = new File(this.ezE, var2);
         return !var3.exists() ? null : new BufferedInputStream(new FileInputStream(var3));
      } catch (Exception var4) {
         return null;
      }
   }

   @Override
   public boolean iC(String var1) {
      File var2 = new File(this.ezE, var1.substring(1));
      return var2.exists() && var2.isDirectory();
   }

   @Override
   public String getName() {
      return this.ezE.getName();
   }
}
