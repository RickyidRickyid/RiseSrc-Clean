package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class av extends f {
   public av() {
      this(0.0F, false);
   }

   protected av(float var1, float var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public av(float var1, boolean var2) {
      super(var1, 0.0F, 64, var2 ? 32 : 64);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      float var8 = bt.bx(this.ko * (float) Math.PI);
      float var9 = bt.bx((1.0F - (1.0F - this.ko) * (1.0F - this.ko)) * (float) Math.PI);
      this.bCb.bFf = 0.0F;
      this.bCc.bFf = 0.0F;
      this.bCb.bFe = -(0.1F - var8 * 0.6F);
      this.bCc.bFe = 0.1F - var8 * 0.6F;
      this.bCb.bFd = (float) (-Math.PI / 2);
      this.bCc.bFd = (float) (-Math.PI / 2);
      this.bCb.bFd -= var8 * 1.2F - var9 * 0.4F;
      this.bCc.bFd -= var8 * 1.2F - var9 * 0.4F;
      this.bCb.bFf = this.bCb.bFf + bt.bB(var3 * 0.09F) * 0.05F + 0.05F;
      this.bCc.bFf = this.bCc.bFf - (bt.bB(var3 * 0.09F) * 0.05F + 0.05F);
      this.bCb.bFd = this.bCb.bFd + bt.bx(var3 * 0.067F) * 0.05F;
      this.bCc.bFd = this.bCc.bFd - bt.bx(var3 * 0.067F) * 0.05F;
   }
}
