package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;

public class w extends h {
   private long dbR;

   w() {
   }

   public w(long var1) {
      this.dbR = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeLong(this.dbR);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(128L);
      this.dbR = var1.readLong();
   }

   @Override
   public byte afr() {
      return 4;
   }

   @Override
   public String toString() {
      return this.dbR + "L";
   }

   @Override
   public g afs() {
      return new w(this.dbR);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         w var2 = (w)var1;
         return this.dbR == var2.dbR;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ (int)(this.dbR ^ this.dbR >>> 32);
   }

   @Override
   public long afv() {
      return this.dbR;
   }

   @Override
   public int afw() {
      return (int)(this.dbR & -1L);
   }

   @Override
   public short afx() {
      return (short)((int)(this.dbR & 65535L));
   }

   @Override
   public byte afy() {
      return (byte)((int)(this.dbR & 255L));
   }

   @Override
   public double afz() {
      return (double)this.dbR;
   }

   @Override
   public float afA() {
      return (float)this.dbR;
   }
}
