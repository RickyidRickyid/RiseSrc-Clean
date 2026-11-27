package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class ck extends af {
   public ck(Block var1) {
      super(var1);
      this.fW(0);
      this.bN(true);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var1.dap == 0) {
         return false;
      } else if (!var2.a(var4, var5, var1)) {
         return false;
      } else {
         IBlockState var9 = var3.L(var4);
         Block var10 = var9.dg();
         net.minecraft.util.b var11 = var4;
         if ((var5 != net.minecraft.util.ao.dzH || var10 != this.cZm) && !var10.a(var3, var4)) {
            var11 = var4.x(var5);
            var9 = var3.L(var11);
            var10 = var9.dg();
         }

         if (var10 == this.cZm) {
            int var12 = var9.b(BlockSnow.ber);
            if (var12 <= 7) {
               IBlockState var13 = var9.a(BlockSnow.ber, var12 + 1);
               AxisAlignedBB var14 = this.cZm.a(var3, var11, var13);
               if (var14 != null && var3.s(var14) && var3.a(var11, var13, 2)) {
                  var3.a(
                     (double)((float)var11.xf() + 0.5F),
                     (double)((float)var11.xg() + 0.5F),
                     (double)((float)var11.xj() + 0.5F),
                     this.cZm.aVZ.yD(),
                     (this.cZm.aVZ.getVolume() + 1.0F) / 2.0F,
                     this.cZm.aVZ.yG() * 0.8F
                  );
                  var1.dap--;
                  return true;
               }
            }
         }

         return super.a(var1, var2, var3, var11, var5, var6, var7, var8);
      }
   }

   @Override
   public int fV(int var1) {
      return var1;
   }
}
