package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.shaders.ak;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LayeredTexture extends AbstractTexture {
   private static final Logger cbO = LogManager.getLogger();
   public final List<String> cbP;
   private ResourceLocation bFy;

   public LayeredTexture(String... var1) {
      this.cbP = Lists.newArrayList(var1);
      if (var1.length > 0 && var1[0] != null) {
         this.bFy = new ResourceLocation(var1[0]);
      }
   }

   @Override
   public void b(IResourceManager var1) {
      this.Ov();
      BufferedImage var2 = null;

      try {
         for (String var4 : this.cbP) {
            if (var4 != null) {
               InputStream var5 = var1.v(new ResourceLocation(var4)).getInputStream();
               BufferedImage var6 = TextureUtil.d(var5);
               if (var2 == null) {
                  var2 = new BufferedImage(var6.getWidth(), var6.getHeight(), 2);
               }

               var2.getGraphics().drawImage(var6, 0, 0, null);
            }
         }
      } catch (IOException var7) {
         cbO.error("Couldn't load layered image", (Throwable)var7);
         return;
      }

      if (a.aps()) {
         ak.a(this.LX(), var2, false, false, var1, this.bFy, this.Ow());
      } else {
         TextureUtil.a(this.LX(), var2);
      }
   }
}
