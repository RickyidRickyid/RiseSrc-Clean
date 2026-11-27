package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;

public class bb {
   private static ba[] egX = new ba[0];

   public static void jR() {
      egX = new ba[0];
      if (net.minecraft.src.a.apn()) {
         String var0 = "optifine/natural.properties";

         try {
            ResourceLocation var1 = new ResourceLocation("optifine/natural.properties");
            if (!net.minecraft.src.a.F(var1)) {
               net.minecraft.src.a.fQ("NaturalTextures: configuration \"optifine/natural.properties\" not found");
               return;
            }

            boolean var2 = net.minecraft.src.a.G(var1);
            InputStream var3 = net.minecraft.src.a.u(var1);
            ArrayList var4 = new ArrayList(256);
            String var5 = net.minecraft.src.a.h(var3);
            var3.close();
            String[] var6 = net.minecraft.src.a.V(var5, "\n\r");
            if (var2) {
               net.minecraft.src.a.fQ("Natural Textures: Parsing default configuration \"optifine/natural.properties\"");
               net.minecraft.src.a.fQ("Natural Textures: Valid only for textures from default resource pack");
            } else {
               net.minecraft.src.a.fQ("Natural Textures: Parsing configuration \"optifine/natural.properties\"");
            }

            TextureMap var7 = net.optifine.util.ak.Cg();

            for (int var8 = 0; var8 < var6.length; var8++) {
               String var9 = var6[var8].trim();
               if (!var9.startsWith("#")) {
                  String[] var10 = net.minecraft.src.a.V(var9, "=");
                  if (var10.length != 2) {
                     net.minecraft.src.a.warn("Natural Textures: Invalid \"optifine/natural.properties\" line: " + var9);
                  } else {
                     String var11 = var10[0].trim();
                     String var12 = var10[1].trim();
                     TextureAtlasSprite var13 = var7.dw("minecraft:blocks/" + var11);
                     if (var13 == null) {
                        net.minecraft.src.a.warn("Natural Textures: Texture not found: \"optifine/natural.properties\" line: " + var9);
                     } else {
                        int var14 = var13.OV();
                        if (var14 < 0) {
                           net.minecraft.src.a.warn("Natural Textures: Invalid \"optifine/natural.properties\" line: " + var9);
                        } else {
                           if (var2 && !net.minecraft.src.a.G(new ResourceLocation("textures/blocks/" + var11 + ".png"))) {
                              return;
                           }

                           ba var15 = new ba(var12);
                           if (var15.lI()) {
                              while (var4.size() <= var14) {
                                 var4.add(null);
                              }

                              var4.set(var14, var15);
                              net.minecraft.src.a.fQ("NaturalTextures: " + var11 + " = " + var12);
                           }
                        }
                     }
                  }
               }
            }

            egX = var4.toArray(new ba[var4.size()]);
         } catch (FileNotFoundException var16) {
            net.minecraft.src.a.warn("NaturalTextures: configuration \"optifine/natural.properties\" not found");
            return;
         } catch (Exception var17) {
            var17.printStackTrace();
         }
      }
   }

   public static BakedQuad a(net.minecraft.util.b var0, BakedQuad var1) {
      TextureAtlasSprite var2 = var1.MA();
      if (var2 == null) {
         return var1;
      } else {
         ba var3 = k(var2);
         if (var3 == null) {
            return var1;
         } else {
            int var4 = j.B(var1.ME());
            int var5 = net.minecraft.src.a.d(var0, var4);
            int var6 = 0;
            boolean var7 = false;
            if (var3.bTX > 1) {
               var6 = var5 & 3;
            }

            if (var3.bTX == 2) {
               var6 = var6 / 2 * 2;
            }

            if (var3.egV) {
               var7 = (var5 & 4) != 0;
            }

            return var3.a(var1, var6, var7);
         }
      }
   }

   public static ba k(TextureAtlasSprite var0) {
      if (!(var0 instanceof TextureAtlasSprite)) {
         return null;
      } else {
         int var1 = var0.OV();
         return var1 >= 0 && var1 < egX.length ? egX[var1] : null;
      }
   }
}
