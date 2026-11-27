package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSlime;

public class aw extends h {
   public aw() {
      super(net.minecraft.entity.monster.ai.class, "slime", 0.25F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.an(16);
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.an var3)) {
         return null;
      } else {
         return var2.equals("body")
            ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evu, 0)
            : (
               var2.equals("left_eye")
                  ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evu, 1)
                  : (
                     var2.equals("right_eye")
                        ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evu, 2)
                        : (var2.equals("mouth") ? (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evu, 3) : null)
                  )
            );
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"body", "left_eye", "right_eye", "mouth"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      return new RenderSlime(var3, var1, var2);
   }
}
