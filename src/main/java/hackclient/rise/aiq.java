package hackclient.rise;

import java.util.stream.IntStream;

public class aiq {
   public static final int aRP = 5;
   public static final int aRQ = 9;
   public static final int aRR = 45;
   public static final int aRS = 36;

   private aiq() {
   }

   public static boolean a(net.minecraft.inventory.b var0) {
      return IntStream.range(9, 45).allMatch(var1 -> var0.fM(var1).Hv());
   }

   public static void a(net.minecraft.client.d var0, int var1, int var2, int var3, air var4) {
      var0.bjS.a(var1, var2, var3, var4.ordinal(), var0.bki);
   }
}
