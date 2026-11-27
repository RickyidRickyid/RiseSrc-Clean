package net.minecraft.tileentity;

import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class s extends aa implements net.minecraft.inventory.ab {
   private static final Random dwb = new Random();
   private ItemStack[] dwc = new ItemStack[9];
   protected String csv;

   @Override
   public int Zu() {
      return 9;
   }

   @Override
   public ItemStack fi(int var1) {
      return this.dwc[var1];
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.dwc[var1] != null) {
         if (this.dwc[var1].dap <= var2) {
            ItemStack var4 = this.dwc[var1];
            this.dwc[var1] = null;
            this.Mi();
            return var4;
         } else {
            ItemStack var3 = this.dwc[var1].ge(var2);
            if (this.dwc[var1].dap == 0) {
               this.dwc[var1] = null;
            }

            this.Mi();
            return var3;
         }
      } else {
         return null;
      }
   }

   @Override
   public ItemStack fj(int var1) {
      if (this.dwc[var1] != null) {
         ItemStack var2 = this.dwc[var1];
         this.dwc[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   public int ari() {
      int var1 = -1;
      int var2 = 1;

      for (int var3 = 0; var3 < this.dwc.length; var3++) {
         if (this.dwc[var3] != null && dwb.nextInt(var2++) == 0) {
            var1 = var3;
         }
      }

      return var1;
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.dwc[var1] = var2;
      if (var2 != null && var2.dap > this.Zv()) {
         var2.dap = this.Zv();
      }

      this.Mi();
   }

   public int aU(ItemStack var1) {
      for (int var2 = 0; var2 < this.dwc.length; var2++) {
         if (this.dwc[var2] == null || this.dwc[var2].bP() == null) {
            this.g(var2, var1);
            return var2;
         }
      }

      return -1;
   }

   @Override
   public String yH() {
      return this.yI() ? this.csv : "container.dispenser";
   }

   public void ev(String var1) {
      this.csv = var1;
   }

   @Override
   public boolean yI() {
      return this.csv != null;
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      net.minecraft.nbt.v var2 = var1.D("Items", 10);
      this.dwc = new ItemStack[this.Zu()];

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         net.minecraft.nbt.n var4 = var2.gi(var3);
         int var5 = var4.eH("Slot") & 255;
         if (var5 >= 0 && var5 < this.dwc.length) {
            this.dwc[var5] = ItemStack.s(var4);
         }
      }

      if (var1.C("CustomName", 8)) {
         this.csv = var1.eN("CustomName");
      }
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.dwc.length; var3++) {
         if (this.dwc[var3] != null) {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var4.a("Slot", (byte)var3);
            this.dwc[var3].t(var4);
            var2.a(var4);
         }
      }

      var1.b("Items", var2);
      if (this.yI()) {
         var1.R("CustomName", this.csv);
      }
   }

   @Override
   public int Zv() {
      return 64;
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return this.bes.K(this.bcD) == this && var1.O((double)this.bcD.xf() + 0.5, (double)this.bcD.xg() + 0.5, (double)this.bcD.xj() + 0.5) <= 64.0;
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
   public String yK() {
      return "minecraft:dispenser";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.i(var1, this);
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
      for (int var1 = 0; var1 < this.dwc.length; var1++) {
         this.dwc[var1] = null;
      }
   }
}
