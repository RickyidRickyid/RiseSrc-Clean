package net.minecraft.entity.player;

import hackclient.rise.aeh;
import hackclient.rise.bu;
import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.crash.a;
import net.minecraft.inventory.ab;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.y;
import net.minecraft.nbt.aa;
import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.util.ba;
import net.minecraft.util.cl;
import net.minecraft.util.s;
import net.minecraft.util.t;

public class g implements aeh, ab {
   public ItemStack[] cMS = new ItemStack[36];
   public ItemStack[] cMT = new ItemStack[4];
   public int cMU;
   public int cMV;
   public boolean cMW;
   public EntityPlayer blH;
   private ItemStack jX;
   public boolean cMX;

   public g(EntityPlayer var1) {
      this.blH = var1;
   }

   public ItemStack adq() {
      if (this.blH == net.minecraft.client.d.BL().bki) {
         bu var10000 = this.d(bu.class);
         if (bu.bQ() < 9) {
            var10000 = this.d(bu.class);
            if (bu.bQ() >= 0) {
               ItemStack[] var3 = this.cMS;
               bu var10001 = this.d(bu.class);
               return var3[bu.bQ()];
            }
         }

         return null;
      } else {
         return this.cMU < 9 && this.cMU >= 0 ? this.cMS[this.cMU] : null;
      }
   }

   public ItemStack adr() {
      return this.cMU < 9 && this.cMU >= 0 ? this.cMS[this.cMU] : null;
   }

   public static int ads() {
      return 9;
   }

   private int m(Item var1) {
      for (int var2 = 0; var2 < this.cMS.length; var2++) {
         if (this.cMS[var2] != null && this.cMS[var2].bP() == var1) {
            return var2;
         }
      }

      return -1;
   }

   private int e(Item var1, int var2) {
      for (int var3 = 0; var3 < this.cMS.length; var3++) {
         if (this.cMS[var3] != null && this.cMS[var3].bP() == var1 && this.cMS[var3].yP() == var2) {
            return var3;
         }
      }

      return -1;
   }

   private int af(ItemStack var1) {
      for (int var2 = 0; var2 < this.cMS.length; var2++) {
         if (this.cMS[var2] != null
            && this.cMS[var2].bP() == var1.bP()
            && this.cMS[var2].aeO()
            && this.cMS[var2].dap < this.cMS[var2].aeN()
            && this.cMS[var2].dap < this.Zv()
            && (!this.cMS[var2].aee() || this.cMS[var2].yP() == var1.yP())
            && ItemStack.c(this.cMS[var2], var1)) {
            return var2;
         }
      }

      return -1;
   }

   public int adt() {
      for (int var1 = 0; var1 < this.cMS.length; var1++) {
         if (this.cMS[var1] == null) {
            return var1;
         }
      }

      return -1;
   }

   public void a(Item var1, int var2, boolean var3, boolean var4) {
      ItemStack var5 = this.adr();
      int var6 = var3 ? this.e(var1, var2) : this.m(var1);
      if (var6 >= 0 && var6 < 9) {
         this.cMU = var6;
      } else if (var4 && var1 != null) {
         int var7 = this.adt();
         if (var7 >= 0 && var7 < 9) {
            this.cMU = var7;
         }

         if (var5 == null || !var5.afc() || this.e(var5.bP(), var5.aeR()) != this.cMU) {
            int var8 = this.e(var1, var2);
            int var9;
            if (var8 >= 0) {
               var9 = this.cMS[var8].dap;
               ItemStack[] var10000 = this.cMS;
               ItemStack[] var10002 = this.cMS;
               bu var10003 = this.d(bu.class);
               var10000[var8] = var10002[bu.bQ()];
            } else {
               var9 = 1;
            }

            ItemStack[] var10 = this.cMS;
            bu var10001 = this.d(bu.class);
            var10[bu.bQ()] = new ItemStack(var1, var9, var2);
         }
      }
   }

   public void fI(int var1) {
      if (var1 > 0) {
         var1 = 1;
      }

      if (var1 < 0) {
         var1 = -1;
      }

      this.cMU -= var1;

      while (this.cMU < 0) {
         this.cMU += 9;
      }

      while (this.cMU >= 9) {
         this.cMU -= 9;
      }
   }

