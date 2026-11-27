package hackclient.rise;

import org.lwjgl.input.Keyboard;

@gm(
   aliases = {"module.render.clickgui.name"},
   description = "module.render.clickgui.description",
   category = Category.RENDER,
   keyBind = 54
)
public final class ClickGUIModule extends gj {
   private final rip.vantage.commons.util.time.a aqq = new rip.vantage.commons.util.time.a();
   public final BooleanModeValue aqr = new BooleanModeValue("Mode", this).add(new SubMode("Modern")).add(new SubMode("Dropdown")).cr("Modern");
   @EventLink(
      cH = 3
   )
   public final dk<ft> aqs = var1 -> {
      if (this.aqr.xq().getName().equals("Modern")) {
         this.b(gh.kX, 2).c(() -> a.a.v().cj());
         this.b(gh.kV, 3).c(() -> a.a.v().ci());
      } else {
         this.b(gh.kX, 2).c(() -> a.a.z().cj());
         this.b(gh.kV, 3).c(() -> a.a.z().ci());
      }
   };
   @EventLink
   public final dk<Event_dt> aqt = var1 -> {
      if (this.aqq.T(50L)) {
         if (var1.cO() == this.getKey()) {
            aHu.a((net.minecraft.client.gui.bp)null);
            if (aHu.bkp == null) {
               aHu.Bw();
            }
         }
      }
   };

   @Override
   public void onEnable() {
      if (this.aqr.xq().getName().equals("Modern")) {
         aHu.a(a.a.v());
      } else {
         aHu.a(a.a.z());
      }

      this.aqq.aX();
   }

   @Override
   public void onDisable() {
      aHu.Bw();
      Keyboard.enableRepeatEvents(false);
      a.a.e().c(a.a.v());
      a.a.e().c(a.a.z());
      aQf.execute(() -> a.a.p().tX().tO());
   }
}
