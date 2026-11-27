package hackclient.rise;

@gm(
   aliases = {"module.render.viewbobbing.name"},
   description = "module.render.viewbobbing.description",
   category = Category.RENDER
)
public final class ViewBobbingModule extends gj {
   public final BooleanModeValue ath = new BooleanModeValue("Mode", this)
      .add(new SubMode("Smooth"))
      .add(new SubMode("Meme"))
      .add(new SubMode("None"))
      .cr("None");
   @EventLink
   public final dk<Event_gb> ati = var1 -> {
      if (this.ath.xq().getName().equals("Smooth") && (var1.dN() == 0 || var1.dN() == 2)) {
         var1.cF();
      }
   };
   @EventLink
   public final dk<ej> atj = var1 -> {
      aHu.aLB.cjQ = true;
      String var2 = this.ath.xq().getName();
      byte var3 = -1;
      switch (var2.hashCode()) {
         case 2394448:
            if (!var2.equals("Meme")) {
               return;
            }

            boolean var4 = false;
            break;
         case 2433880:
            if (!var2.equals("None")) {
               return;
            }

            var3 = 1;
         default:
            switch (var3) {
               case 0:
                  break;
               case 1:
                  aHu.bki.cvy = 0.0F;
                  return;
               default:
                  return;
            }
      }

      aHu.bki.aTt = 0.5F;
   };
}
