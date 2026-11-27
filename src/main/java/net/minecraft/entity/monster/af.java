package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.ai.bd;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

class af extends bd {
   private final ae cIh;
   private net.minecraft.util.ao bar;
   private boolean cIi;

   public af(ae var1) {
      super(var1, 1.0, 10);
      this.cIh = var1;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (this.cIh.VI() != null) {
         return false;
      } else if (!this.cIh.VG().ajw()) {
         return false;
      } else {
         Random var1 = this.cIh.Wn();
         if (var1.nextInt(10) == 0) {
            this.bar = net.minecraft.util.ao.g(var1);
            net.minecraft.util.b var2 = new net.minecraft.util.b(this.cIh.gW, this.cIh.gX + 0.5, this.cIh.gY).x(this.bar);
            IBlockState var3 = this.cIh.bes.L(var2);
            if (BlockSilverfish.w(var3)) {
               this.cIi = true;
               return true;
            }
         }

         this.cIi = false;
         return super.Xo();
      }
   }

   @Override
   public boolean Xp() {
      return !this.cIi && super.Xp();
   }

   @Override
   public void Xs() {
      if (!this.cIi) {
         super.Xs();
      } else {
         World var1 = this.cIh.bes;
         net.minecraft.util.b var2 = new net.minecraft.util.b(this.cIh.gW, this.cIh.gX + 0.5, this.cIh.gY).x(this.bar);
         IBlockState var3 = var1.L(var2);
         if (BlockSilverfish.w(var3)) {
            var1.a(var2, Blocks.cQw.yz().a(BlockSilverfish.bdU, BlockSilverfish$EnumType.x(var3)), 3);
            this.cIh.VM();
            this.cIh.Uf();
         }
      }
   }
}
