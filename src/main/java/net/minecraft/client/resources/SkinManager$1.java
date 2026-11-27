package net.minecraft.client.resources;

import com.google.common.cache.CacheLoader;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;
import net.minecraft.client.d;

class SkinManager$1 extends CacheLoader<GameProfile, Map<Type, MinecraftProfileTexture>> {
   SkinManager$1(SkinManager var1) {
   }

   public Map<Type, MinecraftProfileTexture> d(GameProfile var1) {
      return d.BL().Cm().getTextures(var1, false);
   }
}
