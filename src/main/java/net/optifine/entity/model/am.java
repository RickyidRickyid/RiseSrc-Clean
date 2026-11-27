package net.optifine.entity.model;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderOcelot;

public class am extends h {
   private static Map<String, Integer> ejF = null;

   public am() {
      super(net.minecraft.entity.passive.j.class, "ocelot", 0.4F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.ab();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.ab var3)) {
         return null;
      } else {
         Map var4 = aDb();
         if (var4.containsKey(var2)) {
            int var5 = (Integer)var4.get(var2);
            return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evn, var5);
         } else {
            return null;
         }
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{"back_left_leg", "back_right_leg", "front_left_leg", "front_right_leg", "tail", "tail2", "head", "body"};
   }

   private static Map<String, Integer> aDb() {
      if (ejF != null) {
         return ejF;
      } else {
         ejF = new HashMap<>();
         ejF.put("back_left_leg", 0);
         ejF.put("back_right_leg", 1);
         ejF.put("front_left_leg", 2);
         ejF.put("front_right_leg", 3);
         ejF.put("tail", 4);
         ejF.put("tail2", 5);
         ejF.put("head", 6);
         ejF.put("body", 7);
         return ejF;
      }
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      return new RenderOcelot(var3, var1, var2);
   }
}
