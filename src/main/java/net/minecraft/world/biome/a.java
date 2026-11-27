package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.bq;

public class a {
   final aj dIg;
   private long dIh;
   private final bq<b> dIi = new bq<>();
   private final List<b> dIj = Lists.newArrayList();

   public a(aj var1) {
      this.dIg = var1;
   }

   public b aS(int var1, int var2) {
      var1 >>= 4;
      var2 >>= 4;
      long var3 = (long)var1 & 4294967295L | ((long)var2 & 4294967295L) << 32;
      b var5 = this.dIi.B(var3);
      if (var5 == null) {
         var5 = new b(this, var1, var2);
         this.dIi.a(var3, var5);
         this.dIj.add(var5);
      }

      var5.dIn = MinecraftServer.amz();
      return var5;
   }

   public j a(int var1, int var2, j var3) {
      j var4 = this.aS(var1, var2).aU(var1, var2);
      return var4 == null ? var3 : var4;
   }

   public void sM() {
      long var1 = MinecraftServer.amz();
      long var3 = var1 - this.dIh;
      if (var3 > 7500L || var3 < 0L) {
         this.dIh = var1;

         for (int var5 = 0; var5 < this.dIj.size(); var5++) {
            b var6 = this.dIj.get(var5);
            long var7 = var1 - var6.dIn;
            if (var7 > 30000L || var7 < 0L) {
               this.dIj.remove(var5--);
               long var9 = (long)var6.xPosition & 4294967295L | ((long)var6.dIm & 4294967295L) << 32;
               this.dIi.E(var9);
            }
         }
      }
   }

   public j[] aT(int var1, int var2) {
      return this.aS(var1, var2).dIl;
   }
}
