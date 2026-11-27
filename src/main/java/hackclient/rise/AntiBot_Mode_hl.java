package hackclient.rise;

public final class AntiBot_Mode_hl extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> ru = var1x -> aHu.bkd.dGo.forEach(var1xx -> {
         String var2x = var1xx.yJ().asc();
         if (!r(var2x)) {
            ChatUtil.c("Detected bot (invalid colour start): " + var2x);
            a.a.x().b(this, var1xx);
         }
      });

   public AntiBot_Mode_hl(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   public static boolean r(String var0) {
      return var0 != null && !var0.isEmpty() ? var0.matches("^§[0-9a-fk-or].*") : false;
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
