package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockStaticLiquid extends BlockLiquid {
   protected BlockStaticLiquid(Material var1) {
      super(var1);
      this.P(false);
      if (var1 == Material.bhU) {
         this.P(true);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!this.u(var1, var2, var3)) {
         this.I(var1, var2, var3);
      }
   }

   private void I(World var1, b var2, IBlockState var3) {
      BlockDynamicLiquid var4 = a(this.aWb);
      var1.a(var2, var4.yz().a(bat, var3.b(bat)), 2);
      var1.a(var2, var4, this.c(var1));
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (this.aWb == Material.bhU && var1.SU().gy("doFireTick")) {
         int var5 = var4.nextInt(3);
         if (var5 > 0) {
            b var6 = var2;

            for (int var7 = 0; var7 < var5; var7++) {
               var6 = var6.C(var4.nextInt(3) - 1, 1, var4.nextInt(3) - 1);
               Block var8 = var1.L(var6).dg();
               if (var8.aWb == Material.bhM) {
                  if (this.U(var1, var6)) {
                     var1.d(var6, Blocks.cPt.yz());
                     return;
                  }
               } else if (var8.aWb.Ak()) {
                  return;
               }
            }
         } else {
            for (int var9 = 0; var9 < 3; var9++) {
               b var10 = var2.C(var4.nextInt(3) - 1, 0, var4.nextInt(3) - 1);
               if (var1.aG(var10.arJ()) && this.V(var1, var10)) {
                  var1.d(var10.arJ(), Blocks.cPt.yz());
               }
            }
         }
      }
   }

   protected boolean U(World var1, b var2) {
      for (ao var6 : ao.values()) {
         if (this.V(var1, var2.x(var6))) {
            return true;
         }
      }

      return false;
   }

   private boolean V(World var1, b var2) {
      return var1.L(var2).dg().xO().Ao();
   }
}
