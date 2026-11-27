package net.minecraft.item;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ag extends Item {
   public ag() {
      this.cYD = 1;
      this.d(net.minecraft.creativetab.a.csY);
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      float var4 = 1.0F;
      float var5 = var3.cvj + (var3.po - var3.cvj) * 1.0F;
      float var6 = var3.cvh + (var3.pn - var3.cvh) * 1.0F;
      double var7 = var3.aTq + (var3.gW - var3.aTq) * 1.0;
      double var9 = var3.aTr + (var3.gX - var3.aTr) * 1.0 + (double)var3.getEyeHeight();
      double var11 = var3.aTs + (var3.gY - var3.aTs) * 1.0;
      Vec3 var13 = new Vec3(var7, var9, var11);
      float var14 = net.minecraft.util.bt.bB(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var15 = net.minecraft.util.bt.bx(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var16 = -net.minecraft.util.bt.bB(-var5 * (float) (Math.PI / 180.0));
      float var17 = net.minecraft.util.bt.bx(-var5 * (float) (Math.PI / 180.0));
      float var18 = var15 * var16;
      float var19 = var14 * var16;
      double var20 = 5.0;
      Vec3 var22 = var13.an((double)var18 * 5.0, (double)var17 * 5.0, (double)var19 * 5.0);
      net.minecraft.util.ce var23 = var2.a(var13, var22, true);
      if (var23 == null) {
         return var1;
      } else {
         Vec3 var24 = var3.O(1.0F);
         boolean var25 = false;
         float var26 = 1.0F;
         List var27 = var2.b(var3, var3.Ve().ae(var24.dDW * 5.0, var24.dDX * 5.0, var24.dDY * 5.0).af(1.0, 1.0, 1.0));

         for (int var28 = 0; var28 < var27.size(); var28++) {
            Entity var29 = (Entity)var27.get(var28);
            if (var29.UA()) {
               float var30 = var29.UJ();
               AxisAlignedBB var31 = var29.Ve().af((double)var30, (double)var30, (double)var30);
               if (var31.o(var13)) {
                  var25 = true;
               }
            }
         }

         if (var25) {
            return var1;
         } else {
            if (var23.dCK == net.minecraft.util.cf.dCO) {
               net.minecraft.util.b var32 = var23.dh();
               if (var2.L(var32).dg() == Blocks.cPZ) {
                  var32 = var32.arK();
               }

               net.minecraft.entity.item.b var33 = new net.minecraft.entity.item.b(
                  var2, (double)((float)var32.xf() + 0.5F), (double)((float)var32.xg() + 1.0F), (double)((float)var32.xj() + 0.5F)
               );
               var33.pn = (float)(((net.minecraft.util.bt.aI((double)(var3.pn * 4.0F / 360.0F) + 0.5) & 3) - 1) * 90);
               if (!var2.a(var33, var33.Ve().af(-0.1, -0.1, -0.1)).isEmpty()) {
                  return var1;
               }

               if (!var2.dGM) {
                  var2.H(var33);
               }

               if (!var3.cLJ.cNc) {
                  var1.dap--;
               }

               var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
            }

            return var1;
         }
      }
   }
}
