package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBed$EnumPartType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ae extends Item {
   public ae() {
      this.d(net.minecraft.creativetab.a.csW);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var3.dGM) {
         return true;
      } else if (var5 != net.minecraft.util.ao.dzH) {
         return false;
      } else {
         IBlockState var9 = var3.L(var4);
         Block var10 = var9.dg();
         boolean var11 = var10.a(var3, var4);
         if (!var11) {
            var4 = var4.arJ();
         }

         int var12 = net.minecraft.util.bt.aI((double)(var2.pn * 4.0F / 360.0F) + 0.5) & 3;
         net.minecraft.util.ao var13 = net.minecraft.util.ao.hz(var12);
         net.minecraft.util.b var14 = var4.x(var13);
         if (var2.a(var4, var5, var1) && var2.a(var14, var5, var1)) {
            boolean var15 = var3.L(var14).dg().a(var3, var14);
            boolean var16 = var11 || var3.aG(var4);
            boolean var17 = var15 || var3.aG(var14);
            if (var16 && var17 && World.v(var3, var4.arK()) && World.v(var3, var14.arK())) {
               IBlockState var18 = Blocks.cOU.yz().a(BlockBed.aWB, false).a(BlockBed.aWZ, var13).a(BlockBed.aWA, BlockBed$EnumPartType.aWD);
               if (var3.a(var4, var18, 3)) {
                  IBlockState var19 = var18.a(BlockBed.aWA, BlockBed$EnumPartType.aWC);
                  var3.a(var14, var19, 3);
               }

               var1.dap--;
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }
}
