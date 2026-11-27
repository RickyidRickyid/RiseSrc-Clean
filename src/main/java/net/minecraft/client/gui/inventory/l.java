package net.minecraft.client.gui.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ak;
import net.minecraft.item.ItemStack;

class l extends ak {
   final ak bAr;

   public l(j var1, ak var2, int var3) {
      super(var2.cXz, var3, 0, 0);
      this.bAr = var2;
   }

   @Override
   public void a(EntityPlayer var1, ItemStack var2) {
      this.bAr.a(var1, var2);
   }

   @Override
   public boolean H(ItemStack var1) {
      return this.bAr.H(var1);
   }

   @Override
   public ItemStack lN() {
      return this.bAr.lN();
   }

   @Override
   public boolean Hv() {
      return this.bAr.Hv();
   }

   @Override
   public void I(ItemStack var1) {
      this.bAr.I(var1);
   }

   @Override
   public void Hw() {
      this.bAr.Hw();
   }

   @Override
   public int Hx() {
      return this.bAr.Hx();
   }

   @Override
   public int J(ItemStack var1) {
      return this.bAr.J(var1);
   }

   @Override
   public String Hy() {
      return this.bAr.Hy();
   }

   @Override
   public ItemStack cf(int var1) {
      return this.bAr.cf(var1);
   }

   @Override
   public boolean a(ab var1, int var2) {
      return this.bAr.a(var1, var2);
   }
}
