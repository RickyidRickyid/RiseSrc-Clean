package hackclient.rise;

import java.util.Arrays;
import java.util.function.Function;
import net.minecraft.block.material.Material;

public enum aih {
   aRu(var0 -> {
      aig var1 = var0.wU().get(var0.wU().size() - 1);
      return aiv.a(var1).xO() == Material.bhM;
   }),
   aRv(var0 -> {
      aig var1 = var0.wU().get(var0.wU().size() - 1);
      return aiv.a(var1.D(0, -1, 0)).xO() != Material.bhM || aiv.a(var1.D(0, -2, 0)).xO() != Material.bhM;
   });

   final Function<net.minecraft.util.cw<aif, aid>, Boolean> aRw;
   private static final aih[] aRx = vJ();

   private aih(Function<net.minecraft.util.cw<aif, aid>, Boolean> var3) {
      this.aRw = var3;
   }

   public static boolean a(aif var0, aid var1, aih... var2) {
      return Arrays.stream(var2).allMatch(var2x -> var2x.aRw.apply(new net.minecraft.util.cw<>(var0, var1)));
   }

   private static aih[] vJ() {
      return new aih[]{aRu, aRv};
   }
}
