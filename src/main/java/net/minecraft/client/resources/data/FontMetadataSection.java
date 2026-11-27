package net.minecraft.client.resources.data;

public class FontMetadataSection implements IMetadataSection {
   private final float[] chZ;
   private final float[] cia;
   private final float[] cib;

   public FontMetadataSection(float[] var1, float[] var2, float[] var3) {
      this.chZ = var1;
      this.cia = var2;
      this.cib = var3;
   }
}
