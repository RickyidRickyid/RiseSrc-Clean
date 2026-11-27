package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import net.minecraft.client.d;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.crash.a;
import net.minecraft.entity.Entity;
import net.minecraft.util.av;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChunkRenderWorker implements Runnable {
   static final Logger bWv = LogManager.getLogger();
   private final ChunkRenderDispatcher bWw;
   private final RegionRenderCacheBuilder bWx;

   public ChunkRenderWorker(ChunkRenderDispatcher var1) {
      this(var1, null);
   }

   public ChunkRenderWorker(ChunkRenderDispatcher var1, RegionRenderCacheBuilder var2) {
      this.bWw = var1;
      this.bWx = var2;
   }

   @Override
   public void run() {
      while (true) {
         try {
            this.a(this.bWw.NA());
         } catch (InterruptedException var3) {
            bWv.debug("Stopping due to interrupt");
            return;
         } catch (Throwable var4) {
            a var2 = a.a(var4, "Batching chunks");
            d.BL().a(d.BL().c(var2));
            return;
         }
      }
   }

   protected void a(ChunkCompileTaskGenerator var1) {
      var1.Nu().lock();

      try {
         if (var1.Np() != ChunkCompileTaskGenerator$Status.bVT) {
            if (!var1.le()) {
               bWv.warn("Chunk render task was " + var1.Np() + " when I expected it to be pending; ignoring task");
            }

            return;
         }

         var1.a(ChunkCompileTaskGenerator$Status.bVU);
      } finally {
         var1.Nu().unlock();
      }

      Entity var2 = d.BL().Co();
      if (var2 == null) {
         var1.Nt();
      } else {
         var1.a(this.Ns());
         float var3 = (float)var2.gW;
         float var4 = (float)var2.gX + var2.getEyeHeight();
         float var5 = (float)var2.gY;
         ChunkCompileTaskGenerator$Type var6 = var1.Nv();
         if (var6 == ChunkCompileTaskGenerator$Type.bVY) {
            var1.Nq().b(var3, var4, var5, var1);
         } else if (var6 == ChunkCompileTaskGenerator$Type.bVZ) {
            var1.Nq().a(var3, var4, var5, var1);
         }

         var1.Nu().lock();

         try {
            if (var1.Np() != ChunkCompileTaskGenerator$Status.bVU) {
               if (!var1.le()) {
                  bWv.warn("Chunk render task was " + var1.Np() + " when I expected it to be compiling; aborting task");
               }

               this.b(var1);
               return;
            }

            var1.a(ChunkCompileTaskGenerator$Status.bVV);
         } finally {
            var1.Nu().unlock();
         }

         CompiledChunk var7 = var1.Nr();
         ArrayList var8 = Lists.newArrayList();
         if (var6 == ChunkCompileTaskGenerator$Type.bVY) {
            for (av var12 : av.values()) {
               if (var7.h(var12)) {
                  var8.add(this.bWw.a(var12, var1.Ns().b(var12), var1.Nq(), var7));
               }
            }
         } else if (var6 == ChunkCompileTaskGenerator$Type.bVZ) {
            var8.add(this.bWw.a(av.dBo, var1.Ns().b(av.dBo), var1.Nq(), var7));
         }

         ListenableFuture var19 = Futures.allAsList(var8);
         var1.g(new ChunkRenderWorker$1(this, var19));
         Futures.addCallback(var19, new ChunkRenderWorker$2(this, var1, var7));
      }
   }

   private RegionRenderCacheBuilder Ns() {
      return this.bWx != null ? this.bWx : this.bWw.Nz();
   }

   void b(ChunkCompileTaskGenerator var1) {
      if (this.bWx == null) {
         this.bWw.b(var1.Ns());
      }
   }
}
