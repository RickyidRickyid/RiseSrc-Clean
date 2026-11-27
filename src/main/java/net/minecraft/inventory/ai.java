package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ba;

public class ai implements net.minecraft.world.n {
   private final String cXq;
   private final net.minecraft.world.n cXr;
   private final net.minecraft.world.n cXs;

   public ai(String var1, net.minecraft.world.n var2, net.minecraft.world.n var3) {
      this.cXq = var1;
      if (var2 == null) {
         var2 = var3;
      }

      if (var3 == null) {
         var3 = var2;
      }

      this.cXr = var2;
      this.cXs = var3;
      if (var2.Jt()) {
         var3.a(var2.Ju());
      } else if (var3.Jt()) {
         var2.a(var3.Ju());
      }
   }

   @Override
   public int Zu() {
      return this.cXr.Zu() + this.cXs.Zu();
   }

   public boolean d(ab var1) {
      return this.cXr == var1 || this.cXs == var1;
   }

   @Override
   public String yH() {
      return this.cXr.yI() ? this.cXr.yH() : (this.cXs.yI() ? this.cXs.yH() : this.cXq);
   }

   @Override
   public boolean yI() {
      return this.cXr.yI() || this.cXs.yI();
   }

   @Override
   public ba yJ() {
      return (ba)(this.yI() ? new net.minecraft.util.s(this.yH()) : new net.minecraft.util.t(this.yH()));
   }

   @Override
   public ItemStack fi(int var1) {
      return var1 >= this.cXr.Zu() ? this.cXs.fi(var1 - this.cXr.Zu()) : this.cXr.fi(var1);
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      return var1 >= this.cXr.Zu() ? this.cXs.ar(var1 - this.cXr.Zu(), var2) : this.cXr.ar(var1, var2);
   }

   @Override
   public ItemStack fj(int var1) {
      return var1 >= this.cXr.Zu() ? this.cXs.fj(var1 - this.cXr.Zu()) : this.cXr.fj(var1);
   }

   @Override
   public void g(int var1, ItemStack var2) {
      if (var1 >= this.cXr.Zu()) {
         this.cXs.g(var1 - this.cXr.Zu(), var2);
      } else {
         this.cXr.g(var1, var2);
      }
   }

   @Override
   public int Zv() {
      return this.cXr.Zv();
   }

   @Override
   public void Mi() {
      this.cXr.Mi();
      this.cXs.Mi();
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return this.cXr.v(var1) && this.cXs.v(var1);
   }

   @Override
   public void w(EntityPlayer var1) {
      this.cXr.w(var1);
      this.cXs.w(var1);
   }

   @Override
   public void x(EntityPlayer var1) {
      this.cXr.x(var1);
      this.cXs.x(var1);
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
   public boolean Jt() {
      return this.cXr.Jt() || this.cXs.Jt();
   }

   @Override
   public void a(net.minecraft.world.q var1) {
      this.cXr.a(var1);
      this.cXs.a(var1);
   }

   @Override
   public net.minecraft.world.q Ju() {
      return this.cXr.Ju();
   }

   @Override
   public String yK() {
      return this.cXr.yK();
   }

   @Override
   public b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new h(var1, this, var2);
   }

   @Override
   public void clear() {
      this.cXr.clear();
      this.cXs.clear();
   }
}
