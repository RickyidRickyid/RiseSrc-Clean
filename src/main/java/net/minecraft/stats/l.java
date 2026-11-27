package net.minecraft.stats;

import net.minecraft.item.Item;
import net.minecraft.util.ba;

public class l extends f {
   private final Item dsP;

   public l(String var1, String var2, ba var3, Item var4) {
      super(var1 + var2, var3);
      this.dsP = var4;
      int var5 = Item.p(var4);
      if (var5 != 0) {
         net.minecraft.scoreboard.b.dmF.put(var1 + var5, this.aqg());
      }
   }

   public Item aqi() {
      return this.dsP;
   }
}
