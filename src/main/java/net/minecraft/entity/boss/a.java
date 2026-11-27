package net.minecraft.entity.boss;

public final class a {
   public static float cEo;
   public static int cEp;
   public static String cEq;
   public static boolean cEr;

   public static void a(f var0, boolean var1) {
      cEo = var0.getHealth() / var0.getMaxHealth();
      cEp = 100;
      cEq = var0.yJ().getFormattedText();
      cEr = var1;
   }
}
