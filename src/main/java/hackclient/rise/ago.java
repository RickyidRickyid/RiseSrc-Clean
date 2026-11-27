package hackclient.rise;

import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class ago {
   private final int aLH;
   private final float aLI;
   private final float aLJ;

   public void e(float var1, float var2) {
      GlStateManager.ap(this.aLH);
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(var1, var2);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(var1, var2 + this.aLJ);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(var1 + this.aLI, var2 + this.aLJ);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(var1 + this.aLI, var2);
      GL11.glEnd();
   }

   @Generated
   public int ug() {
      return this.aLH;
   }

   @Generated
   public float uh() {
      return this.aLI;
   }

   @Generated
   public float getHeight() {
      return this.aLJ;
   }

   @Generated
   public ago(int var1, float var2, float var3) {
      this.aLH = var1;
      this.aLI = var2;
      this.aLJ = var3;
   }
}
