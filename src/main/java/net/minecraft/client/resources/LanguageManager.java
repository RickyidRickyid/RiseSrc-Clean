package net.minecraft.client.resources;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.util.cs;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LanguageManager implements IResourceManagerReloadListener {
   private static final Logger cgw = LogManager.getLogger();
   private final IMetadataSerializer cgx;
   private String cgy;
   protected static final Locale cgz = new Locale();
   private final Map<String, Language> cgA = Maps.newHashMap();

   public LanguageManager(IMetadataSerializer var1, String var2) {
      this.cgx = var1;
      this.cgy = var2;
      I18n.a(cgz);
   }

   public void w(List<IResourcePack> var1) {
      this.cgA.clear();

      for (IResourcePack var3 : var1) {
         try {
            LanguageMetadataSection var4 = var3.a(this.cgx, "language");
            if (var4 != null) {
               for (Language var6 : var4.QQ()) {
                  if (!this.cgA.containsKey(var6.PZ())) {
                     this.cgA.put(var6.PZ(), var6);
                  }
               }
            }
         } catch (RuntimeException var7) {
            cgw.warn("Unable to parse metadata section of resourcepack: " + var3.PR(), (Throwable)var7);
         } catch (IOException var8) {
            cgw.warn("Unable to parse metadata section of resourcepack: " + var3.PR(), (Throwable)var8);
         }
      }
   }

   @Override
   public void a(IResourceManager var1) {
      ArrayList var2 = Lists.newArrayList(new String[]{"en_US"});
      if (!"en_US".equals(this.cgy)) {
         var2.add(this.cgy);
      }

      cgz.a(var1, var2);
      cs.s(cgz.cgD);
   }

   public boolean Qb() {
      return cgz.Bk();
   }

   public boolean Qc() {
      return this.Qd() != null && this.Qd().Qa();
   }

   public void b(Language var1) {
      this.cgy = var1.PZ();
   }

   public Language Qd() {
      return this.cgA.containsKey(this.cgy) ? this.cgA.get(this.cgy) : this.cgA.get("en_US");
   }

   public SortedSet<Language> Qe() {
      return Sets.newTreeSet(this.cgA.values());
   }
}
