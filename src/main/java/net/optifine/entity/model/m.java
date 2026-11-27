package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderBlaze;
import net.minecraft.client.renderer.entity.RenderManager;

public class m extends h {
   public m() {
      super(net.minecraft.entity.monster.a.class, "blaze", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.g();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.g var3)) {
         return null;
      } else if (var2.equals("head")) {
         return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euK);
      } else {
         String var4 = "stick";
         if (var2.startsWith("stick")) {
            net.minecraft.client.model.ag[] var5 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.euL);
            if (var5 == null) {
               return null;
            } else {
               String var6 = var2.substring("stick".length());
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
      return new String[]{"head", "stick1", "stick2", "stick3", "stick4", "stick5", "stick6", "stick7", "stick8", "stick9", "stick10", "stick11", "stick12"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderBlaze var4 = new RenderBlaze(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
