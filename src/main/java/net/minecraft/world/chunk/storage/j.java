package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.server.MinecraftServer;

public class j {
   private static final byte[] dNd = new byte[4096];
   private final File dNe;
   private RandomAccessFile dNf;
   private final int[] dNg = new int[1024];
   private final int[] dNh = new int[1024];
   private List<Boolean> dNi;
   private int dNj;
   private long dNk;

   public j(File var1) {
      this.dNe = var1;
      this.dNj = 0;

      try {
         if (var1.exists()) {
            this.dNk = var1.lastModified();
         }

         this.dNf = new RandomAccessFile(var1, "rw");
         if (this.dNf.length() < 4096L) {
            for (int var2 = 0; var2 < 1024; var2++) {
               this.dNf.writeInt(0);
            }

            for (int var7 = 0; var7 < 1024; var7++) {
               this.dNf.writeInt(0);
            }

            this.dNj += 8192;
         }

         if ((this.dNf.length() & 4095L) != 0L) {
            for (int var8 = 0; (long)var8 < (this.dNf.length() & 4095L); var8++) {
               this.dNf.write(0);
            }
         }

         int var9 = (int)this.dNf.length() / 4096;
         this.dNi = Lists.newArrayListWithCapacity(var9);

         for (int var3 = 0; var3 < var9; var3++) {
            this.dNi.add(true);
         }

         this.dNi.set(0, false);
         this.dNi.set(1, false);
         this.dNf.seek(0L);

         for (int var10 = 0; var10 < 1024; var10++) {
            int var4 = this.dNf.readInt();
            this.dNg[var10] = var4;
            if (var4 != 0 && (var4 >> 8) + (var4 & 0xFF) <= this.dNi.size()) {
               for (int var5 = 0; var5 < (var4 & 0xFF); var5++) {
                  this.dNi.set((var4 >> 8) + var5, false);
               }
            }
         }

         for (int var11 = 0; var11 < 1024; var11++) {
            int var12 = this.dNf.readInt();
            this.dNh[var11] = var12;
         }
      } catch (IOException var6) {
         var6.printStackTrace();
      }
   }

   public synchronized DataInputStream bb(int var1, int var2) {
      if (this.bd(var1, var2)) {
         return null;
      } else {
         try {
            int var3 = this.be(var1, var2);
            if (var3 == 0) {
               return null;
            } else {
               int var4 = var3 >> 8;
               int var5 = var3 & 0xFF;
               if (var4 + var5 > this.dNi.size()) {
                  return null;
               } else {
                  this.dNf.seek((long)(var4 * 4096));
                  int var6 = this.dNf.readInt();
                  if (var6 > 4096 * var5) {
                     return null;
                  } else if (var6 <= 0) {
                     return null;
                  } else {
                     byte var7 = this.dNf.readByte();
                     if (var7 == 1) {
                        byte[] var10 = new byte[var6 - 1];
                        this.dNf.read(var10);
                        return new DataInputStream(new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(var10))));
                     } else if (var7 == 2) {
                        byte[] var8 = new byte[var6 - 1];
                        this.dNf.read(var8);
                        return new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var8))));
                     } else {
                        return null;
                     }
                  }
               }
            }
         } catch (IOException var9) {
            return null;
         }
      }
   }

   public DataOutputStream bc(int var1, int var2) {
      return this.bd(var1, var2) ? null : new DataOutputStream(new DeflaterOutputStream(new k(this, var1, var2)));
   }

   protected synchronized void a(int var1, int var2, byte[] var3, int var4) {
      try {
         int var5 = this.be(var1, var2);
         int var6 = var5 >> 8;
         int var7 = var5 & 0xFF;
         int var8 = (var4 + 5) / 4096 + 1;
         if (var8 >= 256) {
            return;
         }

         if (var6 != 0 && var7 == var8) {
            this.a(var6, var3, var4);
         } else {
            for (int var9 = 0; var9 < var7; var9++) {
               this.dNi.set(var6 + var9, true);
            }

            int var15 = this.dNi.indexOf(true);
            int var10 = 0;
            if (var15 != -1) {
               for (int var11 = var15; var11 < this.dNi.size(); var11++) {
                  if (var10 != 0) {
                     if (this.dNi.get(var11)) {
                        var10++;
                     } else {
                        var10 = 0;
                     }
                  } else if (this.dNi.get(var11)) {
                     var15 = var11;
                     var10 = 1;
                  }

                  if (var10 >= var8) {
                     break;
                  }
               }
            }

            if (var10 >= var8) {
               var6 = var15;
               this.aa(var1, var2, var15 << 8 | var8);

               for (int var17 = 0; var17 < var8; var17++) {
                  this.dNi.set(var6 + var17, false);
               }

               this.a(var6, var3, var4);
            } else {
               this.dNf.seek(this.dNf.length());
               var6 = this.dNi.size();

               for (int var16 = 0; var16 < var8; var16++) {
                  this.dNf.write(dNd);
                  this.dNi.add(false);
               }

               this.dNj += 4096 * var8;
               this.a(var6, var3, var4);
               this.aa(var1, var2, var6 << 8 | var8);
            }
         }

         this.ab(var1, var2, (int)(MinecraftServer.amz() / 1000L));
      } catch (IOException var12) {
         var12.printStackTrace();
      }
   }

   void a(int var1, byte[] var2, int var3) {
      this.dNf.seek((long)(var1 * 4096));
      this.dNf.writeInt(var3 + 1);
      this.dNf.writeByte(2);
      this.dNf.write(var2, 0, var3);
   }

   private boolean bd(int var1, int var2) {
      return var1 < 0 || var1 >= 32 || var2 < 0 || var2 >= 32;
   }

   private int be(int var1, int var2) {
      return this.dNg[var1 + var2 * 32];
   }

   public boolean bf(int var1, int var2) {
      return this.be(var1, var2) != 0;
   }

   private void aa(int var1, int var2, int var3) {
      this.dNg[var1 + var2 * 32] = var3;
      this.dNf.seek((long)((var1 + var2 * 32) * 4));
      this.dNf.writeInt(var3);
   }

   private void ab(int var1, int var2, int var3) {
      this.dNh[var1 + var2 * 32] = var3;
      this.dNf.seek((long)(4096 + (var1 + var2 * 32) * 4));
      this.dNf.writeInt(var3);
   }

   public void close() {
      if (this.dNf != null) {
         this.dNf.close();
      }
   }
}
