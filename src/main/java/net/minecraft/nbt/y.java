package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;

public class y extends h {
   private short dbT;

   public y() {
   }

   public y(short var1) {
      this.dbT = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeShort(this.dbT);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(80L);
      this.dbT = var1.readShort();
   }

   @Override
   public byte afr() {
      return 2;
   }

   @Override
   public String toString() {
      return this.dbT + "s";
   }

   @Override
   public g afs() {
      return new y(this.dbT);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         y var2 = (y)var1;
         return this.dbT == var2.dbT;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.dbT;
   }

   @Override
   public long afv() {
      return (long)this.dbT;
   }

   @Override
   public int afw() {
      return this.dbT;
   }

   @Override
   public short afx() {
      return this.dbT;
   }

   @Override
   public byte afy() {
      return (byte)(this.dbT & 255);
   }

   @Override
   public double afz() {
      return (double)this.dbT;
   }

   @Override
   public float afA() {
      return (float)this.dbT;
   }
}
