package hackclient.rise;

public class AntiVoid_PacketMode extends aks<AntiVoidModule> {
   private final NumberValue akG = new NumberValue("Distance", this, 5, 0, 10, 1);
   @EventLink
   public final dk<ej> akH = var1x -> {
      if (aHu.bki.cvA > this.akG.xq().floatValue() && !aiv.wb()) {
         ahu.m(new net.minecraft.network.play.client.f());
      }
   };

   public AntiVoid_PacketMode(String var1, AntiVoidModule var2) {
      super(var1, var2);
   }
}
