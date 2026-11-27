package net.minecraft.client.resources;

import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SimpleReloadableResourceManager implements IReloadableResourceManager {
   private static final Logger cho = LogManager.getLogger();
   private static final Joiner chp = Joiner.on(", ");
   private final Map<String, FallbackResourceManager> chq = Maps.newHashMap();
   private final List<IResourceManagerReloadListener> chr = Lists.newArrayList();
   private final Set<String> chs = Sets.newLinkedHashSet();
   private final IMetadataSerializer cht;

   public SimpleReloadableResourceManager(IMetadataSerializer var1) {
      this.cht = var1;
   }

   public void b(IResourcePack var1) {
      for (String var3 : var1.PT()) {
         this.chs.add(var3);
         FallbackResourceManager var4 = this.chq.get(var3);
         if (var4 == null) {
            var4 = new FallbackResourceManager(this.cht);
            this.chq.put(var3, var4);
         }

         var4.a(var1);
      }
   }

   @Override
   public Set<String> PT() {
      return this.chs;
   }

   @Override
   public IResource v(ResourceLocation var1) {
      IResourceManager var2 = this.chq.get(var1.aun());
      if (var2 != null) {
         return var2.v(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   @Override
   public List<IResource> w(ResourceLocation var1) {
      IResourceManager var2 = this.chq.get(var1.aun());
      if (var2 != null) {
         return var2.w(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   private void QF() {
      this.chq.clear();
      this.chs.clear();
   }

   @Override
   public void v(List<IResourcePack> var1) {
      this.QF();
      cho.info("Reloading ResourceManager: " + chp.join(Iterables.transform(var1, new SimpleReloadableResourceManager$1(this))));

      for (IResourcePack var3 : var1) {
         this.b(var3);
      }

      this.QG();
   }

   @Override
   public void a(IResourceManagerReloadListener var1) {
      this.chr.add(var1);
      var1.a(this);
   }

   private void QG() {
      for (IResourceManagerReloadListener var2 : this.chr) {
         var2.a(this);
      }
   }
}
