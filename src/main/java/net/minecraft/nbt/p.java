package net.minecraft.nbt;

import java.util.concurrent.Callable;

class p implements Callable<String> {
   p(n var1, int var2) {
      this.dbJ = var2;
   }

   public String IH() {
      return g.dbo[this.dbJ];
   }
}
