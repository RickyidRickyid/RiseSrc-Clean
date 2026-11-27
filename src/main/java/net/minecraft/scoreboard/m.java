package net.minecraft.scoreboard;

import com.google.common.collect.Maps;
import java.util.Map;

public enum m {
   dnC("always", 0),
   dnD("never", 1),
   dnE("hideForOtherTeams", 2),
   dnF("hideForOwnTeam", 3);

   private static final Map<String, m> dnG = Maps.newHashMap();
   public final String dnH;
   public final int dnI;

   public static String[] alw() {
      return dnG.keySet().toArray(new String[0]);
   }

   public static m fy(String var0) {
      return dnG.get(var0);
   }

   private m(String var3, int var4) {
      this.dnH = var3;
      this.dnI = var4;
   }

   static {
      for (m var3 : values()) {
         dnG.put(var3.dnH, var3);
      }
   }
}
