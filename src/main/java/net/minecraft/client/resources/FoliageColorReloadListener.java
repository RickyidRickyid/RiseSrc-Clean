package net.minecraft.client.resources;

import java.io.IOException;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.c;

public class FoliageColorReloadListener implements IResourceManagerReloadListener {
   private static final ResourceLocation cgp = new ResourceLocation("textures/colormap/foliage.png");

   @Override
   public void a(IResourceManager var1) {
      try {
         c.l(TextureUtil.c(var1, cgp));
      } catch (IOException var3) {
      }
   }
}
