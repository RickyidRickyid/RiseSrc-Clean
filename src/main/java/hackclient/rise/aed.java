package hackclient.rise;

import lombok.Generated;

public class aed {
   private final int aGf;
   private final int aGg;
   private final int aGh;
   private final int aGi;
   private final String[] aGj;

   public int ai(int var1) {
      return Integer.parseInt(this.aGj[var1]);
   }

   public void l(int var1, int var2) {
      this.aGj[var1] = String.valueOf(var2);
   }

   public aed(int var1, int var2, int var3, int var4) {
      this.aGj = new String[]{String.valueOf(var1), String.valueOf(var2), String.valueOf(var3), String.valueOf(var4)};
      this.aGf = var1;
      this.aGg = var2;
      this.aGh = var3;
      this.aGi = var4;
   }

   public aed(String var1) {
      this.aGj = var1.split("\\.");
      this.aGf = Integer.parseInt(this.aGj[0]);
      this.aGg = Integer.parseInt(this.aGj[1]);
      this.aGh = Integer.parseInt(this.aGj[2]);
      this.aGi = Integer.parseInt(this.aGj[3]);
   }

   public static aed a(aed var0, aed var1) {
      int var2 = Math.min(var0.aGf, var1.aGf);
      int var3 = Math.min(var0.aGg, var1.aGg);
      int var4 = Math.min(var0.aGh, var1.aGh);
      int var5 = Math.min(var0.aGi, var1.aGi);
      return new aed(var2, var3, var4, var5);
   }

   public static aed b(aed var0, aed var1) {
      int var2 = Math.max(var0.aGf, var1.aGf);
      int var3 = Math.max(var0.aGg, var1.aGg);
      int var4 = Math.max(var0.aGh, var1.aGh);
      int var5 = Math.max(var0.aGi, var1.aGi);
      return new aed(var2, var3, var4, var5);
   }

   @Override
   public String toString() {
      return this.aGj[0] + "." + this.aGj[1] + "." + this.aGj[2] + "." + this.aGj[3];
   }

   @Generated
   public int se() {
      return this.aGf;
   }

   @Generated
   public int sf() {
      return this.aGg;
   }

   @Generated
   public int sg() {
      return this.aGh;
   }

   @Generated
   public int sh() {
      return this.aGi;
   }

   @Generated
   public String[] si() {
      return this.aGj;
   }
}
