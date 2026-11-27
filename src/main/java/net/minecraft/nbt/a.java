package net.minecraft.nbt;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.minecraft.util.cl;

public class a {
   public static n f(InputStream var0) {
      DataInputStream var1 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(var0)));

      n var2;
      try {
         var2 = a(var1, j.dbC);
      } finally {
         var1.close();
      }

      return var2;
   }

   public static void a(n var0, OutputStream var1) {
      DataOutputStream var2 = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(var1)));

      try {
         a(var0, (DataOutput)var2);
      } finally {
         var2.close();
      }
   }

   public static void a(n var0, File var1) {
      File var2 = new File(var1.getAbsolutePath() + "_tmp");
      if (var2.exists()) {
         var2.delete();
      }

      b(var0, var2);
      if (var1.exists()) {
         var1.delete();
      }

      if (var1.exists()) {
         throw new IOException("Failed to delete " + var1);
      } else {
         var2.renameTo(var1);
      }
   }

   public static void b(n var0, File var1) {
      DataOutputStream var2 = new DataOutputStream(new FileOutputStream(var1));

      try {
         a(var0, (DataOutput)var2);
      } finally {
         var2.close();
      }
   }

   public static n h(File var0) {
      if (!var0.exists()) {
         return null;
      } else {
         DataInputStream var1 = new DataInputStream(new FileInputStream(var0));

         n var2;
         try {
            var2 = a(var1, j.dbC);
         } finally {
            var1.close();
         }

         return var2;
      }
   }

   public static n a(DataInputStream var0) {
      return a(var0, j.dbC);
   }

   public static n a(DataInput var0, j var1) {
      g var2 = a(var0, 0, var1);
      if (var2 instanceof n) {
         return (n)var2;
      } else {
         throw new IOException("Root tag must be a named compound tag");
      }
   }

   public static void a(n var0, DataOutput var1) {
      a((g)var0, var1);
   }

   private static void a(g var0, DataOutput var1) {
      var1.writeByte(var0.afr());
      if (var0.afr() != 0) {
         var1.writeUTF("");
         var0.a(var1);
      }
   }

   private static g a(DataInput var0, int var1, j var2) {
      byte var3 = var0.readByte();
      if (var3 == 0) {
         return new r();
      } else {
         var0.readUTF();
         g var4 = g.b(var3);

         try {
            var4.b(var0, var1, var2);
            return var4;
         } catch (IOException var8) {
            net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var8, "Loading NBT data");
            net.minecraft.crash.i var7 = var6.eb("NBT Tag");
            var7.b("Tag name", "[UNNAMED TAG]");
            var7.b("Tag type", var3);
            throw new cl(var6);
         }
      }
   }
}
