package hackclient.rise;

public class Sneak_NCPMode extends aks<SneakModule> {
   @EventLink
   public final dk<ej> Rz = var0 -> {
      aHu.bki.bnP.jr = aHu.bki.bnB.bIo;
      ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deG));
   };
   @EventLink
   public final dk<Event_eh> RA = var0 -> ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deF));

   public Sneak_NCPMode(String var1, SneakModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deG));
   }
}
