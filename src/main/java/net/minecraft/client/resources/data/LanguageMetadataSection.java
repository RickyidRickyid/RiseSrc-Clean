package net.minecraft.client.resources.data;

import java.util.Collection;
import net.minecraft.client.resources.Language;

public class LanguageMetadataSection implements IMetadataSection {
   private final Collection<Language> cig;

   public LanguageMetadataSection(Collection<Language> var1) {
      this.cig = var1;
   }

   public Collection<Language> QQ() {
      return this.cig;
   }
}
