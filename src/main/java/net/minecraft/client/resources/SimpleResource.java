package net.minecraft.client.resources;

import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class SimpleResource implements IResource {
   private final Map<String, IMetadataSection> chu = Maps.newHashMap();
   private final String chv;
   private final ResourceLocation chw;
   private final InputStream chx;
   private final InputStream chy;
   private final IMetadataSerializer chz;
   private boolean chA;
   private JsonObject chB;

   public SimpleResource(String var1, ResourceLocation var2, InputStream var3, InputStream var4, IMetadataSerializer var5) {
      this.chv = var1;
      this.chw = var2;
      this.chx = var3;
      this.chy = var4;
      this.chz = var5;
   }

   @Override
   public ResourceLocation PW() {
      return this.chw;
   }

   @Override
   public InputStream getInputStream() {
      return this.chx;
   }

   @Override
   public boolean PX() {
      return this.chy != null;
   }

   @Override
   public <T extends IMetadataSection> T dA(String var1) {
      if (!this.PX()) {
         return null;
      } else {
         if (this.chB == null && !this.chA) {
            this.chA = true;
            BufferedReader var2 = null;

            try {
               var2 = new BufferedReader(new InputStreamReader(this.chy));
               this.chB = new JsonParser().parse(var2).getAsJsonObject();
            } finally {
               IOUtils.closeQuietly(var2);
            }
         }

         IMetadataSection var6 = this.chu.get(var1);
         if (var6 == null) {
            var6 = this.chz.a(var1, this.chB);
         }

         return (T)var6;
      }
   }

   @Override
   public String PY() {
      return this.chv;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SimpleResource var2)) {
         return false;
      } else {
         if (this.chw != null) {
            if (!this.chw.equals(var2.chw)) {
               return false;
            }
         } else if (var2.chw != null) {
            return false;
         }

         return this.chv != null ? this.chv.equals(var2.chv) : var2.chv == null;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.chv != null ? this.chv.hashCode() : 0;
      return 31 * var1 + (this.chw != null ? this.chw.hashCode() : 0);
   }
}
