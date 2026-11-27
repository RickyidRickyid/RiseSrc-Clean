package net.optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class aq {
   private static String efK = null;
   private static String efL = null;
   private static boolean dj = false;
   private static boolean fX = false;
   private static boolean efM = false;
   private static boolean efN = false;
   private static float efO;
   private static float efP;
   private static final String efQ = ".png";
   private static final ResourceLocation efR = new ResourceLocation("mcpatcher/ctm/default/empty.png");

   public static boolean bd() {
      return dj;
   }

   public static String aBX() {
      return efK;
   }

   public static void aBY() {
      fX = true;
      efM = false;
   }

   public static ITextureObject a(ITextureObject var0, Map<ResourceLocation, ITextureObject> var1) {
      if (!fX) {
         return var0;
      } else if (!(var0 instanceof SimpleTexture var2)) {
         return var0;
      } else {
         ResourceLocation var3 = var2.cbS;
         if (!efN) {
            if (var3 != null) {
               efM = true;
            }

            return var0;
         } else {
            if (var3 == null) {
               var3 = efR;
            }

            Object var4 = (ITextureObject)var1.get(var3);
            if (var4 == null) {
               var4 = new SimpleTexture(var3);
               TextureManager var5 = net.minecraft.src.a.Cc();
               var5.a(var3, (ITextureObject)var4);
            }

            return (ITextureObject)var4;
         }
      }
   }

   public static boolean aBZ() {
      return efM;
   }

   public static void aCa() {
      efO = OpenGlHelper.bQO;
      efP = OpenGlHelper.bQP;
      OpenGlHelper.a(OpenGlHelper.bQh, 240.0F, efP);
      efN = true;
   }

   public static void aCb() {
      efN = false;
      OpenGlHelper.a(OpenGlHelper.bQh, efO, efP);
   }

   public static void aCc() {
      fX = false;
      efM = false;
   }

   public static void jR() {
      dj = false;
      efK = null;
      efL = null;
      if (net.minecraft.src.a.apo()) {
         try {
            String var0 = "optifine/emissive.properties";
            ResourceLocation var1 = new ResourceLocation("optifine/emissive.properties");
            InputStream var2 = net.minecraft.src.a.u(var1);
            if (var2 == null) {
               return;
            }

            fQ("Loading optifine/emissive.properties");
            net.optifine.util.af var3 = new net.optifine.util.af();
            var3.load(var2);
            var2.close();
            efK = var3.getProperty("suffix.emissive");
            if (efK != null) {
               efL = efK + ".png";
            }

            dj = efK != null;
         } catch (FileNotFoundException var4) {
            return;
         } catch (IOException var5) {
            var5.printStackTrace();
         }
      }
   }

   private static void fQ(String var0) {
      net.minecraft.src.a.fQ("EmissiveTextures: " + var0);
   }

   private static void warn(String var0) {
      net.minecraft.src.a.warn("EmissiveTextures: " + var0);
   }

   public static boolean K(ResourceLocation var0) {
      return efL != null && var0.aum().endsWith(efL);
   }

   public static void a(ResourceLocation var0, SimpleTexture var1) {
      if (var0 != null && var1 != null) {
         var1.cbT = false;
         var1.cbS = null;
         if (efL != null) {
            String var2 = var0.aum();
            if (var2.endsWith(".png")) {
               if (var2.endsWith(efL)) {
                  var1.cbT = true;
               } else {
                  String var3 = var2.substring(0, var2.length() - ".png".length()) + efL;
                  ResourceLocation var4 = new ResourceLocation(var0.aun(), var3);
                  if (net.minecraft.src.a.F(var4)) {
                     var1.cbS = var4;
                  }
               }
            }
         }
      }
   }
}
