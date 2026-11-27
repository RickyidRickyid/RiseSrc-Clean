package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.RenderManager;

public class i extends l {
   public i() {
      super(net.minecraft.entity.item.a.class, "armor_stand", 0.0F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.a();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.a var3)) {
         return null;
      } else {
         return var2.equals("right")
            ? var3.bBF
            : (var2.equals("left") ? var3.bBG : (var2.equals("waist") ? var3.bBH : (var2.equals("base") ? var3.bBI : super.a(var3, var2))));
      }
   }

   @Override
   public String[] aDa() {
      String[] var1 = super.aDa();
      return (String[])net.minecraft.src.a.a((Object[])var1, (Object[])(new String[]{"right", "left", "waist", "base"}));
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      ArmorStandRenderer var4 = new ArmorStandRenderer(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
