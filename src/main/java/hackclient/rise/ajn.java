package hackclient.rise;

import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class ajn implements aeh {
   private final int aUb;

   public ajn(String var1, String var2) {
      this.aUb = ajl.H(var1, var2);
   }

   public static void h(double var0, double var2, double var4, double var6) {
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2d(var0, var2 + var6);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2d(var0 + var4, var2 + var6);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2d(var0 + var4, var2);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2d(var0, var2);
      GL11.glEnd();
   }

   public static void wO() {
      ScaledResolution var0 = aHu.ka;
      h(0.0, 0.0, var0.Hc(), var0.Hd());
   }

   public void kw_if() {
      GL20.glUseProgram(this.aUb);
   }

   public static void stop() {
      GL20.glUseProgram(0);
   }

   public int wP() {
      return this.aUb;
   }
}
