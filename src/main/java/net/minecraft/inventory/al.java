package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bj;
import net.minecraft.item.bw;
import net.minecraft.item.cp;

public class al extends ak {
   private final af cXD;
   private final EntityPlayer cXE;
   private int cXF;

   public al(EntityPlayer var1, af var2, ab var3, int var4, int var5, int var6) {
      super(var3, var4, var5, var6);
      this.cXE = var1;
      this.cXD = var2;
   }

   @Override
   public boolean H(ItemStack var1) {
      return false;
   }

   @Override
   public ItemStack cf(int var1) {
      if (this.Hv()) {
         this.cXF = this.cXF + Math.min(var1, this.lN().dap);
      }

      return super.cf(var1);
   }

   @Override
   protected void d(ItemStack var1, int var2) {
      this.cXF += var2;
      this.al(var1);
   }

   @Override
   protected void al(ItemStack var1) {
      if (this.cXF > 0) {
         var1.a(this.cXE.bes, this.cXE, this.cXF);
      }

      this.cXF = 0;
      if (var1.bP() == Item.I(Blocks.cPA)) {
         this.cXE.a(net.minecraft.stats.b.drW);
      }

      if (var1.bP() instanceof bw) {
         this.cXE.a(net.minecraft.stats.b.drX);
      }

      if (var1.bP() == Item.I(Blocks.cPD)) {
         this.cXE.a(net.minecraft.stats.b.drY);
      }

      if (var1.bP() instanceof bj) {
         this.cXE.a(net.minecraft.stats.b.dsa);
      }

      if (var1.bP() == Items.cTj) {
         this.cXE.a(net.minecraft.stats.b.dsb);
      }

      if (var1.bP() == Items.cUt) {
         this.cXE.a(net.minecraft.stats.b.dsc);
      }

      if (var1.bP() instanceof bw && ((bw)var1.bP()).aeK() != net.minecraft.item.v.cYJ) {
         this.cXE.a(net.minecraft.stats.b.dsd);
      }

      if (var1.bP() instanceof cp) {
         this.cXE.a(net.minecraft.stats.b.dsg);
      }

      if (var1.bP() == Item.I(Blocks.cQU)) {
         this.cXE.a(net.minecraft.stats.b.dst);
      }

      if (var1.bP() == Item.I(Blocks.cPp)) {
         this.cXE.a(net.minecraft.stats.b.dsv);
      }

      if (var1.bP() == Items.cTI && var1.yP() == 1) {
         this.cXE.a(net.minecraft.stats.b.dsB);
      }
   }

   @Override
   public void a(EntityPlayer var1, ItemStack var2) {
      this.al(var2);
      ItemStack[] var3 = net.minecraft.item.crafting.a.afk().b(this.cXD, var1.bes);

      for (int var4 = 0; var4 < var3.length; var4++) {
         ItemStack var5 = this.cXD.fi(var4);
         ItemStack var6 = var3[var4];
         if (var5 != null) {
            this.cXD.ar(var4, 1);
         }

         if (var6 != null) {
            if (this.cXD.fi(var4) == null) {
               this.cXD.g(var4, var6);
            } else if (!this.cXE.cLn.ah(var6)) {
               this.cXE.d(var6, false);
            }
         }
      }
   }
}
