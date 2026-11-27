package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderEndermite;
import net.minecraft.client.renderer.entity.RenderManager;

public class z extends h {
   public z() {
      super(net.minecraft.entity.monster.j.class, "endermite", 0.3F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.q();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.q var3)) {
         return null;
      } else {
         String var4 = "body";
         if (var2.startsWith("body")) {
            net.minecraft.client.model.ag[] var5 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euW);
            if (var5 == null) {
               return null;
            } else {
               String var6 = var2.substring("body".length());
               int var7 = net.minecraft.src.a.x(var6, -1);
               var7--;
               return var7 >= 0 && var7 < var5.length ? var5[var7] : null;
            }
         } else {
            return null;
         }
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"body1", "body2", "body3", "body4"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderEndermite var4 = new RenderEndermite(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
