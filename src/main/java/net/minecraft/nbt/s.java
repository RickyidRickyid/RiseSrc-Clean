package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import net.minecraft.util.bt;

public class s extends h {
   private float dbL;

   s() {
   }

   public s(float var1) {
      this.dbL = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeFloat(this.dbL);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(96L);
      this.dbL = var1.readFloat();
   }

   @Override
   public byte afr() {
      return 5;
   }

   @Override
   public String toString() {
      return this.dbL + "f";
   }

   @Override
   public g afs() {
      return new s(this.dbL);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         s var2 = (s)var1;
         return this.dbL == var2.dbL;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Float.floatToIntBits(this.dbL);
   }

   @Override
   public long afv() {
      return (long)this.dbL;
   }

   @Override
   public int afw() {
      return bt.bL(this.dbL);
   }

   @Override
   public short afx() {
      return (short)(bt.bL(this.dbL) & 65535);
   }

   @Override
   public byte afy() {
      return (byte)(bt.bL(this.dbL) & 0xFF);
   }

   @Override
   public double afz() {
      return (double)this.dbL;
   }

   @Override
   public float afA() {
      return this.dbL;
   }
}
