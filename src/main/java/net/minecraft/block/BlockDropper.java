package net.minecraft.block;

import net.minecraft.dispenser.a;
import net.minecraft.dispenser.c;
import net.minecraft.inventory.ab;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.s;
import net.minecraft.tileentity.t;
import net.minecraft.tileentity.z;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockDropper extends BlockDispenser {
   private final c aXQ = new a();

   @Override
   protected c D(ItemStack var1) {
      return this.aXQ;
   }

   @Override
   public d a(World var1, int var2) {
      return new t();
   }

   @Override
   protected void x(World var1, b var2) {
      BlockSourceImpl var3 = new BlockSourceImpl(var1, var2);
      s var4 = var3.zT();
      if (var4 != null) {
         int var5 = var4.ari();
         if (var5 < 0) {
            var1.e(1001, var2, 0);
         } else {
            ItemStack var6 = var4.fi(var5);
            if (var6 != null) {
               ao var7 = var1.L(var2).b(aXl);
               b var8 = var2.x(var7);
               ab var9 = z.b(var1, (double)var8.xf(), (double)var8.xg(), (double)var8.xj());
               ItemStack var10;
               if (var9 == null) {
                  var10 = this.aXQ.a(var3, var6);
                  if (var10 != null && var10.dap <= 0) {
                     var10 = null;
                  }
               } else {
                  var10 = z.a(var9, var6.aeS().ge(1), var7.ato());
                  if (var10 == null) {
                     var10 = var6.aeS();
                     if (--var10.dap <= 0) {
                        var10 = null;
                     }
                  } else {
                     var10 = var6.aeS();
                  }
               }

               var4.g(var5, var10);
            }
         }
      }
   }
}
