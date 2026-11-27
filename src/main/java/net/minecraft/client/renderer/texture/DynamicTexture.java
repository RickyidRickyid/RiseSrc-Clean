package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import net.minecraft.client.resources.IResourceManager;

public class DynamicTexture extends AbstractTexture {
   private final int[] cbH;
   private final int cbI;
   private final int cbJ;

   public DynamicTexture(BufferedImage var1) {
      this(var1.getWidth(), var1.getHeight());
      var1.getRGB(0, 0, var1.getWidth(), var1.getHeight(), this.cbH, 0, var1.getWidth());
      this.Ox();
   }

   public DynamicTexture(int var1, int var2) {
      this.cbI = var1;
      this.cbJ = var2;
      this.cbH = new int[var1 * var2];
      TextureUtil.x(this.LX(), var1, var2);
   }

   @Override
   public void b(IResourceManager var1) {
   }

   public void Ox() {
      TextureUtil.a(this.LX(), this.cbH, this.cbI, this.cbJ);
   }

   public int[] Oy() {
      return this.cbH;
   }
}
