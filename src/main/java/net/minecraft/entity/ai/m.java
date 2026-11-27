package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class m extends e {
   private static final Logger cAM = LogManager.getLogger();
   final net.minecraft.entity.p cAN;
   private final Predicate<EntityLivingBase> cAO;
   private final ai cAP;
   private EntityLivingBase cAQ;
   private final Class<? extends EntityLivingBase> cAR;

   public m(net.minecraft.entity.p var1, Class<? extends EntityLivingBase> var2) {
      this.cAN = var1;
      this.cAR = var2;
      if (var1 instanceof net.minecraft.entity.j) {
         cAM.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
      }

      this.cAO = new n(this);
      this.cAP = new ai(var1);
   }

   @Override
   public boolean Xo() {
      double var1 = this.Xz();
      List var3 = this.cAN.bes.a(this.cAR, this.cAN.Ve().af(var1, 4.0, var1), this.cAO);
      Collections.sort(var3, this.cAP);
      if (var3.isEmpty()) {
         return false;
      } else {
         this.cAQ = (EntityLivingBase)var3.get(0);
         return true;
      }
   }

   @Override
   public boolean Xp() {
      EntityLivingBase var1 = this.cAN.VI();
      if (var1 == null) {
         return false;
      } else if (!var1.UE()) {
         return false;
      } else {
         double var2 = this.Xz();
         return !(this.cAN.U((Entity)var1) > var2 * var2)
            && (!(var1 instanceof net.minecraft.entity.player.e) || !((net.minecraft.entity.player.e)var1).cMp.amT());
      }
   }

   @Override
   public void Xs() {
      this.cAN.S(this.cAQ);
      super.Xs();
   }

   @Override
   public void Xq() {
      this.cAN.S(null);
      super.Xs();
   }

   protected double Xz() {
      net.minecraft.entity.ai.attributes.e var1 = this.cAN.a(net.minecraft.entity.aj.czG);
      return var1 == null ? 16.0 : var1.Yn();
   }
}
