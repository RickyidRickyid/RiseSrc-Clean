package hackclient.rise;

import java.util.function.Function;
import org.apache.commons.lang3.StringUtils;

public enum afr {
   aJz(var0 -> var0),
   aJA(var0 -> var0 * var0),
   aJB(var0 -> var0 * (2.0 - var0)),
   aJC(var0 -> var0 < 0.5 ? 2.0 * var0 * var0 : -1.0 + (4.0 - 2.0 * var0) * var0),
   aJD(var0 -> var0 * var0 * var0),
   aJE(var0 -> {
      double var1 = var0 - 1.0;
      return var1 * var1 * var1 + 1.0;
   }),
   aJF(var0 -> var0 < 0.5 ? 4.0 * var0 * var0 * var0 : (var0 - 1.0) * (2.0 * var0 - 2.0) * (2.0 * var0 - 2.0) + 1.0),
   aJG(var0 -> var0 * var0 * var0 * var0),
   aJH(var0 -> {
      double var1 = var0 - 1.0;
      return 1.0 - var1 * var1 * var1 * var1;
   }),
   aJI(var0 -> {
      double var1 = var0 - 1.0;
      return var0 < 0.5 ? 8.0 * var0 * var0 * var0 * var0 : 1.0 - 8.0 * var1 * var1 * var1 * var1;
   }),
   aJJ(var0 -> var0 * var0 * var0 * var0 * var0),
   aJK(var0 -> {
      double var1 = var0 - 1.0;
      return 1.0 + var1 * var1 * var1 * var1 * var1;
   }),
   aJL(var0 -> {
      double var1 = var0 - 1.0;
      return var0 < 0.5 ? 16.0 * var0 * var0 * var0 * var0 * var0 : 1.0 + 16.0 * var1 * var1 * var1 * var1 * var1;
   }),
   aJM(var0 -> 1.0 - Math.cos(var0 * Math.PI / 2.0)),
   aJN(var0 -> Math.sin(var0 * Math.PI / 2.0)),
   aJO(var0 -> 1.0 - Math.cos(Math.PI * var0 / 2.0)),
   aJP(var0 -> var0 == 0.0 ? 0.0 : Math.pow(2.0, 10.0 * var0 - 10.0)),
   aJQ(var0 -> var0 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * var0)),
   aJR(
      var0 -> var0 == 0.0
            ? 0.0
            : (var0 == 1.0 ? 1.0 : (var0 < 0.5 ? Math.pow(2.0, 20.0 * var0 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var0 + 10.0)) / 2.0))
   ),
   aJS(var0 -> 1.0 - Math.sqrt(1.0 - var0 * var0)),
   aJT(var0 -> {
      double var1 = var0 - 1.0;
      return Math.sqrt(1.0 - var1 * var1);
   }),
   aJU(var0 -> var0 < 0.5 ? (1.0 - Math.sqrt(1.0 - 4.0 * var0 * var0)) / 2.0 : (Math.sqrt(1.0 - 4.0 * (var0 - 1.0) * var0) + 1.0) / 2.0),
   aJV(var0 -> 1.0 / (1.0 + Math.exp(-var0))),
   aJW(var0 -> var0 == 0.0 ? 0.0 : (var0 == 1.0 ? 1.0 : Math.pow(2.0, -10.0 * var0) * Math.sin((var0 * 10.0 - 0.75) * (Math.PI * 2.0 / 3.0)) * 0.5 + 1.0)),
   aJX(var0 -> 2.70158 * var0 * var0 * var0 - 1.70158 * var0 * var0);

   private final Function<Double, Double> aJY;
   private static final afr[] aJZ = tr();

   private afr(Function<Double, Double> var3) {
      this.aJY = var3;
   }

   public Function<Double, Double> tq() {
      return this.aJY;
   }

   @Override
   public String toString() {
      return StringUtils.capitalize(super.toString().toLowerCase().replace("_", " "));
   }

   private static afr[] tr() {
      return new afr[]{aJz, aJA, aJB, aJC, aJD, aJE, aJF, aJG, aJH, aJI, aJJ, aJK, aJL, aJM, aJN, aJO, aJP, aJQ, aJR, aJS, aJT, aJU, aJV, aJW, aJX};
   }
}
