package hackclient.rise;

import java.awt.Color;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

@gm(
   aliases = {"module.other.debugger.name"},
   category = Category.PLAYER,
   description = "module.other.debugger.description"
)
public final class DebuggerModule extends gj implements ahk {
   private final BooleanValue WT = new BooleanValue("Transactions", this, true);
   private final BooleanValue WU = new BooleanValue("Keep Alive", this, true);
   private final BooleanValue WV = new BooleanValue("Teleport", this, true);
   private final BooleanValue WW = new BooleanValue("Velocity", this, true);
   private final BooleanValue WX = new BooleanValue("Abilities", this, true);
   private final BooleanValue WY = new BooleanValue("Display All", this, true);
   private final BooleanValue WZ = new BooleanValue("Blacklist", this, true, () -> !this.WY.xq());
   private final BooleanValue Xa = new BooleanValue("Time Since Move", this, true, () -> !this.WY.xq());
   private final BooleanValue Xb = new BooleanValue("Dev Panel", this, false);
   private final BooleanValue Xc = new BooleanValue("Event Calls", this, false);
   private final DragValue Xd = new DragValue("", this, new Vector2d(200.0, 200.0), true);
   private final DateTimeFormatter Xe = DateTimeFormatter.ofPattern("MM/dd/yyyy");
   private final ArrayList<String> Xf = new ArrayList<>();
   public static HashMap<String, Integer> Xg = new HashMap<>();
   private long Xh;
   private boolean Xi;
   private rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   @EventLink(
      cH = -1
   )
   public final dk<Event_fj> Xj = var1 -> {
   };
   @EventLink(
      cH = -1
   )
   public final dk<Event_fi> Xk = var1 -> {
      Packet var2 = var1.ds();
      if (this.WT.xq() && var2 instanceof net.minecraft.network.play.server.bc var8) {
         ChatUtil.b(
            net.minecraft.util.an.dzn + " Transaction " + net.minecraft.util.an.dzx + " (ID: %s)   (WindowID: %s)%s",
            var8.deR,
            var8.cWb,
            var1.isCancelled() ? "  [HELD/CANCELLED]" : ""
         );
      } else if (this.WU.xq() && var2 instanceof net.minecraft.network.play.server.a var7) {
         ChatUtil.b(net.minecraft.util.an.dzl + " Keep Alive " + net.minecraft.util.an.dzx + " (ID: %s)", var7.agX());
      } else if (this.WV.xq() && var2 instanceof net.minecraft.network.play.server.i var6) {
         ChatUtil.b(
            net.minecraft.util.an.dzk + " Server Teleport " + net.minecraft.util.an.dzx + " (Position: %s)",
            ahr.a(var6.x, 3) + " " + ahr.a(var6.y, 3) + " " + ahr.a(var6.z, 3)
         );
      } else if (this.WW.xq() && var2 instanceof t var5) {
         if (var5.getEntityID() == aHu.bki.getEntityId()) {
            ChatUtil.b(
               net.minecraft.util.an.dzo + " Velocity " + net.minecraft.util.an.dzx + " (DeltaX: %s) (DeltaY: %s)  (DeltaZ: %s) ",
               (double)var5.dgh / 8000.0,
               (double)var5.dgi / 8000.0,
               (double)var5.dgj / 8000.0
            );
         }
      } else if (this.WW.xq() && var2 instanceof net.minecraft.network.play.server.ar var4) {
         ChatUtil.b(
            net.minecraft.util.an.dzo + " Explosion (Velocity) " + net.minecraft.util.an.dzx + " (DeltaX: %s) (DeltaY: %s)  (DeltaZ: %s) ",
            var4.ahY(),
            var4.ahZ(),
            var4.aia()
         );
      } else if (this.WX.xq() && var2 instanceof net.minecraft.network.play.server.bl var3) {
         ChatUtil.b(net.minecraft.util.an.dzp + " Abilities " + var3.getFlySpeed() + " " + var3.isAllowFlying() + " " + var3.isFlying());
      }
   };
   @EventLink
   public final dk<ft> Xl = var1 -> {
      if (this.Xb.xq()) {
         double var2 = 10.0;
         this.Xd.aKs = new Vector2d(180.0, 207.0);
         this.b(gh.kX, 1).c(() -> {
            double var10000 = this.Xd.atb.x;
            double var10001 = this.Xd.atb.y;
            double var10002 = this.Xd.aKs.x;
            double var10003 = this.Xd.aKs.y;
            double var10004 = (double)this.sj().pW();
            this.sj();
            RenderUtil.c(var10000, var10001, var10002, var10003, var10004, aef.su());
         });
         this.b(gh.kW).c(() -> RenderUtil.c(this.Xd.atb.x, this.Xd.atb.y, this.Xd.aKs.x, this.Xd.aKs.y, (double)this.sj().pW(), Color.BLACK));
         this.b(gh.kV).c(() -> RenderUtil.c(this.Xd.atb.x, this.Xd.atb.y, this.Xd.aKs.x, this.Xd.aKs.y, (double)this.sj().pW(), this.sj().so()));
         this.b(gh.kX, 1)
            .c(
               () -> {
                  aHu.fontRendererObj
                     .b(a.b + " 6 INDEV " + this.Xe.format(LocalDateTime.now()), this.Xd.atb.x + var2, this.Xd.atb.y + var2, new Color(255, 255, 0).getRGB());
                  aHu.fontRendererObj
                     .b(
                        "FPS: " + net.minecraft.client.d.Cu() + " [target " + aHu.Bs() + "]",
                        this.Xd.atb.x + var2,
                        this.Xd.atb.y + var2 * 2.0,
                        new Color(255, 255, 0).getRGB()
                     );
                  aHu.fontRendererObj.a("Debugger", this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 4.0, this.sj().sk().hashCode());
                  aHu.fontRendererObj.a("Hidden due to not in dev mode", this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 5.0, Color.WHITE.hashCode());
                  aHu.fontRendererObj.a("Hidden due to not in dev mode", this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 6.0, Color.WHITE.hashCode());
                  aHu.fontRendererObj.a("ESPs Amount: " + cf.hc.size(), this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 8.0, Color.WHITE.hashCode());
                  aHu.fontRendererObj.a("Performance", this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 9.0, this.sj().sk().hashCode());
                  aHu.fontRendererObj.a("ThreadLag: " + this.Xh, this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 16.0, Color.WHITE.hashCode());
                  aHu.fontRendererObj.a("Other", this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 18.0, this.sj().sk().hashCode());
                  aHu.fontRendererObj.a("Timer: " + aHu.bka.dDF, this.Xd.atb.x + var2, this.Xd.atb.y + var2 * 19.0, Color.WHITE.hashCode());
               }
            );
      }
   };
   @EventLink
   public final dk<ej> Xm = var1 -> {
      if (!this.Xi) {
         long var2 = System.currentTimeMillis();
         this.Xi = true;
         boolean var4 = aHu.bki.aUE % 100 == 0 && this.Xc.xq();
         aQf.execute(() -> {
            this.Xh = System.currentTimeMillis() - var2;
            this.Xi = false;
            if (var4) {
               ChatUtil.b("Displaying Calls: ");

               for (String var5 : Xg.keySet()) {
                  ChatUtil.b(var5 + ": " + Xg.get(var5));
               }

               Xg.clear();
            }
         });
      }
   };

   @Override
   public void onEnable() {
      this.Xf.clear();
   }
}
