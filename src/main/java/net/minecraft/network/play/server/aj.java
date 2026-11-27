package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.network.Packet;

public class aj implements Packet<net.minecraft.network.play.a> {
   private int dgD;
   private int dgE;
   private ak dgF;
   private boolean dgG;
   private final rip.vantage.network.handler.c dgH = rip.vantage.network.core.a.aLC().aLL();

   public aj() {
   }

   public aj(int var1, int var2) {
      this.dgD = var1;
      this.dgE = var2;
      this.dgG = true;
      this.dgF = new ak();
      this.dgF.dgI = 0;
      this.dgF.avg = new byte[0];
   }

   public aj(net.minecraft.world.chunk.a var1, boolean var2, int var3) {
      this.dgD = var1.dMa;
      this.dgE = var1.dMb;
      this.dgG = var2;
      this.dgF = a(var1, var2, !var1.df().dGB.awR(), var3);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgD = var1.readInt();
      this.dgE = var1.readInt();
      this.dgG = var1.readBoolean();
      this.dgF = new ak();
      this.dgF.dgI = var1.readShort();
      this.dgF.avg = var1.agf();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeInt(this.dgD);
      var1.writeInt(this.dgE);
      var1.writeBoolean(this.dgG);
      var1.writeShort((short)(this.dgF.dgI & 65535));
      var1.k(this.dgF.avg);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public byte[] ahR() {
      return this.dgF.avg;
   }

   protected static int b(int var0, boolean var1, boolean var2) {
      int var3 = var0 * 2 * 16 * 16 * 16;
      int var4 = var0 * 16 * 16 * 16 / 2;
      int var5 = var1 ? var0 * 16 * 16 * 16 / 2 : 0;
      int var6 = var2 ? 256 : 0;
      return var3 + var4 + var5 + var6;
   }

   public static ak a(net.minecraft.world.chunk.a var0, boolean var1, boolean var2, int var3) {
      net.minecraft.world.chunk.storage.g[] var4 = var0.ayi();
      ak var5 = new ak();
      ArrayList var6 = Lists.newArrayList();

      for (int var7 = 0; var7 < var4.length; var7++) {
         net.minecraft.world.chunk.storage.g var8 = var4[var7];
         if (var8 != null && (!var1 || !var8.isEmpty()) && (var3 & 1 << var7) != 0) {
            var5.dgI |= 1 << var7;
            var6.add(var8);
         }
      }

      var5.avg = new byte[b(Integer.bitCount(var5.dgI), var2, var1)];
      int var15 = 0;

      for (net.minecraft.world.chunk.storage.g var9 : var6) {
         char[] var10 = var9.ayL();

         for (char var14 : var10) {
            var5.avg[var15++] = (byte)(var14 & 255);
            var5.avg[var15++] = (byte)(var14 >> '\b' & 0xFF);
         }
      }

      for (net.minecraft.world.chunk.storage.g var20 : var6) {
         var15 = a(var20.ayM().ayC(), var5.avg, var15);
      }

      if (var2) {
         for (net.minecraft.world.chunk.storage.g var21 : var6) {
            var15 = a(var21.ayN().ayC(), var5.avg, var15);
         }
      }

      if (var1) {
         a(var0.ayp(), var5.avg, var15);
      }

      return var5;
   }

   private static int a(byte[] var0, byte[] var1, int var2) {
      System.arraycopy(var0, 0, var1, var2, var0.length);
      return var2 + var0.length;
   }

   public int getChunkX() {
      return this.dgD;
   }

   public int getChunkZ() {
      return this.dgE;
   }

   public int ahS() {
      return this.dgF.dgI;
   }

   public boolean ahT() {
      return this.dgG;
   }
}
