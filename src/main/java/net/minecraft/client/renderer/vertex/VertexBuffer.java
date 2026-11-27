package net.minecraft.client.renderer.vertex;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.optifine.render.h;
import net.optifine.render.i;
import org.lwjgl.opengl.GL11;

public class VertexBuffer {
   private int cfq;
   private final VertexFormat cfr;
   private int anw;
   private i cfs;
   private h cft;
   private int bTv;

   public VertexBuffer(VertexFormat var1) {
      this.cfr = var1;
      this.cfq = OpenGlHelper.Lg();
   }

   public void Pu() {
      OpenGlHelper.Y(OpenGlHelper.bQM, this.cfq);
   }

   public void a(ByteBuffer var1) {
      if (this.cfs != null) {
         this.cfs.a(var1, this.cft);
      } else {
         this.Pu();
         OpenGlHelper.a(OpenGlHelper.bQM, var1, 35044);
         this.Pv();
         this.anw = var1.limit() / this.cfr.PF();
      }
   }

   public void dO(int var1) {
      if (this.bTv > 0) {
         var1 = this.bTv;
      }

      if (this.cfs != null) {
         this.cfs.a(var1, this.cft);
      } else {
         GL11.glDrawArrays(var1, 0, this.anw);
      }
   }

   public void Pv() {
      OpenGlHelper.Y(OpenGlHelper.bQM, 0);
   }

   public void Pw() {
      if (this.cfq >= 0) {
         OpenGlHelper.db(this.cfq);
         this.cfq = -1;
      }
   }

   public void a(i var1) {
      if (var1 != null) {
         this.Pw();
         this.cfs = var1;
         this.cft = new h();
      }
   }

   public i Px() {
      return this.cfs;
   }

   public h Py() {
      return this.cft;
   }

   public int Mp() {
      return this.bTv;
   }

   public void dP(int var1) {
      this.bTv = var1;
   }
}
