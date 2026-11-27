package net.minecraft.client.resources;

import java.util.List;
import net.minecraft.client.gui.cv;

class ResourcePackListEntry$1 implements cv {
   ResourcePackListEntry$1(ResourcePackListEntry var1) {
      this.cgN = var1;
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      List var3 = this.cgN.cgM.b(this.cgN);
      this.cgN.cgL.a(this.cgN.cgM);
      if (var1) {
         var3.remove(this.cgN);
         this.cgN.cgM.Gy().add(0, this.cgN);
      }
   }
}
