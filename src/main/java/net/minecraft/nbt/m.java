package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.util.Arrays;

public class m extends g {
   private byte[] avg;

   m() {
   }

   public m(byte[] var1) {
      this.avg = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeInt(this.avg.length);
      var1.write(this.avg);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(192L);
      int var4 = var1.readInt();
      var3.v((long)(8 * var4));
      this.avg = new byte[var4];
      var1.readFully(this.avg);
   }

   @Override
   public byte afr() {
      return 7;
   }

   @Override
   public String toString() {
      return "[" + this.avg.length + " bytes]";
   }

   @Override
   public g afs() {
      byte[] var1 = new byte[this.avg.length];
      System.arraycopy(this.avg, 0, var1, 0, this.avg.length);
      return new m(var1);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(var1) && Arrays.equals(this.avg, ((m)var1).avg);
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Arrays.hashCode(this.avg);
   }

   public byte[] afB() {
      return this.avg;
   }
}
