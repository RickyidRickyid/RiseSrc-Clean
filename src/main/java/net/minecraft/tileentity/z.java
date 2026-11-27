package net.minecraft.tileentity;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockHopper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.bi;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class z extends aa implements a, bi {
   private ItemStack[] dwy = new ItemStack[5];
   private String csv;
   private int dwz = -1;

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      net.minecraft.nbt.v var2 = var1.D("Items", 10);
      this.dwy = new ItemStack[this.Zu()];
      if (var1.C("CustomName", 8)) {
         this.csv = var1.eN("CustomName");
      }

      this.dwz = var1.eJ("TransferCooldown");

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         net.minecraft.nbt.n var4 = var2.gi(var3);
         byte var5 = var4.eH("Slot");
         if (var5 >= 0 && var5 < this.dwy.length) {
            this.dwy[var5] = ItemStack.s(var4);
         }
      }
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.dwy.length; var3++) {
         if (this.dwy[var3] != null) {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var4.a("Slot", (byte)var3);
            this.dwy[var3].t(var4);
            var2.a(var4);
         }
      }

      var1.b("Items", var2);
      var1.B("TransferCooldown", this.dwz);
      if (this.yI()) {
         var1.R("CustomName", this.csv);
      }
   }

   @Override
   public void Mi() {
      super.Mi();
   }

   @Override
   public int Zu() {
      return this.dwy.length;
   }

   @Override
   public ItemStack fi(int var1) {
      return this.dwy[var1];
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.dwy[var1] != null) {
         if (this.dwy[var1].dap <= var2) {
            ItemStack var4 = this.dwy[var1];
            this.dwy[var1] = null;
            return var4;
         } else {
            ItemStack var3 = this.dwy[var1].ge(var2);
            if (this.dwy[var1].dap == 0) {
               this.dwy[var1] = null;
            }

            return var3;
         }
      } else {
         return null;
      }
   }

   @Override
   public ItemStack fj(int var1) {
      if (this.dwy[var1] != null) {
         ItemStack var2 = this.dwy[var1];
         this.dwy[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.dwy[var1] = var2;
      if (var2 != null && var2.dap > this.Zv()) {
         var2.dap = this.Zv();
      }
   }

   @Override
   public String yH() {
      return this.yI() ? this.csv : "container.hopper";
   }

   @Override
   public boolean yI() {
      return this.csv != null && this.csv.length() > 0;
   }

   public void ev(String var1) {
      this.csv = var1;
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
   public void jR() {
      if (this.bes != null && !this.bes.dGM) {
         this.dwz--;
         if (!this.ars()) {
            this.hn(0);
            this.arp();
         }
      }
   }

   public boolean arp() {
      if (this.bes != null && !this.bes.dGM) {
         if (!this.ars() && BlockHopper.aX(this.zS())) {
            boolean var1 = false;
            if (!this.isEmpty()) {
               var1 = this.arq();
            }

            if (!this.sA()) {
               var1 = a(this) || var1;
            }

            if (var1) {
               this.hn(8);
               this.Mi();
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean isEmpty() {
      for (ItemStack var4 : this.dwy) {
         if (var4 != null) {
            return false;
         }
      }

      return true;
   }

   private boolean sA() {
      for (ItemStack var4 : this.dwy) {
         if (var4 == null || var4.dap != var4.aeN()) {
            return false;
         }
      }

      return true;
   }

   private boolean arq() {
      net.minecraft.inventory.ab var1 = this.arr();
      if (var1 == null) {
         return false;
      } else {
         ao var2 = BlockHopper.aQ(this.zS()).ato();
         if (this.a(var1, var2)) {
            return false;
         } else {
            for (int var3 = 0; var3 < this.Zu(); var3++) {
               if (this.fi(var3) != null) {
                  ItemStack var4 = this.fi(var3).aeS();
                  ItemStack var5 = a(var1, this.ar(var3, 1), var2);
                  if (var5 == null || var5.dap == 0) {
                     var1.Mi();
                     return true;
                  }

                  this.g(var3, var4);
               }
            }

            return false;
         }
      }
   }

   private boolean a(net.minecraft.inventory.ab var1, ao var2) {
      if (var1 instanceof net.minecraft.inventory.ac var3) {
         int[] var4 = var3.v(var2);

         for (int var5 = 0; var5 < var4.length; var5++) {
            ItemStack var6 = var3.fi(var4[var5]);
            if (var6 == null || var6.dap != var6.aeN()) {
               return false;
            }
         }
      } else {
         int var7 = var1.Zu();

         for (int var8 = 0; var8 < var7; var8++) {
            ItemStack var9 = var1.fi(var8);
            if (var9 == null || var9.dap != var9.aeN()) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean b(net.minecraft.inventory.ab var0, ao var1) {
      if (var0 instanceof net.minecraft.inventory.ac var2) {
         int[] var3 = var2.v(var1);

         for (int var4 = 0; var4 < var3.length; var4++) {
            if (var2.fi(var3[var4]) != null) {
               return false;
            }
         }
      } else {
         int var5 = var0.Zu();

         for (int var6 = 0; var6 < var5; var6++) {
            if (var0.fi(var6) != null) {
               return false;
            }
         }
      }

      return true;
   }

   public static boolean a(a var0) {
      net.minecraft.inventory.ab var1 = b(var0);
      if (var1 != null) {
         ao var2 = ao.dzG;
         if (b(var1, var2)) {
            return false;
         }

         if (var1 instanceof net.minecraft.inventory.ac var3) {
            int[] var4 = var3.v(var2);

            for (int var5 = 0; var5 < var4.length; var5++) {
               if (a(var0, var1, var4[var5], var2)) {
                  return true;
               }
            }
         } else {
            int var7 = var1.Zu();

            for (int var9 = 0; var9 < var7; var9++) {
               if (a(var0, var1, var9, var2)) {
                  return true;
               }
            }
         }
      } else {
         for (net.minecraft.entity.item.i var8 : a(var0.df(), var0.Zy(), var0.Zz() + 1.0, var0.ZA())) {
            if (a(var0, var8)) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean a(a var0, net.minecraft.inventory.ab var1, int var2, ao var3) {
      ItemStack var4 = var1.fi(var2);
      if (var4 != null && b(var1, var4, var2, var3)) {
         ItemStack var5 = var4.aeS();
         ItemStack var6 = a(var0, var1.ar(var2, 1), null);
         if (var6 == null || var6.dap == 0) {
            var1.Mi();
            return true;
         }

         var1.g(var2, var5);
      }

      return false;
   }

   public static boolean a(net.minecraft.inventory.ab var0, net.minecraft.entity.item.i var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else {
         ItemStack var3 = var1.YW().aeS();
         ItemStack var4 = a(var0, var3, null);
         if (var4 != null && var4.dap != 0) {
            var1.Z(var4);
         } else {
            var2 = true;
            var1.Uf();
         }

         return var2;
      }
   }

   public static ItemStack a(net.minecraft.inventory.ab var0, ItemStack var1, ao var2) {
      if (var0 instanceof net.minecraft.inventory.ac && var2 != null) {
         net.minecraft.inventory.ac var6 = (net.minecraft.inventory.ac)var0;
         int[] var7 = var6.v(var2);

         for (int var5 = 0; var5 < var7.length && var1 != null && var1.dap > 0; var5++) {
            var1 = c(var0, var1, var7[var5], var2);
         }
      } else {
         int var3 = var0.Zu();

         for (int var4 = 0; var4 < var3 && var1 != null && var1.dap > 0; var4++) {
            var1 = c(var0, var1, var4, var2);
         }
      }

      if (var1 != null && var1.dap == 0) {
         var1 = null;
      }

      return var1;
   }

   private static boolean a(net.minecraft.inventory.ab var0, ItemStack var1, int var2, ao var3) {
      return var0.h(var2, var1) && (!(var0 instanceof net.minecraft.inventory.ac) || ((net.minecraft.inventory.ac)var0).a(var2, var1, var3));
   }

   private static boolean b(net.minecraft.inventory.ab var0, ItemStack var1, int var2, ao var3) {
      return !(var0 instanceof net.minecraft.inventory.ac) || ((net.minecraft.inventory.ac)var0).b(var2, var1, var3);
   }

   private static ItemStack c(net.minecraft.inventory.ab var0, ItemStack var1, int var2, ao var3) {
      ItemStack var4 = var0.fi(var2);
      if (a(var0, var1, var2, var3)) {
         boolean var5 = false;
         if (var4 == null) {
            var0.g(var2, var1);
            var1 = null;
            var5 = true;
         } else if (g(var4, var1)) {
            int var6 = var1.aeN() - var4.dap;
            int var7 = Math.min(var1.dap, var6);
            var1.dap -= var7;
            var4.dap += var7;
            var5 = var7 > 0;
         }

         if (var5) {
            if (var0 instanceof z var8) {
               if (var8.art()) {
                  var8.hn(8);
               }

               var0.Mi();
            }

            var0.Mi();
         }
      }

      return var1;
   }

   private net.minecraft.inventory.ab arr() {
      ao var1 = BlockHopper.aQ(this.zS());
      return b(this.df(), (double)(this.bcD.xf() + var1.att()), (double)(this.bcD.xg() + var1.atu()), (double)(this.bcD.xj() + var1.atv()));
   }

   public static net.minecraft.inventory.ab b(a var0) {
      return b(var0.df(), var0.Zy(), var0.Zz() + 1.0, var0.ZA());
   }

   public static List<net.minecraft.entity.item.i> a(World var0, double var1, double var3, double var5) {
      return var0.a(
         net.minecraft.entity.item.i.class,
         new AxisAlignedBB(var1 - 0.5, var3 - 0.5, var5 - 0.5, var1 + 0.5, var3 + 0.5, var5 + 0.5),
         net.minecraft.util.ah.dyW
      );
   }

   public static net.minecraft.inventory.ab b(World var0, double var1, double var3, double var5) {
      Object var7 = null;
      int var8 = bt.aI(var1);
      int var9 = bt.aI(var3);
      int var10 = bt.aI(var5);
      net.minecraft.util.b var11 = new net.minecraft.util.b(var8, var9, var10);
      Block var12 = var0.L(var11).dg();
      if (var12.xW()) {
         d var13 = var0.K(var11);
         if (var13 instanceof net.minecraft.inventory.ab) {
            var7 = (net.minecraft.inventory.ab)var13;
            if (var7 instanceof m && var12 instanceof BlockChest) {
               var7 = ((BlockChest)var12).r(var0, var11);
            }
         }
      }

      if (var7 == null) {
         List var14 = var0.a(null, new AxisAlignedBB(var1 - 0.5, var3 - 0.5, var5 - 0.5, var1 + 0.5, var3 + 0.5, var5 + 0.5), net.minecraft.util.ah.dyY);
         if (var14.size() > 0) {
            var7 = (net.minecraft.inventory.ab)var14.get(var0.dGA.nextInt(var14.size()));
         }
      }

      return (net.minecraft.inventory.ab)var7;
   }

   private static boolean g(ItemStack var0, ItemStack var1) {
      return var0.bP() == var1.bP() && var0.yP() == var1.yP() && var0.dap <= var0.aeN() && ItemStack.c(var0, var1);
   }

   @Override
   public double Zy() {
      return (double)this.bcD.xf() + 0.5;
   }

   @Override
   public double Zz() {
      return (double)this.bcD.xg() + 0.5;
   }

   @Override
   public double ZA() {
      return (double)this.bcD.xj() + 0.5;
   }

   public void hn(int var1) {
      this.dwz = var1;
   }

   public boolean ars() {
      return this.dwz > 0;
   }

   public boolean art() {
      return this.dwz <= 1;
   }

   @Override
   public String yK() {
      return "minecraft:hopper";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.o(var1, this, var2);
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
      for (int var1 = 0; var1 < this.dwy.length; var1++) {
         this.dwy[var1] = null;
      }
   }
}
