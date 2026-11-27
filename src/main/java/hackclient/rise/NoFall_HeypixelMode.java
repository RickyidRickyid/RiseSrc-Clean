package hackclient.rise;

import net.minecraft.block.Block;

public class NoFall_HeypixelMode extends aks<NoFallModule> {
   private boolean alf;
   private boolean alF;
   @EventLink
   public final dk<ej> alG = var1x -> {
      if (this.alF) {
         aHu.aLB.ckO.az(true);
      }

      if (this.alf) {
         aHu.bki.ug = 0.0;
         var1x.setOnGround(false);
         var1x.setPosY(var1x.getPosY() - 0.098F);
         aHu.bki.S(aHu.bki.gW, var1x.getPosY(), aHu.bki.gY);
      } else if (!(aHu.bki.ug > 0.0) && !(bd.cY <= 3.0F)) {
         Block var2x = aiv.u(new net.minecraft.util.b(var1x.getPosX(), var1x.getPosY() + aHu.bki.ug, var1x.getPosZ()));
         if (var2x.xO().Ai()) {
            bd.cY = 0.0F;
            this.alf = true;
            this.alF = true;
            aHu.aLB.ckO.az(true);
         }
      }
   };
   @EventLink(
      cH = -1
   )
   public final dk<Event_ea> alH = var1x -> {
      if (this.alF) {
         var1x.setJump(true);
      }
   };
   @EventLink(
      cH = -1
   )
   public final dk<Event_ee> alI = var1x -> {
      if (this.alF && !this.alf && !var1x.isCancelled()) {
         this.lk();
      }
   };
   @EventLink
   public final dk<Event_fe> alJ = var1x -> this.alf = false;

   public NoFall_HeypixelMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.alf = false;
      this.alF = false;
   }

   @Override
   public void onDisable() {
      this.alf = false;
      this.lk();
   }

   private void lk() {
      this.alF = false;
      aHu.aLB.ckO.az(net.minecraft.client.settings.a.a(aHu.aLB.ckO));
   }
}
