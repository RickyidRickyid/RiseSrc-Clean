package hackclient.rise;

import java.util.function.Function;
import lombok.Generated;

public enum tb {
   acp(var0 -> var0[0] - var0[1]),
   acq(var0 -> Math.sqrt(Math.pow(var0[0], 2.0) + Math.pow(var0[1], 2.0))),
   acr(var0 -> net.minecraft.util.bt.aM(var0[0] - var0[1]));

   private final Function<Double[], Double> acs;
   private static final tb[] act = iK();

   public double a(Double... var1) {
      return this.acs.apply(var1);
   }

   @Generated
   private tb(Function<Double[], Double> var3) {
      this.acs = var3;
   }

   private static tb[] iK() {
      return new tb[]{acp, acq, acr};
   }
}
