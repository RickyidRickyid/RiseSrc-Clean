package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public abstract class PositionedSound implements ISound {
   protected final ResourceLocation blY;
   protected float aWm = 1.0F;
   protected float ha = 1.0F;
   protected float blZ;
   protected float bma;
   protected float bmb;
   protected boolean bmc = false;
   protected int bmd = 0;
   protected ISound$AttenuationType bme = ISound$AttenuationType.blC;

   protected PositionedSound(ResourceLocation var1) {
      this.blY = var1;
   }

   @Override
   public ResourceLocation CO() {
      return this.blY;
   }

   @Override
   public boolean CP() {
      return this.bmc;
   }

   @Override
   public int CQ() {
      return this.bmd;
   }

   @Override
   public float getVolume() {
      return this.aWm;
   }

   @Override
   public float getPitch() {
      return this.ha;
   }

   @Override
   public float CR() {
      return this.blZ;
   }

   @Override
   public float CS() {
      return this.bma;
   }

   @Override
   public float CT() {
      return this.bmb;
   }

   @Override
   public ISound$AttenuationType CU() {
      return this.bme;
   }
}
