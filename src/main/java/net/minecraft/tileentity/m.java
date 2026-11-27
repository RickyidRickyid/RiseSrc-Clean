package net.minecraft.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.bi;

public class m extends aa implements net.minecraft.inventory.ab, bi {
   private ItemStack[] dvM = new ItemStack[27];
   public boolean dvN;
   public m dvO;
   public m dvP;
   public m dvQ;
   public m dvR;
   public float dvS;
   public float dvT;
   public int dvU;
   private int dvV;
   private int dvW;
   private String csv;

   public m() {
      this.dvW = -1;
   }

   public m(int var1) {
      this.dvW = var1;
   }

   @Override
   public int Zu() {
      return 27;
   }

   @Override
   public ItemStack fi(int var1) {
      return this.dvM[var1];
   }

   @Override
   public ItemStack ar(int var1, int var2) {
      if (this.dvM[var1] != null) {
         if (this.dvM[var1].dap <= var2) {
            ItemStack var4 = this.dvM[var1];
            this.dvM[var1] = null;
            this.Mi();
            return var4;
         } else {
            ItemStack var3 = this.dvM[var1].ge(var2);
            if (this.dvM[var1].dap == 0) {
               this.dvM[var1] = null;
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
      if (this.dvM[var1] != null) {
         ItemStack var2 = this.dvM[var1];
         this.dvM[var1] = null;
         return var2;
      } else {
         return null;
      }
   }

   @Override
   public void g(int var1, ItemStack var2) {
      this.dvM[var1] = var2;
      if (var2 != null && var2.dap > this.Zv()) {
         var2.dap = this.Zv();
      }

      this.Mi();
   }

   @Override
   public String yH() {
      return this.yI() ? this.csv : "container.chest";
   }

   @Override
   public boolean yI() {
      return this.csv != null && this.csv.length() > 0;
   }

   public void ev(String var1) {
      this.csv = var1;
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      net.minecraft.nbt.v var2 = var1.D("Items", 10);
      this.dvM = new ItemStack[this.Zu()];
      if (var1.C("CustomName", 8)) {
         this.csv = var1.eN("CustomName");
      }

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         net.minecraft.nbt.n var4 = var2.gi(var3);
         int var5 = var4.eH("Slot") & 255;
         if (var5 >= 0 && var5 < this.dvM.length) {
            this.dvM[var5] = ItemStack.s(var4);
         }
      }
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.dvM.length; var3++) {
         if (this.dvM[var3] != null) {
            net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
            var4.a("Slot", (byte)var3);
            this.dvM[var3].t(var4);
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
   public void aqG() {
      super.aqG();
      this.dvN = false;
   }

   private void a(m var1, ao var2) {
      if (var1.aqD()) {
         this.dvN = false;
      } else if (this.dvN) {
         switch (var2) {
            case dzI:
               if (this.dvO != var1) {
                  this.dvN = false;
               }
               break;
            case dzJ:
               if (this.dvR != var1) {
                  this.dvN = false;
               }
               break;
            case dzL:
               if (this.dvP != var1) {
                  this.dvN = false;
               }
               break;
            case dzK:
               if (this.dvQ != var1) {
                  this.dvN = false;
               }
         }
      }
   }

   public void arf() {
      if (!this.dvN) {
         this.dvN = true;
         this.dvQ = this.w(ao.dzK);
         this.dvP = this.w(ao.dzL);
         this.dvO = this.w(ao.dzI);
         this.dvR = this.w(ao.dzJ);
      }
   }

   protected m w(ao var1) {
      net.minecraft.util.b var2 = this.bcD.x(var1);
      if (this.aq(var2) && this.bes.K(var2) instanceof m var4) {
         var4.a(this, var1.ato());
         return var4;
      } else {
         return null;
      }
   }

   private boolean aq(net.minecraft.util.b var1) {
      if (this.bes == null) {
         return false;
      } else {
         Block var2 = this.bes.L(var1).dg();
         return var2 instanceof BlockChest && ((BlockChest)var2).aWR == this.arg();
      }
   }

   @Override
   public void jR() {
      this.arf();
      int var1 = this.bcD.xf();
      int var2 = this.bcD.xg();
      int var3 = this.bcD.xj();
      this.dvV++;
      if (!this.bes.dGM && this.dvU != 0 && (this.dvV + var1 + var2 + var3) % 200 == 0) {
         this.dvU = 0;
         float var4 = 5.0F;

         for (EntityPlayer var6 : this.bes
            .a(
               EntityPlayer.class,
               new AxisAlignedBB(
                  (double)((float)var1 - 5.0F),
                  (double)((float)var2 - 5.0F),
                  (double)((float)var3 - 5.0F),
                  (double)((float)(var1 + 1) + 5.0F),
                  (double)((float)(var2 + 1) + 5.0F),
                  (double)((float)(var3 + 1) + 5.0F)
               )
            )) {
            if (var6.cLq instanceof net.minecraft.inventory.h) {
               net.minecraft.inventory.ab var7 = ((net.minecraft.inventory.h)var6.cLq).adR();
               if (var7 == this || var7 instanceof net.minecraft.inventory.ai && ((net.minecraft.inventory.ai)var7).d(this)) {
                  this.dvU++;
               }
            }
         }
      }

      this.dvT = this.dvS;
      float var11 = 0.1F;
      if (this.dvU > 0 && this.dvS == 0.0F && this.dvO == null && this.dvQ == null) {
         double var12 = (double)var1 + 0.5;
         double var15 = (double)var3 + 0.5;
         if (this.dvR != null) {
            var15 += 0.5;
         }

         if (this.dvP != null) {
            var12 += 0.5;
         }

         this.bes.a(var12, (double)var2 + 0.5, var15, "random.chestopen", 0.5F, this.bes.dGA.nextFloat() * 0.1F + 0.9F);
      }

      if (this.dvU == 0 && this.dvS > 0.0F || this.dvU > 0 && this.dvS < 1.0F) {
         float var13 = this.dvS;
         if (this.dvU > 0) {
            this.dvS += 0.1F;
         } else {
            this.dvS -= 0.1F;
         }

         if (this.dvS > 1.0F) {
            this.dvS = 1.0F;
         }

         float var14 = 0.5F;
         if (this.dvS < 0.5F && var13 >= 0.5F && this.dvO == null && this.dvQ == null) {
            double var16 = (double)var1 + 0.5;
            double var9 = (double)var3 + 0.5;
            if (this.dvR != null) {
               var9 += 0.5;
            }

            if (this.dvP != null) {
               var16 += 0.5;
            }

            this.bes.a(var16, (double)var2 + 0.5, var9, "random.chestclosed", 0.5F, this.bes.dGA.nextFloat() * 0.1F + 0.9F);
         }

         if (this.dvS < 0.0F) {
            this.dvS = 0.0F;
         }
      }
   }

   @Override
   public boolean aE(int var1, int var2) {
      if (var1 == 1) {
         this.dvU = var2;
         return true;
      } else {
         return super.aE(var1, var2);
      }
   }

   @Override
   public void w(EntityPlayer var1) {
      if (!var1.DL()) {
         if (this.dvU < 0) {
            this.dvU = 0;
         }

         this.dvU++;
         this.bes.c(this.bcD, this.ahX(), 1, this.dvU);
         this.bes.c(this.bcD, this.ahX());
         this.bes.c(this.bcD.arK(), this.ahX());
      }
   }

   @Override
   public void x(EntityPlayer var1) {
      if (!var1.DL() && this.ahX() instanceof BlockChest) {
         this.dvU--;
         this.bes.c(this.bcD, this.ahX(), 1, this.dvU);
         this.bes.c(this.bcD, this.ahX());
         this.bes.c(this.bcD.arK(), this.ahX());
      }
   }

   @Override
   public boolean h(int var1, ItemStack var2) {
      return true;
   }

   @Override
   public void aqE() {
      super.aqE();
      this.aqG();
      this.arf();
   }

   public int arg() {
      if (this.dvW == -1) {
         if (this.bes == null || !(this.ahX() instanceof BlockChest)) {
            return 0;
         }

         this.dvW = ((BlockChest)this.ahX()).aWR;
      }

      return this.dvW;
   }

   @Override
   public String yK() {
      return "minecraft:chest";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.h(var1, this, var2);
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
      for (int var1 = 0; var1 < this.dvM.length; var1++) {
         this.dvM[var1] = null;
      }
   }
}
