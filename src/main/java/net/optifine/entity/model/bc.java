package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWither;

public class bc extends h {
   public bc() {
      super(net.minecraft.entity.boss.d.class, "wither", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.at(0.0F);
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.at var3)) {
         return null;
      } else {
         String var4 = "body";
         if (var2.startsWith("body")) {
            net.minecraft.client.model.ag[] var9 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evC);
            if (var9 == null) {
               return null;
            } else {
               String var10 = var2.substring("body".length());
               int var11 = net.minecraft.src.a.x(var10, -1);
               var11--;
               return var11 >= 0 && var11 < var9.length ? var9[var11] : null;
            }
         } else {
            String var5 = "head";
            if (var2.startsWith("head")) {
               net.minecraft.client.model.ag[] var6 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evD);
               if (var6 == null) {
                  return null;
               } else {
                  String var7 = var2.substring("head".length());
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
      return new String[]{"body1", "body2", "body3", "head1", "head2", "head3"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderWither var4 = new RenderWither(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
