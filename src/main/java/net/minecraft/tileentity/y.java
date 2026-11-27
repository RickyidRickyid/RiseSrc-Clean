package net.minecraft.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.am;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bj;
import net.minecraft.item.cp;
import net.minecraft.item.cq;
import net.minecraft.util.ao;
import net.minecraft.util.bi;
import net.minecraft.util.bt;

public class y extends aa implements net.minecraft.inventory.ac, bi {
   private static final int[] dwp = new int[]{0};
   private static final int[] dwq = new int[]{2, 1};
   private static final int[] dwr = new int[]{1};
   private ItemStack[] dws = new ItemStack[3];
   private int dwt;
   private int dwu;
   private int dwv;
   private int dww;
   private String dwx;

   @Override
   public int Zu() {
      return this.dws.length;
   }

   @Override
   public ItemStack fi(int var1) {
      return this.dws[var1];
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.dws[var1] != null) {
         if (this.dws[var1].dap <= var2) {
            ItemStack var4 = this.dws[var1];
            this.dws[var1] = null;
            return var4;
         } else {
            ItemStack var3 = this.dws[var1].ge(var2);
            if (this.dws[var1].dap == 0) {
               this.dws[var1] = null;
            }

            return var3;
         }
      } else {
         return null;
      }
   }

   @Override
   public ItemStack fj(int var1) {
      if (this.dws[var1] != null) {
         ItemStack var2 = this.dws[var1];
         this.dws[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      boolean var3 = var2 != null && var2.aJ(this.dws[var1]) && ItemStack.c(var2, this.dws[var1]);
      this.dws[var1] = var2;
      if (var2 != null && var2.dap > this.Zv()) {
         var2.dap = this.Zv();
      }

      if (var1 == 0 && !var3) {
         this.dww = this.aV(var2);
         this.dwv = 0;
         this.Mi();
      }
   }

   @Override
   public String yH() {
      return this.yI() ? this.dwx : "container.furnace";
   }

   @Override
   public boolean yI() {
      return this.dwx != null && this.dwx.length() > 0;
   }

   public void ga(String var1) {
      this.dwx = var1;
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      net.minecraft.nbt.v var2 = var1.D("Items", 10);
      this.dws = new ItemStack[this.Zu()];

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         net.minecraft.nbt.n var4 = var2.gi(var3);
         byte var5 = var4.eH("Slot");
         if (var5 >= 0 && var5 < this.dws.length) {
            this.dws[var5] = ItemStack.s(var4);
         }
      }

      this.dwt = var1.eI("BurnTime");
      this.dwv = var1.eI("CookTime");
      this.dww = var1.eI("CookTimeTotal");
      this.dwu = aW(this.dws[1]);
      if (var1.C("CustomName", 8)) {
         this.dwx = var1.eN("CustomName");
      }
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.a("BurnTime", (short)this.dwt);
      var1.a("CookTime", (short)this.dwv);
      var1.a("CookTimeTotal", (short)this.dww);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.dws.length; var3++) {
         if (this.dws[var3] != null) {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var4.a("Slot", (byte)var3);
            this.dws[var3].t(var4);
            var2.a(var4);
         }
      }

      var1.b("Items", var2);
      if (this.yI()) {
         var1.R("CustomName", this.dwx);
      }
   }

   @Override
   public int Zv() {
      return 64;
   }

   public boolean isBurning() {
      return this.dwt > 0;
   }

   public static boolean e(net.minecraft.inventory.ab var0) {
      return var0.cx(0) > 0;
   }

   @Override
   public void jR() {
      boolean var1 = this.isBurning();
      boolean var2 = false;
      if (this.isBurning()) {
         this.dwt--;
      }

      if (!this.bes.dGM) {
         if (this.isBurning() || this.dws[1] != null && this.dws[0] != null) {
            if (!this.isBurning() && this.arn()) {
               this.dwu = this.dwt = aW(this.dws[1]);
               if (this.isBurning()) {
                  var2 = true;
                  if (this.dws[1] != null) {
                     this.dws[1].dap--;
                     if (this.dws[1].dap == 0) {
                        Item var3 = this.dws[1].bP().ael();
                        this.dws[1] = var3 != null ? new ItemStack(var3) : null;
                     }
                  }
               }
            }

            if (this.isBurning() && this.arn()) {
               this.dwv++;
               if (this.dwv == this.dww) {
                  this.dwv = 0;
                  this.dww = this.aV(this.dws[0]);
                  this.aro();
                  var2 = true;
               }
            } else {
               this.dwv = 0;
            }
         } else if (!this.isBurning() && this.dwv > 0) {
            this.dwv = bt.F(this.dwv - 2, 0, this.dww);
         }

         if (var1 != this.isBurning()) {
            var2 = true;
            BlockFurnace.a(this.isBurning(), this.bes, this.bcD);
         }
      }

      if (var2) {
         this.Mi();
      }
   }

   public int aV(ItemStack var1) {
      return 200;
   }

   private boolean arn() {
      if (this.dws[0] == null) {
         return false;
      } else {
         ItemStack var1 = net.minecraft.item.crafting.c.afm().aM(this.dws[0]);
         return var1 != null
            && (
               this.dws[2] == null
                  || this.dws[2].aJ(var1) && (this.dws[2].dap < this.Zv() && this.dws[2].dap < this.dws[2].aeN() || this.dws[2].dap < var1.aeN())
            );
      }
   }

   public void aro() {
      if (this.arn()) {
         ItemStack var1 = net.minecraft.item.crafting.c.afm().aM(this.dws[0]);
         if (this.dws[2] == null) {
            this.dws[2] = var1.aeS();
         } else if (this.dws[2].bP() == var1.bP()) {
            this.dws[2].dap++;
         }

         if (this.dws[0].bP() == Item.I(Blocks.cONN) && this.dws[0].yP() == 1 && this.dws[1] != null && this.dws[1].bP() == Items.cTQ) {
            this.dws[1] = new ItemStack(Items.cTR);
         }

         this.dws[0].dap--;
         if (this.dws[0].dap <= 0) {
            this.dws[0] = null;
         }
      }
   }

   public static int aW(ItemStack var0) {
      if (var0 == null) {
         return 0;
      } else {
         Item var1 = var0.bP();
         if (var1 instanceof net.minecraft.item.af && Block.f(var1) != Blocks.cOs) {
            Block var2 = Block.f(var1);
            if (var2 == Blocks.cRe) {
               return 150;
            }

            if (var2.xO() == Material.bhP) {
               return 300;
            }

            if (var2 == Blocks.cRS) {
               return 16000;
            }
         }

         return var1 instanceof cq && ((cq)var1).afj().equals("WOOD")
            ? 200
            : (
               var1 instanceof cp && ((cp)var1).afj().equals("WOOD")
                  ? 200
                  : (
                     var1 instanceof bj && ((bj)var1).aeL().equals("WOOD")
                        ? 200
                        : (
                           var1 == Items.cSS
                              ? 100
                              : (var1 == Items.cSB ? 1600 : (var1 == Items.cTS ? 20000 : (var1 == Item.I(Blocks.cOy) ? 100 : (var1 == Items.cUP ? 2400 : 0))))
                        )
                  )
            );
      }
   }

   public static boolean aX(ItemStack var0) {
      return aW(var0) > 0;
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
      return var1 != 2 && (var1 != 1 || aX(var2) || am.am(var2));
   }

   @Override
   public int[] v(ao var1) {
      return var1 == ao.dzG ? dwq : (var1 == ao.dzH ? dwp : dwr);
   }

   @Override
   public boolean a(int var1, ItemStack var2, ao var3) {
      return this.h(var1, var2);
   }

   @Override
   public boolean b(int var1, ItemStack var2, ao var3) {
      if (var3 == ao.dzG && var1 == 1) {
         Item var4 = var2.bP();
         return var4 == Items.cTR || var4 == Items.cTQ;
      } else {
         return true;
      }
   }

   @Override
   public String yK() {
      return "minecraft:furnace";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.n(var1, this);
   }

   @Override
   public int cx(int var1) {
      switch (var1) {
         case 0:
            return this.dwt;
         case 1:
            return this.dwu;
         case 2:
            return this.dwv;
         case 3:
            return this.dww;
         default:
            return 0;
      }
   }

   @Override
   public void M(int var1, int var2) {
      switch (var1) {
         case 0:
            this.dwt = var2;
            break;
         case 1:
            this.dwu = var2;
            break;
         case 2:
            this.dwv = var2;
            break;
         case 3:
            this.dww = var2;
      }
   }

   @Override
   public int Js() {
      return 4;
   }

   @Override
   public void clear() {
      for (int var1 = 0; var1 < this.dws.length; var1++) {
         this.dws[var1] = null;
      }
   }
}
