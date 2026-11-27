package net.minecraft.client.renderer;

import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.a;

public class VertexBufferUploader extends WorldVertexBufferUploader {
   private VertexBuffer bTf = null;

   @Override
   public void b(WorldRenderer var1) {
      if (var1.Mp() == 7 && a.apW()) {
         var1.Mx();
         this.bTf.dP(var1.Mp());
      }

      this.bTf.a(var1.Mm());
      var1.aX();
   }

   public void a(VertexBuffer var1) {
      this.bTf = var1;
   }
}
