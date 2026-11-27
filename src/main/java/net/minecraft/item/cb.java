package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cb extends Item {
   private final Block daf;

   public cb(Block var1) {
      this.daf = var1;
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      IBlockState var9 = var3.L(var4);
      Block var10 = var9.dg();
      if (var10 == Blocks.cPZ && var9.b(BlockSnow.ber) < 1) {
         var5 = net.minecraft.util.ao.dzH;
      } else if (!var10.a(var3, var4)) {
         var4 = var4.x(var5);
      }

      if (!var2.a(var4, var5, var1)) {
         return false;
      } else if (var1.dap == 0) {
         return false;
      } else {
         if (var3.a(this.daf, var4, false, var5, null, var1)) {
            IBlockState var11 = this.daf.a(var3, var4, var5, var6, var7, var8, 0, var2);
            if (var3.a(var4, var11, 3)) {
               var11 = var3.L(var4);
               if (var11.dg() == this.daf) {
                  af.a(var3, var2, var4, var1);
                  var11.dg().a(var3, var4, var11, var2, var1);
               }

               var3.a(
                  (double)((float)var4.xf() + 0.5F),
                  (double)((float)var4.xg() + 0.5F),
                  (double)((float)var4.xj() + 0.5F),
                  this.daf.aVZ.yD(),
                  (this.daf.aVZ.getVolume() + 1.0F) / 2.0F,
                  this.daf.aVZ.yG() * 0.8F
               );
               var1.dap--;
               return true;
            }
         }

         return false;
      }
   }
}
