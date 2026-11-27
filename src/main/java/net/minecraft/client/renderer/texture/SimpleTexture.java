package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.aq;
import net.optifine.shaders.ak;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SimpleTexture extends AbstractTexture {
   private static final Logger cbQ = LogManager.getLogger();
   protected final ResourceLocation cbR;
   public ResourceLocation cbS;
   public boolean cbT;

   public SimpleTexture(ResourceLocation var1) {
      this.cbR = var1;
   }

   @Override
   public void b(IResourceManager var1) {
      this.Ov();
      InputStream var2 = null;

      try {
         IResource var3 = var1.v(this.cbR);
         var2 = var3.getInputStream();
         BufferedImage var4 = TextureUtil.d(var2);
         boolean var5 = false;
         boolean var6 = false;
         if (var3.PX()) {
            try {
               TextureMetadataSection var7 = var3.dA("texture");
               if (var7 != null) {
                  var5 = var7.QT();
                  var6 = var7.QU();
               }
            } catch (RuntimeException var11) {
               cbQ.warn("Failed reading metadata of: " + this.cbR, (Throwable)var11);
            }
         }

         if (a.aps()) {
            ak.a(this.LX(), var4, var5, var6, var1, this.cbR, this.Ow());
         } else {
            TextureUtil.a(this.LX(), var4, var5, var6);
         }

         if (aq.bd()) {
            aq.a(this.cbR, this);
         }
      } finally {
         if (var2 != null) {
            var2.close();
         }
      }
   }
}
