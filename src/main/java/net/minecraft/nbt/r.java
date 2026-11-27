package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;

public class r extends g {
   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(64L);
   }

   @Override
   void a(DataOutput var1) {
   }

   @Override
   public byte afr() {
      return 0;
   }

   @Override
   public String toString() {
      return "END";
   }

   @Override
   public g afs() {
      return new r();
   }
}
