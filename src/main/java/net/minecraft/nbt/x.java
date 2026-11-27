package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.util.Arrays;
import java.util.List;

public class x extends g {
   private long[] dbS;

   public x() {
   }

   public x(long[] var1) {
      this.dbS = var1;
   }

   public x(List<Long> var1) {
      this(G(var1));
   }

   private static long[] G(List<Long> var0) {
      long[] var1 = new long[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         Long var3 = (Long)var0.get(var2);
         var1[var2] = var3 == null ? 0L : var3;
      }

      return var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeInt(this.dbS.length);

      for (long var5 : this.dbS) {
         var1.writeLong(var5);
      }
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(192L);
      int var4 = var1.readInt();
      var3.v((long)(64 * var4));
      this.dbS = new long[var4];

      for (int var5 = 0; var5 < var4; var5++) {
         this.dbS[var5] = var1.readLong();
      }
   }

   @Override
   public byte afr() {
      return 12;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("[L;");

      for (int var2 = 0; var2 < this.dbS.length; var2++) {
         if (var2 != 0) {
            var1.append(',');
         }

         var1.append(this.dbS[var2]).append('L');
      }

      return var1.append(']').toString();
   }

   @Override
   public g afs() {
      long[] var1 = new long[this.dbS.length];
      System.arraycopy(this.dbS, 0, var1, 0, this.dbS.length);
      return new x(var1);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(var1) && Arrays.equals(this.dbS, ((x)var1).dbS);
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Arrays.hashCode(this.dbS);
   }

   public long[] afG() {
      return this.dbS;
   }
}
