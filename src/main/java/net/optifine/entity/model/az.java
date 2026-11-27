package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSquid;

public class az extends h {
   public az() {
      super(net.minecraft.entity.passive.w.class, "squid", 0.7F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.aq();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.aq var3)) {
         return null;
      } else if (var2.equals("body")) {
         return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evw);
      } else {
         String var4 = "tentacle";
         if (var2.startsWith("tentacle")) {
            net.minecraft.client.model.ag[] var5 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evx);
            if (var5 == null) {
               return null;
            } else {
               String var6 = var2.substring("tentacle".length());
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
      return new String[]{"body", "tentacle1", "tentacle2", "tentacle3", "tentacle4", "tentacle5", "tentacle6", "tentacle7", "tentacle8"};
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      return new RenderSquid(var3, var1, var2);
   }
}
