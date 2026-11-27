package hackclient.rise;

public final class AntiBot_Mode_hu extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> rE = var1x -> aHu.bkd.dGo.forEach(var1xx -> {
         net.minecraft.client.network.o var2x = aHu.BG().d(var1xx.UX());
         if (var2x != null && var2x.IS() < 0) {
            a.a.x().b(this, var1xx);
         }
      });

   public AntiBot_Mode_hu(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
