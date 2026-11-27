package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

class ag extends net.minecraft.entity.ai.e {
   private final ae cIj;
   private int cIk;

   public ag(ae var1) {
      this.cIj = var1;
   }

   public void aas() {
      if (this.cIk == 0) {
         this.cIk = 20;
      }
   }

   @Override
   public boolean Xo() {
      return this.cIk > 0;
   }

   @Override
   public void Xr() {
      this.cIk--;
      if (this.cIk <= 0) {
         World var1 = this.cIj.bes;
         Random var2 = this.cIj.Wn();
         net.minecraft.util.b var3 = new net.minecraft.util.b(this.cIj);

         for (int var4 = 0; var4 <= 5 && var4 >= -5; var4 = var4 <= 0 ? 1 - var4 : 0 - var4) {
            for (int var5 = 0; var5 <= 10 && var5 >= -10; var5 = var5 <= 0 ? 1 - var5 : 0 - var5) {
               for (int var6 = 0; var6 <= 10 && var6 >= -10; var6 = var6 <= 0 ? 1 - var6 : 0 - var6) {
                  net.minecraft.util.b var7 = var3.C(var5, var4, var6);
                  IBlockState var8 = var1.L(var7);
                  if (var8.dg() == Blocks.cQw) {
                     if (var1.SU().gy("mobGriefing")) {
                        var1.c(var7, true);
                     } else {
                        var1.a(var7, var8.b(BlockSilverfish.bdU).zM(), 3);
                     }

                     if (var2.nextBoolean()) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }
}
