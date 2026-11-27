package net.minecraft.client.renderer;

class GlStateManager$TexGenCoord {
   public GlStateManager$BooleanState bPn;
   public int bPo;
   public int bPp = -1;

   public GlStateManager$TexGenCoord(int var1, int var2) {
      this.bPo = var1;
      this.bPn = new GlStateManager$BooleanState(var2);
   }
}
