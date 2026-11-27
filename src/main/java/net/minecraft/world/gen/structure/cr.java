package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class cr extends cq {
   public cl dVE;
   public cm dVF;
   public List<y> dVG = Lists.newArrayList();

   public cr() {
   }

   public cr(int var1, Random var2, int var3, int var4) {
      super(0, var2, var3, var4);
   }

   @Override
   public net.minecraft.util.b azF() {
      return this.dVF != null ? this.dVF.azF() : super.azF();
   }
}
