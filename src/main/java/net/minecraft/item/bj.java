package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class bj extends Item {
   protected v cZR;

   public bj(v var1) {
      this.cZR = var1;
      this.cYD = 1;
      this.fW(var1.aes());
      this.d(net.minecraft.creativetab.a.ctc);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (!var2.a(var4.x(var5), var5, var1)) {
         return false;
      } else {
         IBlockState var9 = var3.L(var4);
         Block var10 = var9.dg();
         if (var5 != net.minecraft.util.ao.dzG && var3.L(var4.arJ()).dg().xO() == Material.bhM) {
            if (var10 == Blocks.cOu) {
               return this.a(var1, var2, var3, var4, Blocks.cPC.yz());
            }

            if (var10 == Blocks.cOv) {
               switch ((BlockDirt$DirtType)var9.b(BlockDirt.aXa)) {
                  case aXc:
                     return this.a(var1, var2, var3, var4, Blocks.cPC.yz());
                  case aXd:
                     return this.a(var1, var2, var3, var4, Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXc));
               }
            }
         }

         return false;
      }
   }

   protected boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, IBlockState var5) {
      var3.a(
         (double)((float)var4.xf() + 0.5F),
         (double)((float)var4.xg() + 0.5F),
         (double)((float)var4.xj() + 0.5F),
         var5.dg().aVZ.yE(),
         (var5.dg().aVZ.getVolume() + 1.0F) / 2.0F,
         var5.dg().aVZ.yG() * 0.8F
      );
      if (var3.dGM) {
         return true;
      } else {
         var3.d(var4, var5);
         var1.b(1, var2);
         return true;
      }
   }

   @Override
   public boolean aei() {
      return true;
   }

   public v aeK() {
      return this.cZR;
   }

   public String aeL() {
      return this.cZR.toString();
   }
}
