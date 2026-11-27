package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;

public class z extends g {
   private String dbU;

   public z() {
      this.dbU = "";
   }

   public z(String var1) {
      this.dbU = var1;
      if (var1 == null) {
         throw new IllegalArgumentException("Empty string not allowed");
      }
   }

   @Override
   void a(DataOutput var1) {
      var1.writeUTF(this.dbU);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(288L);
      this.dbU = var1.readUTF();
      var3.v((long)(16 * this.dbU.length()));
   }

   @Override
   public byte afr() {
      return 8;
   }

   @Override
   public String toString() {
      return "\"" + this.dbU.replace("\"", "\\\"") + "\"";
   }

   @Override
   public g afs() {
      return new z(this.dbU);
   }

   @Override
   public boolean aft() {
      return this.dbU.isEmpty();
   }

   @Override
   public boolean equals(Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else {
         z var2 = (z)var1;
         return this.dbU == null && var2.dbU == null || this.dbU != null && this.dbU.equals(var2.dbU);
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.dbU.hashCode();
   }

   @Override
   public String afu() {
      return this.dbU;
   }
}
