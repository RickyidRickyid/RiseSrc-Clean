package net.minecraft.nbt;

import com.google.common.collect.Lists;
import java.util.List;

class e extends c {
   protected List<c> dbe = Lists.newArrayList();

   public e(String var1) {
      this.dbc = var1;
   }

   @Override
   public g afq() {
      v var1 = new v();

      for (c var3 : this.dbe) {
         var1.a(var3.afq());
      }

      return var1;
   }
}
