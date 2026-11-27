package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public class SoundPoolEntry {
   private final ResourceLocation bnk;
   private final boolean bnl;
   private double aL;
   private double bnm;

   public SoundPoolEntry(ResourceLocation var1, double var2, double var4, boolean var6) {
      this.bnk = var1;
      this.aL = var2;
      this.bnm = var4;
      this.bnl = var6;
   }

   public SoundPoolEntry(SoundPoolEntry var1) {
      this.bnk = var1.bnk;
      this.aL = var1.aL;
      this.bnm = var1.bnm;
      this.bnl = var1.bnl;
   }

   public ResourceLocation DG() {
      return this.bnk;
   }

   public double ax() {
      return this.aL;
   }

   public void ak(double var1) {
      this.aL = var1;
   }

   public double DH() {
      return this.bnm;
   }

   public void al(double var1) {
      this.bnm = var1;
   }

   public boolean DI() {
      return this.bnl;
   }
}
