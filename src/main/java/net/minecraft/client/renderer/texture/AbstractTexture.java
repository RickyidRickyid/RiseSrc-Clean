package net.minecraft.client.renderer.texture;

import net.minecraft.client.renderer.GlStateManager;
import net.optifine.shaders.ak;
import net.optifine.shaders.r;
import org.lwjgl.opengl.GL11;

public abstract class AbstractTexture implements ITextureObject {
   protected int cbB = -1;
   protected boolean cbC;
   protected boolean cbD;
   protected boolean cbE;
   protected boolean cbF;
   public r cbG;

   public void e(boolean var1, boolean var2) {
      this.cbC = var1;
      this.cbD = var2;
      int var3 = -1;
      short var4 = -1;
      if (var1) {
         var3 = var2 ? 9987 : 9729;
         var4 = 9729;
      } else {
         var3 = var2 ? 9986 : 9728;
         var4 = 9728;
      }

      GlStateManager.ap(this.LX());
      GL11.glTexParameteri(3553, 10241, var3);
      GL11.glTexParameteri(3553, 10240, var4);
   }

   @Override
   public void f(boolean var1, boolean var2) {
      this.cbE = this.cbC;
      this.cbF = this.cbD;
      this.e(var1, var2);
   }

   @Override
   public void Ou() {
      this.e(this.cbE, this.cbF);
   }

   @Override
   public int LX() {
      if (this.cbB == -1) {
         this.cbB = TextureUtil.Po();
      }

      return this.cbB;
   }

   public void Ov() {
      ak.a(this, this.cbB);
      if (this.cbB != -1) {
         TextureUtil.cO(this.cbB);
         this.cbB = -1;
      }
   }

   @Override
   public r Ow() {
      return ak.a(this);
   }
}
