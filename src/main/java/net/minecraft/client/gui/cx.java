package net.minecraft.client.gui;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class cx {
   static final ResourceLocation bxu = new ResourceLocation("textures/map/map_icons.png");
   final TextureManager bxv;
   private final Map<String, cy> bxw = Maps.newHashMap();

   public cx(TextureManager var1) {
      this.bxv = var1;
   }

   public void a(net.minecraft.world.storage.f var1) {
      this.b(var1).Hb();
   }

   public void a(net.minecraft.world.storage.f var1, boolean var2) {
      this.b(var1).aj(var2);
   }

   private cy b(net.minecraft.world.storage.f var1) {
      cy var2 = this.bxw.get(var1.dHj);
      if (var2 == null) {
         var2 = new cy(this, var1);
         this.bxw.put(var1.dHj, var2);
      }

      return var2;
   }

   public void Ha() {
      for (cy var2 : this.bxw.values()) {
         this.bxv.l(var2.bxz);
      }

      this.bxw.clear();
   }
}
