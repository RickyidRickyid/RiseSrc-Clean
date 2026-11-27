package net.minecraft.world.demo;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.av;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.util.ao;
import net.minecraft.util.t;
import net.minecraft.world.World;

public class a extends ItemInWorldManager {
   private boolean dNp;
   private boolean dNq;
   private int dNr;
   private int dNs;

   public a(World var1) {
      super(var1);
   }

   @Override
   public void amU() {
      super.amU();
      this.dNs++;
      long var1 = this.cBe.getTotalWorldTime();
      long var3 = var1 / 24000L + 1L;
      if (!this.dNp && this.dNs > 20) {
         this.dNp = true;
         this.dpa.cMn.B(new av(5, 0.0F));
      }

      this.dNq = var1 > 120500L;
      if (this.dNq) {
         this.dNr++;
      }

      if (var1 % 24000L == 500L) {
         if (var3 <= 6L) {
            this.dpa.a(new t("demo.day." + var3));
         }
      } else if (var3 == 1L) {
         if (var1 == 100L) {
            this.dpa.cMn.B(new av(5, 101.0F));
         } else if (var1 == 175L) {
            this.dpa.cMn.B(new av(5, 102.0F));
         } else if (var1 == 250L) {
            this.dpa.cMn.B(new av(5, 103.0F));
         }
      } else if (var3 == 5L && var1 % 24000L == 22000L) {
         this.dpa.a(new t("demo.day.warning"));
      }
   }

   private void ayQ() {
      if (this.dNr > 100) {
         this.dpa.a(new t("demo.reminder"));
         this.dNr = 0;
      }
   }

   @Override
   public void h(net.minecraft.util.b var1, ao var2) {
      if (this.dNq) {
         this.ayQ();
      } else {
         super.h(var1, var2);
      }
   }

   @Override
   public void am(net.minecraft.util.b var1) {
      if (!this.dNq) {
         super.am(var1);
      }
   }

   @Override
   public boolean ao(net.minecraft.util.b var1) {
      return !this.dNq && super.ao(var1);
   }

   @Override
   public boolean b(EntityPlayer var1, World var2, ItemStack var3) {
      if (this.dNq) {
         this.ayQ();
         return false;
      } else {
         return super.b(var1, var2, var3);
      }
   }

   @Override
   public boolean a(EntityPlayer var1, World var2, ItemStack var3, net.minecraft.util.b var4, ao var5, float var6, float var7, float var8) {
      if (this.dNq) {
         this.ayQ();
         return false;
      } else {
         return super.a(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }
}
