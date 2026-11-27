package hackclient.rise;

public class NoRotate_CancelMode extends aks<NoRotateModule> {
   @EventLink
   public final dk<Event_fe> Ag = var0 -> {
      var0.setYaw(aHu.bki.pn);
      var0.setPitch(aHu.bki.po);
   };

   public NoRotate_CancelMode(String var1, NoRotateModule var2) {
      super(var1, var2);
   }
}
