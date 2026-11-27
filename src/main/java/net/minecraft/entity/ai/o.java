package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class o extends e {
   private static final Logger cAT = LogManager.getLogger();
   final net.minecraft.entity.p cAU;
   private final Predicate<Entity> cAV;
   private final ai cAW;
   private EntityLivingBase cAX;

   public o(net.minecraft.entity.p var1) {
      this.cAU = var1;
      if (var1 instanceof net.minecraft.entity.j) {
         cAT.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
      }

      this.cAV = new p(this);
      this.cAW = new ai(var1);
   }

   @Override
   public boolean Xo() {
      double var1 = this.XA();
      List var3 = this.cAU.bes.a(EntityPlayer.class, this.cAU.Ve().af(var1, 4.0, var1), this.cAV);
      Collections.sort(var3, this.cAW);
      if (var3.isEmpty()) {
         return false;
      } else {
         this.cAX = (EntityLivingBase)var3.get(0);
         return true;
      }
   }

   @Override
   public boolean Xp() {
      EntityLivingBase var1 = this.cAU.VI();
      if (var1 == null) {
         return false;
      } else if (!var1.UE()) {
         return false;
      } else if (var1 instanceof EntityPlayer && ((EntityPlayer)var1).cLJ.cMZ) {
         return false;
      } else {
         net.minecraft.scoreboard.l var2 = this.cAU.Wi();
         net.minecraft.scoreboard.l var3 = var1.Wi();
         if (var2 != null && var3 == var2) {
            return false;
         } else {
            double var4 = this.XA();
            return !(this.cAU.U((Entity)var1) > var4 * var4)
               && (!(var1 instanceof net.minecraft.entity.player.e) || !((net.minecraft.entity.player.e)var1).cMp.amT());
         }
      }
   }

   @Override
   public void Xs() {
      this.cAU.S(this.cAX);
      super.Xs();
   }

   @Override
   public void Xq() {
      this.cAU.S(null);
      super.Xs();
   }

   protected double XA() {
      net.minecraft.entity.ai.attributes.e var1 = this.cAU.a(net.minecraft.entity.aj.czG);
      return var1 == null ? 16.0 : var1.Yn();
   }
}
