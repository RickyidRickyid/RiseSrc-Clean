package hackclient.rise;

@gm(
   aliases = {"module.other.autogg.name"},
   description = "module.other.autogg.description",
   category = Category.PLAYER
)
public final class AutoGGModule extends gj {
   private final StringValue VT = new StringValue("Message", this, "Why waste another game without Rise?");
   private boolean dj;
   private boolean VU;
   @EventLink
   public final dk<ej> VV = var1 -> {
      if (aHu.bki.aUE % 18 == 0 && aHu.bki.bnB.bIo && !aHu.BR()) {
         if (aHu.bkd.dGo.stream().filter(var0 -> !var0.isInvisible() || var0 == aHu.bki).count() <= 1L) {
            if (this.dj) {
               aHu.bki.sendChatMessage(this.VT.xq());
               this.dj = false;
            }
         } else if (this.VU) {
            this.dj = true;
            this.VU = false;
         }
      }
   };
   @EventLink
   public final dk<fh> VW = var1 -> this.VU = true;

   @Override
   public void onEnable() {
      this.VU = true;
   }
}
