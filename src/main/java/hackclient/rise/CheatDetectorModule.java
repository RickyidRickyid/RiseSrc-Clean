package hackclient.rise;

import lombok.Generated;

@gm(
   aliases = {"module.other.cheatdetector.name"},
   description = "module.other.cheatdetector.description",
   category = Category.PLAYER
)
public final class CheatDetectorModule extends gj {
   private final c WA = new c();
   public BooleanModeValue WB = new BooleanModeValue("Alert Type", this).add(new SubMode("ClientSide")).add(new SubMode("ServerSide")).cr("ClientSide");
   @EventLink
   public final dk<ej> WC = var0 -> a.a.n().F();
   @EventLink
   public final dk<Event_fi> WD = var0 -> a.a.n().M.values().forEach(var1 -> {
         if (var1 != null) {
            try {
               var1.a(var0.ds());
            } catch (NullPointerException var2) {
            }
         }
      });

   @Override
   public void onDisable() {
      a.a.n().M.clear();
   }

   @Override
   public void onEnable() {
      if (aHu.bkd != null) {
         a.a.n().M.clear();
         aHu.bkd.dGo.forEach(var0 -> {
            if (var0 instanceof net.minecraft.client.entity.b && var0 != aHu.bki) {
               a.a.n().H().b((net.minecraft.client.entity.b)var0);
            }
         });
      }
   }

   @Generated
   public c I() {
      return this.WA;
   }
}
