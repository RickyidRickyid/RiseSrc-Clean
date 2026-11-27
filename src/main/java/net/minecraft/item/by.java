package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.potion.d;
import net.minecraft.world.World;

public class by extends Item {
   private final Map<Integer, List<d>> dab = Maps.newHashMap();
   private static final Map<List<d>, Integer> dac = Maps.newLinkedHashMap();

   public by() {
      this.fU(1);
      this.bN(true);
      this.fW(0);
      this.d(net.minecraft.creativetab.a.cte);
   }

   public List<d> aH(ItemStack var1) {
      if (var1.aeV() && var1.aeW().C("CustomPotionEffects", 9)) {
         ArrayList var7 = Lists.newArrayList();
         net.minecraft.nbt.v var3 = var1.aeW().D("CustomPotionEffects", 10);

         for (int var4 = 0; var4 < var3.afE(); var4++) {
            net.minecraft.nbt.n var5 = var3.gi(var4);
            d var6 = d.A(var5);
            if (var6 != null) {
               var7.add(var6);
            }
         }

         return var7;
      } else {
         List var2 = this.dab.get(var1.yP());
         if (var2 == null) {
            var2 = net.minecraft.potion.g.r(var1.yP(), false);
            this.dab.put(var1.yP(), var2);
         }

         return var2;
      }
   }

   public List<d> ga(int var1) {
      List var2 = this.dab.get(var1);
      if (var2 == null) {
         var2 = net.minecraft.potion.g.r(var1, false);
         this.dab.put(var1, var2);
      }

      return var2;
   }

   @Override
   public ItemStack b(ItemStack var1, World var2, EntityPlayer var3) {
      if (!var3.cLJ.cNc) {
         var1.dap--;
      }

      if (!var2.dGM) {
         List var4 = this.aH(var1);
         if (var4 != null) {
            for (d var6 : var4) {
               var3.b(new d(var6));
            }
         }
      }

      var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      if (!var3.cLJ.cNc) {
         if (var1.dap <= 0) {
            return new ItemStack(Items.cUU);
         }

         var3.cLn.ah(new ItemStack(Items.cUU));
      }

      return var1;
   }

   @Override
   public int aq(ItemStack var1) {
      return 32;
   }

   @Override
   public a ap(ItemStack var1) {
      return a.cXO;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (gb(var1.yP())) {
         if (!var3.cLJ.cNc) {
            var1.dap--;
         }

         var2.a((Entity)var3, "random.bow", 0.5F, 0.4F / (cYC.nextFloat() * 0.4F + 0.8F));
         if (!var2.dGM) {
            var2.H(new net.minecraft.entity.projectile.f(var2, var3, var1));
         }

         var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
         return var1;
      } else {
         var3.c(var1, this.aq(var1));
         return var1;
      }
   }

   public static boolean gb(int var0) {
      return (var0 & 16384) != 0;
   }

   public int gc(int var1) {
      return net.minecraft.potion.g.q(var1, false);
   }

   @Override
   public int e(ItemStack var1, int var2) {
      return var2 > 0 ? 16777215 : this.gc(var1.yP());
   }

