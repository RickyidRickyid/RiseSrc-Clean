package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;

public class h extends e {
   private final net.minecraft.entity.p cAs;
   private final float cAt;
   private float cAu;
   private boolean cAv;
   private int cAw;
   private int cAx;

   public h(net.minecraft.entity.p var1, float var2) {
      this.cAs = var1;
      this.cAt = var2;
      this.eO(7);
   }

   @Override
   public void Xs() {
      this.cAu = 0.0F;
   }

   @Override
   public void Xq() {
      this.cAv = false;
      this.cAu = 0.0F;
   }

   @Override
   public boolean Xo() {
      return this.cAs.UE() && this.cAs.cuY != null && this.cAs.cuY instanceof EntityPlayer && (this.cAv || this.cAs.VX());
   }

   @Override
   public void Xr() {
      EntityPlayer var1 = (EntityPlayer)this.cAs.cuY;
      net.minecraft.entity.j var2 = (net.minecraft.entity.j)this.cAs;
      float var3 = bt.bN(var1.pn - this.cAs.pn) * 0.5F;
      if (var3 > 5.0F) {
         var3 = 5.0F;
      }

      if (var3 < -5.0F) {
         var3 = -5.0F;
      }

      this.cAs.pn = bt.bN(this.cAs.pn + var3);
      if (this.cAu < this.cAt) {
         this.cAu = this.cAu + (this.cAt - this.cAu) * 0.01F;
      }

      if (this.cAu > this.cAt) {
         this.cAu = this.cAt;
      }

      int var4 = bt.aI(this.cAs.gW);
      int var5 = bt.aI(this.cAs.gX);
      int var6 = bt.aI(this.cAs.gY);
      float var7 = this.cAu;
      if (this.cAv) {
         if (this.cAw++ > this.cAx) {
            this.cAv = false;
         }

         var7 += var7 * 1.15F * bt.bx((float)this.cAw / (float)this.cAx * (float) Math.PI);
      }

      float var8 = 0.91F;
      if (this.cAs.aO) {
         var8 = this.cAs.bes.L(new net.minecraft.util.b(bt.bL((float)var4), bt.bL((float)var5) - 1, bt.bL((float)var6))).dg().aWd * 0.91F;
      }

      float var9 = 0.16277136F / (var8 * var8 * var8);
      float var10 = bt.bx(var2.pn * (float) Math.PI / 180.0F);
      float var11 = bt.bB(var2.pn * (float) Math.PI / 180.0F);
      float var12 = var2.WR() * var9;
      float var13 = Math.max(var7, 1.0F);
      var13 = var12 / var13;
      float var14 = var7 * var13;
      float var15 = -(var14 * var10);
      float var16 = var14 * var11;
      if (bt.bz(var15) > bt.bz(var16)) {
         if (var15 < 0.0F) {
            var15 -= this.cAs.width / 2.0F;
         }

         if (var15 > 0.0F) {
            var15 += this.cAs.width / 2.0F;
         }

         var16 = 0.0F;
      } else {
         var15 = 0.0F;
         if (var16 < 0.0F) {
            var16 -= this.cAs.width / 2.0F;
         }

         if (var16 > 0.0F) {
            var16 += this.cAs.width / 2.0F;
         }
      }

      int var17 = bt.aI(this.cAs.gW + (double)var15);
      int var18 = bt.aI(this.cAs.gY + (double)var16);
      int var19 = bt.bL(this.cAs.width + 1.0F);
      int var20 = bt.bL(this.cAs.height + var1.height + 1.0F);
      int var21 = bt.bL(this.cAs.width + 1.0F);
      if (var4 != var17 || var6 != var18) {
         Block var22 = this.cAs.bes.L(new net.minecraft.util.b(var4, var5, var6)).dg();
         boolean var23 = !this.C(var22) && (var22.xO() != Material.bhM || !this.C(this.cAs.bes.L(new net.minecraft.util.b(var4, var5 - 1, var6)).dg()));
         if (var23
            && 0 == net.minecraft.world.pathfinder.c.a(this.cAs.bes, this.cAs, var17, var5, var18, var19, var20, var21, false, false, true)
            && 1 == net.minecraft.world.pathfinder.c.a(this.cAs.bes, this.cAs, var4, var5 + 1, var6, var19, var20, var21, false, false, true)
            && 1 == net.minecraft.world.pathfinder.c.a(this.cAs.bes, this.cAs, var17, var5 + 1, var18, var19, var20, var21, false, false, true)) {
            var2.VF().XN();
         }
      }

      if (!var1.cLJ.cNc && this.cAu >= this.cAt * 0.5F && this.cAs.Wn().nextFloat() < 0.006F && !this.cAv) {
         ItemStack var25 = var1.VW();
         if (var25 != null && var25.bP() == Items.cVs) {
            var25.b(1, var1);
            if (var25.dap == 0) {
               ItemStack var26 = new ItemStack(Items.cUl);
               var26.u(var25.aeW());
               var1.cLn.cMS[var1.cLn.cMU] = var26;
            }
         }
      }

      this.cAs.u(0.0F, var7);
   }

   private boolean C(Block var1) {
      return var1 instanceof BlockStairs || var1 instanceof BlockSlab;
   }

   public boolean Xv() {
      return this.cAv;
   }

   public void Xw() {
      this.cAv = true;
      this.cAw = 0;
      this.cAx = this.cAs.Wn().nextInt(841) + 140;
   }

   public boolean Xx() {
      return !this.Xv() && this.cAu > this.cAt * 0.3F;
   }
}
