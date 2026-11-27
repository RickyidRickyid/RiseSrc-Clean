package net.minecraft.util;

import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

public class ab implements Serializable {
   private final List<aa> dyi = Lists.newArrayList();
   private final EntityLivingBase dyj;
   private int dyk;
   private int dyl;
   private int dym;
   private boolean dyn;
   private boolean dyo;
   private String dyp;

   public ab(EntityLivingBase var1) {
      this.dyj = var1;
   }

   public void asA() {
      this.asF();
      if (this.dyj.isOnLadder()) {
         Block var1 = this.dyj.bes.L(new b(this.dyj.gW, this.dyj.Ve().dwY, this.dyj.gY)).dg();
         if (var1 == Blocks.cPM) {
            this.dyp = "ladder";
         } else if (var1 == Blocks.cQF) {
            this.dyp = "vines";
         }
      } else if (this.dyj.isInWater()) {
         this.dyp = "water";
      }
   }

   public void a(ad var1, float var2, float var3) {
      this.aX();
      this.asA();
      aa var4 = new aa(var1, this.dyj.aUE, var2, var3, this.dyp, this.dyj.cvA);
      this.dyi.add(var4);
      this.dyk = this.dyj.aUE;
      this.dyo = true;
      if (var4.asw() && !this.dyn && this.dyj.UE()) {
         this.dyn = true;
         this.dyl = this.dyj.aUE;
         this.dym = this.dyl;
         this.dyj.WV();
      }
   }

   public ba asB() {
      if (this.dyi.size() == 0) {
         return new t("death.attack.generic", this.dyj.yJ());
      } else {
         aa var1 = this.asD();
         aa var2 = this.dyi.get(this.dyi.size() - 1);
         ba var3 = var2.asy();
         Entity var4 = var2.asu().dl();
         Object var5;
         if (var1 != null && var2.asu() == ad.dyz) {
            ba var6 = var1.asy();
            if (var1.asu() == ad.dyz || var1.asu() == ad.dyA) {
               var5 = new t("death.fell.accident." + this.a(var1), this.dyj.yJ());
            } else if (var6 != null && (var3 == null || !var6.equals(var3))) {
               Entity var9 = var1.asu().dl();
               ItemStack var8 = var9 instanceof EntityLivingBase ? ((EntityLivingBase)var9).VW() : null;
               if (var8 != null && var8.aeZ()) {
                  var5 = new t("death.fell.assist.item", this.dyj.yJ(), var6, var8.Ey());
               } else {
                  var5 = new t("death.fell.assist", this.dyj.yJ(), var6);
               }
            } else if (var3 != null) {
               ItemStack var7 = var4 instanceof EntityLivingBase ? ((EntityLivingBase)var4).VW() : null;
               if (var7 != null && var7.aeZ()) {
                  var5 = new t("death.fell.finish.item", this.dyj.yJ(), var3, var7.Ey());
               } else {
                  var5 = new t("death.fell.finish", this.dyj.yJ(), var3);
               }
            } else {
               var5 = new t("death.fell.killer", this.dyj.yJ());
            }
         } else {
            var5 = var2.asu().ad(this.dyj);
         }

         return (ba)var5;
      }
   }

   public EntityLivingBase asC() {
      EntityLivingBase var1 = null;
      EntityPlayer var2 = null;
      float var3 = 0.0F;
      float var4 = 0.0F;

      for (aa var6 : this.dyi) {
         if (var6.asu().dl() instanceof EntityPlayer && (var2 == null || var6.asv() > var4)) {
            var4 = var6.asv();
            var2 = (EntityPlayer)var6.asu().dl();
         }

         if (var6.asu().dl() instanceof EntityLivingBase && (var1 == null || var6.asv() > var3)) {
            var3 = var6.asv();
            var1 = (EntityLivingBase)var6.asu().dl();
         }
      }

      return (EntityLivingBase)(var2 != null && var4 >= var3 / 3.0F ? var2 : var1);
   }

   private aa asD() {
      aa var1 = null;
      aa var2 = null;
      boolean var3 = false;
      float var4 = 0.0F;

      for (int var5 = 0; var5 < this.dyi.size(); var5++) {
         aa var6 = this.dyi.get(var5);
         aa var7 = var5 > 0 ? this.dyi.get(var5 - 1) : null;
         if ((var6.asu() == ad.dyz || var6.asu() == ad.dyA) && var6.asz() > 0.0F && (var1 == null || var6.asz() > var4)) {
            if (var5 > 0) {
               var1 = var7;
            } else {
               var1 = var6;
            }

            var4 = var6.asz();
         }

         if (var6.asx() != null && (var2 == null || var6.asv() > 0.0F)) {
            var2 = var6;
         }
      }

      return var4 > 5.0F && var1 != null ? var1 : null;
   }

   private String a(aa var1) {
      return var1.asx() == null ? "generic" : var1.asx();
   }

   public int asE() {
      return this.dyn ? this.dyj.aUE - this.dyl : this.dym - this.dyl;
   }

   private void asF() {
      this.dyp = null;
   }

   public void aX() {
      int var1 = this.dyn ? 300 : 100;
      if (this.dyo && (!this.dyj.UE() || this.dyj.aUE - this.dyk > var1)) {
         boolean var2 = this.dyn;
         this.dyo = false;
         this.dyn = false;
         this.dym = this.dyj.aUE;
         if (var2) {
            this.dyj.WW();
         }

         this.dyi.clear();
      }
   }

   public EntityLivingBase asG() {
      return this.dyj;
   }
}
