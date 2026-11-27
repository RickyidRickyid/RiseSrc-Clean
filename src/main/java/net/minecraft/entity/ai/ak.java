package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBed$EnumPartType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ak extends ad {
   private final net.minecraft.entity.passive.j cCu;

   public ak(net.minecraft.entity.passive.j var1, double var2) {
      super(var1, var2, 8);
      this.cCu = var1;
   }

   @Override
   public boolean Xo() {
      return this.cCu.abX() && !this.cCu.abY() && super.Xo();
   }

   @Override
   public boolean Xp() {
      return super.Xp();
   }

   @Override
   public void Xs() {
      super.Xs();
      this.cCu.aca().aM(false);
   }

   @Override
   public void Xq() {
      super.Xq();
      this.cCu.aM(false);
   }

   @Override
   public void Xr() {
      super.Xr();
      this.cCu.aca().aM(false);
      if (!this.XF()) {
         this.cCu.aM(false);
      } else if (!this.cCu.abY()) {
         this.cCu.aM(true);
      }
   }

   @Override
   protected boolean ab(World var1, net.minecraft.util.b var2) {
      if (!var1.aG(var2.arJ())) {
         return false;
      } else {
         IBlockState var3 = var1.L(var2);
         Block var4 = var3.dg();
         if (var4 == Blocks.cPw) {
            net.minecraft.tileentity.d var5 = var1.K(var2);
            return var5 instanceof net.minecraft.tileentity.m && ((net.minecraft.tileentity.m)var5).dvU < 1;
         } else {
            return var4 == Blocks.cPE ? true : var4 == Blocks.cOU && var3.b(BlockBed.aWA) != BlockBed$EnumPartType.aWC;
         }
      }
   }
}
