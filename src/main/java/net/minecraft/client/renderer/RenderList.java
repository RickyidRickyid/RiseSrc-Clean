package net.minecraft.client.renderer;

import java.nio.IntBuffer;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.src.a;
import net.minecraft.util.av;
import org.lwjgl.opengl.GL11;

public class RenderList extends ChunkRenderContainer {
   private double bMa;
   private double bMb;
   private double bMc;
   IntBuffer bSP = GLAllocation.cF(16);

   @Override
   public void a(av var1) {
      if (this.OA) {
         if (!a.apS()) {
            for (RenderChunk var9 : this.bMd) {
               ListedRenderChunk var10 = (ListedRenderChunk)var9;
               GlStateManager.KH();
               this.a(var9);
               GL11.glCallList(var10.a(var1, var10.Nr()));
               GlStateManager.KI();
            }
         } else {
            int var2 = Integer.MIN_VALUE;
            int var3 = Integer.MIN_VALUE;

            for (RenderChunk var5 : this.bMd) {
               ListedRenderChunk var6 = (ListedRenderChunk)var5;
               if (var2 != var5.bXc || var3 != var5.bXd) {
                  if (this.bSP.position() > 0) {
                     this.a(var2, var3, this.bSP);
                  }

                  var2 = var5.bXc;
                  var3 = var5.bXd;
               }

               if (this.bSP.position() >= this.bSP.capacity()) {
                  IntBuffer var7 = GLAllocation.cF(this.bSP.capacity() * 2);
                  this.bSP.flip();
                  var7.put(this.bSP);
                  this.bSP = var7;
               }

               this.bSP.put(var6.a(var1, var6.Nr()));
            }

            if (this.bSP.position() > 0) {
               this.a(var2, var3, this.bSP);
            }
         }

         if (a.Mq()) {
            GlStateManager.KN();
         }

         GlStateManager.KJ();
         this.bMd.clear();
      }
   }

   @Override
   public void C(double var1, double var3, double var5) {
      this.bMa = var1;
      this.bMb = var3;
      this.bMc = var5;
      super.C(var1, var3, var5);
   }

   private void a(int var1, int var2, IntBuffer var3) {
      GlStateManager.KH();
      this.u(var1, 0, var2);
      var3.flip();
      GlStateManager.a(var3);
      var3.clear();
      GlStateManager.KI();
   }

   public void u(int var1, int var2, int var3) {
      GlStateManager.j((float)((double)var1 - this.bMa), (float)((double)var2 - this.bMb), (float)((double)var3 - this.bMc));
   }
}
