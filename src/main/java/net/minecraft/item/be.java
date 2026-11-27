package net.minecraft.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.d;
import net.minecraft.world.World;

public class be extends Item {
   public be() {
      this.fW(64);
      this.fU(1);
      this.d(net.minecraft.creativetab.a.ctc);
   }

   @Override
   public boolean aei() {
      return true;
   }

   @Override
   public boolean aej() {
      return true;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (var3.cLU != null) {
         int var4 = var3.cLU.adA();
         var1.b(var4, var3);
         var3.swingItem();
      } else {
         var2.a((Entity)var3, "random.bow", 0.5F, 0.4F / (cYC.nextFloat() * 0.4F + 0.8F));
         if (!var2.dGM) {
            var2.H(new d(var2, var3));
         }

         var3.swingItem();
         var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      }

      return var1;
   }

   @Override
   public boolean aw(ItemStack var1) {
      return super.aw(var1);
   }

   @Override
   public int aeo() {
      return 1;
   }
}
