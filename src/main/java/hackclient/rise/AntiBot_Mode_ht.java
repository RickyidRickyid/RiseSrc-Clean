package hackclient.rise;

public final class AntiBot_Mode_ht extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> rD = var1x -> aHu.bkd.dGo.forEach(var1xx -> {
         String var2x = var1xx.yJ().asc();
         s(var2x);
         long var4 = var2x.chars().filter(var0 -> var0 == 167).count();
         if (var4 >= 8L && var2x.contains("§\u0000§\u0000§\u0000§\u0000")) {
            if (aHu.bki.abP == 10) {
               ChatUtil.c("Detected bot by formatting pattern: " + var2x);
            }

            a.a.x().b(this, var1xx);
         }
      });

   public AntiBot_Mode_ht(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   public static String s(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.replaceAll("§.", "");
         return var0.replaceAll("\\p{Cntrl}", "").trim();
      }
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
