package net.minecraft.client.resources.data;

import java.util.Collections;
import java.util.List;

public class TextureMetadataSection implements IMetadataSection {
   private final boolean cij;
   private final boolean cik;
   private final List<Integer> cil;

   public TextureMetadataSection(boolean var1, boolean var2, List<Integer> var3) {
      this.cij = var1;
      this.cik = var2;
      this.cil = var3;
   }

   public boolean QT() {
      return this.cij;
   }

   public boolean QU() {
      return this.cik;
   }

   public List<Integer> QV() {
      return Collections.unmodifiableList(this.cil);
   }
}
