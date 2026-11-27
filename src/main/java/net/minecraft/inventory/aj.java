package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ba;

public class aj implements ab {
   private final net.minecraft.entity.ae cXt;
   private final ItemStack[] cXu = new ItemStack[3];
   private final EntityPlayer cXv;
   private net.minecraft.village.a cXw;
   private int cXx;

   public aj(EntityPlayer var1, net.minecraft.entity.ae var2) {
      this.cXv = var1;
      this.cXt = var2;
   }

   @Override
   public int Zu() {
      return this.cXu.length;
   }

   @Override
   public ItemStack fi(int var1) {
      return this.cXu[var1];
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.cXu[var1] != null) {
         if (var1 == 2) {
            ItemStack var5 = this.cXu[var1];
            this.cXu[var1] = null;
            return var5;
         } else if (this.cXu[var1].dap <= var2) {
            ItemStack var4 = this.cXu[var1];
            this.cXu[var1] = null;
            if (this.fQ(var1)) {
               this.adX();
            }

            return var4;
         } else {
            ItemStack var3 = this.cXu[var1].ge(var2);
            if (this.cXu[var1].dap == 0) {
               this.cXu[var1] = null;
            }

            if (this.fQ(var1)) {
               this.adX();
            }

            return var3;
         }
      } else {
         return null;
      }
   }

   private boolean fQ(int var1) {
      return var1 == 0 || var1 == 1;
   }

   @Override
   public ItemStack fj(int var1) {
      if (this.cXu[var1] != null) {
         ItemStack var2 = this.cXu[var1];
         this.cXu[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.cXu[var1] = var2;
      if (var2 != null && var2.dap > this.Zv()) {
         var2.dap = this.Zv();
      }

      if (this.fQ(var1)) {
         this.adX();
      }
   }

   @Override
   public String yH() {
      return "mob.villager";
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
   public int Zv() {
      return 64;
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return this.cXt.Xn() == var1;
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
   public void Mi() {
      this.adX();
   }

   public void adX() {
      this.cXw = null;
      ItemStack var1 = this.cXu[0];
      ItemStack var2 = this.cXu[1];
      if (var1 == null) {
         var1 = var2;
         var2 = null;
      }

      if (var1 == null) {
         this.g(2, null);
      } else {
         net.minecraft.village.b var3 = this.cXt.t(this.cXv);
         if (var3 != null) {
            net.minecraft.village.a var4 = var3.a(var1, var2, this.cXx);
            if (var4 != null && !var4.auR()) {
               this.cXw = var4;
               this.g(2, var4.auN().aeS());
            } else if (var2 != null) {
               var4 = var3.a(var2, var1, this.cXx);
               if (var4 != null && !var4.auR()) {
                  this.cXw = var4;
                  this.g(2, var4.auN().aeS());
               } else {
                  this.g(2, null);
               }
            } else {
               this.g(2, null);
            }
         }
      }

      this.cXt.Y(this.fi(2));
   }

   public net.minecraft.village.a adY() {
      return this.cXw;
   }

   public void fP(int var1) {
      this.cXx = var1;
      this.adX();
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
      for (int var1 = 0; var1 < this.cXu.length; var1++) {
         this.cXu[var1] = null;
      }
   }
}
