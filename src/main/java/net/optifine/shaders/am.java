package net.optifine.shaders;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import org.apache.commons.io.IOUtils;

public class am extends AbstractTexture {
   private final String eIS;
   private static final IMetadataSerializer eIT = aHZ();

   public am(String var1) {
      this.eIS = var1;
   }

   @Override
   public void b(IResourceManager var1) {
      this.Ov();
      InputStream var2 = ah.iY(this.eIS);
      if (var2 == null) {
         throw new FileNotFoundException("Shader texture not found: " + this.eIS);
      } else {
         try {
            BufferedImage var3 = TextureUtil.d(var2);
            TextureMetadataSection var4 = this.aHY();
            TextureUtil.a(this.LX(), var3, var4.QT(), var4.QU());
         } finally {
            IOUtils.closeQuietly(var2);
         }
      }
   }

   private TextureMetadataSection aHY() {
      String var1 = this.eIS + ".mcmeta";
      String var2 = "texture";
      InputStream var3 = ah.iY(var1);
      if (var3 != null) {
         IMetadataSerializer var4 = eIT;
         BufferedReader var5 = new BufferedReader(new InputStreamReader(var3));

         TextureMetadataSection var9;
         try {
            JsonObject var7 = new JsonParser().parse(var5).getAsJsonObject();
            TextureMetadataSection var15 = var4.a("texture", var7);
            if (var15 != null) {
               return var15;
            }

            var9 = new TextureMetadataSection(false, false, new ArrayList<>());
         } catch (RuntimeException var13) {
            w.iJ("Error reading metadata: " + var1);
            w.iJ(var13.getClass().getName() + ": " + var13.getMessage());
            return new TextureMetadataSection(false, false, new ArrayList<>());
         } finally {
            IOUtils.closeQuietly(var5);
            IOUtils.closeQuietly(var3);
         }

         return var9;
      } else {
         return new TextureMetadataSection(false, false, new ArrayList<>());
      }
   }

   private static IMetadataSerializer aHZ() {
      IMetadataSerializer var0 = new IMetadataSerializer();
      var0.a(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
      var0.a(new FontMetadataSectionSerializer(), FontMetadataSection.class);
      var0.a(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
      var0.a(new PackMetadataSectionSerializer(), PackMetadataSection.class);
      var0.a(new LanguageMetadataSectionSerializer(), LanguageMetadataSection.class);
      return var0;
   }
}
