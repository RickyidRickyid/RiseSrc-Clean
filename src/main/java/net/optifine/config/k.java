package net.optifine.config;

import net.minecraft.block.state.BlockStateBase;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class k {
   public static boolean a(BlockStateBase var0, j[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            j var3 = var1[var2];
            if (var3.b(var0)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(int var0, int var1, j[] var2) {
      if (var2 == null) {
         return true;
      } else {
         for (int var3 = 0; var3 < var2.length; var3++) {
            j var4 = var2[var3];
            if (var4.bJ(var0, var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(int var0, j[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            j var3 = var1[var2];
            if (var3.AI() == var0) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean e(int var0, int[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var1[var2] == var0) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(TextureAtlasSprite var0, TextureAtlasSprite[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var1[var2] == var0) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(net.minecraft.world.biome.j var0, net.minecraft.world.biome.j[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var1[var2] == var0) {
               return true;
            }
         }

         return false;
      }
   }
}
