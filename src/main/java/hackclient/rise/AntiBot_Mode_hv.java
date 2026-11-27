package hackclient.rise;

public final class AntiBot_Mode_hv extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> rF = var1x -> aHu.bkd.dGo.forEach(var1xx -> {
         if (var1xx.cvM < 20) {
            a.a.x().b(this, var1xx);
         } else if (var1xx.aUE > 20) {
            a.a.x().c(this, var1xx);
         }
      });

   public AntiBot_Mode_hv(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
