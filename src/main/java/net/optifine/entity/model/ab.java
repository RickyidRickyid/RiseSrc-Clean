package net.optifine.entity.model;

import net.minecraft.client.renderer.entity.RenderGuardian;
import net.minecraft.client.renderer.entity.RenderManager;

public class ab extends h {
   public ab() {
      super(net.minecraft.entity.monster.r.class, "guardian", 0.5F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.t();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.t var3)) {
         return null;
      } else if (var2.equals("body")) {
         return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evb);
      } else if (var2.equals("eye")) {
         return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evc);
      } else {
         String var4 = "spine";
         if (var2.startsWith("spine")) {
            net.minecraft.client.model.ag[] var9 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evd);
            if (var9 == null) {
               return null;
            } else {
               String var10 = var2.substring("spine".length());
               int var11 = net.minecraft.src.a.x(var10, -1);
               var11--;
               return var11 >= 0 && var11 < var9.length ? var9[var11] : null;
            }
         } else {
            String var5 = "tail";
            if (var2.startsWith("tail")) {
               net.minecraft.client.model.ag[] var6 = (net.minecraft.client.model.ag[])net.optifine.reflect.g.a(var3, net.optifine.reflect.g.eve);
               if (var6 == null) {
                  return null;
               } else {
                  String var7 = var2.substring("tail".length());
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
      return new String[]{
         "body",
         "eye",
         "spine1",
         "spine2",
         "spine3",
         "spine4",
         "spine5",
         "spine6",
         "spine7",
         "spine8",
         "spine9",
         "spine10",
         "spine11",
         "spine12",
         "tail1",
         "tail2",
         "tail3"
      };
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      RenderGuardian var4 = new RenderGuardian(var3);
      var4.caj = var1;
      var4.bXK = var2;
      return var4;
   }
}
