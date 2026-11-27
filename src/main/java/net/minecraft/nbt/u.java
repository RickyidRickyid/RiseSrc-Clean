package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.util.Arrays;

public class u extends g {
   private int[] dbN;

   u() {
   }

   public u(int[] var1) {
      this.dbN = var1;
   }

   @Override
   void a(DataOutput var1) {
      var1.writeInt(this.dbN.length);

      for (int var2 = 0; var2 < this.dbN.length; var2++) {
         var1.writeInt(this.dbN[var2]);
      }
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(192L);
      int var4 = var1.readInt();
      var3.v((long)(32 * var4));
      this.dbN = new int[var4];

      for (int var5 = 0; var5 < var4; var5++) {
         this.dbN[var5] = var1.readInt();
      }
   }

   @Override
   public byte afr() {
      return 11;
   }

   @Override
   public String toString() {
      String var1 = "[";

      for (int var5 : this.dbN) {
         var1 = var1 + var5 + ",";
      }

      return var1 + "]";
   }

   @Override
   public g afs() {
      int[] var1 = new int[this.dbN.length];
      System.arraycopy(this.dbN, 0, var1, 0, this.dbN.length);
      return new u(var1);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(var1) && Arrays.equals(this.dbN, ((u)var1).dbN);
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Arrays.hashCode(this.dbN);
   }

   public int[] afD() {
      return this.dbN;
   }
}
