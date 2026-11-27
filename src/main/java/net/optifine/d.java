package net.optifine;

import net.minecraft.util.Vec3i;
import net.minecraft.util.bt;

public class d extends net.minecraft.util.b {
   private int dYL;
   private int dYM;
   private int dYN;
   private final int dYO;
   private d[] dYP;
   private boolean bTu;

   public d(int var1, int var2, int var3) {
      this(var1, var2, var3, 0);
   }

   public d(double var1, double var3, double var5) {
      this(bt.aI(var1), bt.aI(var3), bt.aI(var5));
   }

   public d(int var1, int var2, int var3, int var4) {
      super(0, 0, 0);
      this.dYL = var1;
      this.dYM = var2;
      this.dYN = var3;
      this.dYO = var4;
   }

   @Override
   public int xf() {
      return this.dYL;
   }

   @Override
   public int xg() {
      return this.dYM;
   }

   @Override
   public int xj() {
      return this.dYN;
   }

   public void ah(int var1, int var2, int var3) {
      this.dYL = var1;
      this.dYM = var2;
      this.dYN = var3;
      this.bTu = true;
   }

   public void as(double var1, double var3, double var5) {
      this.ah(bt.aI(var1), bt.aI(var3), bt.aI(var5));
   }

   public d l(Vec3i var1) {
      this.ah(var1.xf(), var1.xg(), var1.xj());
      return this;
   }

   public d ai(int var1, int var2, int var3) {
      this.ah(var1, var2, var3);
      return this;
   }

   public net.minecraft.util.b A(net.minecraft.util.ao var1) {
      return this.x(var1);
   }

   @Override
   public net.minecraft.util.b x(net.minecraft.util.ao var1) {
      if (this.dYO <= 0) {
         return super.d(var1, 1);
      } else {
         if (this.dYP == null) {
            this.dYP = new d[net.minecraft.util.ao.dzT.length];
         }

         if (this.bTu) {
            this.jR();
         }

         int var2 = var1.PK();
         d var3 = this.dYP[var2];
         if (var3 == null) {
            int var4 = this.dYL + var1.att();
            int var5 = this.dYM + var1.atu();
            int var6 = this.dYN + var1.atv();
            var3 = new d(var4, var5, var6, this.dYO - 1);
            this.dYP[var2] = var3;
         }

         return var3;
      }
   }

   @Override
   public net.minecraft.util.b d(net.minecraft.util.ao var1, int var2) {
      return var2 == 1 ? this.x(var1) : super.d(var1, var2);
   }

   private void jR() {
      for (int var1 = 0; var1 < 6; var1++) {
         d var2 = this.dYP[var1];
         if (var2 != null) {
            net.minecraft.util.ao var3 = net.minecraft.util.ao.dzT[var1];
            int var4 = this.dYL + var3.att();
            int var5 = this.dYM + var3.atu();
            int var6 = this.dYN + var3.atv();
            var2.ah(var4, var5, var6);
         }
      }

      this.bTu = false;
   }

   public net.minecraft.util.b aAU() {
      return new net.minecraft.util.b(this.dYL, this.dYM, this.dYN);
   }

   public static Iterable c(net.minecraft.util.b var0, net.minecraft.util.b var1) {
      net.minecraft.util.b var2 = new net.minecraft.util.b(Math.min(var0.xf(), var1.xf()), Math.min(var0.xg(), var1.xg()), Math.min(var0.xj(), var1.xj()));
      net.minecraft.util.b var3 = new net.minecraft.util.b(Math.max(var0.xf(), var1.xf()), Math.max(var0.xg(), var1.xg()), Math.max(var0.xj(), var1.xj()));
      return new e(var2, var3);
   }
}
