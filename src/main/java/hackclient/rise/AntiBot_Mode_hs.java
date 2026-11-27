package hackclient.rise;

public final class AntiBot_Mode_hs extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> rC = var1x -> aHu.bkd.dGo.forEach(var1xx -> {
         if (var1xx.agt) {
            a.a.x().c(this, var1xx);
         } else {
            a.a.x().b(this, var1xx);
         }
      });

   public AntiBot_Mode_hs(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
