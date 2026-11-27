package hackclient.rise;

import net.minecraft.entity.player.EntityPlayer;

public class AntiBot_Mode_hp extends aks<AntiBotModule> {
   @EventLink
   public final dk<ej> ry = var1x -> {
      if (aHu.bkd != null && aHu.bki != null) {
         for (EntityPlayer var3 : aHu.bkd.dGo) {
            if (var3 != aHu.bki) {
               net.minecraft.client.network.o var4 = aHu.BG().d(var3.UX());
               if (var4 == null) {
                  a.a.x().b(this, var3);
               } else {
                  a.a.x().c(this, var3);
               }
            }
         }
      }
   };
   @EventLink
   public final dk<fh> rz = var1x -> a.a.x().a(this);
   @EventLink
   public final dk<Event_fe> rA = var1x -> a.a.x().a(this);

   public AntiBot_Mode_hp(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      a.a.x().a(this);
   }
}
