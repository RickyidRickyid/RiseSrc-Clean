package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ba;

public class af implements ab {
   private final ItemStack[] cXk;
   private final int cXl;
   private final int cXm;
   private final b cXn;

   public af(b var1, int var2, int var3) {
      int var4 = var2 * var3;
      this.cXk = new ItemStack[var4];
      this.cXn = var1;
      this.cXl = var2;
      this.cXm = var3;
   }

   @Override
   public int Zu() {
      return this.cXk.length;
   }

   @Override
   public ItemStack fi(int var1) {
      return var1 >= this.Zu() ? null : this.cXk[var1];
   }

   public ItemStack au(int var1, int var2) {
      return var1 >= 0 && var1 < this.cXl && var2 >= 0 && var2 <= this.cXm ? this.fi(var1 + var2 * this.cXl) : null;
   }

   @Override
   public String yH() {
      return "container.crafting";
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
   public ItemStack fj(int var1) {
      if (this.cXk[var1] != null) {
         ItemStack var2 = this.cXk[var1];
         this.cXk[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.cXk[var1] != null) {
         if (this.cXk[var1].dap <= var2) {
            ItemStack var4 = this.cXk[var1];
            this.cXk[var1] = null;
            this.cXn.b(this);
            return var4;
         } else {
            ItemStack var3 = this.cXk[var1].ge(var2);
            if (this.cXk[var1].dap == 0) {
               this.cXk[var1] = null;
            }

            this.cXn.b(this);
            return var3;
         }
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.cXk[var1] = var2;
      this.cXn.b(this);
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
      for (int var1 = 0; var1 < this.cXk.length; var1++) {
         this.cXk[var1] = null;
      }
   }

   public int getHeight() {
      return this.cXm;
   }

   public int getWidth() {
      return this.cXl;
   }
}
