package net.minecraft.client.resources;

import java.io.IOException;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.d;

public class GrassColorReloadListener implements IResourceManagerReloadListener {
   private static final ResourceLocation cgq = new ResourceLocation("textures/colormap/grass.png");

   @Override
   public void a(IResourceManager var1) {
      try {
         d.m(TextureUtil.c(var1, cgq));
      } catch (IOException var3) {
      }
   }
}