   public boolean gd(int var1) {
      List var2 = this.ga(var1);
      if (var2 != null && !var2.isEmpty()) {
         for (d var4 : var2) {
            if (net.minecraft.potion.a.djJ[var4.ajQ()].ajI()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public String at(ItemStack var1) {
      if (var1.yP() == 0) {
         return net.minecraft.util.cr.go("item.emptyPotion.name").trim();
      } else {
         String var2 = "";
         if (gb(var1.yP())) {
            var2 = net.minecraft.util.cr.go("potion.prefix.grenade").trim() + " ";
         }

         List var3 = Items.cUT.aH(var1);
         if (var3 != null && !var3.isEmpty()) {
            String var5 = ((d)var3.get(0)).ajV();
            var5 = var5 + ".postfix";
            return var2 + net.minecraft.util.cr.go(var5).trim();
         } else {
            String var4 = net.minecraft.potion.g.gK(var1.yP());
            return net.minecraft.util.cr.go(var4).trim() + " " + super.at(var1);
         }
      }
   }

   @Override
   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
      if (var1.yP() != 0) {
         List var5 = Items.cUT.aH(var1);
         HashMultimap var6 = HashMultimap.create();
         if (var5 != null && !var5.isEmpty()) {
            for (d var8 : var5) {
               Object var9 = net.minecraft.util.cr.go(var8.ajV()).trim();
               net.minecraft.potion.a var10 = net.minecraft.potion.a.djJ[var8.ajQ()];
               Map var11 = var10.ajP();
               if (var11 != null && var11.size() > 0) {
                  for (Entry var13 : var11.entrySet()) {
                     net.minecraft.entity.ai.attributes.a var14 = (net.minecraft.entity.ai.attributes.a)var13.getValue();
                     net.minecraft.entity.ai.attributes.a var15 = new net.minecraft.entity.ai.attributes.a(
                        var14.getName(), var10.a(var8.ajR(), var14), var14.Yb()
                     );
                     var6.put(((net.minecraft.entity.ai.attributes.d)var13.getKey()).Ye(), var15);
                  }
               }

               if (var8.ajR() > 0) {
                  var9 = var9 + " " + net.minecraft.util.cr.go("potion.potency." + var8.ajR()).trim();
               }

               if (var8.getDuration() > 20) {
                  var9 = var9 + " (" + net.minecraft.potion.a.f(var8) + ")";
               }

               if (var10.ajL()) {
                  var3.add(net.minecraft.util.an.dzn + var9);
               } else {
                  var3.add(net.minecraft.util.an.dzi + var9);
               }
            }
         } else {
            Object var7 = net.minecraft.util.cr.go("potion.empty").trim();
            var3.add(net.minecraft.util.an.dzi + var7);
         }

         if (!var6.isEmpty()) {
            var3.add("");
            var3.add(net.minecraft.util.an.dzg + net.minecraft.util.cr.go("potion.effects.whenDrank"));

            for (Entry var18 : var6.entries()) {
               net.minecraft.entity.ai.attributes.a var19 = (net.minecraft.entity.ai.attributes.a)var18.getValue();
               double var20 = var19.Yc();
               double var21;
               if (var19.Yb() != 1 && var19.Yb() != 2) {
                  var21 = var19.Yc();
               } else {
                  var21 = var19.Yc() * 100.0;
               }

               if (var20 > 0.0) {
                  var3.add(
                     net.minecraft.util.an.dzk
                        + net.minecraft.util.cr.d(
                           "attribute.modifier.plus." + var19.Yb(),
                           ItemStack.dao.format(var21),
                           net.minecraft.util.cr.go("attribute.name." + (String)var18.getKey())
                        )
                  );
               } else if (var20 < 0.0) {
                  var21 *= -1.0;
                  var3.add(
                     net.minecraft.util.an.dzn
                        + net.minecraft.util.cr.d(
                           "attribute.modifier.take." + var19.Yb(),
                           ItemStack.dao.format(var21),
                           net.minecraft.util.cr.go("attribute.name." + (String)var18.getKey())
                        )
                  );
               }
            }
         }
      }
   }

   @Override
   public boolean au(ItemStack var1) {
      List var2 = this.aH(var1);
      return var2 != null && !var2.isEmpty();
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      super.b(var1, var2, var3);
      if (dac.isEmpty()) {
         for (int var4 = 0; var4 <= 15; var4++) {
            for (int var5 = 0; var5 <= 1; var5++) {
               int var6;
               if (var5 == 0) {
                  var6 = var4 | 8192;
               } else {
                  var6 = var4 | 16384;
               }

               for (int var7 = 0; var7 <= 2; var7++) {
                  int var8 = var6;
                  if (var7 != 0) {
                     if (var7 == 1) {
                        var8 = var6 | 32;
                     } else if (var7 == 2) {
                        var8 = var6 | 64;
                     }
                  }

                  List var9 = net.minecraft.potion.g.r(var8, false);
                  if (var9 != null && !var9.isEmpty()) {
                     dac.put(var9, var8);
                  }
               }
            }
         }
      }

      for (int var11 : dac.values()) {
         var3.add(new ItemStack(var1, 1, var11));
      }
   }
}
