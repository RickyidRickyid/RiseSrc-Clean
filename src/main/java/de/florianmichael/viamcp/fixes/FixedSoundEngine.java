package de.florianmichael.viamcp.fixes;

import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class FixedSoundEngine {
   private static final d mc = d.BL();

   public static boolean destroyBlock(World var0, b var1, boolean var2) {
      IBlockState var3 = var0.L(var1);
      Block var4 = var3.dg();
      var0.e(2001, var1, Block.a(var3));
      if (var4.xO() == Material.bhM) {
         return false;
      } else {
         if (var2) {
            var4.a(var0, var1, var3, 0);
         }

         return var0.a(var1, Blocks.cOs.yz(), 3);
      }
   }

   public static boolean onItemUse(af var0, ItemStack var1, EntityPlayer var2, World var3, b var4, ao var5, float var6, float var7, float var8) {
      IBlockState var9 = var3.L(var4);
      Block var10 = var9.dg();
      if (!var10.a(var3, var4)) {
         var4 = var4.x(var5);
      }

      if (var1.dap == 0) {
         return false;
      } else if (!var2.a(var4, var5, var1)) {
         return false;
      } else if (var3.a(var0.dg(), var4, false, var5, (Entity)null, var1)) {
         int var11 = var0.fV(var1.yP());
         IBlockState var12 = var0.dg().a(var3, var4, var5, var6, var7, var8, var11, var2);
         if (var3.a(var4, var12, 3)) {
            var12 = var3.L(var4);
            if (var12.dg() == var0.dg()) {
               af.a(var3, var2, var4, var1);
               var0.dg().a(var3, var4, var12, var2, var1);
            }

            if (ViaLoadingBase.getInstance().getTargetVersion().getOriginalVersion() != 47) {
               mc.bkd.a(var4.ai(0.5, 0.5, 0.5), var0.dg().aVZ.yD(), (var0.dg().aVZ.getVolume() + 1.0F) / 2.0F, var0.dg().aVZ.yG() * 0.8F, false);
            } else {
               var3.a(
                  (double)((float)var4.xf() + 0.5F),
                  (double)((float)var4.xg() + 0.5F),
                  (double)((float)var4.xj() + 0.5F),
                  var0.dg().aVZ.yD(),
                  (var0.dg().aVZ.getVolume() + 1.0F) / 2.0F,
                  var0.dg().aVZ.yG() * 0.8F
               );
            }

            var1.dap--;
         }

         return true;
      } else {
         return false;
      }
   }
}
