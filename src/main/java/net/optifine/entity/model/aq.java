package net.optifine.entity.model;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderRabbit;

public class aq extends h {
   private static Map<String, Integer> ejF = null;

   public aq() {
      super(net.minecraft.entity.passive.l.class, "rabbit", 0.3F);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.af();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.af var3)) {
         return null;
      } else {
         Map var4 = aDb();
         if (var4.containsKey(var2)) {
            int var5 = (Integer)var4.get(var2);
            return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evp, var5);
         } else {
            return null;
         }
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{
         "left_foot", "right_foot", "left_thigh", "right_thigh", "body", "left_arm", "right_arm", "head", "right_ear", "left_ear", "tail", "nose"
      };
   }

   private static Map<String, Integer> aDb() {
      if (ejF != null) {
         return ejF;
      } else {
         ejF = new HashMap<>();
         ejF.put("left_foot", 0);
         ejF.put("right_foot", 1);
         ejF.put("left_thigh", 2);
         ejF.put("right_thigh", 3);
         ejF.put("body", 4);
         ejF.put("left_arm", 5);
         ejF.put("right_arm", 6);
         ejF.put("head", 7);
         ejF.put("right_ear", 8);
         ejF.put("left_ear", 9);
         ejF.put("tail", 10);
         ejF.put("nose", 11);
         return ejF;
      }
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      return new RenderRabbit(var3, var1, var2);
   }
}
