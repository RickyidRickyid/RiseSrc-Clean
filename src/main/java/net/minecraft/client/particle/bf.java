package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class bf extends ae {
   protected bf(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf *= 0.3F;
      this.ug = Math.random() * 0.2F + 0.1F;
      this.uh *= 0.3F;
      this.bJE = 1.0F;
      this.bJF = 1.0F;
      this.bJG = 1.0F;
      this.ct(19 + this.tc.nextInt(4));
      this.p(0.01F, 0.01F);
      this.bJD = 0.06F;
      this.bJB = (int)(8.0 / (Math.random() * 0.8 + 0.2));
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.ug = this.ug - (double)this.bJD;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.98F;
      this.ug *= 0.98F;
      this.uh *= 0.98F;
      if (this.bJB-- <= 0) {
         this.Uf();
      }

      if (this.aO) {
         if (Math.random() < 0.5) {
            this.Uf();
         }

         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }

      net.minecraft.util.b var1 = new net.minecraft.util.b(this);
      IBlockState var2 = this.bes.L(var1);
      Block var3 = var2.dg();
      var3.c((net.minecraft.world.l)this.bes, var1);
      Material var4 = var2.dg().xO();
      if (var4.Ah() || var4.Ai()) {
         double var5 = 0.0;
         if (var2.dg() instanceof BlockLiquid) {
            var5 = (double)(1.0F - BlockLiquid.bb(var2.b(BlockLiquid.bat)));
         } else {
            var5 = var3.ye();
         }

         double var7 = (double)net.minecraft.util.bt.aI(this.gX) + var5;
         if (this.gX < var7) {
            this.Uf();
         }
      }
   }
}
