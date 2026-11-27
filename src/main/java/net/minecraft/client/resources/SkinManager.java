package net.minecraft.client.resources;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import hackclient.rise.aeh;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class SkinManager implements aeh {
   private static final ExecutorService chC = new ThreadPoolExecutor(0, 2, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue<>());
   private final TextureManager chD;
   private final File chE;
   final MinecraftSessionService chF;
   private final LoadingCache<GameProfile, Map<Type, MinecraftProfileTexture>> chG;

   public SkinManager(TextureManager var1, File var2, MinecraftSessionService var3) {
      this.chD = var1;
      this.chE = var2;
      this.chF = var3;
      this.chG = CacheBuilder.newBuilder().expireAfterAccess(15L, TimeUnit.SECONDS).build(new SkinManager$1(this));
   }

   public ResourceLocation a(MinecraftProfileTexture var1, Type var2) {
      return this.a(var1, var2, null);
   }

   public ResourceLocation a(MinecraftProfileTexture var1, Type var2, SkinManager$SkinAvailableCallback var3) {
      ResourceLocation var4 = new ResourceLocation("skins/" + var1.getHash());
      ITextureObject var5 = this.chD.k(var4);
      if (var5 != null) {
         if (var3 != null) {
            var3.a(var2, var4, var1);
         }
      } else {
         File var6 = new File(this.chE, var1.getHash().length() > 2 ? var1.getHash().substring(0, 2) : "xx");
         File var7 = new File(var6, var1.getHash());
         ImageBufferDownload var8 = var2 == Type.SKIN ? new ImageBufferDownload() : null;
         ThreadDownloadImageData var9 = new ThreadDownloadImageData(
            var7, var1.getUrl(), DefaultPlayerSkin.PS(), new SkinManager$2(this, var8, var3, var2, var4, var1)
         );
         this.chD.a(var4, var9);
      }

      return var4;
   }

   public void a(GameProfile var1, SkinManager$SkinAvailableCallback var2, boolean var3) {
      chC.submit(new SkinManager$3(this, var1, var3, var2));
   }

   public Map<Type, MinecraftProfileTexture> c(GameProfile var1) {
      return (Map<Type, MinecraftProfileTexture>)this.chG.getUnchecked(var1);
   }
}
