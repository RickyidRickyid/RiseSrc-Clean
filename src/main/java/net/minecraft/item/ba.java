package net.minecraft.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ba extends Item {
   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (!var3.dGM) {
         net.minecraft.entity.item.h var9 = new net.minecraft.entity.item.h(
            var3, (double)((float)var4.xf() + var6), (double)((float)var4.xg() + var7), (double)((float)var4.xj() + var8), var1
         );
         var3.H(var9);
         if (!var2.cLJ.cNc) {
            var1.dap--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
      if (var1.aeV()) {
         net.minecraft.nbt.n var5 = var1.aeW().eQ("Fireworks");
         if (var5 != null) {
            if (var5.C("Flight", 99)) {
               var3.add(net.minecraft.util.cr.go("item.fireworks.flight") + " " + var5.eH("Flight"));
            }

            net.minecraft.nbt.v var6 = var5.D("Explosions", 10);
            if (var6 != null && var6.afE() > 0) {
               for (int var7 = 0; var7 < var6.afE(); var7++) {
                  net.minecraft.nbt.n var8 = var6.gi(var7);
                  ArrayList var9 = Lists.newArrayList();
                  bb.a(var8, var9);
                  if (var9.size() > 0) {
                     for (int var10 = 1; var10 < var9.size(); var10++) {
                        var9.set(var10, "  " + (String)var9.get(var10));
                     }

                     var3.addAll(var9);
                  }
               }
            }
         }
      }
   }
}
