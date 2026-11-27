package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.VertexBufferUploader;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.util.av;
import net.minecraft.util.bt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class ChunkRenderDispatcher {
   private static final Logger bWb = LogManager.getLogger();
   private static final ThreadFactory bWc = new ThreadFactoryBuilder().setNameFormat("Chunk Batcher %d").setDaemon(true).build();
   private final List<ChunkRenderWorker> bWd = Lists.newArrayList();
   final BlockingQueue<ChunkCompileTaskGenerator> bWe = Queues.newArrayBlockingQueue(100);
   private final BlockingQueue<RegionRenderCacheBuilder> bWf;
   private final WorldVertexBufferUploader bWg = new WorldVertexBufferUploader();
   private final VertexBufferUploader bWh = new VertexBufferUploader();
   private final Queue<ListenableFutureTask<?>> bWi = Queues.newArrayDeque();
   private final ChunkRenderWorker bWj;
   private final int bWk;
   private final List<RegionRenderCacheBuilder> bWl = new ArrayList<>();

   public ChunkRenderDispatcher() {
      this(-1);
   }

   public ChunkRenderDispatcher(int var1) {
      int var2 = Math.max(1, (int)((double)Runtime.getRuntime().maxMemory() * 0.3) / 10485760);
      int var3 = Math.max(1, bt.F(Runtime.getRuntime().availableProcessors() - 2, 1, var2 / 5));
      if (var1 < 0) {
         this.bWk = bt.F(var3 * 8, 1, var2);
      } else {
         this.bWk = var1;
      }

      for (int var4 = 0; var4 < var3; var4++) {
         ChunkRenderWorker var5 = new ChunkRenderWorker(this);
         Thread var6 = bWc.newThread(var5);
         var6.start();
         this.bWd.add(var5);
      }

      this.bWf = Queues.newArrayBlockingQueue(this.bWk);

      for (int var7 = 0; var7 < this.bWk; var7++) {
         this.bWf.add(new RegionRenderCacheBuilder());
      }

      this.bWj = new ChunkRenderWorker(this, new RegionRenderCacheBuilder());
   }

   public String Ny() {
      return String.format("pC: %03d, pU: %1d, aB: %1d", this.bWe.size(), this.bWi.size(), this.bWf.size());
   }

   public boolean t(long var1) {
      boolean var3 = false;

      long var10;
      do {
         boolean var4 = false;
         ListenableFutureTask var5 = null;
         synchronized (this.bWi) {
            var5 = this.bWi.poll();
         }

         if (var5 != null) {
            var5.run();
            var4 = true;
            var3 = true;
         }

         if (var1 == 0L || !var4) {
            break;
         }

         var10 = var1 - System.nanoTime();
      } while (var10 >= 0L);

      return var3;
   }

   public boolean c(RenderChunk var1) {
      var1.NG().lock();

      boolean var2;
      try {
         ChunkCompileTaskGenerator var3 = var1.NH();
         var3.g(new ChunkRenderDispatcher$1(this, var3));
         boolean var4 = this.bWe.offer(var3);
         if (!var4) {
            var3.Nt();
         }

         var2 = var4;
      } finally {
         var1.NG().unlock();
      }

      return var2;
   }

   public boolean d(RenderChunk var1) {
      var1.NG().lock();

      boolean var2;
      try {
         ChunkCompileTaskGenerator var3 = var1.NH();

         try {
            this.bWj.a(var3);
         } catch (InterruptedException var8) {
         }

         var2 = true;
      } finally {
         var1.NG().unlock();
      }

      return var2;
   }

   public void Lv() {
      this.NB();

      while (this.t(0L)) {
      }

      ArrayList var1 = Lists.newArrayList();

      while (var1.size() != this.bWk) {
         try {
            var1.add(this.Nz());
         } catch (InterruptedException var3) {
         }
      }

      this.bWf.addAll(var1);
   }

   public void b(RegionRenderCacheBuilder var1) {
      this.bWf.add(var1);
   }

   public RegionRenderCacheBuilder Nz() {
      return this.bWf.take();
   }

   public ChunkCompileTaskGenerator NA() {
      return this.bWe.take();
   }

   public boolean e(RenderChunk var1) {
      var1.NG().lock();

      boolean var5;
      try {
         ChunkCompileTaskGenerator var3 = var1.NI();
         if (var3 == null) {
            boolean var9 = true;
            return true;
         }

         var3.g(new ChunkRenderDispatcher$2(this, var3));
         boolean var4 = this.bWe.offer(var3);
         var5 = var4;
      } finally {
         var1.NG().unlock();
      }

      return var5;
   }

   public ListenableFuture<Object> a(av var1, WorldRenderer var2, RenderChunk var3, CompiledChunk var4) {
      if (d.BL().Cp()) {
         if (OpenGlHelper.Lh()) {
            this.a(var2, var3.du(var1.ordinal()));
         } else {
            this.a(var2, ((ListedRenderChunk)var3).a(var1, var4), var3);
         }

         var2.I(0.0, 0.0, 0.0);
         return Futures.immediateFuture(null);
      } else {
         ListenableFutureTask var5 = ListenableFutureTask.create(new ChunkRenderDispatcher$3(this, var1, var2, var3, var4), null);
         synchronized (this.bWi) {
            this.bWi.add(var5);
            return var5;
         }
      }
   }

   void a(WorldRenderer var1, int var2, RenderChunk var3) {
      GL11.glNewList(var2, 4864);
      GlStateManager.KH();
      var3.NK();
      this.bWg.b(var1);
      GlStateManager.KI();
      GL11.glEndList();
   }

   void a(WorldRenderer var1, VertexBuffer var2) {
      this.bWh.a(var2);
      this.bWh.b(var1);
   }

   public void NB() {
      while (!this.bWe.isEmpty()) {
         ChunkCompileTaskGenerator var1 = this.bWe.poll();
         if (var1 != null) {
            var1.Nt();
         }
      }
   }

   public boolean NC() {
      return this.bWe.isEmpty() && this.bWi.isEmpty();
   }

   public void LP() {
      while (this.bWl.size() != this.bWk) {
         try {
            this.t(Long.MAX_VALUE);
            RegionRenderCacheBuilder var1 = this.bWf.poll(100L, TimeUnit.MILLISECONDS);
            if (var1 != null) {
               this.bWl.add(var1);
            }
         } catch (InterruptedException var2) {
         }
      }
   }

   public void LQ() {
      this.bWf.addAll(this.bWl);
      this.bWl.clear();
   }
}
