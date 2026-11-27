package net.minecraft.client.renderer;

import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.a;
import net.minecraft.util.av;
import net.optifine.render.i;
import net.optifine.shaders.aj;
import org.lwjgl.opengl.GL11;

public class VboRenderList extends ChunkRenderContainer {
   private double bMa;
   private double bMb;
   private double bMc;

   @Override
   public void a(av var1) {
      if (this.OA) {
         if (!a.apS()) {
            for (RenderChunk var10 : this.bMd) {
               VertexBuffer var11 = var10.du(var1.ordinal());
               GlStateManager.KH();
               this.a(var10);
               var10.NK();
               var11.Pu();
               this.Md();
               var11.dO(7);
               GlStateManager.KI();
            }
         } else {
            int var2 = Integer.MIN_VALUE;
            int var3 = Integer.MIN_VALUE;
            i var4 = null;

            for (RenderChunk var6 : this.bMd) {
               VertexBuffer var7 = var6.du(var1.ordinal());
               i var8 = var7.Px();
               if (var8 != var4 || var2 != var6.bXc || var3 != var6.bXd) {
                  if (var4 != null) {
                     this.a(var2, var3, var4);
                  }

                  var2 = var6.bXc;
                  var3 = var6.bXd;
                  var4 = var8;
               }

               var7.dO(7);
            }

            if (var4 != null) {
               this.a(var2, var3, var4);
            }
         }

         OpenGlHelper.Y(OpenGlHelper.bQM, 0);
         GlStateManager.KJ();
         this.bMd.clear();
      }
   }

   public void Md() {
      if (a.aps()) {
         aj.aHO();
      } else {
         GL11.glVertexPointer(3, 5126, 28, 0L);
         GL11.glColorPointer(4, 5121, 28, 12L);
         GL11.glTexCoordPointer(2, 5126, 28, 16L);
         OpenGlHelper.df(OpenGlHelper.bQh);
         GL11.glTexCoordPointer(2, 5122, 28, 24L);
         OpenGlHelper.df(OpenGlHelper.bQg);
      }
   }

   @Override
   public void C(double var1, double var3, double var5) {
      this.bMa = var1;
      this.bMb = var3;
      this.bMc = var5;
      super.C(var1, var3, var5);
   }

   private void a(int var1, int var2, i var3) {
      GlStateManager.KH();
      this.u(var1, 0, var2);
      var3.a(this);
      GlStateManager.KI();
   }

   public void u(int var1, int var2, int var3) {
      GlStateManager.j((float)((double)var1 - this.bMa), (float)((double)var2 - this.bMb), (float)((double)var3 - this.bMc));
   }
}
