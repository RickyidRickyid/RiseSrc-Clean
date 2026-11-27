package net.minecraft.client.renderer.chunk;

class ChunkRenderDispatcher$1 implements Runnable {
   ChunkRenderDispatcher$1(ChunkRenderDispatcher var1, ChunkCompileTaskGenerator var2) {
      this.bWn = var1;
      this.bWm = var2;
   }

   @Override
   public void run() {
      this.bWn.bWe.remove(this.bWm);
   }
}
