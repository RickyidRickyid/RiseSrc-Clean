package hackclient.rise;

public final class Criticals_PacketMode extends aks<CriticalsModule> {
   private final NumberValue rM = new NumberValue("Delay", this, 500, 0, 1000, 1);
   private final double[] rN = new double[]{0.42, 0.0};
   private final rip.vantage.commons.util.time.a rO = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<Event_er> rP = var1x -> {
      if (this.rO.T(this.rM.xq().longValue()) && aHu.bki.cuV > 0) {
         for (double var5 : this.rN) {
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + var5, aHu.bki.gY, false));
         }

         aHu.bki.F(var1x.dd());
         this.rO.aX();
      }
   };

   public Criticals_PacketMode(String var1, CriticalsModule var2) {
      super(var1, var2);
   }
}
