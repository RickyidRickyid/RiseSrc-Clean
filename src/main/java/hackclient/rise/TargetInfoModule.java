package hackclient.rise;

import javax.vecmath.Vector4d;
import net.minecraft.entity.Entity;

@gm(
   aliases = {"module.render.targetinfo.name"},
   description = "module.render.targetinfo.description",
   category = Category.RENDER
)
public final class TargetInfoModule extends gj {
   private final BooleanModeValue asY = new BooleanModeValue("Mode", this)
      .add(new TargetInfo_BMSMode("BMS", this))
      .add(new TargetInfo_CompactMode("Compact", this))
      .add(new TargetInfo_ModernMode("Modern", this))
      .add(new TargetInfo_NovolineMode("Novoline", this))
      .add(new TargetInfo_GodlyMode("Godly", this))
      .add(new TargetInfo_CreidaModernMode("Creida Modern", this))
      .add(new TargetInfo_ExhibitionMode("Exhibition", this))
      .add(new TargetInfo_WurstMode("Wurst", this))
      .cr("Modern");
   public final DragValue asZ = new DragValue("Position", this, new Vector2d(200.0, 200.0));
   public final BooleanValue ata = new BooleanValue("Follow Player", this, false);
   public Vector2d atb = new Vector2d(0.0, 0.0);
   public Entity by;
   public double apb;
   public boolean atc;
   public rip.vantage.commons.util.time.a rI = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<ej> atd = var1 -> {
      if (aHu.bkp instanceof net.minecraft.client.gui.f) {
         this.rI.aX();
         this.by = aHu.bki;
      }

      if (this.by == null) {
         this.atc = false;
      } else {
         this.apb = aHu.bki.U(this.by);
         this.atc = aHu.bkd.dGi.contains(this.by);
      }
   };
   @EventLink
   public final dk<Event_er> ate = var1 -> {
      if (var1.dd() instanceof net.minecraft.client.entity.a) {
         this.by = var1.dd();
         this.rI.aX();
      }
   };
   @EventLink
   public final dk<ft> atf = var1 -> {
      if (this.by != null) {
         if (this.ata.xq() && this.by != aHu.bki) {
            Vector4d var2 = cj.e(this.by);
            if (var2 == null) {
               return;
            }

            this.atb.x = var2.z;
            this.atb.y = var2.w - (var2.w - var2.y) / 2.0 - this.asZ.aKs.y / 2.0;
         } else {
            this.atb = this.asZ.atb;
         }
      }
   };
}
