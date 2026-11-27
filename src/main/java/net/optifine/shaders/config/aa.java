package net.optifine.shaders.config;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class aa {
   private String gK = null;
   private final Map<String, String> eLs = new LinkedHashMap<>();
   private final Set<String> eLt = new LinkedHashSet<>();

   public aa(String var1) {
      this.gK = var1;
   }

   public String getName() {
      return this.gK;
   }

   public void ar(String var1, String var2) {
      this.eLs.put(var1, var2);
   }

   public void a(aa var1) {
      if (var1 != null) {
         this.eLs.putAll(var1.eLs);
      }
   }

   public void c(o[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         o var3 = var1[var2];
         String var4 = var3.getName();
         String var5 = this.eLs.get(var4);
         if (var5 != null) {
            var3.js(var5);
         }
      }
   }

   public String[] aJc() {
      Set var1 = this.eLs.keySet();
      return var1.toArray(new String[var1.size()]);
   }

   public String jN(String var1) {
      return this.eLs.get(var1);
   }

   public void jO(String var1) {
      this.eLt.add(var1);
   }

   public void jP(String var1) {
      this.eLt.remove(var1);
   }

   public Collection<String> aJd() {
      return new LinkedHashSet<>(this.eLt);
   }

   public void j(Collection<String> var1) {
      this.eLt.addAll(var1);
   }

   public boolean jQ(String var1) {
      return this.eLt.contains(var1);
   }
}
