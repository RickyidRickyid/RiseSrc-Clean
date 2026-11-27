package net.minecraft.client.renderer.chunk;

import com.google.common.util.concurrent.ListenableFuture;

class ChunkRenderWorker$1 implements Runnable {
   ChunkRenderWorker$1(ChunkRenderWorker var1, ListenableFuture var2) {
      this.bWy = var2;
   }

   @Override
   public void run() {
      this.bWy.cancel(false);
   }
}
