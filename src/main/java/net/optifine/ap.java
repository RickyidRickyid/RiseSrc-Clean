package net.optifine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ap {
   private final Map<Integer, an> efI = new HashMap<>();
   private final List<an> efJ = new ArrayList<>();
   private boolean aEZ = false;

   public an a(int var1, an var2) {
      an var3 = this.efI.put(var1, var2);
      this.aBV();
      return var3;
   }

   public an jh(int var1) {
      return this.efI.get(var1);
   }

   public int size() {
      return this.efI.size();
   }

   public an ji(int var1) {
      an var2 = this.efI.remove(var1);
      if (var2 != null) {
         this.aBV();
      }

      return var2;
   }

   public void clear() {
      this.efI.clear();
      this.efJ.clear();
      this.aBV();
   }

   private void aBV() {
      this.aEZ = true;
   }

   public List<an> aBW() {
      if (this.aEZ) {
         this.efJ.clear();
         this.efJ.addAll(this.efI.values());
         this.aEZ = false;
      }

      return this.efJ;
   }
}
