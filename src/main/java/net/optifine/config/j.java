package net.optifine.config;

import net.minecraft.block.state.BlockStateBase;

public class j {
   private int biY = -1;
   private int[] dYZ = null;

   public j(int var1) {
      this.biY = var1;
   }

   public j(int var1, int var2) {
      this.biY = var1;
      if (var2 >= 0 && var2 <= 15) {
         this.dYZ = new int[]{var2};
      }
   }

   public j(int var1, int[] var2) {
      this.biY = var1;
      this.dYZ = var2;
   }

   public int AI() {
      return this.biY;
   }

   public int[] aCJ() {
      return this.dYZ;
   }

   public boolean b(BlockStateBase var1) {
      return var1.AI() == this.biY && k.e(var1.yP(), this.dYZ);
   }

   public boolean bJ(int var1, int var2) {
      return var1 == this.biY && k.e(var2, this.dYZ);
   }

   public void js(int var1) {
      if (this.dYZ != null && var1 >= 0 && var1 <= 15) {
         for (int var2 = 0; var2 < this.dYZ.length; var2++) {
            if (this.dYZ[var2] == var1) {
               return;
            }
         }

         this.dYZ = net.minecraft.src.a.b(this.dYZ, var1);
      }
   }

   @Override
   public String toString() {
      return this.biY + ":" + net.minecraft.src.a.k(this.dYZ);
   }
}
