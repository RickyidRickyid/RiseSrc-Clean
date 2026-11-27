package net.optifine;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockMycelium;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;

public class a {
   private static boolean dXS = true;
   private static boolean dXT = true;
   private static boolean dXU = true;
   private static boolean dXV = true;
   private static boolean dXW = true;
   private static boolean dXX = true;
   private static boolean dXY = false;
   private static TextureAtlasSprite dXZ = null;
   private static TextureAtlasSprite dYa = null;
   private static TextureAtlasSprite dYb = null;
   private static TextureAtlasSprite dYc = null;
   private static TextureAtlasSprite dYd = null;
   private static boolean dYe = false;
   private static IBakedModel dYf = null;
   private static IBakedModel dYg = null;
   private static IBakedModel dYh = null;
   private static IBakedModel dYi = null;
   private static boolean dYj = false;
   private static final String dYk = "blocks/grass_top";
   private static final String dYl = "blocks/grass_side";
   private static final String dYm = "blocks/mycelium_top";
   private static final String dYn = "blocks/dirt_podzol_top";
   private static final String dYo = "blocks/snow";

   public static void b(TextureMap var0) {
      dYe = false;
      dYj = false;
      c(var0);
   }

   public static void jR() {
      if (dYe) {
         dYf = net.optifine.model.b.b(dXZ, 0);
         if (dXY) {
            IBakedModel var0 = net.optifine.model.b.b(dYa, -1);
            dYf = net.optifine.model.b.a(var0, dYf);
         }

         dYg = net.optifine.model.b.b(dYb, -1);
         dYh = net.optifine.model.b.b(dYc, 0);
         dYi = net.optifine.model.b.b(dYd, -1);
         dYj = true;
      }
   }

   private static void c(TextureMap var0) {
      dXS = true;
      dXT = true;
      dXU = true;
      dXV = true;
      dXW = true;
      dXX = true;
      dXZ = var0.n(new ResourceLocation("blocks/grass_top"));
      dYa = var0.n(new ResourceLocation("blocks/grass_side"));
      dYb = var0.n(new ResourceLocation("blocks/mycelium_top"));
      dYc = var0.n(new ResourceLocation("blocks/dirt_podzol_top"));
      dYd = var0.n(new ResourceLocation("blocks/snow"));
      dYe = true;
      String var1 = "optifine/bettergrass.properties";

      try {
         ResourceLocation var2 = new ResourceLocation("optifine/bettergrass.properties");
         if (!net.minecraft.src.a.F(var2)) {
            return;
         }

         InputStream var3 = net.minecraft.src.a.u(var2);
         if (var3 == null) {
            return;
         }

         boolean var4 = net.minecraft.src.a.G(var2);
         if (var4) {
            net.minecraft.src.a.fQ("BetterGrass: Parsing default configuration optifine/bettergrass.properties");
         } else {
            net.minecraft.src.a.fQ("BetterGrass: Parsing configuration optifine/bettergrass.properties");
         }

         net.optifine.util.af var5 = new net.optifine.util.af();
         var5.load(var3);
         dXS = a(var5, "grass", true);
         dXT = a(var5, "mycelium", true);
         dXU = a(var5, "podzol", true);
         dXV = a(var5, "grass.snow", true);
         dXW = a(var5, "mycelium.snow", true);
         dXX = a(var5, "podzol.snow", true);
         dXY = a(var5, "grass.multilayer", false);
         dXZ = a(var5, "texture.grass", "blocks/grass_top", var0);
         dYa = a(var5, "texture.grass_side", "blocks/grass_side", var0);
         dYb = a(var5, "texture.mycelium", "blocks/mycelium_top", var0);
         dYc = a(var5, "texture.podzol", "blocks/dirt_podzol_top", var0);
         dYd = a(var5, "texture.snow", "blocks/snow", var0);
      } catch (IOException var6) {
         net.minecraft.src.a.warn("Error reading: optifine/bettergrass.properties, " + var6.getClass().getName() + ": " + var6.getMessage());
      }
   }

