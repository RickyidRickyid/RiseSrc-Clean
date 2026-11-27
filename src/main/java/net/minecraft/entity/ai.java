package net.minecraft.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ba;

public class ai implements ae {
   private final net.minecraft.inventory.aj czA;
   private final EntityPlayer czB;
   private net.minecraft.village.b czC;
   private final ba czD;

   public ai(EntityPlayer var1, ba var2) {
      this.czB = var1;
      this.czD = var2;
      this.czA = new net.minecraft.inventory.aj(var1, this);
   }

   @Override
   public EntityPlayer Xn() {
      return this.czB;
   }

   @Override
   public void s(EntityPlayer var1) {
   }

   @Override
   public net.minecraft.village.b t(EntityPlayer var1) {
      return this.czC;
   }

   @Override
   public void a(net.minecraft.village.b var1) {
      this.czC = var1;
   }

   @Override
   public void a(net.minecraft.village.a var1) {
      var1.auQ();
   }

   @Override
   public void Y(ItemStack var1) {
   }

   @Override
   public ba yJ() {
      return (ba)(this.czD != null ? this.czD : new net.minecraft.util.t("entity.Villager.name"));
   }
}
