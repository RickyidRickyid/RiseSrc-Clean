package net.minecraft.util;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

public class ResourceLocation {
   protected final String dDa;
   protected final String dDb;

   public ResourceLocation(int var1, String... var2) {
      this.dDa = StringUtils.isEmpty(var2[0]) ? "minecraft" : var2[0].toLowerCase();
      this.dDb = var2[1];
      Validate.notNull(this.dDb);
   }

   public ResourceLocation(String var1) {
      this(0, gm(var1));
   }

   public ResourceLocation(String var1, String var2) {
      this(0, var1, var2);
   }

   protected static String[] gm(String var0) {
      String[] var1 = new String[]{null, var0};
      int var2 = var0.indexOf(58);
      if (var2 >= 0) {
         var1[1] = var0.substring(var2 + 1);
         if (var2 > 1) {
            var1[0] = var0.substring(0, var2);
         }
      }

      return var1;
   }

   public String aum() {
      return this.dDb;
   }

   public String aun() {
      return this.dDa;
   }

   @Override
   public String toString() {
      return this.dDa + ":" + this.dDb;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof ResourceLocation var2) ? false : this.dDa.equals(var2.dDa) && this.dDb.equals(var2.dDb);
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.dDa.hashCode() + this.dDb.hashCode();
   }
}
