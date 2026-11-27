package net.minecraft.client.resources;

import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FallbackResourceManager implements IResourceManager {
   static final Logger cgh = LogManager.getLogger();
   protected final List<IResourcePack> cgi = Lists.newArrayList();
   private final IMetadataSerializer cgj;

   public FallbackResourceManager(IMetadataSerializer var1) {
      this.cgj = var1;
   }

   public void a(IResourcePack var1) {
      this.cgi.add(var1);
   }

   @Override
   public Set<String> PT() {
      return null;
   }

   @Override
   public IResource v(ResourceLocation var1) {
      IResourcePack var2 = null;
      ResourceLocation var3 = x(var1);

      for (int var4 = this.cgi.size() - 1; var4 >= 0; var4--) {
         IResourcePack var5 = this.cgi.get(var4);
         if (var2 == null && var5.s(var3)) {
            var2 = var5;
         }

         if (var5.s(var1)) {
            InputStream var6 = null;
            if (var2 != null) {
               var6 = this.a(var3, var2);
            }

            return new SimpleResource(var5.PR(), var1, this.a(var1, var5), var6, this.cgj);
         }
      }

      throw new FileNotFoundException(var1.toString());
   }

   protected InputStream a(ResourceLocation var1, IResourcePack var2) {
      InputStream var3 = var2.r(var1);
      return (InputStream)(cgh.isDebugEnabled() ? new FallbackResourceManager$InputStreamLeakedResourceLogger(var3, var1, var2.PR()) : var3);
   }

   @Override
   public List<IResource> w(ResourceLocation var1) {
      ArrayList var2 = Lists.newArrayList();
      ResourceLocation var3 = x(var1);

      for (IResourcePack var5 : this.cgi) {
         if (var5.s(var1)) {
            InputStream var6 = var5.s(var3) ? this.a(var3, var5) : null;
            var2.add(new SimpleResource(var5.PR(), var1, this.a(var1, var5), var6, this.cgj));
         }
      }

      if (var2.isEmpty()) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   static ResourceLocation x(ResourceLocation var0) {
      return new ResourceLocation(var0.aun(), var0.aum() + ".mcmeta");
   }
}
