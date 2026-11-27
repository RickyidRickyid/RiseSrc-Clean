package hackclient.rise;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public final class AntiBot_Mode_hk extends aks<AntiBotModule> {
   private boolean rq;
   private final Set<UUID> rr = new HashSet<>();
   @EventLink
   public final dk<ej> rs = var1x -> {
      if (aHu.bkd != null && aHu.bki != null) {
         KillAuraModule var2x = this.e(KillAuraModule.class);
         EntityLivingBase var3 = var2x.jF;
         if (!this.rq && aHu.bki.aUE >= 150 && this.e(KillAuraModule.class).isEnabled() && var3 != null && !var3.cvw) {
            this.rr.clear();

            for (net.minecraft.client.network.o var5 : aHu.BG().IP()) {
               if (var5 != null && var5.IQ() != null) {
                  this.rr.add(var5.IQ().getId());
               }
            }

            this.rq = true;
         }

         for (EntityPlayer var8 : aHu.bkd.dGo) {
            if (var8 != aHu.bki) {
               if (!this.rq) {
                  a.a.x().c(this, var8);
               } else {
                  UUID var6 = var8.UX();
                  if (this.rr.contains(var6)) {
                     a.a.x().c(this, var8);
                  } else {
                     a.a.x().b(this, var8);
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<fh> rt = var1x -> {
      this.rq = false;
      this.rr.clear();
      a.a.x().a(this);
   };

   public AntiBot_Mode_hk(String var1, AntiBotModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.rq = false;
      this.rr.clear();
      a.a.x().a(this);
   }
}
