package net.minecraft.world.gen.structure;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.world.World;

public abstract class o extends net.minecraft.world.gen.m {
   private s dTz;
   protected Map<Long, cb> dTA = Maps.newHashMap();

   public abstract String azq();

   @Override
   protected final void a(World var1, int var2, int var3, int var4, int var5, net.minecraft.world.chunk.f var6) {
      this.q(var1);
      if (!this.dTA.containsKey(net.minecraft.world.b.aM(var2, var3))) {
         this.tc.nextInt();

         try {
            if (this.bm(var2, var3)) {
               cb var7 = this.bn(var2, var3);
               this.dTA.put(net.minecraft.world.b.aM(var2, var3), var7);
               this.a(var2, var3, var7);
            }
         } catch (Throwable var10) {
            net.minecraft.crash.a var8 = net.minecraft.crash.a.a(var10, "Exception preparing structure feature");
            net.minecraft.crash.i var9 = var8.eb("Feature being prepared");
            var9.a("Is feature chunk", new p(this, var2, var3));
            var9.b("Chunk location", String.format("%d,%d", var2, var3));
            var9.a("Chunk pos hash", new q(this, var2, var3));
            var9.a("Structure type", new r(this));
            throw new net.minecraft.util.cl(var8);
         }
      }
   }

   public boolean a(World var1, Random var2, net.minecraft.world.b var3) {
      this.q(var1);
      int var4 = (var3.dFa << 4) + 8;
      int var5 = (var3.dFb << 4) + 8;
      boolean var6 = false;

      for (cb var8 : this.dTA.values()) {
         if (var8.azu() && var8.b(var3) && var8.azD().G(var4, var5, var4 + 15, var5 + 15)) {
            var8.b(var1, var2, new w(var4, var5, var4 + 15, var5 + 15));
            var8.c(var3);
            var6 = true;
            this.a(var8.azP(), var8.azQ(), var8);
         }
      }

      return var6;
   }

   public boolean bv(net.minecraft.util.b var1) {
      this.q(this.bes);
      return this.bw(var1) != null;
   }

   protected cb bw(net.minecraft.util.b var1) {
      for (cb var3 : this.dTA.values()) {
         if (var3.azu() && var3.azD().k(var1)) {
            for (y var5 : var3.azO()) {
               if (var5.azD().k(var1)) {
                  return var3;
               }
            }
         }
      }

      return null;
   }

   public boolean al(World var1, net.minecraft.util.b var2) {
      this.q(var1);

      for (cb var4 : this.dTA.values()) {
         if (var4.azu() && var4.azD().k(var2)) {
            return true;
         }
      }

      return false;
   }

   public net.minecraft.util.b am(World var1, net.minecraft.util.b var2) {
      this.bes = var1;
      this.q(var1);
      this.tc.setSeed(var1.awp());
      long var3 = this.tc.nextLong();
      long var5 = this.tc.nextLong();
      long var7 = (long)(var2.xf() >> 4) * var3;
      long var9 = (long)(var2.xj() >> 4) * var5;
      this.tc.setSeed(var7 ^ var9 ^ var1.awp());
      this.a(var1, var2.xf() >> 4, var2.xj() >> 4, 0, 0, null);
      double var11 = Double.MAX_VALUE;
      net.minecraft.util.b var13 = null;

      for (cb var15 : this.dTA.values()) {
         if (var15.azu()) {
            y var16 = var15.azO().get(0);
            net.minecraft.util.b var17 = var16.azF();
            double var18 = var17.i(var2);
            if (var18 < var11) {
               var11 = var18;
               var13 = var17;
            }
         }
      }

      if (var13 != null) {
         return var13;
      } else {
         List var20 = this.azt();
         if (var20 != null) {
            net.minecraft.util.b var21 = null;

            for (net.minecraft.util.b var23 : var20) {
               double var24 = var23.i(var2);
               if (var24 < var11) {
                  var11 = var24;
                  var21 = var23;
               }
            }

            return var21;
         } else {
            return null;
         }
      }
   }

   protected List<net.minecraft.util.b> azt() {
      return null;
   }

   private void q(World var1) {
      if (this.dTz == null) {
         this.dTz = (s)var1.b(s.class, this.azq());
         if (this.dTz == null) {
            this.dTz = new s(this.azq());
            var1.a(this.azq(), this.dTz);
         } else {
            net.minecraft.nbt.n var2 = this.dTz.aeW();

            for (String var4 : var2.afC()) {
               net.minecraft.nbt.g var5 = var2.eE(var4);
               if (var5.afr() == 10) {
                  net.minecraft.nbt.n var6 = (net.minecraft.nbt.n)var5;
                  if (var6.eG("ChunkX") && var6.eG("ChunkZ")) {
                     int var7 = var6.eJ("ChunkX");
                     int var8 = var6.eJ("ChunkZ");
                     cb var9 = t.b(var6, var1);
                     if (var9 != null) {
                        this.dTA.put(net.minecraft.world.b.aM(var7, var8), var9);
                     }
                  }
               }
            }
         }
      }
   }

   private void a(int var1, int var2, cb var3) {
      this.dTz.a(var3.br(var1, var2), var1, var2);
      this.dTz.Mi();
   }

   protected abstract boolean bm(int var1, int var2);

   protected abstract cb bn(int var1, int var2);
}
