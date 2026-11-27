package net.minecraft.world.storage;

import net.minecraft.world.ah;

public class i extends h {
   public i() {
      super(null);
   }

   @Override
   public ah e(Class<? extends ah> var1, String var2) {
      return this.dWL.get(var2);
   }

   @Override
   public void b(String var1, ah var2) {
      this.dWL.put(var1, var2);
   }

   @Override
   public void aAn() {
   }

   @Override
   public int gC(String var1) {
      return 0;
   }
}
