package net.optifine;

import java.util.Comparator;

class af implements Comparator {
   @Override
   public int compare(Object var1, Object var2) {
      ad var3 = (ad)var1;
      ad var4 = (ad)var2;
      return var3.edR != var4.edR
         ? var3.edR - var4.edR
         : (var3.bmu != var4.bmu ? var4.bmu - var3.bmu : (!var3.cdg.equals(var4.cdg) ? var3.cdg.compareTo(var4.cdg) : var3.gK.compareTo(var4.gK)));
   }
}
