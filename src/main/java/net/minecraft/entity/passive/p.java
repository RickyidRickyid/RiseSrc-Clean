package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCarrot;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

class p extends net.minecraft.entity.ai.ad {
   private final l cJW;
   private boolean cJX;
   private boolean cJY = false;

   public p(l var1) {
      super(var1, 0.7F, 16);
      this.cJW = var1;
   }

   @Override
   public boolean Xo() {
      if (this.cBY <= 0) {
         if (!this.cJW.bes.SU().gy("mobGriefing")) {
            return false;
         }

         this.cJY = false;
         this.cJX = this.cJW.abL();
      }

      return super.Xo();
   }

   @Override
   public boolean Xp() {
      return this.cJY && super.Xp();
   }

   @Override
   public void Xs() {
      super.Xs();
   }

   @Override
   public void Xq() {
      super.Xq();
   }

   @Override
   public void Xr() {
      super.Xr();
      this.cJW.VD().d((double)this.cCa.xf() + 0.5, (double)(this.cCa.xg() + 1), (double)this.cCa.xj() + 0.5, 10.0F, (float)this.cJW.VS());
      if (this.XF()) {
         World var1 = this.cJW.bes;
         net.minecraft.util.b var2 = this.cCa.arJ();
         IBlockState var3 = var1.L(var2);
         Block var4 = var3.dg();
         if (this.cJY && var4 instanceof BlockCarrot && var3.b(BlockCarrot.aWW) == 7) {
            var1.a(var2, Blocks.cOs.yz(), 2);
            var1.c(var2, true);
            this.cJW.abN();
         }

         this.cJY = false;
         this.cBY = 10;
      }
   }

   @Override
   protected boolean ab(World var1, net.minecraft.util.b var2) {
      Block var3 = var1.L(var2).dg();
      if (var3 == Blocks.cPC) {
         var2 = var2.arJ();
         IBlockState var4 = var1.L(var2);
         var3 = var4.dg();
         if (var3 instanceof BlockCarrot && var4.b(BlockCarrot.aWW) == 7 && this.cJX && !this.cJY) {
            this.cJY = true;
            return true;
         }
      }

      return false;
   }
}
