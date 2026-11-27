package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class y extends d {
   public ag bEl;

   public y() {
      this(0, 0, 32, 32);
   }

   public y(int var1, int var2, int var3, int var4) {
      this.bBQ = var3;
      this.bBR = var4;
      this.bEl = new ag(this, var1, var2);
      this.bEl.a(-3.0F, -6.0F, -3.0F, 6, 8, 6, 0.0F);
      this.bEl.g(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bEl.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bEl.bFe = var4 / (180.0F / (float)Math.PI);
      this.bEl.bFd = var5 / (180.0F / (float)Math.PI);
   }
}
