package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public class PositionedSoundRecord extends PositionedSound {
   public static PositionedSoundRecord a(ResourceLocation var0, float var1) {
      return new PositionedSoundRecord(var0, 0.25F, var1, false, 0, ISound$AttenuationType.blB, 0.0F, 0.0F, 0.0F);
   }

   public static PositionedSoundRecord c(ResourceLocation var0) {
      return new PositionedSoundRecord(var0, 1.0F, 1.0F, false, 0, ISound$AttenuationType.blB, 0.0F, 0.0F, 0.0F);
   }

   public static PositionedSoundRecord a(ResourceLocation var0, float var1, float var2, float var3) {
      return new PositionedSoundRecord(var0, 4.0F, 1.0F, false, 0, ISound$AttenuationType.blC, var1, var2, var3);
   }

   public PositionedSoundRecord(ResourceLocation var1, float var2, float var3, float var4, float var5, float var6) {
      this(var1, var2, var3, false, 0, ISound$AttenuationType.blC, var4, var5, var6);
   }

   public PositionedSoundRecord(ResourceLocation var1, float var2, float var3) {
      this(var1, var2, var3, false, 0, ISound$AttenuationType.blB, 0.0F, 0.0F, 0.0F);
   }

   private PositionedSoundRecord(
      ResourceLocation var1, float var2, float var3, boolean var4, int var5, ISound$AttenuationType var6, float var7, float var8, float var9
   ) {
      super(var1);
      this.aWm = var2;
      this.ha = var3;
      this.blZ = var7;
      this.bma = var8;
      this.bmb = var9;
      this.bmc = var4;
      this.bmd = var5;
      this.bme = var6;
   }
}
