package hackclient.rise;

public class Step_MatrixMode extends aks<StepModule> {
   private final BooleanValue Uv = new BooleanValue("2 Block", this, true);
   private final BooleanValue Uw = new BooleanValue("Instant", this, true, this.Uv::xq);
   private int hV;
   private boolean Ux;
   @EventLink
   public final dk<ej> Uy = var1x -> {
      aHu.bki.cvJ = this.Uv.xq() ? 2.0F : 1.0F;
      if (this.Ux) {
         if (this.hV > 0 && aHu.bki.aO || this.hV > 5) {
            this.hV = 0;
            this.Ux = false;
            return;
         }

         if (this.hV % 3 == 0) {
            var1x.setOnGround(true);
            aHu.bki.jump();
         }

         this.hV++;
      }
   };
   @EventLink
   public final dk<Event_fd> Uz = var1x -> {
      if (var1x.db() > 1.0) {
         if (this.Uw.xq()) {
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.41999998688698, aHu.bki.gY, false));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.7531999805212, aHu.bki.gY, false));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 1.00133597911215, aHu.bki.gY, true));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 1.42133596599913, aHu.bki.gY, false));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 1.75453595963335, aHu.bki.gY, false));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 2.0026719582243, aHu.bki.gY, false));
            aHu.bka.dDF = 0.14285715F;
         } else {
            this.Ux = true;
            this.hV = 0;
            aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
         }
      } else {
         if (var1x.db() > 0.6F) {
            aHu.bka.dDF = 0.33333F;
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.42F, aHu.bki.gY, false));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.42F, aHu.bki.gY, true));
         }
      }
   };

   public Step_MatrixMode(String var1, StepModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cvJ = 0.6F;
   }
}
