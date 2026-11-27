package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.crash.i;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.cl;
import net.optifine.ac;
import net.optifine.aq;
import net.optifine.bd;
import net.optifine.shaders.ak;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureManager implements ITickable, IResourceManagerReloadListener {
   private static final Logger ccU = LogManager.getLogger();
   private final Map<ResourceLocation, ITextureObject> ccV = Maps.newHashMap();
   private final List<ITickable> ccW = Lists.newArrayList();
   public final Map<String, Integer> ccX = Maps.newHashMap();
   private final IResourceManager ccY;

   public TextureManager(IResourceManager var1) {
      this.ccY = var1;
   }

   public void a(ResourceLocation var1) {
      if (a.apg()) {
         var1 = bd.I(var1);
      }

      if (a.apQ()) {
         var1 = ac.I(var1);
      }

      Object var2 = this.ccV.get(var1);
      if (aq.bd()) {
         var2 = aq.a((ITextureObject)var2, this.ccV);
      }

      if (var2 == null) {
         var2 = new SimpleTexture(var1);
         this.a(var1, (ITextureObject)var2);
      }

      if (a.aps()) {
         ak.b((ITextureObject)var2);
      } else {
         TextureUtil.ap(((ITextureObject)var2).LX());
      }
   }

   public void dz(int var1) {
      TextureUtil.ap(var1);
   }

   public boolean a(ResourceLocation var1, ITickableTextureObject var2) {
      if (this.a(var1, (ITextureObject)var2)) {
         this.ccW.add(var2);
         return true;
      } else {
         return false;
      }
   }

   public boolean a(ResourceLocation var1, ITextureObject var2) {
      boolean var3 = true;

      try {
         ((ITextureObject)var2).b(this.ccY);
      } catch (IOException var8) {
         ccU.warn("Failed to load texture: " + var1, (Throwable)var8);
         var2 = TextureUtil.cdA;
         this.ccV.put(var1, (ITextureObject)var2);
         var3 = false;
      } catch (Throwable var9) {
         net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var9, "Registering texture");
         i var7 = var6.eb("Resource location being registered");
         var7.b("Resource location", var1);
         var7.a("Texture object class", () -> var2.getClass().getName());
         throw new cl(var6);
      }

      this.ccV.put(var1, (ITextureObject)var2);
      return var3;
   }

   public ITextureObject k(ResourceLocation var1) {
      return this.ccV.get(var1);
   }

   public ResourceLocation a(String var1, DynamicTexture var2) {
      if (var1.equals("logo")) {
         var2 = a.a(var2);
      }

      Integer var3 = this.ccX.get(var1);
      if (var3 == null) {
         var3 = 1;
      } else {
         var3 = var3 + 1;
      }

      this.ccX.put(var1, var3);
      ResourceLocation var4 = new ResourceLocation(String.format("dynamic/%s_%d", var1, var3));
      this.a(var4, var2);
      return var4;
   }

   @Override
   public void tick() {
      for (ITickable var2 : this.ccW) {
         var2.tick();
      }
   }

   public void l(ResourceLocation var1) {
      ITextureObject var2 = this.k(var1);
      if (var2 != null) {
         this.ccV.remove(var1);
         TextureUtil.cO(var2.LX());
      }
   }

   @Override
   public void a(IResourceManager var1) {
      a.fQ("*** Reloading textures ***");
      a.co("Resource packs: " + a.aoB());
      Iterator var2 = this.ccV.keySet().iterator();

      while (var2.hasNext()) {
         ResourceLocation var3 = (ResourceLocation)var2.next();
         String var4 = var3.aum();
         if (var4.startsWith("mcpatcher/") || var4.startsWith("optifine/") || aq.K(var3)) {
            ITextureObject var5 = this.ccV.get(var3);
            if (var5 instanceof AbstractTexture var6) {
               var6.Ov();
            }

            var2.remove();
         }
      }

      aq.jR();

      for (Object var8 : new HashSet<>(this.ccV.entrySet())) {
         Entry var9 = (Entry)var8;
         this.a((ResourceLocation)var9.getKey(), (ITextureObject)var9.getValue());
      }
   }

   public void Pd() {
      for (Object var2 : new HashSet<>(this.ccV.entrySet())) {
         Entry var3 = (Entry)var2;
         ResourceLocation var4 = (ResourceLocation)var3.getKey();
         ITextureObject var5 = (ITextureObject)var3.getValue();
         if (var5 instanceof LayeredColorMaskTexture) {
            this.a(var4, var5);
         }
      }
   }
}
