package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class am extends d {
   public ag bFJ;

   public am() {
      this(0, 35, 64, 64);
   }

   public am(int var1, int var2, int var3, int var4) {
      this.bBQ = var3;
      this.bBR = var4;
      this.bFJ = new ag(this, var1, var2);
      this.bFJ.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.bFJ.g(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bFJ.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bFJ.bFe = var4 / (180.0F / (float)Math.PI);
      this.bFJ.bFd = var5 / (180.0F / (float)Math.PI);
   }
}
