package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import lombok.Generated;
import org.lwjgl.opengl.GL11;

public class acr {
   private ArrayList<float[]> aCs;
   private Vector2f aAW;
   private Color apU;

   public void ri() {
      GL11.glPushMatrix();

      for (int var1 = 1; var1 <= 5; var1++) {
         GL11.glLineWidth((float)var1);
         RenderUtil.kw_if();
         RenderUtil.e(ajd.d(this.apU, (int)((double)(this.apU.getAlpha() / var1) / 1.2)));
         GL11.glBegin(3);

         for (float[] var3 : this.aCs) {
            GL11.glVertex2d((double)(this.aAW.getX() + var3[0]), (double)(this.aAW.getY() + var3[1]));
         }

         GL11.glEnd();
         RenderUtil.stop();
      }

      double var5 = 5.5;

      for (float[] var4 : this.aCs) {
         RenderUtil.c((double)(this.aAW.getX() + var4[0]) - var5 / 2.0, (double)(this.aAW.getY() + var4[1]) - var5 / 2.0, var5, var5, var5 / 2.0, this.apU);
      }

      GL11.glPopMatrix();
   }

   public void qJ() {
      GL11.glPushMatrix();
      double var1 = 5.5;

      for (float[] var4 : this.aCs) {
         RenderUtil.c((double)(this.aAW.getX() + var4[0]) - var1 / 2.0, (double)(this.aAW.getY() + var4[1]) - var1 / 2.0, var1, var1, var1 / 2.0, this.apU);
      }

      GL11.glPopMatrix();
   }

   @Generated
   public void d(ArrayList<float[]> var1) {
      this.aCs = var1;
   }

   @Generated
   public void i(Vector2f var1) {
      this.aAW = var1;
   }

   @Generated
   public void b(Color var1) {
      this.apU = var1;
   }

   @Generated
   public ArrayList<float[]> rj() {
      return this.aCs;
   }

   @Generated
   public Vector2f pH() {
      return this.aAW;
   }

   @Generated
   public Color oh() {
      return this.apU;
   }

   @Generated
   public acr(ArrayList<float[]> var1, Vector2f var2, Color var3) {
      this.aCs = var1;
      this.aAW = var2;
      this.apU = var3;
   }
}
