package net.minecraft.command;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;

public class l extends a {
   @Override
   public String SJ() {
      return "enchant";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.enchant.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.enchant.usage");
      } else {
         net.minecraft.entity.player.e var3 = a(var1, var2[0]);
         var1.a(ad.crG, 0);

         int var4;
         try {
            var4 = x(var2[1], 0);
         } catch (ax var12) {
            net.minecraft.enchantment.a var6 = net.minecraft.enchantment.a.ed(var2[1]);
            if (var6 == null) {
               throw var12;
            }

            var4 = var6.ctU;
         }

         int var5 = 1;
         ItemStack var13 = var3.acA();
         if (var13 == null) {
            throw new n("commands.enchant.noItem");
         } else {
            net.minecraft.enchantment.a var7 = net.minecraft.enchantment.a.eh(var4);
            if (var7 == null) {
               throw new ax("commands.enchant.notFound", var4);
            } else if (!var7.T(var13)) {
               throw new n("commands.enchant.cantEnchant");
            } else {
               if (var2.length >= 3) {
                  var5 = h(var2[2], var7.TP(), var7.TQ());
               }

               if (var13.aeV()) {
                  net.minecraft.nbt.v var8 = var13.aeX();
                  if (var8 != null) {
                     for (int var9 = 0; var9 < var8.afE(); var9++) {
                        short var10 = var8.gi(var9).eI("id");
                        if (net.minecraft.enchantment.a.eh(var10) != null) {
                           net.minecraft.enchantment.a var11 = net.minecraft.enchantment.a.eh(var10);
                           if (!var11.a(var7)) {
                              throw new n("commands.enchant.cantCombine", var7.ek(var5), var11.ek(var8.gi(var9).eI("lvl")));
                           }
                        }
                     }
                  }
               }

               var13.b(var7, var5);
               a(var1, this, "commands.enchant.success", new Object[0]);
               var1.a(ad.crG, 1);
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, this.SN()) : (var2.length == 2 ? a(var2, net.minecraft.enchantment.a.TO()) : null);
   }

   protected String[] SN() {
      return MinecraftServer.age().SM();
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
