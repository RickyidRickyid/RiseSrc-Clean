package net.minecraft.client.renderer.chunk;

import com.google.common.util.concurrent.FutureCallback;
import java.util.List;
import java.util.concurrent.CancellationException;
import net.minecraft.client.d;
import net.minecraft.crash.a;

class ChunkRenderWorker$2 implements FutureCallback<List<Object>> {
   ChunkRenderWorker$2(ChunkRenderWorker var1, ChunkCompileTaskGenerator var2, CompiledChunk var3) {
      this.bWB = var1;
      this.bWz = var2;
      this.bWA = var3;
   }

   public void s(List<Object> var1) {
      this.bWB.b(this.bWz);
      this.bWz.Nu().lock();

      try {
         if (this.bWz.Np() != ChunkCompileTaskGenerator$Status.bVV) {
            if (!this.bWz.le()) {
               ChunkRenderWorker.bWv.warn("Chunk render task was " + this.bWz.Np() + " when I expected it to be uploading; aborting task");
            }

            return;
         }

         this.bWz.a(ChunkCompileTaskGenerator$Status.bVW);
      } finally {
         this.bWz.Nu().unlock();
      }

      this.bWz.Nq().a(this.bWA);
   }

   public void onFailure(Throwable var1) {
      this.bWB.b(this.bWz);
      if (!(var1 instanceof CancellationException) && !(var1 instanceof InterruptedException)) {
         d.BL().a(a.a(var1, "Rendering chunk"));
      }
   }
}
