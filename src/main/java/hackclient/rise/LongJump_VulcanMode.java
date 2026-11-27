package hackclient.rise;

import net.minecraft.network.Packet;

public final class LongJump_VulcanMode extends aks<LongJumpModule> {
   private boolean Of;
   private int hV;
   @EventLink
   public final dk<ej> Og = var1x -> {
      this.hV++;
      if (aHu.bki.cvA > 0.0F && this.hV % 2 == 0 && (double)aHu.bki.cvA < 2.2) {
      }

      switch (this.hV) {
         case 1:
            aHu.bki.jump();
         case 2:
         case 3:
         case 74:
         case 119:
         default:
            break;
         case 4:
            aHu.bki.uf *= 1.3;
            aHu.bki.uh *= 1.3;
            break;
         case 5:
            aHu.bki.uf *= 1.05;
            aHu.bki.uh *= 1.05;
            break;
         case 10:
            aHu.bki.ug = 2.0;
            break;
         case 11:
            aHu.bki.ug += 0.04;
            break;
         case 40:
            ChatUtil.b(aHu.bki.ug);
            aHu.bki.ug = -0.09800000190735147;
            break;
         case 62:
            ChatUtil.b(aHu.bki.ug);
            var1x.setOnGround(true);
            aHu.bki.aO = true;
            aHu.bki.jump();
      }

      if (aHu.bki.ug < -1.53 && aHu.bki.ug > -1.54) {
         var1x.setOnGround(true);
         aHu.bki.aO = true;
         aHu.bki.jump();
      }

      if (aHu.bki.ug < -0.51 && aHu.bki.ug > -0.52) {
         ChatUtil.b("if near void and the ghost block handler is on this may flag");
         aHu.bki.ug = 2.0;
      }
   };
   @EventLink
   public final dk<Event_fi> Oh = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i && this.Of) {
         var1x.cF();
         this.Of = false;
      }
   };

   public LongJump_VulcanMode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
   }

   @Override
   public void onEnable() {
      if (!aHu.bki.aO) {
         this.toggle();
      }

      this.Of = false;
      this.hV = 0;
   }
}
