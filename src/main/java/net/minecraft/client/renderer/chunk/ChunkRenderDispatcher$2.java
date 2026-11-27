package net.minecraft.client.renderer.chunk;

class ChunkRenderDispatcher$2 implements Runnable {
   ChunkRenderDispatcher$2(ChunkRenderDispatcher var1, ChunkCompileTaskGenerator var2) {
      this.bWp = var1;
      this.bWo = var2;
   }

   @Override
   public void run() {
      this.bWp.bWe.remove(this.bWo);
   }
}
