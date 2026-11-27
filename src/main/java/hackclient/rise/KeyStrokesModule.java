package hackclient.rise;

import java.util.ArrayList;

@gm(
   aliases = {"module.render.keystrokes.name"},
   description = "module.render.keystrokes.description",
   category = Category.RENDER
)
public final class KeyStrokesModule extends gj {
   private final DragValue arX = new DragValue("Position", this, new Vector2d(100.0, 100.0), false);
   final BooleanValue arY = new BooleanValue("Space", this, true);
   private boolean arZ;
   private final int asa = 3;
   private ArrayList<zy> asb = new ArrayList<>();
   @EventLink
   public final dk<ft> asc = var1 -> {
      if (aHu.bkp != null) {
         if (this.arZ != this.arY.xq()) {
            this.asb = new xx(this);
         }

         this.arZ = this.arY.xq();
      }

      this.arX.o(new Vector2d(72.0, 72.0));
      this.b(gh.kX).c(() -> this.asb.forEach(var1x -> var1x.c(this.arX.atb)));
      this.b(gh.kW).c(() -> this.asb.forEach(var1x -> var1x.d(this.arX.atb)));
      this.b(gh.kV).c(() -> this.asb.forEach(var1x -> var1x.e(this.arX.atb)));
   };
}
