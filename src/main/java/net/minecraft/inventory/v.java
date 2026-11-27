package net.minecraft.inventory;

import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class v extends b {
   private static final Logger cWP = LogManager.getLogger();
   private final ab cWQ = new ae();
   final ab cWR = new w(this, "Repair", true, 2);
   private final World cWS;
   private final net.minecraft.util.b cWT;
   public int cWU;
   int cWV;
   private String cWW;
   private final EntityPlayer cWX;

   public v(net.minecraft.entity.player.g var1, World var2, EntityPlayer var3) {
      this(var1, var2, net.minecraft.util.b.dxd, var3);
   }

   public v(net.minecraft.entity.player.g var1, World var2, net.minecraft.util.b var3, EntityPlayer var4) {
      this.cWT = var3;
      this.cWS = var2;
      this.cWX = var4;
      this.c(new ak(this.cWR, 0, 27, 47));
      this.c(new ak(this.cWR, 1, 76, 47));
      this.c(new x(this, this.cWQ, 2, 134, 47, var2, var3));

      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.c(new ak(var1, var6 + var5 * 9 + 9, 8 + var6 * 18, 84 + var5 * 18));
         }
      }

      for (int var7 = 0; var7 < 9; var7++) {
         this.c(new ak(var1, var7, 8 + var7 * 18, 142));
      }
   }

   @Override
   public void b(ab var1) {
      super.b(var1);
      if (var1 == this.cWR) {
         this.adV();
      }
   }

   public void adV() {
      boolean var1 = false;
      boolean var2 = true;
      boolean var3 = true;
      boolean var4 = true;
      byte var5 = 2;
      boolean var6 = true;
      boolean var7 = true;
      ItemStack var8 = this.cWR.fi(0);
      this.cWU = 1;
      int var9 = 0;
      int var10 = 0;
      byte var11 = 0;
      if (var8 == null) {
         this.cWQ.g(0, null);
         this.cWU = 0;
      } else {
         ItemStack var12 = var8.aeS();
         ItemStack var13 = this.cWR.fi(1);
         Map var14 = net.minecraft.enchantment.l.U(var12);
         boolean var15 = false;
         var10 = var10 + var8.afh() + (var13 == null ? 0 : var13.afh());
         this.cWV = 0;
         if (var13 != null) {
            var15 = var13.bP() == Items.cVx && Items.cVx.aD(var13).afE() > 0;
            if (var12.aeP() && var12.bP().b(var8, var13)) {
               int var29 = Math.min(var12.aeR(), var12.aef() / 4);
               if (var29 <= 0) {
                  this.cWQ.g(0, null);
                  this.cWU = 0;
                  return;
               }

               int var33;
               for (var33 = 0; var29 > 0 && var33 < var13.dap; var33++) {
                  int var35 = var12.aeR() - var29;
                  var12.gf(var35);
                  var9++;
                  var29 = Math.min(var12.aeR(), var12.aef() / 4);
               }

               this.cWV = var33;
            } else {
               if (!var15 && (var12.bP() != var13.bP() || !var12.aeP())) {
                  this.cWQ.g(0, null);
                  this.cWU = 0;
                  return;
               }

               if (var12.aeP() && !var15) {
                  int var16 = var8.aef() - var8.aeR();
                  int var17 = var13.aef() - var13.aeR();
                  int var18 = var17 + var12.aef() * 12 / 100;
                  int var19 = var16 + var18;
                  int var20 = var12.aef() - var19;
                  if (var20 < 0) {
                     var20 = 0;
                  }

                  if (var20 < var12.yP()) {
                     var12.gf(var20);
                     var9 += 2;
                  }
               }

               Map var28 = net.minecraft.enchantment.l.U(var13);

               for (int var34 : var28.keySet()) {
                  net.minecraft.enchantment.a var36 = net.minecraft.enchantment.a.eh(var34);
                  if (var36 != null) {
                     int var37 = var14.containsKey(var34) ? (Integer)var14.get(var34) : 0;
                     int var21 = (Integer)var28.get(var34);
                     int var22;
                     if (var37 == var21) {
                        var22 = ++var21;
                     } else {
                        var22 = Math.max(var21, var37);
                     }

                     var21 = var22;
                     boolean var23 = var36.T(var8);
                     if (this.cWX.cLJ.cNc || var8.bP() == Items.cVx) {
                        var23 = true;
                     }

                     for (int var25 : var14.keySet()) {
                        if (var25 != var34 && !var36.a(net.minecraft.enchantment.a.eh(var25))) {
                           var23 = false;
                           var9++;
                        }
                     }

                     if (var23) {
                        if (var22 > var36.TQ()) {
                           var21 = var36.TQ();
                        }

                        var14.put(var34, var21);
                        int var40 = 0;
                        switch (var36.CX()) {
                           case 1:
                              var40 = 8;
                              break;
                           case 2:
                              var40 = 4;
                           case 3:
                           case 4:
                           case 6:
                           case 7:
                           case 8:
                           case 9:
                           default:
                              break;
                           case 5:
                              var40 = 2;
                              break;
                           case 10:
                              var40 = 1;
                        }

                        if (var15) {
                           var40 = Math.max(1, var40 / 2);
                        }

                        var9 += var40 * var21;
                     }
                  }
               }
            }
         }

         if (StringUtils.isBlank(this.cWW)) {
            if (var8.aeZ()) {
               var11 = 1;
               var9 += var11;
               var12.aeY();
            }
         } else if (!this.cWW.equals(var8.getDisplayName())) {
            var11 = 1;
            var9 += var11;
            var12.eB(this.cWW);
         }

         this.cWU = var10 + var9;
         if (var9 <= 0) {
            var12 = null;
         }

         if (var11 == var9 && var11 > 0 && this.cWU >= 40) {
            this.cWU = 39;
         }

         if (this.cWU >= 40 && !this.cWX.cLJ.cNc) {
            var12 = null;
         }

         if (var12 != null) {
            int var30 = var12.afh();
            if (var13 != null && var30 < var13.afh()) {
               var30 = var13.afh();
            }

            var30 = var30 * 2 + 1;
            var12.gg(var30);
            net.minecraft.enchantment.l.a(var14, var12);
         }

         this.cWQ.g(0, var12);
         this.adO();
      }
   }

   @Override
   public void a(z var1) {
      super.a(var1);
      var1.a(this, 0, this.cWU);
   }

   @Override
   public void as(int var1, int var2) {
      if (var1 == 0) {
         this.cWU = var2;
      }
   }

   @Override
   public void E(EntityPlayer var1) {
      super.E(var1);
      if (!this.cWS.dGM) {
         for (int var2 = 0; var2 < this.cWR.Zu(); var2++) {
            ItemStack var3 = this.cWR.fj(var2);
            if (var3 != null) {
               var1.d(var3, false);
            }
         }
      }
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWS.L(this.cWT).dg() == Blocks.cRx && var1.O((double)this.cWT.xf() + 0.5, (double)this.cWT.xg() + 0.5, (double)this.cWT.xj() + 0.5) <= 64.0;
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 == 2) {
            if (!this.a(var5, 3, 39, true)) {
               return null;
            }

            var4.a(var5, var3);
         } else if (var2 != 0 && var2 != 1) {
            if (var2 >= 3 && var2 < 39 && !this.a(var5, 0, 2, false)) {
               return null;
            }
         } else if (!this.a(var5, 3, 39, false)) {
            return null;
         }

         if (var5.dap == 0) {
            var4.I(null);
         } else {
            var4.Hw();
         }

         if (var5.dap == var3.dap) {
            return null;
         }

         var4.a(var1, var5);
      }

      return var3;
   }

   public void eu(String var1) {
      this.cWW = var1;
      if (this.fM(2).Hv()) {
         ItemStack var2 = this.fM(2).lN();
         if (StringUtils.isBlank(var1)) {
            var2.aeY();
         } else {
            var2.eB(this.cWW);
         }
      }

      this.adV();
   }
}
