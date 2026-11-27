package net.minecraft.client.audio;

import com.google.common.collect.Maps;
import java.util.Map;

public enum SoundCategory {
   bmf("master", 0),
   bmg("music", 1),
   bmh("record", 2),
   bmi("weather", 3),
   bmj("block", 4),
   bmk("hostile", 5),
   bml("neutral", 6),
   bmm("player", 7),
   bmn("ambient", 8);

   private static final Map<String, SoundCategory> bmo = Maps.newHashMap();
   private static final Map<Integer, SoundCategory> bmp = Maps.newHashMap();
   private final String bmq;
   private final int bmr;

   private SoundCategory(String var3, int var4) {
      this.bmq = var3;
      this.bmr = var4;
   }

   public String Df() {
      return this.bmq;
   }

   public int Dg() {
      return this.bmr;
   }

   public static SoundCategory cE(String var0) {
      return bmo.get(var0);
   }

   static {
      for (SoundCategory var3 : values()) {
         if (bmo.containsKey(var3.Df()) || bmp.containsKey(var3.Dg())) {
            throw new Error("Clash in Sound Category ID & Name pools! Cannot insert " + var3);
         }

         bmo.put(var3.Df(), var3);
         bmp.put(var3.Dg(), var3);
      }
   }
}
