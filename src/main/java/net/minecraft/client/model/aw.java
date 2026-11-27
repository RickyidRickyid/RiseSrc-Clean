package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class aw extends f {
   public aw() {
      this(0.0F, 0.0F, false);
   }

   public aw(float var1, float var2, boolean var3) {
      super(var1, 0.0F, 64, var3 ? 32 : 64);
      if (var3) {
         this.bBY = new ag(this, 0, 0);
         this.bBY.a(-4.0F, -10.0F, -4.0F, 8, 8, 8, var1);
         this.bBY.g(0.0F, 0.0F + var2, 0.0F);
      } else {
         this.bBY = new ag(this);
         this.bBY.g(0.0F, 0.0F + var2, 0.0F);
         this.bBY.E(0, 32).a(-4.0F, -10.0F, -4.0F, 8, 10, 8, var1);
         this.bBY.E(24, 32).a(-1.0F, -3.0F, -6.0F, 2, 4, 2, var1);
      }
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
