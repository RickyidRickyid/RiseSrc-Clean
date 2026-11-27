package net.minecraft.nbt;

import java.util.concurrent.Callable;

class o implements Callable<String> {
   o(n var1, String var2) {
      this.dbI = var1;
      this.dbH = var2;
   }

   public String IH() {
      return g.dbo[this.dbI.dbG.get(this.dbH).afr()];
   }
}