   private static TextureAtlasSprite a(Properties var0, String var1, String var2, TextureMap var3) {
      String var4 = var0.getProperty(var1);
      if (var4 == null) {
         var4 = var2;
      }

      ResourceLocation var5 = new ResourceLocation("textures/" + var4 + ".png");
      if (!net.minecraft.src.a.F(var5)) {
         net.minecraft.src.a.warn("BetterGrass texture not found: " + var5);
         var4 = var2;
      }

      ResourceLocation var6 = new ResourceLocation(var4);
      return var3.n(var6);
   }

   public static List a(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, net.minecraft.util.ao var3, List var4) {
      if (var3 == net.minecraft.util.ao.dzH || var3 == net.minecraft.util.ao.dzG) {
         return var4;
      } else if (!dYj) {
         return var4;
      } else {
         Block var5 = var1.dg();
         return var5 instanceof BlockMycelium
            ? b(var0, var1, var2, var3, var4)
            : (var5 instanceof BlockDirt ? c(var0, var1, var2, var3, var4) : (var5 instanceof BlockGrass ? d(var0, var1, var2, var3, var4) : var4));
      }
   }

   private static List b(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, net.minecraft.util.ao var3, List var4) {
      Block var5 = var0.L(var2.arJ()).dg();
      boolean var6 = var5 == Blocks.cQb || var5 == Blocks.cPZ;
      if (net.minecraft.src.a.aoF()) {
         if (var6) {
            if (dXW && a(var2, var3, var0) == Blocks.cPZ) {
               return dYi.p(var3);
            }
         } else if (dXT && a(var2.arK(), var3, var0) == Blocks.cQO) {
            return dYg.p(var3);
         }
      } else if (var6) {
         if (dXW) {
            return dYi.p(var3);
         }
      } else if (dXT) {
         return dYg.p(var3);
      }

      return var4;
   }

   private static List c(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, net.minecraft.util.ao var3, List var4) {
      Block var5 = a(var2, net.minecraft.util.ao.dzH, var0);
      if (var1.b(BlockDirt.aXa) != BlockDirt$DirtType.aXe) {
         return var4;
      } else {
         boolean var6 = var5 == Blocks.cQb || var5 == Blocks.cPZ;
         if (net.minecraft.src.a.aoF()) {
            if (var6) {
               if (dXX && a(var2, var3, var0) == Blocks.cPZ) {
                  return dYi.p(var3);
               }
            } else if (dXU) {
               net.minecraft.util.b var7 = var2.arK().x(var3);
               IBlockState var8 = var0.L(var7);
               if (var8.dg() == Blocks.cOv && var8.b(BlockDirt.aXa) == BlockDirt$DirtType.aXe) {
                  return dYh.p(var3);
               }
            }
         } else if (var6) {
            if (dXX) {
               return dYi.p(var3);
            }
         } else if (dXU) {
            return dYh.p(var3);
         }

         return var4;
      }
   }

   private static List d(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, net.minecraft.util.ao var3, List var4) {
      Block var5 = var0.L(var2.arJ()).dg();
      boolean var6 = var5 == Blocks.cQb || var5 == Blocks.cPZ;
      if (net.minecraft.src.a.aoF()) {
         if (var6) {
            if (dXV && a(var2, var3, var0) == Blocks.cPZ) {
               return dYi.p(var3);
            }
         } else if (dXS && a(var2.arK(), var3, var0) == Blocks.cOu) {
            return dYf.p(var3);
         }
      } else if (var6) {
         if (dXV) {
            return dYi.p(var3);
         }
      } else if (dXS) {
         return dYf.p(var3);
      }

      return var4;
   }

   private static Block a(net.minecraft.util.b var0, net.minecraft.util.ao var1, net.minecraft.world.l var2) {
      net.minecraft.util.b var3 = var0.x(var1);
      return var2.L(var3).dg();
   }

   private static boolean a(Properties var0, String var1, boolean var2) {
      String var3 = var0.getProperty(var1);
      return var3 == null ? var2 : Boolean.parseBoolean(var3);
   }
}
