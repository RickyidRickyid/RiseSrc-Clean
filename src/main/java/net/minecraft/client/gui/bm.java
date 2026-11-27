package net.minecraft.client.gui;

import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry;

public class bm extends bn {
   public bm(net.minecraft.client.d var1, int var2, int var3, List<ResourcePackListEntry> var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   protected String Gm() {
      return I18n.b("resourcePack.available.title");
   }
}
