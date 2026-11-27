package net.minecraft.item;

import java.util.List;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.util.dg;

public class av extends Item {
   @Override
   public boolean au(ItemStack var1) {
      return true;
   }

   @Override
   public boolean aw(ItemStack var1) {
      return false;
   }

   @Override
   public c av(ItemStack var1) {
      return this.aD(var1).afE() > 0 ? c.cYs : super.av(var1);
   }

   public net.minecraft.nbt.v aD(ItemStack var1) {
      net.minecraft.nbt.n var2 = var1.aeW();
      return var2 != null && var2.C("StoredEnchantments", 9) ? (net.minecraft.nbt.v)var2.eE("StoredEnchantments") : new net.minecraft.nbt.v();
   }

   @Override
   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
      super.a(var1, var2, var3, var4);
      net.minecraft.nbt.v var5 = this.aD(var1);
      if (var5 != null) {
         for (int var6 = 0; var6 < var5.afE(); var6++) {
            short var7 = var5.gi(var6).eI("id");
            short var8 = var5.gi(var6).eI("lvl");
            if (net.minecraft.enchantment.a.eh(var7) != null) {
               var3.add(net.minecraft.enchantment.a.eh(var7).ek(var8));
            }
         }
      }
   }

   public void a(ItemStack var1, net.minecraft.enchantment.g var2) {
      net.minecraft.nbt.v var3 = this.aD(var1);
      boolean var4 = true;

      for (int var5 = 0; var5 < var3.afE(); var5++) {
         net.minecraft.nbt.n var6 = var3.gi(var5);
         if (var6.eI("id") == var2.cuc.ctU) {
            if (var6.eI("lvl") < var2.cud) {
               var6.a("lvl", (short)var2.cud);
            }

            var4 = false;
            break;
         }
      }

      if (var4) {
         net.minecraft.nbt.n var7 = new net.minecraft.nbt.n();
         var7.a("id", (short)var2.cuc.ctU);
         var7.a("lvl", (short)var2.cud);
         var3.a(var7);
      }

      if (!var1.aeV()) {
         var1.u(new net.minecraft.nbt.n());
      }

      var1.aeW().b("StoredEnchantments", var3);
   }

   public ItemStack a(net.minecraft.enchantment.g var1) {
      ItemStack var2 = new ItemStack(this);
      this.a(var2, var1);
      return var2;
   }

   public void a(net.minecraft.enchantment.a var1, List<ItemStack> var2) {
      for (int var3 = var1.TP(); var3 <= var1.TQ(); var3++) {
         var2.add(this.a(new net.minecraft.enchantment.g(var1, var3)));
      }
   }

   public dg f(Random var1) {
      return this.a(var1, 1, 1, 1);
   }

   public dg a(Random var1, int var2, int var3, int var4) {
      ItemStack var5 = new ItemStack(Items.cUf, 1, 0);
      net.minecraft.enchantment.l.a(var1, var5, 30);
      return new dg(var5, var2, var3, var4);
   }
}
