package net.minecraft.client.resources.data;

import net.minecraft.util.ba;

public class PackMetadataSection implements IMetadataSection {
   private final ba cih;
   private final int cii;

   public PackMetadataSection(ba var1, int var2) {
      this.cih = var1;
      this.cii = var2;
   }

   public ba QR() {
      return this.cih;
   }

   public int QS() {
      return this.cii;
   }
}
