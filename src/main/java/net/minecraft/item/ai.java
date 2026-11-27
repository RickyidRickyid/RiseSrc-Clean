package net.minecraft.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class ai extends Item {
   public static final String[] cZn = new String[]{"pulling_0", "pulling_1", "pulling_2"};

   public ai() {
      this.cYD = 1;
      this.fW(384);
      this.d(net.minecraft.creativetab.a.ctd);
   }

   @Override
   public void a(ItemStack var1, World var2, EntityPlayer var3, int var4) {
      boolean var5 = var3.cLJ.cNc || net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctR.ctU, var1) > 0;
      if (var5 || var3.cLn.o(Items.cSA)) {
         int var6 = this.aq(var1) - var4;
         float var7 = (float)var6 / 20.0F;
         var7 = (var7 * var7 + var7 * 2.0F) / 3.0F;
         if ((double)var7 < 0.1) {
            return;
         }

         if (var7 > 1.0F) {
            var7 = 1.0F;
         }

         net.minecraft.entity.projectile.a var8 = new net.minecraft.entity.projectile.a(var2, var3, var7 * 2.0F);
         if (var7 == 1.0F) {
            var8.bM(true);
         }

         int var9 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctO.ctU, var1);
         if (var9 > 0) {
            var8.aw(var8.adw() + (double)var9 * 0.5 + 0.5);
         }

         int var10 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctP.ctU, var1);
         if (var10 > 0) {
            var8.fK(var10);
         }

         if (net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctQ.ctU, var1) > 0) {
            var8.ev(100);
         }

         var1.b(1, var3);
         var2.a((Entity)var3, "random.bow", 1.0F, 1.0F / (cYC.nextFloat() * 0.4F + 1.2F) + var7 * 0.5F);
         if (var5) {
            var8.cNm = 2;
         } else {
            var3.cLn.n(Items.cSA);
         }

         var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
         if (!var2.dGM) {
            var2.H(var8);
         }
      }
   }

   @Override
   public ItemStack b(ItemStack var1, World var2, EntityPlayer var3) {
      return var1;
   }

   @Override
   public int aq(ItemStack var1) {
      return 72000;
   }

   @Override
   public a ap(ItemStack var1) {
      return a.cXQ;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (var3.cLJ.cNc || var3.cLn.o(Items.cSA)) {
         var3.c(var1, this.aq(var1));
      }

      return var1;
   }

   @Override
   public int aeo() {
      return 1;
   }
}
