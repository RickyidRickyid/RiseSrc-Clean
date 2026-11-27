package net.minecraft.network.play.server;

import java.util.EnumSet;
import java.util.Set;

public enum j {
   dfD(0),
   dfE(1),
   dfF(2),
   dfG(3),
   dfH(4);

   private final int dfI;

   private j(int var3) {
      this.dfI = var3;
   }

   private int ahe() {
      return 1 << this.dfI;
   }

   private boolean gu(int var1) {
      return (var1 & this.ahe()) == this.ahe();
   }

   public static Set<j> gv(int var0) {
      EnumSet var1 = EnumSet.noneOf(j.class);

      for (j var5 : values()) {
         if (var5.gu(var0)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public static int b(Set<j> var0) {
      int var1 = 0;

      for (j var3 : var0) {
         var1 |= var3.ahe();
      }

      return var1;
   }
}
