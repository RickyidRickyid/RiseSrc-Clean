package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockStateHelper;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class l extends e {
   private static final Predicate<IBlockState> cAI = BlockStateHelper.y(Blocks.cOZ).a(BlockTallGrass.bfV, Predicates.equalTo(BlockTallGrass$EnumType.bfX));
   private final net.minecraft.entity.p cAJ;
   private final World cAK;
   int cAL;

   public l(net.minecraft.entity.p var1) {
      this.cAJ = var1;
      this.cAK = var1.bes;
      this.eO(7);
   }

   @Override
   public boolean Xo() {
      if (this.cAJ.Wn().nextInt(this.cAJ.Vl() ? 50 : 1000) != 0) {
         return false;
      } else {
         net.minecraft.util.b var1 = new net.minecraft.util.b(this.cAJ.gW, this.cAJ.gX, this.cAJ.gY);
         return cAI.apply(this.cAK.L(var1)) || this.cAK.L(var1.arK()).dg() == Blocks.cOu;
      }
   }

   @Override
   public void Xs() {
      this.cAL = 40;
      this.cAK.a(this.cAJ, (byte)10);
      this.cAJ.VG().ajx();
   }

   @Override
   public void Xq() {
      this.cAL = 0;
   }

   @Override
   public boolean Xp() {
      return this.cAL > 0;
   }

   public int Xy() {
      return this.cAL;
   }

   @Override
   public void Xr() {
      this.cAL = Math.max(0, this.cAL - 1);
      if (this.cAL == 4) {
         net.minecraft.util.b var1 = new net.minecraft.util.b(this.cAJ.gW, this.cAJ.gX, this.cAJ.gY);
         if (cAI.apply(this.cAK.L(var1))) {
            if (this.cAK.SU().gy("mobGriefing")) {
               this.cAK.c(var1, false);
            }

            this.cAJ.VJ();
         } else {
            net.minecraft.util.b var2 = var1.arK();
            if (this.cAK.L(var2).dg() == Blocks.cOu) {
               if (this.cAK.SU().gy("mobGriefing")) {
                  this.cAK.e(2001, var2, Block.i(Blocks.cOu));
                  this.cAK.a(var2, Blocks.cOv.yz(), 2);
               }

               this.cAJ.VJ();
            }
         }
      }
   }
}
