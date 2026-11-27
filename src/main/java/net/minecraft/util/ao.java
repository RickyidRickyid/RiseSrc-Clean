package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;

public enum ao implements bg {
   dzG(0, 1, -1, "down", aq.dAf, ap.dzY, new Vec3i(0, -1, 0)),
   dzH(1, 0, -1, "up", aq.dAe, ap.dzY, new Vec3i(0, 1, 0)),
   dzI(2, 3, 2, "north", aq.dAf, ap.dzZ, new Vec3i(0, 0, -1)),
   dzJ(3, 2, 0, "south", aq.dAe, ap.dzZ, new Vec3i(0, 0, 1)),
   dzK(4, 5, 1, "west", aq.dAf, ap.dzX, new Vec3i(-1, 0, 0)),
   dzL(5, 4, 3, "east", aq.dAe, ap.dzX, new Vec3i(1, 0, 0));

   private final int dzM;
   private final int dzN;
   private final int dzO;
   private final String dzP;
   private final ap dzQ;
   private final aq dzR;
   private final Vec3i dzS;
   public static final ao[] dzT = new ao[6];
   private static final ao[] dzU = new ao[4];
   private static final Map<String, ao> dzV = Maps.newHashMap();

   private ao(int var3, int var4, int var5, String var6, aq var7, ap var8, Vec3i var9) {
      this.dzM = var3;
      this.dzO = var5;
      this.dzN = var4;
      this.dzP = var6;
      this.dzQ = var8;
      this.dzR = var7;
      this.dzS = var9;
   }

   public int PK() {
      return this.dzM;
   }

   public int atm() {
      return this.dzO;
   }

   public aq atn() {
      return this.dzR;
   }

   public ao ato() {
      return dzT[this.dzN];
   }

   public ao c(ap var1) {
      switch (var1) {
         case dzX:
            if (this != dzK && this != dzL) {
               return this.atq();
            }

            return this;
         case dzY:
            if (this != dzH && this != dzG) {
               return this.atp();
            }

            return this;
         case dzZ:
            if (this != dzI && this != dzJ) {
               return this.atr();
            }

            return this;
         default:
            throw new IllegalStateException("Unable to get CW facing for axis " + var1);
      }
   }

   public ao atp() {
      switch (this) {
         case dzI:
            return dzL;
         case dzJ:
            return dzK;
         case dzK:
            return dzI;
         case dzL:
            return dzJ;
         default:
            throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
      }
   }

   private ao atq() {
      switch (this) {
         case dzG:
            return dzJ;
         case dzH:
            return dzI;
         case dzI:
            return dzG;
         case dzJ:
            return dzH;
         case dzK:
         case dzL:
         default:
            throw new IllegalStateException("Unable to get X-rotated facing of " + this);
      }
   }

   private ao atr() {
      switch (this) {
         case dzG:
            return dzK;
         case dzH:
            return dzL;
         case dzI:
         case dzJ:
         default:
            throw new IllegalStateException("Unable to get Z-rotated facing of " + this);
         case dzK:
            return dzH;
         case dzL:
            return dzG;
      }
   }

   public ao ats() {
      switch (this) {
         case dzI:
            return dzK;
         case dzJ:
            return dzL;
         case dzK:
            return dzJ;
         case dzL:
            return dzI;
         default:
            throw new IllegalStateException("Unable to get CCW facing of " + this);
      }
   }

   public int att() {
      return this.dzQ == ap.dzX ? this.dzR.atE() : 0;
   }

   public int atu() {
      return this.dzQ == ap.dzY ? this.dzR.atE() : 0;
   }

   public int atv() {
      return this.dzQ == ap.dzZ ? this.dzR.atE() : 0;
   }

   public String atw() {
      return this.dzP;
   }

   public ap atx() {
      return this.dzQ;
   }

   public static ao gi(String var0) {
      return var0 == null ? null : dzV.get(var0.toLowerCase());
   }

   public static ao hy(int var0) {
      return dzT[bt.hN(var0 % dzT.length)];
   }

   public static ao hz(int var0) {
      return dzU[bt.hN(var0 % dzU.length)];
   }

   public static ao aF(double var0) {
      return hz(bt.aI(var0 / 90.0 + 0.5) & 3);
   }

   public static ao g(Random var0) {
      return values()[var0.nextInt(values().length)];
   }

   public static ao H(float var0, float var1, float var2) {
      ao var3 = dzI;
      float var4 = Float.MIN_VALUE;

      for (ao var8 : values()) {
         float var9 = var0 * (float)var8.dzS.xf() + var1 * (float)var8.dzS.xg() + var2 * (float)var8.dzS.xj();
         if (var9 > var4) {
            var4 = var9;
            var3 = var8;
         }
      }

      return var3;
   }

   @Override
   public String toString() {
      return this.dzP;
   }

   @Override
   public String getName() {
      return this.dzP;
   }

   public static ao a(aq var0, ap var1) {
      for (ao var5 : values()) {
         if (var5.atn() == var0 && var5.atx() == var1) {
            return var5;
         }
      }

      throw new IllegalArgumentException("No such direction: " + var0 + " " + var1);
   }

   public Vec3i aty() {
      return this.dzS;
   }

   static {
      for (ao var3 : values()) {
         dzT[var3.dzM] = var3;
         if (var3.atx().atB()) {
            dzU[var3.dzO] = var3;
         }

         dzV.put(var3.atw().toLowerCase(), var3);
      }
   }
}
