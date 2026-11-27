package net.minecraft.client.renderer;

import org.lwjgl.opengl.GL11;

class GlStateManager$BooleanState {
   private final int bOF;
   boolean bOG = false;

   public GlStateManager$BooleanState(int var1) {
      this.bOF = var1;
   }

   public void KR() {
      this.ap(false);
   }

   public void KS() {
      this.ap(true);
   }

   public void ap(boolean var1) {
      if (var1 != this.bOG) {
         this.bOG = var1;
         if (var1) {
            GL11.glEnable(this.bOF);
         } else {
            GL11.glDisable(this.bOF);
         }
      }
   }
}
