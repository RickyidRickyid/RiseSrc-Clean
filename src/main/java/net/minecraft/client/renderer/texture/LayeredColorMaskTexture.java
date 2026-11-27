package net.minecraft.client.renderer.texture;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.b;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import net.optifine.shaders.ak;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LayeredColorMaskTexture extends AbstractTexture {
   private static final Logger cbK = LogManager.getLogger();
   private final ResourceLocation cbL;
   private final List<String> cbM;
   private final List<b> cbN;

   public LayeredColorMaskTexture(ResourceLocation var1, List<String> var2, List<b> var3) {
      this.cbL = var1;
      this.cbM = var2;
      this.cbN = var3;
   }

   @Override
   public void b(IResourceManager var1) {
      this.Ov();

      BufferedImage var2;
      try {
         BufferedImage var3 = TextureUtil.d(var1.v(this.cbL).getInputStream());
         int var4 = var3.getType();
         if (var4 == 0) {
            var4 = 6;
         }

         var2 = new BufferedImage(var3.getWidth(), var3.getHeight(), var4);
         Graphics var5 = var2.getGraphics();
         var5.drawImage(var3, 0, 0, null);

         for (int var6 = 0; var6 < 17 && var6 < this.cbM.size() && var6 < this.cbN.size(); var6++) {
            String var7 = this.cbM.get(var6);
            MapColor var8 = this.cbN.get(var6).lQ();
            if (var7 != null) {
               InputStream var9 = var1.v(new ResourceLocation(var7)).getInputStream();
               BufferedImage var10 = TextureUtil.d(var9);
               if (var10.getWidth() == var2.getWidth() && var10.getHeight() == var2.getHeight() && var10.getType() == 6) {
                  for (int var11 = 0; var11 < var10.getHeight(); var11++) {
                     for (int var12 = 0; var12 < var10.getWidth(); var12++) {
                        int var13 = var10.getRGB(var12, var11);
                        if ((var13 & 0xFF000000) != 0) {
                           int var14 = (var13 & 0xFF0000) << 8 & 0xFF000000;
                           int var15 = var3.getRGB(var12, var11);
                           int var16 = bt.aK(var15, var8.bhK) & 16777215;
                           var10.setRGB(var12, var11, var14 | var16);
                        }
                     }
                  }

                  var2.getGraphics().drawImage(var10, 0, 0, null);
               }
            }
         }
      } catch (IOException var17) {
         cbK.error("Couldn't load layered image", (Throwable)var17);
         return;
      }

      if (a.aps()) {
         ak.a(this.LX(), var2, false, false, var1, this.cbL, this.Ow());
      } else {
         TextureUtil.a(this.LX(), var2);
      }
   }
}
