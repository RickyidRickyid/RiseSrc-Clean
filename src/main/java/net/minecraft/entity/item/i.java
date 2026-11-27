package net.minecraft.entity.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ad;
import net.minecraft.util.bt;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class i extends Entity {
   private static final Logger cFJ = LogManager.getLogger();
   private int bKo;
   private int cFK;
   private int cFx = 5;
   private String cFL;
   private String ej;
   public float cFM = (float)(Math.random() * Math.PI * 2.0);

   public i(World var1, double var2, double var4, double var6) {
      super(var1);
      this.p(0.25F, 0.25F);
      this.setPosition(var2, var4, var6);
      this.pn = (float)(Math.random() * 360.0);
      this.uf = (double)((float)(Math.random() * 0.2F - 0.1F));
      this.ug = 0.2F;
      this.uh = (double)((float)(Math.random() * 0.2F - 0.1F));
   }

   public i(World var1, double var2, double var4, double var6, ItemStack var8) {
      this(var1, var2, var4, var6);
      this.Z(var8);
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   public i(World var1) {
      super(var1);
      this.p(0.25F, 0.25F);
      this.Z(new ItemStack(Blocks.cOs, 0));
   }

   @Override
   protected void Jm() {
      this.Ub().ao(10, 5);
   }

   @Override
   public void DY() {
      if (this.YW() == null) {
         this.Uf();
      } else {
         super.DY();
         if (this.cFK > 0 && this.cFK != 32767) {
            this.cFK--;
         }

         this.aTq = this.gW;
         this.aTr = this.gX;
         this.aTs = this.gY;
         this.ug -= 0.04F;
         this.cvK = this.z(this.gW, (this.Ve().dwY + this.Ve().dxb) / 2.0, this.gY);
         this.A(this.uf, this.ug, this.uh);
         boolean var1 = (int)this.aTq != (int)this.gW || (int)this.aTr != (int)this.gX || (int)this.aTs != (int)this.gY;
         if (var1 || this.aUE % 25 == 0) {
            if (this.bes.L(new net.minecraft.util.b(this)).dg().xO() == Material.bhU) {
               this.ug = 0.2F;
               this.uf = (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F);
               this.uh = (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F);
               this.a("random.fizz", 0.4F, 2.0F + this.tc.nextFloat() * 0.4F);
            }

            if (!this.bes.dGM) {
               this.YU();
            }
         }

         float var2 = 0.98F;
         if (this.aO) {
            var2 = this.bes.L(new net.minecraft.util.b(bt.aI(this.gW), bt.aI(this.Ve().dwY) - 1, bt.aI(this.gY))).dg().aWd * 0.98F;
         }

         this.uf *= (double)var2;
         this.ug *= 0.98F;
         this.uh *= (double)var2;
         if (this.aO) {
            this.ug *= -0.5;
         }

         if (this.bKo != -32768) {
            this.bKo++;
         }

         this.Ut();
         if (!this.bes.dGM && this.bKo >= 6000) {
            this.Uf();
         }
      }
   }

   private void YU() {
      for (i var2 : this.bes.a(i.class, this.Ve().af(0.5, 0.0, 0.5))) {
         this.d(var2);
      }
   }

   private boolean d(i var1) {
      if (var1 == this) {
         return false;
      } else if (var1.UE() && this.UE()) {
         ItemStack var2 = this.YW();
         ItemStack var3 = var1.YW();
         if (this.cFK == 32767 || var1.cFK == 32767) {
            return false;
         } else if (this.bKo != -32768 && var1.bKo != -32768) {
            if (var3.bP() != var2.bP()) {
               return false;
            } else if (var3.aeV() ^ var2.aeV()) {
               return false;
            } else if (var3.aeV() && !var3.aeW().equals(var2.aeW())) {
               return false;
            } else if (var3.bP() == null) {
               return false;
            } else if (var3.bP().aee() && var3.yP() != var2.yP()) {
               return false;
            } else if (var3.dap < var2.dap) {
               return var1.d(this);
            } else if (var3.dap + var2.dap > var3.aeN()) {
               return false;
            } else {
               var3.dap = var3.dap + var2.dap;
               var1.cFK = Math.max(var1.cFK, this.cFK);
               var1.bKo = Math.min(var1.bKo, this.bKo);
               var1.Z(var3);
               this.Uf();
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void YV() {
      this.bKo = 4800;
   }

   @Override
   public boolean Ut() {
      if (this.bes.a(this.Ve(), Material.bhT, this, 0.0014)) {
         if (!this.cvU && !this.cvW) {
            this.Uu();
         }

         this.cvU = true;
      } else {
         this.cvU = false;
      }

      return this.cvU;
   }

   @Override
   protected void ew(int var1) {
      this.a(ad.dyr, (float)var1);
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if (this.YW() != null && this.YW().bP() == Items.cVt && var1.asL()) {
         return false;
      } else {
         this.Uy();
         this.cFx = (int)((float)this.cFx - var2);
         if (this.cFx <= 0) {
            this.Uf();
         }

         return false;
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      var1.a("Health", (short)((byte)this.cFx));
      var1.a("Age", (short)this.bKo);
      var1.a("PickupDelay", (short)this.cFK);
      if (this.YY() != null) {
         var1.R("Thrower", this.cFL);
      }

      if (this.YX() != null) {
         var1.R("Owner", this.ej);
      }

      if (this.YW() != null) {
         var1.b("Item", this.YW().t(new net.minecraft.nbt.n()));
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      this.cFx = var1.eI("Health") & 255;
      this.bKo = var1.eI("Age");
      if (var1.eG("PickupDelay")) {
         this.cFK = var1.eI("PickupDelay");
      }

      if (var1.eG("Owner")) {
         this.ej = var1.eN("Owner");
      }

      if (var1.eG("Thrower")) {
         this.cFL = var1.eN("Thrower");
      }

      net.minecraft.nbt.n var2 = var1.eQ("Item");
      this.Z(ItemStack.s(var2));
      if (this.YW() == null) {
         this.Uf();
      }
   }

   @Override
   public void n(EntityPlayer var1) {
      if (!this.bes.dGM) {
         ItemStack var2 = this.YW();
         int var3 = var2.dap;
         if (this.cFK == 0 && (this.ej == null || 6000 - this.bKo <= 200 || this.ej.equals(var1.yH())) && var1.cLn.ah(var2)) {
            if (var2.bP() == Item.I(Blocks.cOJ)) {
               var1.a(net.minecraft.stats.b.drV);
            }

            if (var2.bP() == Item.I(Blocks.cOK)) {
               var1.a(net.minecraft.stats.b.drV);
            }

            if (var2.bP() == Items.cTZ) {
               var1.a(net.minecraft.stats.b.dsi);
            }

            if (var2.bP() == Items.cSC) {
               var1.a(net.minecraft.stats.b.dsl);
            }

            if (var2.bP() == Items.cUP) {
               var1.a(net.minecraft.stats.b.dsp);
            }

            if (var2.bP() == Items.cSC && this.YY() != null) {
               EntityPlayer var4 = this.bes.gB(this.YY());
               if (var4 != null && var4 != var1) {
                  var4.a(net.minecraft.stats.b.dsm);
               }
            }

            if (!this.Uq()) {
               this.bes.a((Entity)var1, "random.pop", 0.2F, ((this.tc.nextFloat() - this.tc.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            }

            var1.c(this, var3);
            if (var2.dap <= 0) {
               this.Uf();
            }
         }
      }
   }

   @Override
   public String yH() {
      return this.yI() ? this.UZ() : cr.go("item." + this.YW().yo());
   }

   @Override
   public boolean Jo() {
      return false;
   }

   @Override
   public void ez(int var1) {
      super.ez(var1);
      if (!this.bes.dGM) {
         this.YU();
      }
   }

   public ItemStack YW() {
      ItemStack var1 = this.Ub().eq(10);
      if (var1 == null) {
         if (this.bes != null) {
         }

         return new ItemStack(Blocks.cOt);
      } else {
         return var1;
      }
   }

   public void Z(ItemStack var1) {
      this.Ub().b(10, var1);
      this.Ub().et(10);
   }

   public String YX() {
      return this.ej;
   }

   public void el(String var1) {
      this.ej = var1;
   }

   public String YY() {
      return this.cFL;
   }

   public void em(String var1) {
      this.cFL = var1;
   }

   public int Ws() {
      return this.bKo;
   }

   public void YZ() {
      this.cFK = 10;
   }

   public void Za() {
      this.cFK = 0;
   }

   public void Zb() {
      this.cFK = 32767;
   }

   public void fc(int var1) {
      this.cFK = var1;
   }

   public boolean Zc() {
      return this.cFK > 0;
   }

   public void Zd() {
      this.bKo = -6000;
   }

   public void Ze() {
      this.Zb();
      this.bKo = 5999;
   }
}
