package net.minecraft.client.resources;

import com.google.common.base.Charsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class AbstractResourcePack implements IResourcePack {
   private static final Logger cgb = LogManager.getLogger();
   public final File cgc;

   public AbstractResourcePack(File var1) {
      this.cgc = var1;
   }

   private static String q(ResourceLocation var0) {
      return String.format("%s/%s/%s", "assets", var0.aun(), var0.aum());
   }

   protected static String a(File var0, File var1) {
      return var0.toURI().relativize(var1.toURI()).getPath();
   }

   @Override
   public InputStream r(ResourceLocation var1) {
      return this.dx(q(var1));
   }

   @Override
   public boolean s(ResourceLocation var1) {
      return this.dy(q(var1));
   }

   protected abstract InputStream dx(String var1);

   protected abstract boolean dy(String var1);

   protected void dz(String var1) {
      cgb.warn("ResourcePack: ignored non-lowercase namespace: {} in {}", var1, this.cgc);
   }

   @Override
   public <T extends IMetadataSection> T a(IMetadataSerializer var1, String var2) {
      return a(var1, this.dx("pack.mcmeta"), var2);
   }

   static <T extends IMetadataSection> T a(IMetadataSerializer var0, InputStream var1, String var2) {
      Object var3 = null;
      BufferedReader var4 = null;

      try {
         var4 = new BufferedReader(new InputStreamReader(var1, Charsets.UTF_8));
         var3 = new JsonParser().parse(var4).getAsJsonObject();
      } catch (RuntimeException var9) {
         throw new JsonParseException(var9);
      } finally {
         IOUtils.closeQuietly(var4);
      }

      return var0.a(var2, (JsonObject)var3);
   }

   @Override
   public BufferedImage PQ() {
      return TextureUtil.d(this.dx("pack.png"));
   }

   @Override
   public String PR() {
      return this.cgc.getName();
   }
}
