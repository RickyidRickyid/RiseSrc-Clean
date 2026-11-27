package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSilverfish;

public class au extends h {
   public au() {
      super(net.minecraft.entity.monster.ae.class, "silverfish", 0.3F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.ak();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.ak var3)) {
         return null;
      } else {
         String var4 = "body";
         if (var2.startsWith("body")) {
            net.minecraft.client.model.ag[] var9 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evr);
            if (var9 == null) {
               return null;
            } else {
               String var10 = var2.substring("body".length());
               int var11 = net.minecraft.src.a.x(var10, -1);
               var11--;
               return var11 >= 0 && var11 < var9.length ? var9[var11] : null;
            }
         } else {
            String var5 = "wing";
            if (var2.startsWith("wing")) {
               net.minecraft.client.model.ag[] var6 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evs);
               if (var6 == null) {
                  return null;
               } else {
                  String var7 = var2.substring("wing".length());
                  int var8 = net.minecraft.src.a.x(var7, -1);
                  var8--;
                  return var8 >= 0 && var8 < var6.length ? var6[var8] : null;
               }
            } else {
               return null;
            }
         }
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"body1", "body2", "body3", "body4", "body5", "body6", "body7", "wing1", "wing2", "wing3"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderSilverfish var4 = new RenderSilverfish(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
