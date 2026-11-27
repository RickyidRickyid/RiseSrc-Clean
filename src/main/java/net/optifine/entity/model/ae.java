package net.optifine.entity.model;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.RenderHorse;
import net.minecraft.client.renderer.entity.RenderManager;

public class ae extends h {
   private static Map<String, Integer> ejF = null;

   public ae() {
      super(net.minecraft.entity.passive.f.class, "horse", 0.75F);
   }

   protected ae(Class var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public net.minecraft.client.model.d aCZ() {
      return new net.minecraft.client.model.u();
   }

   @Override
   public net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2) {
      if (!(var1 instanceof net.minecraft.client.model.u var3)) {
         return null;
      } else {
         Map var4 = aDb();
         if (var4.containsKey(var2)) {
            int var5 = (Integer)var4.get(var2);
            return (net.minecraft.client.model.ag)net.optifine.reflect.g.a(var3, net.optifine.reflect.g.evg, var5);
         } else {
            return null;
         }
      }
   }

   @Override
   public String[] aDa() {
      return new String[]{
         "head",
         "upper_mouth",
         "lower_mouth",
         "horse_left_ear",
         "horse_right_ear",
         "mule_left_ear",
         "mule_right_ear",
         "neck",
         "horse_face_ropes",
         "mane",
         "body",
         "tail_base",
         "tail_middle",
         "tail_tip",
         "back_left_leg",
         "back_left_shin",
         "back_left_hoof",
         "back_right_leg",
         "back_right_shin",
         "back_right_hoof",
         "front_left_leg",
         "front_left_shin",
         "front_left_hoof",
         "front_right_leg",
         "front_right_shin",
         "front_right_hoof",
         "mule_left_chest",
         "mule_right_chest",
         "horse_saddle_bottom",
         "horse_saddle_front",
         "horse_saddle_back",
         "horse_left_saddle_rope",
         "horse_left_saddle_metal",
         "horse_right_saddle_rope",
         "horse_right_saddle_metal",
         "horse_left_face_metal",
         "horse_right_face_metal",
         "horse_left_rein",
         "horse_right_rein"
      };
   }

   private static Map<String, Integer> aDb() {
      if (ejF != null) {
         return ejF;
      } else {
         ejF = new HashMap<>();
         ejF.put("head", 0);
         ejF.put("upper_mouth", 1);
         ejF.put("lower_mouth", 2);
         ejF.put("horse_left_ear", 3);
         ejF.put("horse_right_ear", 4);
         ejF.put("mule_left_ear", 5);
         ejF.put("mule_right_ear", 6);
         ejF.put("neck", 7);
         ejF.put("horse_face_ropes", 8);
         ejF.put("mane", 9);
         ejF.put("body", 10);
         ejF.put("tail_base", 11);
         ejF.put("tail_middle", 12);
         ejF.put("tail_tip", 13);
         ejF.put("back_left_leg", 14);
         ejF.put("back_left_shin", 15);
         ejF.put("back_left_hoof", 16);
         ejF.put("back_right_leg", 17);
         ejF.put("back_right_shin", 18);
         ejF.put("back_right_hoof", 19);
         ejF.put("front_left_leg", 20);
         ejF.put("front_left_shin", 21);
         ejF.put("front_left_hoof", 22);
         ejF.put("front_right_leg", 23);
         ejF.put("front_right_shin", 24);
         ejF.put("front_right_hoof", 25);
         ejF.put("mule_left_chest", 26);
         ejF.put("mule_right_chest", 27);
         ejF.put("horse_saddle_bottom", 28);
         ejF.put("horse_saddle_front", 29);
         ejF.put("horse_saddle_back", 30);
         ejF.put("horse_left_saddle_rope", 31);
         ejF.put("horse_left_saddle_metal", 32);
         ejF.put("horse_right_saddle_rope", 33);
         ejF.put("horse_right_saddle_metal", 34);
         ejF.put("horse_left_face_metal", 35);
         ejF.put("horse_right_face_metal", 36);
         ejF.put("horse_left_rein", 37);
         ejF.put("horse_right_rein", 38);
         return ejF;
      }
   }

   @Override
   public g a(net.minecraft.client.model.d var1, float var2) {
      RenderManager var3 = net.minecraft.client.d.BL().Cr();
      return new RenderHorse(var3, (net.minecraft.client.model.u)var1, var2);
   }
}
