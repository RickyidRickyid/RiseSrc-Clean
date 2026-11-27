package net.minecraft.util;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import hackclient.rise.Event_ea;
import net.minecraft.client.settings.a;

public class cd extends cc {
   private final a dCJ;

   public cd(a var1) {
      this.dCJ = var1;
   }

   @Override
   public void auh() {
      this.dCI = 0.0F;
      this.cyp = 0.0F;
      if (this.dCJ.ckK.RQ()) {
         this.cyp++;
      }

      if (this.dCJ.ckM.RQ()) {
         this.cyp--;
      }

      if (this.dCJ.ckL.RQ()) {
         this.dCI++;
      }

      if (this.dCJ.ckN.RQ()) {
         this.dCI--;
      }

      this.gD = this.dCJ.ckO.RQ();
      boolean var1 = this.jr;
      this.jr = this.dCJ.ckP.RQ();
      this.gD = this.dCJ.ckO.RQ();
      this.jr = this.dCJ.ckP.RQ();
      Event_ea var2 = new Event_ea(this.cyp, this.dCI, this.gD, this.jr, 0.3);
      hackclient.rise.a.a.e().d(var2);
      double var3 = var2.getSneakSlowDownMultiplier();
      this.cyp = var2.getForward();
      this.dCI = var2.getStrafe();
      this.gD = var2.isJump();
      this.jr = var2.isSneak();
      ProtocolVersion var5 = ViaLoadingBase.getInstance().getTargetVersion();
      if (var5.newerThanOrEqualTo(ProtocolVersion.v1_14) ? (var5.newerThanOrEqualTo(ProtocolVersion.v1_15) ? var1 : this.jr || var1) : this.jr) {
         this.dCI = (float)((double)this.dCI * var3);
         this.cyp = (float)((double)this.cyp * var3);
      }
   }
}
