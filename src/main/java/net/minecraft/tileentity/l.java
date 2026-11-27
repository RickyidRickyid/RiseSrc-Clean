package net.minecraft.tileentity;

import java.util.Arrays;
import java.util.List;
import net.minecraft.block.BlockBrewingStand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.by;
import net.minecraft.util.ao;
import net.minecraft.util.bi;

public class l extends aa implements net.minecraft.inventory.ac, bi {
   private static final int[] dvH = new int[]{3};
   private static final int[] dvI = new int[]{0, 1, 2};
   private ItemStack[] dvJ = new ItemStack[4];
   private int cWm;
   private boolean[] dvK;
   private Item dvL;
   private String csv;

   @Override
   public String yH() {
      return this.yI() ? this.csv : "container.brewing";
   }

   @Override
   public boolean yI() {
      return this.csv != null && this.csv.length() > 0;
   }

   public void setName(String var1) {
      this.csv = var1;
   }

   @Override
   public int Zu() {
      return this.dvJ.length;
   }

   @Override
   public void jR() {
      if (this.cWm > 0) {
         this.cWm--;
         if (this.cWm == 0) {
            this.ard();
            this.Mi();
         } else if (!this.arc()) {
            this.cWm = 0;
            this.Mi();
         } else if (this.dvL != this.dvJ[3].bP()) {
            this.cWm = 0;
            this.Mi();
         }
      } else if (this.arc()) {
         this.cWm = 400;
         this.dvL = this.dvJ[3].bP();
      }

      if (!this.bes.dGM) {
         boolean[] var1 = this.are();
         if (!Arrays.equals(var1, this.dvK)) {
            this.dvK = var1;
            IBlockState var2 = this.bes.L(this.AN());
            if (!(var2.dg() instanceof BlockBrewingStand)) {
               return;
            }

            for (int var3 = 0; var3 < BlockBrewingStand.aWH.length; var3++) {
               var2 = var2.a(BlockBrewingStand.aWH[var3], var1[var3]);
            }

            this.bes.a(this.bcD, var2, 2);
         }
      }
   }

   private boolean arc() {
      if (this.dvJ[3] != null && this.dvJ[3].dap > 0) {
         ItemStack var1 = this.dvJ[3];
         if (!var1.bP().as(var1)) {
            return false;
         } else {
            boolean var2 = false;

            for (int var3 = 0; var3 < 3; var3++) {
               if (this.dvJ[var3] != null && this.dvJ[var3].bP() == Items.cUT) {
                  int var4 = this.dvJ[var3].yP();
                  int var5 = this.j(var4, var1);
                  if (!by.gb(var4) && by.gb(var5)) {
                     var2 = true;
                     break;
                  }

                  List var6 = Items.cUT.ga(var4);
                  List var7 = Items.cUT.ga(var5);
                  if ((var4 <= 0 || var6 != var7) && (var6 == null || !var6.equals(var7) && var7 != null) && var4 != var5) {
                     var2 = true;
                     break;
                  }
               }
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   private void ard() {
      if (this.arc()) {
         ItemStack var1 = this.dvJ[3];

         for (int var2 = 0; var2 < 3; var2++) {
            if (this.dvJ[var2] != null && this.dvJ[var2].bP() == Items.cUT) {
               int var3 = this.dvJ[var2].yP();
               int var4 = this.j(var3, var1);
               List var5 = Items.cUT.ga(var3);
               List var6 = Items.cUT.ga(var4);
               if (var3 > 0 && var5 == var6 || var5 != null && (var5.equals(var6) || var6 == null)) {
                  if (!by.gb(var3) && by.gb(var4)) {
                     this.dvJ[var2].gf(var4);
                  }
               } else if (var3 != var4) {
                  this.dvJ[var2].gf(var4);
               }
            }
         }

         if (var1.bP().aem()) {
            this.dvJ[3] = new ItemStack(var1.bP().ael());
         } else {
            this.dvJ[3].dap--;
            if (this.dvJ[3].dap <= 0) {
               this.dvJ[3] = null;
            }
         }
      }
   }

   private int j(int var1, ItemStack var2) {
      return var2 == null ? var1 : (var2.bP().as(var2) ? net.minecraft.potion.g.e(var1, var2.bP().ar(var2)) : var1);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      net.minecraft.nbt.v var2 = var1.D("Items", 10);
      this.dvJ = new ItemStack[this.Zu()];

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         net.minecraft.nbt.n var4 = var2.gi(var3);
         byte var5 = var4.eH("Slot");
         if (var5 >= 0 && var5 < this.dvJ.length) {
            this.dvJ[var5] = ItemStack.s(var4);
         }
      }

      this.cWm = var1.eI("BrewTime");
      if (var1.C("CustomName", 8)) {
         this.csv = var1.eN("CustomName");
      }
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.a("BrewTime", (short)this.cWm);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.dvJ.length; var3++) {
         if (this.dvJ[var3] != null) {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var4.a("Slot", (byte)var3);
            this.dvJ[var3].t(var4);
            var2.a(var4);
         }
      }

      var1.b("Items", var2);
      if (this.yI()) {
         var1.R("CustomName", this.csv);
      }
   }

   @Override
   public ItemStack fi(int var1) {
      return var1 >= 0 && var1 < this.dvJ.length ? this.dvJ[var1] : null;
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (var1 >= 0 && var1 < this.dvJ.length) {
         ItemStack var3 = this.dvJ[var1];
         this.dvJ[var1] = null;
         return var3;
      } else {
         return null;
      }
   }

   @Override
   public ItemStack fj(int var1) {
      if (var1 >= 0 && var1 < this.dvJ.length) {
         ItemStack var2 = this.dvJ[var1];
         this.dvJ[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      if (var1 >= 0 && var1 < this.dvJ.length) {
         this.dvJ[var1] = var2;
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
      return var1 == 3 ? var2.bP().as(var2) : var2.bP() == Items.cUT || var2.bP() == Items.cUU;
   }

   public boolean[] are() {
      boolean[] var1 = new boolean[3];

      for (int var2 = 0; var2 < 3; var2++) {
         if (this.dvJ[var2] != null) {
            var1[var2] = true;
         }
      }

      return var1;
   }

   @Override
   public int[] v(ao var1) {
      return var1 == ao.dzH ? dvH : dvI;
   }

   @Override
   public boolean a(int var1, ItemStack var2, ao var3) {
      return this.h(var1, var2);
   }

   @Override
   public boolean b(int var1, ItemStack var2, ao var3) {
      return true;
   }

   @Override
   public String yK() {
      return "minecraft:brewing_stand";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.e(var1, this);
   }

   @Override
   public int cx(int var1) {
      switch (var1) {
         case 0:
            return this.cWm;
         default:
            return 0;
      }
   }

   @Override
   public void M(int var1, int var2) {
      switch (var1) {
         case 0:
            this.cWm = var2;
      }
   }

   @Override
   public int Js() {
      return 1;
   }

   @Override
   public void clear() {
      for (int var1 = 0; var1 < this.dvJ.length; var1++) {
         this.dvJ[var1] = null;
      }
   }
}
