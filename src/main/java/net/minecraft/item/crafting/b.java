package net.minecraft.item.crafting;

import java.util.Comparator;

class b implements Comparator<d> {
   b(a var1) {
   }

   public int a(d var1, d var2) {
      return var1 instanceof v && var2 instanceof u
         ? 1
         : (var2 instanceof v && var1 instanceof u ? -1 : (var2.afo() < var1.afo() ? -1 : (var2.afo() > var1.afo() ? 1 : 0)));
   }
}
