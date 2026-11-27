package net.optifine.entity.model;

import net.minecraft.util.ResourceLocation;

public class d {
   private String gK = null;
   private String cdg = null;
   private ResourceLocation bFy = null;
   private f[] ejw = null;
   private float bXK = 0.0F;

   public d(String var1, String var2, ResourceLocation var3, f[] var4, float var5) {
      this.gK = var1;
      this.cdg = var2;
      this.bFy = var3;
      this.ejw = var4;
      this.bXK = var5;
   }

   public String getName() {
      return this.gK;
   }

   public String Ph() {
      return this.cdg;
   }

   public ResourceLocation HS() {
      return this.bFy;
   }

   public f[] aCR() {
      return this.ejw;
   }

   public float aCS() {
      return this.bXK;
   }
}
