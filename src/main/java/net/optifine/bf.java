package net.optifine;

import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.util.ResourceLocation;

public class bf {
   public String gK = null;
   public String cdg = null;
   public ResourceLocation[] ehq = null;
   public bg[] ehr = null;

   public bf(String var1, ResourceLocation[] var2) {
      net.optifine.config.a var3 = new net.optifine.config.a("RandomEntities");
      this.gK = var3.gS(var1);
      this.cdg = var3.gT(var1);
      this.ehq = var2;
   }

   public bf(Properties var1, String var2, ResourceLocation var3) {
      net.optifine.config.a var4 = new net.optifine.config.a("RandomEntities");
      this.gK = var4.gS(var2);
      this.cdg = var4.gT(var2);
      this.ehr = this.a(var1, var2, var3, var4);
   }

   public ResourceLocation a(ResourceLocation var1, at var2) {
      if (this.ehr != null) {
         for (int var3 = 0; var3 < this.ehr.length; var3++) {
            bg var4 = this.ehr[var3];
            if (var4.a(var2)) {
               return var4.c(var1, var2.getId());
            }
         }
      }

      if (this.ehq != null) {
         int var5 = var2.getId();
         int var6 = var5 % this.ehq.length;
         return this.ehq[var6];
      } else {
         return var1;
      }
   }

   private bg[] a(Properties var1, String var2, ResourceLocation var3, net.optifine.config.a var4) {
      ArrayList var5 = new ArrayList();
      int var6 = var1.size();

      for (int var7 = 0; var7 < var6; var7++) {
         int var8 = var7 + 1;
         String var9 = var1.getProperty("textures." + var8);
         if (var9 == null) {
            var9 = var1.getProperty("skins." + var8);
         }

         if (var9 != null) {
            bg var10 = new bg(var1, var2, var3, var8, var9, var4);
            if (var10.ha(var2)) {
               var5.add(var10);
            }
         }
      }

      return var5.toArray(new bg[var5.size()]);
   }

   public boolean ha(String var1) {
      if (this.ehq == null && this.ehr == null) {
         net.minecraft.src.a.warn("No skins specified: " + var1);
         return false;
      } else {
         if (this.ehr != null) {
            for (int var2 = 0; var2 < this.ehr.length; var2++) {
               bg var3 = this.ehr[var2];
               if (!var3.ha(var1)) {
                  return false;
               }
            }
         }

         if (this.ehq != null) {
            for (int var4 = 0; var4 < this.ehq.length; var4++) {
               ResourceLocation var5 = this.ehq[var4];
               if (!net.minecraft.src.a.F(var5)) {
                  net.minecraft.src.a.warn("Texture not found: " + var5.aum());
                  return false;
               }
            }
         }

         return true;
      }
   }

   public boolean aCv() {
      return this.ehr == null && this.ehq == null;
   }
}
