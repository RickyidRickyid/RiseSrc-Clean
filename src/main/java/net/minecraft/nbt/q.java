package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import net.minecraft.util.bt;

public class q extends h {
   private double dbK;

   q() {
   }

   public q(double var1) {
      this.dbK = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeDouble(this.dbK);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(128L);
      this.dbK = var1.readDouble();
   }

   @Override
   public byte afr() {
      return 6;
   }

   @Override
   public String toString() {
      return this.dbK + "d";
   }

   @Override
   public g afs() {
      return new q(this.dbK);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         q var2 = (q)var1;
         return this.dbK == var2.dbK;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      long var1 = Double.doubleToLongBits(this.dbK);
      return super.hashCode() ^ (int)(var1 ^ var1 >>> 32);
   }

   @Override
   public long afv() {
      return (long)Math.floor(this.dbK);
   }

   @Override
   public int afw() {
      return bt.aI(this.dbK);
   }

   @Override
   public short afx() {
      return (short)(bt.aI(this.dbK) & 65535);
   }

   @Override
   public byte afy() {
      return (byte)(bt.aI(this.dbK) & 0xFF);
   }

   @Override
   public double afz() {
      return this.dbK;
   }

   @Override
   public float afA() {
      return (float)this.dbK;
   }
}