   public int a(Item var1, int var2, int var3, n var4) {
      int var5 = 0;

      for (int var6 = 0; var6 < this.cMS.length; var6++) {
         ItemStack var7 = this.cMS[var6];
         if (var7 != null && (var1 == null || var7.bP() == var1) && (var2 <= -1 || var7.yP() == var2) && (var4 == null || aa.a(var4, var7.aeW(), true))) {
            int var8 = var3 <= 0 ? var7.dap : Math.min(var3 - var5, var7.dap);
            var5 += var8;
            if (var3 != 0) {
               this.cMS[var6].dap -= var8;
               if (this.cMS[var6].dap == 0) {
                  this.cMS[var6] = null;
               }

               if (var3 > 0 && var5 >= var3) {
                  return var5;
               }
            }
         }
      }

      for (int var9 = 0; var9 < this.cMT.length; var9++) {
         ItemStack var11 = this.cMT[var9];
         if (var11 != null && (var1 == null || var11.bP() == var1) && (var2 <= -1 || var11.yP() == var2) && (var4 == null || aa.a(var4, var11.aeW(), false))) {
            int var12 = var3 <= 0 ? var11.dap : Math.min(var3 - var5, var11.dap);
            var5 += var12;
            if (var3 != 0) {
               this.cMT[var9].dap -= var12;
               if (this.cMT[var9].dap == 0) {
                  this.cMT[var9] = null;
               }

               if (var3 > 0 && var5 >= var3) {
                  return var5;
               }
            }
         }
      }

      if (this.jX != null) {
         if (var1 != null && this.jX.bP() != var1) {
            return var5;
         }

         if (var2 > -1 && this.jX.yP() != var2) {
            return var5;
         }

         if (var4 != null && !aa.a(var4, this.jX.aeW(), false)) {
            return var5;
         }

         int var10 = var3 <= 0 ? this.jX.dap : Math.min(var3 - var5, this.jX.dap);
         var5 += var10;
         if (var3 != 0) {
            this.jX.dap -= var10;
            if (this.jX.dap == 0) {
               this.jX = null;
            }

            if (var3 > 0 && var5 >= var3) {
               return var5;
            }
         }
      }

      return var5;
   }

   private int ag(ItemStack var1) {
      Item var2 = var1.bP();
      int var3 = var1.dap;
      int var4 = this.af(var1);
      if (var4 < 0) {
         var4 = this.adt();
      }

      if (var4 < 0) {
         return var3;
      } else {
         if (this.cMS[var4] == null) {
            this.cMS[var4] = new ItemStack(var2, 0, var1.yP());
            if (var1.aeV()) {
               this.cMS[var4].u((n)var1.aeW().afs());
            }
         }

         int var5 = var3;
         if (var3 > this.cMS[var4].aeN() - this.cMS[var4].dap) {
            var5 = this.cMS[var4].aeN() - this.cMS[var4].dap;
         }

         if (var5 > this.Zv() - this.cMS[var4].dap) {
            var5 = this.Zv() - this.cMS[var4].dap;
         }

         if (var5 == 0) {
            return var3;
         } else {
            var3 -= var5;
            this.cMS[var4].dap += var5;
            this.cMS[var4].das = 5;
            return var3;
         }
      }
   }

   public void adu() {
      for (int var1 = 0; var1 < this.cMS.length; var1++) {
         if (this.cMS[var1] != null) {
            this.cMS[var1].a(this.blH.bes, this.blH, var1, this.cMU == var1);
         }
      }
   }

   public boolean n(Item var1) {
      int var2 = this.m(var1);
      if (var2 < 0) {
         return false;
      } else {
         if (--this.cMS[var2].dap <= 0) {
            this.cMS[var2] = null;
         }

         return true;
      }
   }

   public boolean o(Item var1) {
      int var2 = this.m(var1);
      return var2 >= 0;
   }

