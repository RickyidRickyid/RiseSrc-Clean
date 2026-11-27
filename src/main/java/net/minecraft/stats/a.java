package net.minecraft.stats;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.an;
import net.minecraft.util.ba;
import net.minecraft.util.bc;
import net.minecraft.util.cr;
import net.minecraft.util.t;

public class a extends f {
   public final int drI;
   public final int drJ;
   public final a drK;
   private final String drL;
   private c drM;
   public final ItemStack drN;
   private boolean drO;

   public a(String var1, String var2, int var3, int var4, Item var5, a var6) {
      this(var1, var2, var3, var4, new ItemStack(var5), var6);
   }

   public a(String var1, String var2, int var3, int var4, Block var5, a var6) {
      this(var1, var2, var3, var4, new ItemStack(var5), var6);
   }

   public a(String var1, String var2, int var3, int var4, ItemStack var5, a var6) {
      super(var1, new t("achievement." + var2));
      this.drN = var5;
      this.drL = "achievement." + var2 + ".desc";
      this.drI = var3;
      this.drJ = var4;
      if (var3 < b.drP) {
         b.drP = var3;
      }

      if (var4 < b.drQ) {
         b.drQ = var4;
      }

      if (var3 > b.drR) {
         b.drR = var3;
      }

      if (var4 > b.drS) {
         b.drS = var4;
      }

      this.drK = var6;
   }

   public a apX() {
      this.dsF = true;
      return this;
   }

   public a apY() {
      this.drO = true;
      return this;
   }

   public a apZ() {
      super.aqd();
      b.drT.add(this);
      return this;
   }

   @Override
   public boolean aqa() {
      return true;
   }

   @Override
   public ba aqb() {
      ba var1 = super.aqb();
      var1.asb().b(this.aqc() ? an.dzg : an.dzl);
      return var1;
   }

   public a m(Class<? extends bc> var1) {
      return (a)super.n(var1);
   }

   public String getDescription() {
      return this.drM != null ? this.drM.formatString(cr.go(this.drL)) : cr.go(this.drL);
   }

   public a a(c var1) {
      this.drM = var1;
      return this;
   }

   public boolean aqc() {
      return this.drO;
   }
}
