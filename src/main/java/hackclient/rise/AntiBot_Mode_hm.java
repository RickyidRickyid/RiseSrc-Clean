package hackclient.rise;

public final class AntiBot_Mode_hm extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> rv = var1x -> aHu.bkd.dGo.forEach(var1xx -> {
         if (aHu.bkd.dGo.stream().anyMatch(var1xxx -> var1xxx.getEntityId() == var1xx.getEntityId() && var1xxx != var1xx)) {
            a.a.x().b(this, var1xx);
         }
      });

   public AntiBot_Mode_hm(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
