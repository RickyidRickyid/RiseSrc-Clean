package net.minecraft.client.resources;

import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import net.optifine.reflect.l;

public class DefaultResourcePack implements IResourcePack {
   public static final Set<String> cgf = ImmutableSet.of("minecraft", "realms");
   private final Map<String, File> cgg;

   public DefaultResourcePack(Map<String, File> var1) {
      this.cgg = var1;
   }

   @Override
   public InputStream r(ResourceLocation var1) {
      InputStream var2 = this.u(var1);
      if (var2 != null) {
         return var2;
      } else {
         InputStream var3 = this.t(var1);
         if (var3 != null) {
            return var3;
         } else {
            throw new FileNotFoundException(var1.aum());
         }
      }
   }

   public InputStream t(ResourceLocation var1) {
      File var2 = this.cgg.get(var1.toString());
      return var2 != null && var2.isFile() ? new FileInputStream(var2) : null;
   }

   private InputStream u(ResourceLocation var1) {
      String var2 = "/assets/" + var1.aun() + "/" + var1.aum();
      InputStream var3 = l.iz(var2);
      return var3 != null ? var3 : DefaultResourcePack.class.getResourceAsStream(var2);
   }

   @Override
   public boolean s(ResourceLocation var1) {
      return this.u(var1) != null || this.cgg.containsKey(var1.toString());
   }

   @Override
   public Set<String> PT() {
      return cgf;
   }

   @Override
   public <T extends IMetadataSection> T a(IMetadataSerializer var1, String var2) {
      try {
         FileInputStream var3 = new FileInputStream(this.cgg.get("pack.mcmeta"));
         return AbstractResourcePack.a(var1, var3, var2);
      } catch (RuntimeException var4) {
         return null;
      } catch (FileNotFoundException var5) {
         return null;
      }
   }

   @Override
   public BufferedImage PQ() {
      return TextureUtil.d(DefaultResourcePack.class.getResourceAsStream("/" + new ResourceLocation("pack.png").aum()));
   }

   @Override
   public String PR() {
      return "Default";
   }
}
