package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.u;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockEnchantmentTable extends BlockContainer {
   protected BlockEnchantmentTable() {
      super(Material.bhQ, MapColor.bhC);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.75F, 1.0F);
      this.aN(0);
      this.a(a.csW);
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      super.c(var1, var2, var3, var4);

      for (int var5 = -2; var5 <= 2; var5++) {
         for (int var6 = -2; var6 <= 2; var6++) {
            if (var5 > -2 && var5 < 2 && var6 == -1) {
               var6 = 2;
            }

            if (var4.nextInt(16) == 0) {
               for (int var7 = 0; var7 <= 1; var7++) {
                  b var8 = var2.C(var5, var7, var6);
                  if (var1.L(var8).dg() == Blocks.cPp) {
                     if (!var1.aG(var2.C(var5 / 2, 0, var6 / 2))) {
                        break;
                     }

                     var1.a(
                        as.dAL,
                        (double)var2.xf() + 0.5,
                        (double)var2.xg() + 2.0,
                        (double)var2.xj() + 0.5,
                        (double)((float)var5 + var4.nextFloat()) - 0.5,
                        (double)((float)var7 - var4.nextFloat() - 1.0F),
                        (double)((float)var6 + var4.nextFloat()) - 0.5
                     );
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public d a(World var1, int var2) {
      return new u();
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         d var9 = var1.K(var2);
         if (var9 instanceof u) {
            var4.a((u)var9);
         }

         return true;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      super.a(var1, var2, var3, var4, var5);
      if (var5.aeZ()) {
         d var6 = var1.K(var2);
         if (var6 instanceof u) {
            ((u)var6).ev(var5.getDisplayName());
         }
      }
   }
}
