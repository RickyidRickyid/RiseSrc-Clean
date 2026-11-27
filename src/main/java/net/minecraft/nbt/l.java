package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;

public class l extends h {
   private byte dbF;

   l() {
   }

   public l(byte var1) {
      this.dbF = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeByte(this.dbF);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(72L);
      this.dbF = var1.readByte();
   }

   @Override
   public byte afr() {
      return 1;
   }

   @Override
   public String toString() {
      return this.dbF + "b";
   }

   @Override
   public g afs() {
      return new l(this.dbF);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         l var2 = (l)var1;
         return this.dbF == var2.dbF;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.dbF;
   }

   @Override
   public long afv() {
      return (long)this.dbF;
   }

   @Override
   public int afw() {
      return this.dbF;
   }

   @Override
   public short afx() {
      return (short)this.dbF;
   }

   @Override
   public byte afy() {
      return this.dbF;
   }

   @Override
   public double afz() {
      return (double)this.dbF;
   }

   @Override
   public float afA() {
      return (float)this.dbF;
   }
}
