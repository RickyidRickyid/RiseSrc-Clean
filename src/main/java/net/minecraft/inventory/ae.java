package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ba;

public class ae implements ab {
   private final ItemStack[] cXj = new ItemStack[1];

   @Override
   public int Zu() {
      return 1;
   }

   @Override
   public ItemStack fi(int var1) {
      return this.cXj[0];
   }

   @Override
   public String yH() {
      return "Result";
   }

   @Override
   public boolean yI() {
      return false;
   }

   @Override
   public ba yJ() {
      return (ba)(this.yI() ? new net.minecraft.util.s(this.yH()) : new net.minecraft.util.t(this.yH()));
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.cXj[0] != null) {
         ItemStack var3 = this.cXj[0];
         this.cXj[0] = null;
         return var3;
      } else {
         return null;
      }
   }

   @Override
   public ItemStack fj(int var1) {
      if (this.cXj[0] != null) {
         ItemStack var2 = this.cXj[0];
         this.cXj[0] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.cXj[0] = var2;
   }

   @Override
   public int Zv() {
      return 64;
   }

   @Override
   public void Mi() {
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return true;
   }

   @Override
   public void w(EntityPlayer var1) {
   }

   @Override
   public void x(EntityPlayer var1) {
   }

   @Override
   public boolean h(int var1, ItemStack var2) {
      return true;
   }

   @Override
   public int cx(int var1) {
      return 0;
   }

   @Override
   public void M(int var1, int var2) {
   }

   @Override
   public int Js() {
      return 0;
   }

   @Override
   public void clear() {
      for (int var1 = 0; var1 < this.cXj.length; var1++) {
         this.cXj[var1] = null;
      }
   }
}
