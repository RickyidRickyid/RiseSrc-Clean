package net.minecraft.util;

import net.minecraft.entity.EntityLivingBase;

public class aa {
   private final ad dyc;
   private final int dyd;
   private final float dye;
   private final float dyf;
   private final String dyg;
   private final float dyh;

   public aa(ad var1, int var2, float var3, float var4, String var5, float var6) {
      this.dyc = var1;
      this.dyd = var2;
      this.dye = var4;
      this.dyf = var3;
      this.dyg = var5;
      this.dyh = var6;
   }

   public ad asu() {
      return this.dyc;
   }

   public float asv() {
      return this.dye;
   }

   public boolean asw() {
      return this.dyc.dl() instanceof EntityLivingBase;
   }

   public String asx() {
      return this.dyg;
   }

   public ba asy() {
      return this.asu().dl() == null ? null : this.asu().dl().yJ();
   }

   public float asz() {
      return this.dyc == ad.dyA ? Float.MAX_VALUE : this.dyh;
   }
}
