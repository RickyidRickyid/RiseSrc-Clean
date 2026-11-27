package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;

public abstract class g {
   public static final String[] dbo = new String[]{
      "END", "BYTE", "SHORT", "INT", "LONG", "FLOAT", "DOUBLE", "BYTE[]", "STRING", "LIST", "COMPOUND", "INT[]", "LONG[]"
   };
   public static final int dbp = 0;
   public static final int dbq = 1;
   public static final int dbr = 2;
   public static final int dbs = 3;
   public static final int dbt = 4;
   public static final int dbu = 5;
   public static final int dbv = 6;
   public static final int dbw = 7;
   public static final int dbx = 8;
   public static final int dby = 9;
   public static final int dbz = 10;
   public static final int dbA = 11;
   public static final int dbB = 12;

   abstract void a(DataOutput var1);

   abstract void b(DataInput var1, int var2, j var3);

   @Override
   public abstract String toString();

   public abstract byte afr();

   protected static g b(byte var0) {
      switch (var0) {
         case 0:
            return new r();
         case 1:
            return new l();
         case 2:
            return new y();
         case 3:
            return new t();
         case 4:
            return new w();
         case 5:
            return new s();
         case 6:
            return new q();
         case 7:
            return new m();
         case 8:
            return new z();
         case 9:
            return new v();
         case 10:
            return new n();
         case 11:
            return new u();
         case 12:
            return new x();
         default:
            return null;
      }
   }

   public abstract g afs();

   public boolean aft() {
      return false;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof g && this.afr() == ((g)var1).afr();
   }

   @Override
   public int hashCode() {
      return this.afr();
   }

   protected String afu() {
      return this.toString();
   }
}
