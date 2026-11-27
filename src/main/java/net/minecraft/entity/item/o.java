package net.minecraft.entity.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ah;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ad;
import net.minecraft.world.World;

public abstract class o extends k implements net.minecraft.world.n {
   private ItemStack[] cGj = new ItemStack[36];
   private boolean cGk = true;

   public o(World var1) {
      super(var1);
   }

   public o(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   public void c(ad var1) {
      super.c(var1);
      if (this.bes.SU().gy("doEntityDrops")) {
         ah.a(this.bes, this, this);
      }
   }

   @Override
   public ItemStack fi(int var1) {
      return this.cGj[var1];
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.cGj[var1] != null) {
         if (this.cGj[var1].dap <= var2) {
            ItemStack var4 = this.cGj[var1];
            this.cGj[var1] = null;
            return var4;
         } else {
            ItemStack var3 = this.cGj[var1].ge(var2);
            if (this.cGj[var1].dap == 0) {
               this.cGj[var1] = null;
            }

            return var3;
         }
      } else {
         return null;
      }
   }

   @Override
   public ItemStack fj(int var1) {
      if (this.cGj[var1] != null) {
         ItemStack var2 = this.cGj[var1];
         this.cGj[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.cGj[var1] = var2;
      if (var2 != null && var2.dap > this.Zv()) {
         var2.dap = this.Zv();
      }
   }

   @Override
   public void Mi() {
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return !this.cvw && var1.U(this) <= 64.0;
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
   public String yH() {
      return this.yI() ? this.UZ() : "container.minecart";
   }

   @Override
   public int Zv() {
      return 64;
   }

   @Override
   public void ez(int var1) {
      this.cGk = false;
      super.ez(var1);
   }

   @Override
   public void Uf() {
      if (this.cGk) {
         ah.a(this.bes, this, this);
      }

      super.Uf();
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.cGj.length; var3++) {
         if (this.cGj[var3] != null) {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var4.a("Slot", (byte)var3);
            this.cGj[var3].t(var4);
            var2.a(var4);
         }
      }

      var1.b("Items", var2);
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      net.minecraft.nbt.v var2 = var1.D("Items", 10);
      this.cGj = new ItemStack[this.Zu()];

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         net.minecraft.nbt.n var4 = var2.gi(var3);
         int var5 = var4.eH("Slot") & 255;
         if (var5 >= 0 && var5 < this.cGj.length) {
            this.cGj[var5] = ItemStack.s(var4);
         }
      }
   }

   @Override
   public boolean o(EntityPlayer var1) {
      if (!this.bes.dGM) {
         var1.a((ab)this);
      }

      return true;
   }

   @Override
   protected void Zk() {
      int var1 = 15 - net.minecraft.inventory.b.c(this);
      float var2 = 0.98F + (float)var1 * 0.001F;
      this.uf *= (double)var2;
      this.ug *= 0.0;
      this.uh *= (double)var2;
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
      return false;
   }

   @Override
   public void a(net.minecraft.world.q var1) {
   }

   @Override
   public net.minecraft.world.q Ju() {
      return net.minecraft.world.q.dFO;
   }

   @Override
   public void clear() {
      for (int var1 = 0; var1 < this.cGj.length; var1++) {
         this.cGj[var1] = null;
      }
   }
}
