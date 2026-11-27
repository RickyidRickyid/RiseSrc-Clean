package net.optifine.player;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.regex.Pattern;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class b {
   private static final Pattern epl = Pattern.compile("[a-zA-Z0-9_]+");

   public static void g(net.minecraft.client.entity.a var0) {
      String var1 = var0.DT();
      if (var1 != null && !var1.isEmpty() && !var1.contains("\u0000") && epl.matcher(var1).matches()) {
         String var2 = "http://s.optifine.net/capes/" + var1 + ".png";
         ResourceLocation var3 = new ResourceLocation("capeof/" + var1);
         TextureManager var4 = net.minecraft.client.d.BL().Cc();
         ITextureObject var5 = var4.k(var3);
         if (var5 != null && var5 instanceof ThreadDownloadImageData var6 && var6.bTc != null) {
            if (var6.bTc) {
               var0.f(var3);
               if (var6.Mc() instanceof a) {
                  a var9 = (a)var6.Mc();
                  var0.V(var9.DW());
               }
            }

            return;
         }

         a var8 = new a(var0, var3);
         ThreadDownloadImageData var7 = new ThreadDownloadImageData(null, var2, null, var8);
         var7.bTd = true;
         var4.a(var3, var7);
      }
   }

   public static BufferedImage f(BufferedImage var0) {
      int var1 = 64;
      int var2 = 32;
      int var3 = var0.getWidth();
      int var4 = var0.getHeight();

      while ((var1 < var3 || var2 < var4) && var1 < 16384 && var2 < 16384) {
         var1 *= 2;
         var2 *= 2;
      }

      BufferedImage var6 = new BufferedImage(var1, var2, 2);
      Graphics var5 = var6.getGraphics();
      var5.drawImage(var0, 0, 0, null);
      var5.dispose();
      return var6;
   }

   public static boolean a(BufferedImage var0, BufferedImage var1) {
      return var0.getWidth() > var1.getHeight();
   }

   public static void h(net.minecraft.client.entity.a var0) {
      String var1 = var0.DT();
      ResourceLocation var2 = new ResourceLocation("capeof/" + var1);
      TextureManager var3 = net.minecraft.src.a.Cc();
      if (var3.k(var2) instanceof SimpleTexture var5) {
         var5.Ov();
         var3.l(var2);
      }

      var0.f(null);
      var0.V(false);
      g(var0);
   }
}
