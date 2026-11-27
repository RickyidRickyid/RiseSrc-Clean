package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.util.av;

class ChunkRenderDispatcher$3 implements Runnable {
   ChunkRenderDispatcher$3(ChunkRenderDispatcher var1, av var2, WorldRenderer var3, RenderChunk var4, CompiledChunk var5) {
      this.bWu = var1;
      this.bWq = var2;
      this.bWr = var3;
      this.bWs = var4;
      this.bWt = var5;
   }

   @Override
   public void run() {
      this.bWu.a(this.bWq, this.bWr, this.bWs, this.bWt);
   }
}
