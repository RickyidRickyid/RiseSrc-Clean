package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.bt;
import org.apache.commons.lang3.StringUtils;

public abstract class av extends e {
   protected final net.minecraft.entity.j cCS;
   protected boolean cCT;
   private final boolean cCU;
   private int cCV;
   private int cCW;
   private int cCX;

   public av(net.minecraft.entity.j var1, boolean var2) {
      this(var1, var2, false);
   }

   public av(net.minecraft.entity.j var1, boolean var2, boolean var3) {
      this.cCS = var1;
      this.cCT = var2;
      this.cCU = var3;
   }

   @Override
   public boolean Xp() {
      EntityLivingBase var1 = this.cCS.VI();
      if (var1 == null) {
         return false;
      } else if (!var1.UE()) {
         return false;
      } else {
         net.minecraft.scoreboard.l var2 = this.cCS.Wi();
         net.minecraft.scoreboard.l var3 = var1.Wi();
         if (var2 != null && var3 == var2) {
            return false;
         } else {
            double var4 = this.XH();
            if (this.cCS.U((Entity)var1) > var4 * var4) {
               return false;
            } else {
               if (this.cCT) {
                  if (this.cCS.VH().am(var1)) {
                     this.cCX = 0;
                  } else if (++this.cCX > 60) {
                     return false;
                  }
               }

               return !(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).cLJ.cMZ;
            }
         }
      }
   }

   protected double XH() {
      net.minecraft.entity.ai.attributes.e var1 = this.cCS.a(net.minecraft.entity.aj.czG);
      return var1 == null ? 16.0 : var1.Yn();
   }

   @Override
   public void Xs() {
      this.cCV = 0;
      this.cCW = 0;
      this.cCX = 0;
   }

   @Override
   public void Xq() {
      this.cCS.S(null);
   }

   public static boolean a(net.minecraft.entity.p var0, EntityLivingBase var1, boolean var2, boolean var3) {
      if (var1 == null) {
         return false;
      } else if (var1 == var0) {
         return false;
      } else if (!var1.UE()) {
         return false;
      } else if (!var0.i((Class<? extends EntityLivingBase>)var1.getClass())) {
         return false;
      } else {
         net.minecraft.scoreboard.l var4 = var0.Wi();
         net.minecraft.scoreboard.l var5 = var1.Wi();
         if (var4 != null && var5 == var4) {
            return false;
         } else {
            if (var0 instanceof net.minecraft.entity.ad && StringUtils.isNotEmpty(((net.minecraft.entity.ad)var0).Xl())) {
               if (var1 instanceof net.minecraft.entity.ad && ((net.minecraft.entity.ad)var0).Xl().equals(((net.minecraft.entity.ad)var1).Xl())) {
                  return false;
               }

               if (var1 == ((net.minecraft.entity.ad)var0).Xm()) {
                  return false;
               }
            } else if (var1 instanceof EntityPlayer && !var2 && ((EntityPlayer)var1).cLJ.cMZ) {
               return false;
            }

            return !var3 || var0.VH().am(var1);
         }
      }
   }

   protected boolean a(EntityLivingBase var1, boolean var2) {
      if (!a(this.cCS, var1, var2, this.cCT)) {
         return false;
      } else if (!this.cCS.ae(new net.minecraft.util.b(var1))) {
         return false;
      } else if (this.cCU) {
         if (--this.cCW <= 0) {
            this.cCV = 0;
         }

         if (this.cCV == 0) {
            this.cCV = this.X(var1) ? 1 : 2;
         }

         return this.cCV != 2;
      } else {
         return true;
      }
   }

   private boolean X(EntityLivingBase var1) {
      this.cCW = 10 + this.cCS.Wn().nextInt(5);
      net.minecraft.pathfinding.b var2 = this.cCS.VG().av(var1);
      if (var2 == null) {
         return false;
      } else {
         net.minecraft.pathfinding.h var3 = var2.ajo();
         if (var3 == null) {
            return false;
         } else {
            int var4 = var3.djA - bt.aI(var1.gW);
            int var5 = var3.djC - bt.aI(var1.gY);
            return (double)(var4 * var4 + var5 * var5) <= 2.25;
         }
      }
   }
}
