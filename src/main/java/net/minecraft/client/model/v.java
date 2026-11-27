package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class v extends am {
   private final ag bEe = new ag(this, 32, 0);

   public v() {
      super(0, 0, 64, 64);
      this.bEe.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.25F);
      this.bEe.g(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bEe.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bEe.bFe = this.bFJ.bFe;
      this.bEe.bFd = this.bFJ.bFd;
   }
}
