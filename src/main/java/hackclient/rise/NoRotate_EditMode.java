package hackclient.rise;

public class NoRotate_EditMode extends aks<NoRotateModule> {
   private float gZ;
   private float ha;
   private boolean yq;
   @EventLink
   public final dk<Event_fe> Ae = var1x -> {
      this.gZ = var1x.getYaw();
      this.ha = var1x.getPitch();
      var1x.setYaw(aHu.bki.pn);
      var1x.setPitch(aHu.bki.po);
      this.yq = true;
   };
   @EventLink
   public final dk<Event_fj> Af = var1x -> {
      if (this.yq && var1x.ds() instanceof net.minecraft.network.play.client.h var3) {
         var3.gZ = this.gZ;
         var3.ha = this.ha;
         var1x.e(var3);
         this.yq = false;
      }
   };

   public NoRotate_EditMode(String var1, NoRotateModule var2) {
      super(var1, var2);
   }
}
