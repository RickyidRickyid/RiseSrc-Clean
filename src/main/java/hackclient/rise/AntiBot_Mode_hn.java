package hackclient.rise;

public final class AntiBot_Mode_hn extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> rw = var1x -> aHu.bkd.dGo.forEach(var1xx -> {
         String var2x = var1xx.yJ().asc();
         if (aHu.bkd.dGo.stream().anyMatch(var1xxx -> var2x.equals(var1xxx.yJ().asc()))) {
            a.a.x().b(this, var1xx);
         }
      });

   public AntiBot_Mode_hn(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
