package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class i extends d {
   public ag bCl = new ag(this).E(0, 0).a(-6.0F, -5.0F, 0.0F, 6, 10, 0);
   public ag bCm = new ag(this).E(16, 0).a(0.0F, -5.0F, 0.0F, 6, 10, 0);
   public ag bCn = new ag(this).E(0, 10).a(0.0F, -4.0F, -0.99F, 5, 8, 1);
   public ag bCo = new ag(this).E(12, 10).a(0.0F, -4.0F, -0.01F, 5, 8, 1);
   public ag bCp = new ag(this).E(24, 10).a(0.0F, -4.0F, 0.0F, 5, 8, 0);
   public ag bCq = new ag(this).E(24, 10).a(0.0F, -4.0F, 0.0F, 5, 8, 0);
   public ag bCr = new ag(this).E(12, 0).a(-1.0F, -5.0F, 0.0F, 2, 10, 0);

   public i() {
      this.bCl.g(0.0F, 0.0F, -1.0F);
      this.bCm.g(0.0F, 0.0F, 1.0F);
      this.bCr.bFe = (float) (Math.PI / 2);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bCl.aa(var7);
      this.bCm.aa(var7);
      this.bCr.aa(var7);
      this.bCn.aa(var7);
      this.bCo.aa(var7);
      this.bCp.aa(var7);
      this.bCq.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      float var8 = (bt.bx(var1 * 0.02F) * 0.1F + 1.25F) * var4;
      this.bCl.bFe = (float) Math.PI + var8;
      this.bCm.bFe = -var8;
      this.bCn.bFe = var8;
      this.bCo.bFe = -var8;
      this.bCp.bFe = var8 - var8 * 2.0F * var2;
      this.bCq.bFe = var8 - var8 * 2.0F * var3;
      this.bCn.bFa = bt.bx(var8);
      this.bCo.bFa = bt.bx(var8);
      this.bCp.bFa = bt.bx(var8);
      this.bCq.bFa = bt.bx(var8);
   }
}
