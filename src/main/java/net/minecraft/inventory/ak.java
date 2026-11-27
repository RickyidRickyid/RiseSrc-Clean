package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ak {
   private final int cXy;
   public final ab cXz;
   public int cXA;
   public int cXB;
   public int cXC;

   public ak(ab var1, int var2, int var3, int var4) {
      this.cXz = var1;
      this.cXy = var2;
      this.cXB = var3;
      this.cXC = var4;
   }

   public void a(ItemStack var1, ItemStack var2) {
      if (var1 != null && var2 != null && var1.bP() == var2.bP()) {
         int var3 = var2.dap - var1.dap;
         if (var3 > 0) {
            this.d(var1, var3);
         }
      }
   }

   protected void d(ItemStack var1, int var2) {
   }

   protected void al(ItemStack var1) {
   }

   public void a(EntityPlayer var1, ItemStack var2) {
      this.Hw();
   }

   public boolean H(ItemStack var1) {
      return true;
   }

   public ItemStack lN() {
      return this.cXz.fi(this.cXy);
   }

   public boolean Hv() {
      return this.lN() != null;
   }

   public void I(ItemStack var1) {
      this.cXz.g(this.cXy, var1);
      this.Hw();
   }

   public void Hw() {
      this.cXz.Mi();
   }

   public int Hx() {
      return this.cXz.Zv();
   }

   public int J(ItemStack var1) {
      return this.Hx();
   }

   public String Hy() {
      return null;
   }

   public ItemStack cf(int var1) {
      return this.cXz.ar(this.cXy, var1);
   }

   public boolean a(ab var1, int var2) {
      return var1 == this.cXz && var2 == this.cXy;
   }

   public boolean G(EntityPlayer var1) {
      return true;
   }

   public boolean adT() {
      return true;
   }
}
