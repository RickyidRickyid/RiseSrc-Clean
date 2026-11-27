package net.minecraft.client.particle;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class x extends ae {
   private final Material bJq;
   private int bJr;

   protected x(World var1, double var2, double var4, double var6, Material var8) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf = this.ug = this.uh = 0.0;
      if (var8 == Material.bhT) {
         this.bJE = 0.0F;
         this.bJF = 0.0F;
         this.bJG = 1.0F;
      } else {
         this.bJE = 1.0F;
         this.bJF = 0.0F;
         this.bJG = 0.0F;
      }

      this.ct(113);
      this.p(0.01F, 0.01F);
      this.bJD = 0.06F;
      this.bJq = var8;
      this.bJr = 40;
      this.bJB = (int)(64.0 / (Math.random() * 0.8 + 0.2));
      this.uf = this.ug = this.uh = 0.0;
   }

   @Override
   public int af(float var1) {
      return this.bJq == Material.bhT ? super.af(var1) : 257;
   }

   @Override
   public float ag(float var1) {
      return this.bJq == Material.bhT ? super.ag(var1) : 1.0F;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.bJq == Material.bhT) {
         this.bJE = 0.2F;
         this.bJF = 0.3F;
         this.bJG = 1.0F;
      } else {
         this.bJE = 1.0F;
         this.bJF = 16.0F / (float)(40 - this.bJr + 16);
         this.bJG = 4.0F / (float)(40 - this.bJr + 8);
      }

      this.ug = this.ug - (double)this.bJD;
      if (this.bJr-- > 0) {
         this.uf *= 0.02;
         this.ug *= 0.02;
         this.uh *= 0.02;
         this.ct(113);
      } else {
         this.ct(112);
      }

      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.98F;
      this.ug *= 0.98F;
      this.uh *= 0.98F;
      if (this.bJB-- <= 0) {
         this.Uf();
      }

      if (this.aO) {
         if (this.bJq == Material.bhT) {
            this.Uf();
            this.bes.a(net.minecraft.util.as.dAr, this.gW, this.gX, this.gY, 0.0, 0.0, 0.0);
         } else {
            this.ct(114);
         }

         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }

      net.minecraft.util.b var1 = new net.minecraft.util.b(this);
      IBlockState var2 = this.bes.L(var1);
      Material var3 = var2.dg().xO();
      if (var3.Ah() || var3.Ai()) {
         double var4 = 0.0;
         if (var2.dg() instanceof BlockLiquid) {
            var4 = (double)BlockLiquid.bb(var2.b(BlockLiquid.bat));
         }

         double var6 = (double)(net.minecraft.util.bt.aI(this.gX) + 1) - var4;
         if (this.gX < var6) {
            this.Uf();
         }
      }
   }
}