   public boolean ah(ItemStack var1) {
      if (var1 != null && var1.dap != 0 && var1.bP() != null) {
         try {
            if (var1.aeQ()) {
               int var6 = this.adt();
               if (var6 >= 0) {
                  this.cMS[var6] = ItemStack.aK(var1);
                  this.cMS[var6].das = 5;
                  var1.dap = 0;
                  return true;
               } else if (this.blH.cLJ.cNc) {
                  var1.dap = 0;
                  return true;
               } else {
                  return false;
               }
            } else {
               int var2;
               do {
                  var2 = var1.dap;
                  var1.dap = this.ag(var1);
               } while (var1.dap > 0 && var1.dap < var2);

               if (var1.dap == var2 && this.blH.cLJ.cNc) {
                  var1.dap = 0;
                  return true;
               } else {
                  return var1.dap < var2;
               }
            }
         } catch (Throwable var5) {
            a var3 = a.a(var5, "Adding item to inventory");
            net.minecraft.crash.i var4 = var3.eb("Item being added");
            var4.b("Item ID", Item.p(var1.bP()));
            var4.b("Item data", var1.yP());
            var4.a("Item name", new h(this, var1));
            throw new cl(var3);
         }
      } else {
         return false;
      }
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      ItemStack[] var3 = this.cMS;
      if (var1 >= this.cMS.length) {
         var3 = this.cMT;
         var1 -= this.cMS.length;
      }

      if (var3[var1] != null) {
         if (var3[var1].dap <= var2) {
            ItemStack var5 = var3[var1];
            var3[var1] = null;
            return var5;
         } else {
            ItemStack var4 = var3[var1].ge(var2);
            if (var3[var1].dap == 0) {
               var3[var1] = null;
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   @Override
   public ItemStack fj(int var1) {
      ItemStack[] var2 = this.cMS;
      if (var1 >= this.cMS.length) {
         var2 = this.cMT;
         var1 -= this.cMS.length;
      }

      if (var2[var1] != null) {
         ItemStack var3 = var2[var1];
         var2[var1] = null;
         return var3;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      ItemStack[] var3 = this.cMS;
      if (var1 >= var3.length) {
         var1 -= var3.length;
         var3 = this.cMT;
      }

      var3[var1] = var2;
   }

   public float G(Block var1) {
      float var2 = 1.0F;
      ItemStack[] var10000 = this.cMS;
      bu var10001 = this.d(bu.class);
      if (var10000[bu.bQ()] != null) {
         ItemStack[] var3 = this.cMS;
         bu var10002 = this.d(bu.class);
         var2 *= var3[bu.bQ()].G(var1);
      }

      return var2;
   }

   public v a(v var1) {
      for (int var2 = 0; var2 < this.cMS.length; var2++) {
         if (this.cMS[var2] != null) {
            n var3 = new n();
            var3.a("Slot", (byte)var2);
            this.cMS[var2].t(var3);
            var1.a(var3);
         }
      }

      for (int var4 = 0; var4 < this.cMT.length; var4++) {
         if (this.cMT[var4] != null) {
            n var5 = new n();
            var5.a("Slot", (byte)(var4 + 100));
            this.cMT[var4].t(var5);
            var1.a(var5);
         }
      }

      return var1;
   }

   public void b(v var1) {
      this.cMS = new ItemStack[36];
      this.cMT = new ItemStack[4];

      for (int var2 = 0; var2 < var1.afE(); var2++) {
         n var3 = var1.gi(var2);
         int var4 = var3.eH("Slot") & 255;
         ItemStack var5 = ItemStack.s(var3);
         if (var5 != null) {
            if (var4 >= 0 && var4 < this.cMS.length) {
               this.cMS[var4] = var5;
            }

            if (var4 >= 100 && var4 < this.cMT.length + 100) {
               this.cMT[var4 - 100] = var5;
            }
         }
      }
   }

   @Override
   public int Zu() {
      return this.cMS.length + 4;
   }

   @Override
   public ItemStack fi(int var1) {
      ItemStack[] var2 = this.cMS;
      if (var1 >= var2.length) {
         var1 -= var2.length;
         var2 = this.cMT;
      }

      return var2[var1];
   }

   @Override
   public String yH() {
      return "container.inventory";
   }

   @Override
   public boolean yI() {
      return false;
   }

   @Override
   public ba yJ() {
      return (ba)(this.yI() ? new s(this.yH()) : new t(this.yH()));
   }

   @Override
   public int Zv() {
      return 64;
   }

   public boolean H(Block var1) {
      if (var1.xO().Ar()) {
         return true;
      } else {
         bu var10000 = this.d(bu.class);
         ItemStack var2 = bu.bO();
         return var2 != null && var2.F(var1);
      }
   }

   public ItemStack fJ(int var1) {
      return this.cMT[var1];
   }

   public int WC() {
      int var1 = 0;

      for (ItemStack var5 : this.cMT) {
         if (var5 != null && var5.bP() instanceof y) {
            int var6 = ((y)var5.bP()).cYY;
            var1 += var6;
         }
      }

      return var1;
   }

   public void aZ(float var1) {
      var1 /= 4.0F;
      if (var1 < 1.0F) {
         var1 = 1.0F;
      }

      for (int var2 = 0; var2 < this.cMT.length; var2++) {
         if (this.cMT[var2] != null && this.cMT[var2].bP() instanceof y) {
            this.cMT[var2].b((int)var1, this.blH);
            if (this.cMT[var2].dap == 0) {
               this.cMT[var2] = null;
            }
         }
      }
   }

   public void adv() {
      for (int var1 = 0; var1 < this.cMS.length; var1++) {
         if (this.cMS[var1] != null) {
            this.blH.a(this.cMS[var1], true, false);
            this.cMS[var1] = null;
         }
      }

      for (int var2 = 0; var2 < this.cMT.length; var2++) {
         if (this.cMT[var2] != null) {
            this.blH.a(this.cMT[var2], true, false);
            this.cMT[var2] = null;
         }
      }
   }

   @Override
   public void Mi() {
      this.cMX = true;
   }

   public void e(ItemStack var1) {
      this.jX = var1;
   }

   public ItemStack bO() {
      return this.jX;
   }

   @Override
   public boolean v(EntityPlayer var1) {
      return !this.blH.cvw && var1.U(this.blH) <= 64.0;
   }

   public boolean ai(ItemStack var1) {
      for (int var2 = 0; var2 < this.cMT.length; var2++) {
         if (this.cMT[var2] != null && this.cMT[var2].aJ(var1)) {
            return true;
         }
      }

      for (int var3 = 0; var3 < this.cMS.length; var3++) {
         if (this.cMS[var3] != null && this.cMS[var3].aJ(var1)) {
            return true;
         }
      }

      return false;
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

   public void a(g var1) {
      for (int var2 = 0; var2 < this.cMS.length; var2++) {
         this.cMS[var2] = ItemStack.aK(var1.cMS[var2]);
      }

      for (int var3 = 0; var3 < this.cMT.length; var3++) {
         this.cMT[var3] = ItemStack.aK(var1.cMT[var3]);
      }

      this.cMU = var1.cMU;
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
      Arrays.fill(this.cMS, null);
      Arrays.fill(this.cMT, null);
   }
}
