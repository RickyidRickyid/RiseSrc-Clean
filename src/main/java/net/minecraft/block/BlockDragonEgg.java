package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.g;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockDragonEgg extends Block {
   public BlockDragonEgg() {
      super(Material.bip, MapColor.bhD);
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 1.0F, 0.9375F);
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
      this.y(var1, var2);
   }

   private void y(World var1, b var2) {
      if (BlockFalling.C(var1, var2.arK()) && var2.xg() >= 0) {
         byte var3 = 32;
         if (!BlockFalling.aXZ && var1.e(var2.C(-32, -32, -32), var2.C(32, 32, 32))) {
            var1.H(new g(var1, (double)((float)var2.xf() + 0.5F), (double)var2.xg(), (double)((float)var2.xj() + 0.5F), this.yz()));
         } else {
            var1.aL(var2);
            b var4 = var2;

            while (BlockFalling.C(var1, var4) && var4.xg() > 0) {
               var4 = var4.arK();
            }

            if (var4.xg() > 0) {
               var1.a(var4, this.yz(), 2);
            }
         }
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      this.z(var1, var2);
      return true;
   }

   @Override
   public void a(World var1, b var2, EntityPlayer var3) {
      this.z(var1, var2);
   }

   private void z(World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      if (var3.dg() == this) {
         for (int var4 = 0; var4 < 1000; var4++) {
            b var5 = var2.C(var1.dGA.nextInt(16) - var1.dGA.nextInt(16), var1.dGA.nextInt(8) - var1.dGA.nextInt(8), var1.dGA.nextInt(16) - var1.dGA.nextInt(16));
            if (var1.L(var5).dg().aWb == Material.bhM) {
               if (var1.dGM) {
                  for (int var6 = 0; var6 < 128; var6++) {
                     double var7 = var1.dGA.nextDouble();
                     float var9 = (var1.dGA.nextFloat() - 0.5F) * 0.2F;
                     float var10 = (var1.dGA.nextFloat() - 0.5F) * 0.2F;
                     float var11 = (var1.dGA.nextFloat() - 0.5F) * 0.2F;
                     double var12 = (double)var5.xf() + (double)(var2.xf() - var5.xf()) * var7 + (var1.dGA.nextDouble() - 0.5) * 1.0 + 0.5;
                     double var14 = (double)var5.xg() + (double)(var2.xg() - var5.xg()) * var7 + var1.dGA.nextDouble() * 1.0 - 0.5;
                     double var16 = (double)var5.xj() + (double)(var2.xj() - var5.xj()) * var7 + (var1.dGA.nextDouble() - 0.5) * 1.0 + 0.5;
                     var1.a(as.dAK, var12, var14, var16, (double)var9, (double)var10, (double)var11);
                  }
               } else {
                  var1.a(var5, var3, 2);
                  var1.aL(var2);
               }

               return;
            }
         }
      }
   }

   @Override
   public int c(World var1) {
      return 5;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return true;
   }

   @Override
   public Item e(World var1, b var2) {
      return null;
   }
}
