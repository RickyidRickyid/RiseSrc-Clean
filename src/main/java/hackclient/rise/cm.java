package hackclient.rise;

import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class cm implements aeh {
   public cn hP;
   public Entity by;
   public int hQ;
   public static KillAuraModule gj;
   public static TeleportAuraModule hR;

   public cm(cn var1) {
      this.hP = var1;
      this.hQ = aHu.bki.aUE;
   }

   public void co() {
   }

   public void cp() {
   }

   public void a(EntityPlayer var1, net.minecraft.client.model.f var2) {
   }

   public void cq() {
      if (gj == null) {
         gj = this.e(KillAuraModule.class);
      }

      if (hR == null) {
         hR = this.e(TeleportAuraModule.class);
      }

      if (gj.jF != null) {
         this.by = gj.jF;
      } else if (hR.jF != null) {
         this.by = hR.jF;
      } else {
         this.by = null;
      }
   }

   public Color a(EntityLivingBase var1) {
      Color var2 = this.hP.cr();
      if (var1 == null) {
         return var2;
      } else {
         if (var1.cxN > 0) {
            var2 = this.hP.cs();
         } else if (this.by == var1) {
            var2 = this.hP.ct();
         }

         return var2;
      }
   }
}
