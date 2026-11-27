package net.minecraft.entity.monster;

import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class ao extends q implements net.minecraft.entity.ah {
   public ao(World var1) {
      super(var1);
      this.p(0.7F, 1.9F);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(1, new net.minecraft.entity.ai.a(this, 1.25, 20, 10.0F));
      this.cxn.a(2, new bd(this, 1.0));
      this.cxn.a(3, new be(this, EntityPlayer.class, 6.0F));
      this.cxn.a(4, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.ag<>(this, net.minecraft.entity.p.class, 10, true, false, aw.cIQ));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(4.0);
      this.a(net.minecraft.entity.aj.czI).as(0.2F);
   }

   @Override
   public void DZ() {
      super.DZ();
      if (!this.bes.dGM) {
         int var1 = bt.aI(this.gW);
         int var2 = bt.aI(this.gX);
         int var3 = bt.aI(this.gY);
         if (this.Us()) {
            this.a(net.minecraft.util.ad.dyw, 1.0F);
         }

         if (this.bes.aF(new net.minecraft.util.b(var1, 0, var3)).bi(new net.minecraft.util.b(var1, var2, var3)) > 1.0F) {
            this.a(net.minecraft.util.ad.dyt, 1.0F);
         }

         for (int var4 = 0; var4 < 4; var4++) {
            var1 = bt.aI(this.gW + (double)((float)(var4 % 2 * 2 - 1) * 0.25F));
            var2 = bt.aI(this.gX);
            var3 = bt.aI(this.gY + (double)((float)(var4 / 2 % 2 * 2 - 1) * 0.25F));
            net.minecraft.util.b var5 = new net.minecraft.util.b(var1, var2, var3);
            if (this.bes.L(var5).dg().xO() == Material.bhM
               && this.bes.aF(new net.minecraft.util.b(var1, 0, var3)).bi(var5) < 0.8F
               && Blocks.cPZ.d(this.bes, var5)) {
               this.bes.d(var5, Blocks.cPZ.yz());
            }
         }
      }
   }

   @Override
   protected Item VO() {
      return Items.cTX;
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(16);

      for (int var4 = 0; var4 < var3; var4++) {
         this.d(Items.cTX, 1);
      }
   }

   @Override
   public void g(EntityLivingBase var1, float var2) {
      net.minecraft.entity.projectile.h var3 = new net.minecraft.entity.projectile.h(this.bes, this);
      double var4 = var1.gX + (double)var1.getEyeHeight() - 1.1F;
      double var6 = var1.gW - this.gW;
      double var8 = var4 - var3.gX;
      double var10 = var1.gY - this.gY;
      float var12 = bt.aG(var6 * var6 + var10 * var10) * 0.2F;
      var3.c(var6, var8 + (double)var12, var10, 1.6F, 12.0F);
      this.a("random.bow", 1.0F, 1.0F / (this.Wn().nextFloat() * 0.4F + 0.8F));
      this.bes.H(var3);
   }

   @Override
   public float getEyeHeight() {
      return 1.7F;
   }
}
