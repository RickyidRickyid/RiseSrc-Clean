package net.minecraft.nbt;

import com.google.common.collect.Lists;
import java.util.List;

class d extends c {
   protected List<c> dbd = Lists.newArrayList();

   public d(String var1) {
      this.dbc = var1;
   }

   @Override
   public g afq() {
      n var1 = new n();

      for (c var3 : this.dbd) {
         var1.b(var3.dbc, var3.afq());
      }

      return var1;
   }
}
