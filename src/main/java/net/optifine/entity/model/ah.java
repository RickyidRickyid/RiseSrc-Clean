package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderMagmaCube;
import net.minecraft.client.renderer.entity.RenderManager;

public class ah extends h {
   public ah() {
      super(net.minecraft.entity.monster.z.class, "magma_cube", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.z();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.z var3)) {
         return null;
      } else if (var2.equals("core")) {
         return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evk);
      } else {
         String var4 = "segment";
         if (var2.startsWith("segment")) {
            net.minecraft.client.model.ag[] var5 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evl);
            if (var5 == null) {
               return null;
            } else {
               String var6 = var2.substring("segment".length());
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
      return new String[]{"core", "segment1", "segment2", "segment3", "segment4", "segment5", "segment6", "segment7", "segment8"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderMagmaCube var4 = new RenderMagmaCube(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
