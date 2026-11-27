package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.aa;
import net.minecraft.util.be;
import net.minecraft.util.bq;
import net.minecraft.util.cl;
import net.minecraft.world.World;
import net.minecraft.world.ai;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class f implements net.minecraft.world.chunk.h {
   private static final Logger dOU = LogManager.getLogger();
   private final Set<Long> dOV = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private final net.minecraft.world.chunk.a dOW;
   private final net.minecraft.world.chunk.h dOX;
   private final net.minecraft.world.chunk.storage.h dOY;
   public boolean dOZ = true;
   private final bq<net.minecraft.world.chunk.a> dPa = new bq<>();
   private final List<net.minecraft.world.chunk.a> dPb = Lists.newArrayList();
   private final ai dPc;

   public f(ai var1, net.minecraft.world.chunk.storage.h var2, net.minecraft.world.chunk.h var3) {
      this.dOW = new net.minecraft.world.chunk.g(var1, 0, 0);
      this.dPc = var1;
      this.dOY = var2;
      this.dOX = var3;
   }

   @Override
   public boolean G(int var1, int var2) {
      return this.dPa.C(net.minecraft.world.b.aM(var1, var2));
   }

   public List<net.minecraft.world.chunk.a> ayR() {
      return this.dPb;
   }

   public void bh(int var1, int var2) {
      if (this.dPc.dGB.awJ()) {
         if (!this.dPc.aP(var1, var2)) {
            this.dOV.add(net.minecraft.world.b.aM(var1, var2));
         }
      } else {
         this.dOV.add(net.minecraft.world.b.aM(var1, var2));
      }
   }

   public void ayS() {
      for (net.minecraft.world.chunk.a var2 : this.dPb) {
         this.bh(var2.dMa, var2.dMb);
      }
   }

   public net.minecraft.world.chunk.a I(int var1, int var2) {
      long var3 = net.minecraft.world.b.aM(var1, var2);
      this.dOV.remove(var3);
      net.minecraft.world.chunk.a var5 = this.dPa.B(var3);
      if (var5 == null) {
         var5 = this.bi(var1, var2);
         if (var5 == null) {
            if (this.dOX == null) {
               var5 = this.dOW;
            } else {
               try {
                  var5 = this.dOX.J(var1, var2);
               } catch (Throwable var9) {
                  net.minecraft.crash.a var7 = net.minecraft.crash.a.a(var9, "Exception generating new chunk");
                  net.minecraft.crash.i var8 = var7.eb("Chunk to be generated");
                  var8.b("Location", String.format("%d,%d", var1, var2));
                  var8.b("Position hash", var3);
                  var8.b("Generator", this.dOX.HY());
                  throw new cl(var7);
               }
            }
         }

         this.dPa.a(var3, var5);
         this.dPb.add(var5);
         var5.UD();
         var5.a(this, this, var1, var2);
      }

      return var5;
   }

   @Override
   public net.minecraft.world.chunk.a J(int var1, int var2) {
      net.minecraft.world.chunk.a var3 = this.dPa.B(net.minecraft.world.b.aM(var1, var2));
      return var3 == null ? (!this.dPc.awD() && !this.dOZ ? this.dOW : this.I(var1, var2)) : var3;
   }

   private net.minecraft.world.chunk.a bi(int var1, int var2) {
      if (this.dOY == null) {
         return null;
      } else {
         try {
            net.minecraft.world.chunk.a var3 = this.dOY.b(this.dPc, var1, var2);
            if (var3 != null) {
               var3.M(this.dPc.getTotalWorldTime());
               if (this.dOX != null) {
                  this.dOX.a(var3, var1, var2);
               }
            }

            return var3;
         } catch (Exception var4) {
            dOU.error("Couldn't load chunk", (Throwable)var4);
            return null;
         }
      }
   }

   private void b(net.minecraft.world.chunk.a var1) {
      if (this.dOY != null) {
         try {
            this.dOY.b(this.dPc, var1);
         } catch (Exception var3) {
            dOU.error("Couldn't save entities", (Throwable)var3);
         }
      }
   }

   private void c(net.minecraft.world.chunk.a var1) {
      if (this.dOY != null) {
         try {
            var1.M(this.dPc.getTotalWorldTime());
            this.dOY.a(this.dPc, var1);
         } catch (IOException var3) {
            dOU.error("Couldn't save chunk", (Throwable)var3);
         } catch (net.minecraft.world.r var4) {
            dOU.error("Couldn't save chunk; already in use by another instance of Minecraft?", (Throwable)var4);
         }
      }
   }

   @Override
   public void a(net.minecraft.world.chunk.h var1, int var2, int var3) {
      net.minecraft.world.chunk.a var4 = this.J(var2, var3);
      if (!var4.ayx()) {
         var4.ays();
         if (this.dOX != null) {
            this.dOX.a(var1, var2, var3);
            var4.aym();
         }
      }
   }

   @Override
   public boolean a(net.minecraft.world.chunk.h var1, net.minecraft.world.chunk.a var2, int var3, int var4) {
      if (this.dOX != null && this.dOX.a(var1, var2, var3, var4)) {
         net.minecraft.world.chunk.a var5 = this.J(var3, var4);
         var5.aym();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean a(boolean var1, be var2) {
      int var3 = 0;
      ArrayList var4 = Lists.newArrayList(this.dPb);

      for (int var5 = 0; var5 < var4.size(); var5++) {
         net.minecraft.world.chunk.a var6 = (net.minecraft.world.chunk.a)var4.get(var5);
         if (var1) {
            this.b(var6);
         }

         if (var6.cy(var1)) {
            this.c(var6);
            var6.cD(false);
            if (++var3 == 24 && !var1) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public void HV() {
      if (this.dOY != null) {
         this.dOY.HV();
      }
   }

   @Override
   public boolean HW() {
      if (!this.dPc.dHs) {
         for (int var1 = 0; var1 < 100; var1++) {
            if (!this.dOV.isEmpty()) {
               Long var2 = this.dOV.iterator().next();
               net.minecraft.world.chunk.a var3 = this.dPa.B(var2);
               if (var3 != null) {
                  var3.ayl();
                  this.c(var3);
                  this.b(var3);
                  this.dPa.E(var2);
                  this.dPb.remove(var3);
               }

               this.dOV.remove(var2);
            }
         }

         if (this.dOY != null) {
            this.dOY.ayE();
         }
      }

      return this.dOX.HW();
   }

   @Override
   public boolean HX() {
      return !this.dPc.dHs;
   }

   @Override
   public String HY() {
      return "ServerChunkCache: " + this.dPa.atZ() + " Drop: " + this.dOV.size();
   }

   @Override
   public List<net.minecraft.world.biome.m> a(aa var1, net.minecraft.util.b var2) {
      return this.dOX.a(var1, var2);
   }

   @Override
   public net.minecraft.util.b a(World var1, String var2, net.minecraft.util.b var3) {
      return this.dOX.a(var1, var2, var3);
   }

   @Override
   public int HZ() {
      return this.dPa.atZ();
   }

   @Override
   public void a(net.minecraft.world.chunk.a var1, int var2, int var3) {
   }

   @Override
   public net.minecraft.world.chunk.a H(net.minecraft.util.b var1) {
      return this.J(var1.xf() >> 4, var1.xj() >> 4);
   }
}
