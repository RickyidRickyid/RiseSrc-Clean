package hackclient.rise;

import net.minecraft.block.Block;

public class NoFall_ChunkLoadMode extends aks<NoFallModule> {
   private boolean alf;
   @EventLink
   public final dk<ej> alg = var1x -> {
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
         }
      }
   };
   @EventLink
   public final dk<Event_fe> alh = var1x -> this.alf = false;

   public NoFall_ChunkLoadMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
