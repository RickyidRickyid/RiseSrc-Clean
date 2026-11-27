package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.item.g;
import net.minecraft.init.Blocks;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockFalling extends Block {
   public static boolean aXZ;

   public BlockFalling() {
      super(Material.bib);
      this.a(a.csV);
   }

   public BlockFalling(Material var1) {
      super(var1);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      var1.a(var2, this, this.c(var1));
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      var1.a(var2, this, this.c(var1));
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM) {
         this.B(var1, var2);
      }
   }

   private void B(World var1, b var2) {
      if (C(var1, var2.arK()) && var2.xg() >= 0) {
         byte var3 = 32;
         if (aXZ || !var1.e(var2.C(-32, -32, -32), var2.C(32, 32, 32))) {
            var1.aL(var2);
            b var5 = var2.arK();

            while (C(var1, var5) && var5.xg() > 0) {
               var5 = var5.arK();
            }

            if (var5.xg() > 0) {
               var1.d(var5.arJ(), this.yz());
            }
         } else if (!var1.dGM) {
            g var4 = new g(var1, (double)var2.xf() + 0.5, (double)var2.xg(), (double)var2.xj() + 0.5, var1.L(var2));
            this.a(var4);
            var1.H(var4);
         }
      }
   }

   protected void a(g var1) {
   }

   @Override
   public int c(World var1) {
      return 2;
   }

   public static boolean C(World var0, b var1) {
      Block var2 = var0.L(var1).dg();
      Material var3 = var2.aWb;
      return var2 == Blocks.cPt || var3 == Material.bhM || var3 == Material.bhT || var3 == Material.bhU;
   }

   public void i(World var1, b var2) {
   }
}
