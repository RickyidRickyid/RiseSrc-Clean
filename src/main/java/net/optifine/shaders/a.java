package net.optifine.shaders;

import java.util.ArrayList;
import java.util.HashSet;

public class a {
   private final int exJ;
   private final net.optifine.config.j[] exK;

   public a(int var1, net.optifine.config.j[] var2) {
      this.exJ = var1;
      this.exK = var2;
   }

   public int aEZ() {
      return this.exJ;
   }

   public boolean bJ(int var1, int var2) {
      for (int var3 = 0; var3 < this.exK.length; var3++) {
         net.optifine.config.j var4 = this.exK[var3];
         if (var4.bJ(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   public int[] aBk() {
      HashSet var1 = new HashSet();

      for (int var2 = 0; var2 < this.exK.length; var2++) {
         net.optifine.config.j var3 = this.exK[var2];
         int var4 = var3.AI();
         var1.add(var4);
      }

      Integer[] var5 = var1.toArray(new Integer[var1.size()]);
      return net.minecraft.src.a.a(var5);
   }

   public net.optifine.config.j[] jG(int var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < this.exK.length; var3++) {
         net.optifine.config.j var4 = this.exK[var3];
         if (var4.AI() == var1) {
            var2.add(var4);
         }
      }

      return var2.toArray(new net.optifine.config.j[var2.size()]);
   }

   @Override
   public String toString() {
      return "block." + this.exJ + "=" + net.minecraft.src.a.c(this.exK);
   }
}
