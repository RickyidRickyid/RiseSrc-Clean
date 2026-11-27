package hackclient.rise;

@gm(
   aliases = {"module.combat.godmode.name"},
   description = "module.exploit.godmode.description",
   category = Category.EXPLOIT
)
public class GodModeModule extends gj {
   private float gZ;
   private float ha;
   @EventLink
   public final dk<ej> wU = var1 -> {
      var1.setPosY(var1.getPosY() - 0.05);
      var1.setYaw(this.gZ);
      var1.setPitch(this.ha);
   };
   @EventLink
   public final dk<Event_fj> wV = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.client.c var2 && var2.agC().equals(net.minecraft.network.play.client.d.dek)) {
         var0.cF();
         ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, true));
         ahu.n(var2);
         ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX - 0.05, aHu.bki.gY, false));
      }
   };
   @EventLink
   public final dk<Event_fi> wW = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.server.ax) {
         var0.cF();
      }
   };
   @EventLink
   public final dk<Event_ep> wX = var0 -> var0.setSpeed(0.0);
   @EventLink
   public final dk<Event_ea> wY = var0 -> var0.setJump(false);

   @Override
   public void onEnable() {
      this.gZ = aHu.bki.pn;
      this.ha = aHu.bki.po;
   }
}
