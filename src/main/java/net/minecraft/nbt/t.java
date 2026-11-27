package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;

public class t extends h {
   private int dbM;

   t() {
   }

   public t(int var1) {
      this.dbM = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeInt(this.dbM);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(96L);
      this.dbM = var1.readInt();
   }

   @Override
   public byte afr() {
      return 3;
   }

   @Override
   public String toString() {
      return this.dbM + "";
   }

   @Override
   public g afs() {
      return new t(this.dbM);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         t var2 = (t)var1;
         return this.dbM == var2.dbM;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.dbM;
   }

   @Override
   public long afv() {
      return (long)this.dbM;
   }

   @Override
   public int afw() {
      return this.dbM;
   }

   @Override
   public short afx() {
      return (short)(this.dbM & 65535);
   }

   @Override
   public byte afy() {
      return (byte)(this.dbM & 0xFF);
   }

   @Override
   public double afz() {
      return (double)this.dbM;
   }

   @Override
   public float afA() {
      return (float)this.dbM;
   }
}
