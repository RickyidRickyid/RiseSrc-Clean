package hackclient.rise;

public final class Criticals_VerusMode extends aks<CriticalsModule> {
   private final NumberValue rQ = new NumberValue("Delay", this, 500, 0, 1000, 1);
   private final double[] rR = new double[]{0.0625, 0.0};
   private final rip.vantage.commons.util.time.a rS = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<Event_er> rT = var1x -> {
      if (this.rS.T(this.rQ.xq().longValue()) && aHu.bki.cuV > 2 && aHu.bki.cxN != 0) {
         for (double var5 : this.rR) {
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + var5, aHu.bki.gY, false));
         }

         aHu.bki.F(var1x.dd());
         this.rS.aX();
      }
   };

   public Criticals_VerusMode(String var1, CriticalsModule var2) {
      super(var1, var2);
   }
}
