package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;

public class ChunkCompileTaskGenerator {
   private final RenderChunk bVM;
   private final ReentrantLock bVN = new ReentrantLock();
   private final List<Runnable> bVO = Lists.newArrayList();
   private final ChunkCompileTaskGenerator$Type bVP;
   private RegionRenderCacheBuilder bVQ;
   private CompiledChunk bVR;
   private ChunkCompileTaskGenerator$Status bVS = ChunkCompileTaskGenerator$Status.bVT;
   private boolean fY;

   public ChunkCompileTaskGenerator(RenderChunk var1, ChunkCompileTaskGenerator$Type var2) {
      this.bVM = var1;
      this.bVP = var2;
   }

   public ChunkCompileTaskGenerator$Status Np() {
      return this.bVS;
   }

   public RenderChunk Nq() {
      return this.bVM;
   }

   public CompiledChunk Nr() {
      return this.bVR;
   }

   public void a(CompiledChunk var1) {
      this.bVR = var1;
   }

   public RegionRenderCacheBuilder Ns() {
      return this.bVQ;
   }

   public void a(RegionRenderCacheBuilder var1) {
      this.bVQ = var1;
   }

   public void a(ChunkCompileTaskGenerator$Status var1) {
      this.bVN.lock();

      try {
         this.bVS = var1;
      } finally {
         this.bVN.unlock();
      }
   }

   public void Nt() {
      this.bVN.lock();

      try {
         if (this.bVP == ChunkCompileTaskGenerator$Type.bVY && this.bVS != ChunkCompileTaskGenerator$Status.bVW) {
            this.bVM.aq(true);
         }

         this.fY = true;
         this.bVS = ChunkCompileTaskGenerator$Status.bVW;

         for (Runnable var2 : this.bVO) {
            var2.run();
         }
      } finally {
         this.bVN.unlock();
      }
   }

   public void g(Runnable var1) {
      this.bVN.lock();

      try {
         this.bVO.add(var1);
         if (this.fY) {
            var1.run();
         }
      } finally {
         this.bVN.unlock();
      }
   }

   public ReentrantLock Nu() {
      return this.bVN;
   }

   public ChunkCompileTaskGenerator$Type Nv() {
      return this.bVP;
   }

   public boolean le() {
      return this.fY;
   }
}
