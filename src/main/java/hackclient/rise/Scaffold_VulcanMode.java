package hackclient.rise;

public class Scaffold_VulcanMode extends aks<ScaffoldModule> {
   private final NumberValue amw = new NumberValue("Speed", this, 1.3, 0.9, 1.3, 0.05);
   private int dm;
   private int amx;
   @EventLink
   public final dk<ej> amy = var1x -> {
      aHu.bki.setSprinting(false);
      double var2x = this.amw.xq().doubleValue();
      if (!aHu.aLB.ckO.RQ() && var2x > 0.9 && aHu.bki.cuV >= 2 && this.amx <= 10) {
         ait.strafe(ait.getAllowedHorizontalDistance() * var2x);
         aHu.bki.jump();
         aHu.bki.ug = 0.012500047683714;
      }

      if (aHu.bki.aO) {
         ait.strafe();
      }

      this.dm++;
      this.amx++;
      switch (this.dm) {
         case 1:
            ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deF));
            break;
         case 10:
            this.dm = 0;
      }
   };
   @EventLink
   public final dk<Event_fj> amz = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.client.k var3 && var3.getPlacedBlockDirection() != 255) {
         this.amx = 0;
      }
   };

   public Scaffold_VulcanMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      if (this.dm == 1) {
         ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deG));
      }
   }
}
