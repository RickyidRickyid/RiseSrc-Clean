package net.minecraft.inventory;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;

public abstract class b {
   public List<ItemStack> cVZ = Lists.newArrayList();
   public List<ak> cWa = Lists.newArrayList();
   public int cWb;
   public short cWc;
   private int cWd = -1;
   private int cWe;
   private final Set<ak> cWf = Sets.newHashSet();
   protected List<z> cWg = Lists.newArrayList();
   private final Set<EntityPlayer> cWh = Sets.newHashSet();

   protected ak c(ak var1) {
      var1.cXA = this.cWa.size();
      this.cWa.add(var1);
      this.cVZ.add(null);
      return var1;
   }

   public void a(z var1) {
      if (this.cWg.contains(var1)) {
         throw new IllegalArgumentException("Listener already listening");
      } else {
         this.cWg.add(var1);
         var1.a(this, this.adN());
         this.adO();
      }
   }

   public void b(z var1) {
      this.cWg.remove(var1);
   }

   public List<ItemStack> adN() {
      ArrayList var1 = Lists.newArrayList();

      for (int var2 = 0; var2 < this.cWa.size(); var2++) {
         var1.add(this.cWa.get(var2).lN());
      }

      return var1;
   }

   public void adO() {
      for (int var1 = 0; var1 < this.cWa.size(); var1++) {
         ItemStack var2 = this.cWa.get(var1).lN();
         ItemStack var3 = this.cVZ.get(var1);
         if (!ItemStack.d(var3, var2)) {
            var3 = var2 == null ? null : var2.aeS();
            this.cVZ.set(var1, var3);

            for (int var4 = 0; var4 < this.cWg.size(); var4++) {
               this.cWg.get(var4).a(this, var1, var3);
            }
         }
      }
   }

   public boolean c(EntityPlayer var1, int var2) {
      return false;
   }

   public ak b(ab var1, int var2) {
      for (int var3 = 0; var3 < this.cWa.size(); var3++) {
         ak var4 = this.cWa.get(var3);
         if (var4.a(var1, var2)) {
            return var4;
         }
      }

      return null;
   }

   public ak fM(int var1) {
      return this.cWa.get(var1);
   }

   public ItemStack a(EntityPlayer var1, int var2) {
      ak var3 = this.cWa.get(var2);
      return var3 != null ? var3.lN() : null;
   }

   public ItemStack a(int var1, int var2, int var3, EntityPlayer var4) {
      ItemStack var5 = null;
      net.minecraft.entity.player.g var6 = var4.cLn;
      if (var3 == 5) {
         int var7 = this.cWe;
         this.cWe = fO(var2);
         if ((var7 != 1 || this.cWe != 2) && var7 != this.cWe) {
            this.adP();
         } else if (var6.bO() == null) {
            this.adP();
         } else if (this.cWe == 0) {
            this.cWd = fN(var2);
            if (a(this.cWd, var4)) {
               this.cWe = 1;
               this.cWf.clear();
            } else {
               this.adP();
            }
         } else if (this.cWe == 1) {
            ak var8 = this.cWa.get(var1);
            if (var8 != null && a(var8, var6.bO(), true) && var8.H(var6.bO()) && var6.bO().dap > this.cWf.size() && this.b(var8)) {
               this.cWf.add(var8);
            }
         } else if (this.cWe == 2) {
            if (!this.cWf.isEmpty()) {
               ItemStack var22 = var6.bO().aeS();
               int var9 = var6.bO().dap;

               for (ak var11 : this.cWf) {
                  if (var11 != null && a(var11, var6.bO(), true) && var11.H(var6.bO()) && var6.bO().dap >= this.cWf.size() && this.b(var11)) {
                     ItemStack var12 = var22.aeS();
                     int var13 = var11.Hv() ? var11.lN().dap : 0;
                     a(this.cWf, this.cWd, var12, var13);
                     if (var12.dap > var12.aeN()) {
                        var12.dap = var12.aeN();
                     }

                     if (var12.dap > var11.J(var12)) {
                        var12.dap = var11.J(var12);
                     }

                     var9 -= var12.dap - var13;
                     var11.I(var12);
                  }
               }

               var22.dap = var9;
               if (var22.dap <= 0) {
                  var22 = null;
               }

               var6.e(var22);
            }

            this.adP();
         } else {
            this.adP();
         }
      } else if (this.cWe != 0) {
         this.adP();
      } else if ((var3 == 0 || var3 == 1) && (var2 == 0 || var2 == 1)) {
         if (var1 == -999) {
            if (var6.bO() != null) {
               if (var2 == 0) {
                  var4.d(var6.bO(), true);
                  var6.e(null);
               }

               if (var2 == 1) {
                  var4.d(var6.bO().ge(1), true);
                  if (var6.bO().dap == 0) {
                     var6.e(null);
                  }
               }
            }
         } else if (var3 == 1) {
            if (var1 < 0) {
               return null;
            }

            ak var20 = this.cWa.get(var1);
            if (var20 != null && var20.G(var4)) {
               ItemStack var27 = this.a(var4, var1);
               if (var27 != null) {
                  Item var32 = var27.bP();
                  var5 = var27.aeS();
                  if (var20.lN() != null && var20.lN().bP() == var32) {
                     this.a(var1, var2, true, var4);
                  }
               }
            }
         } else {
            if (var1 < 0) {
               return null;
            }

            ak var21 = this.cWa.get(var1);
            if (var21 != null) {
               ItemStack var28 = var21.lN();
               ItemStack var33 = var6.bO();
               if (var28 != null) {
                  var5 = var28.aeS();
               }

               if (var28 == null) {
                  if (var33 != null && var21.H(var33)) {
                     int var39 = var2 == 0 ? var33.dap : 1;
                     if (var39 > var21.J(var33)) {
                        var39 = var21.J(var33);
                     }

                     if (var33.dap >= var39) {
                        var21.I(var33.ge(var39));
                     }

                     if (var33.dap == 0) {
                        var6.e(null);
                     }
                  }
               } else if (var21.G(var4)) {
                  if (var33 == null) {
                     int var38 = var2 == 0 ? var28.dap : (var28.dap + 1) / 2;
                     ItemStack var42 = var21.cf(var38);
                     var6.e(var42);
                     if (var28.dap == 0) {
                        var21.I(null);
                     }

                     var21.a(var4, var6.bO());
                  } else if (var21.H(var33)) {
                     if (var28.bP() == var33.bP() && var28.yP() == var33.yP() && ItemStack.c(var28, var33)) {
                        int var37 = var2 == 0 ? var33.dap : 1;
                        if (var37 > var21.J(var33) - var28.dap) {
                           var37 = var21.J(var33) - var28.dap;
                        }

                        if (var37 > var33.aeN() - var28.dap) {
                           var37 = var33.aeN() - var28.dap;
                        }

                        var33.ge(var37);
                        if (var33.dap == 0) {
                           var6.e(null);
                        }

                        var28.dap += var37;
                     } else if (var33.dap <= var21.J(var33)) {
                        var21.I(var33);
                        var6.e(var28);
                     }
                  } else if (var28.bP() == var33.bP() && var33.aeN() > 1 && (!var28.aee() || var28.yP() == var33.yP()) && ItemStack.c(var28, var33)) {
                     int var36 = var28.dap;
                     if (var36 > 0 && var36 + var33.dap <= var33.aeN()) {
                        var33.dap += var36;
                        var28 = var21.cf(var36);
                        if (var28.dap == 0) {
                           var21.I(null);
                        }

                        var21.a(var4, var6.bO());
                     }
                  }
               }

               var21.Hw();
            }
         }
      } else if (var3 == 2 && var2 >= 0 && var2 < 9) {
         ak var19 = this.cWa.get(var1);
         if (var19.G(var4)) {
            ItemStack var26 = var6.fi(var2);
            boolean var31 = var26 == null || var19.cXz == var6 && var19.H(var26);
            int var35 = -1;
            if (!var31) {
               var35 = var6.adt();
               var31 = var35 > -1;
            }

            if (var19.Hv() && var31) {
               ItemStack var41 = var19.lN();
               var6.g(var2, var41.aeS());
               if ((var19.cXz != var6 || !var19.H(var26)) && var26 != null) {
                  if (var35 > -1) {
                     var6.ah(var26);
                     var19.cf(var41.dap);
                     var19.I(null);
                     var19.a(var4, var41);
                  }
               } else {
                  var19.cf(var41.dap);
                  var19.I(var26);
                  var19.a(var4, var41);
               }
            } else if (!var19.Hv() && var26 != null && var19.H(var26)) {
               var6.g(var2, null);
               var19.I(var26);
            }
         }
      } else if (var3 == 3 && var4.cLJ.cNc && var6.bO() == null && var1 >= 0) {
         ak var18 = this.cWa.get(var1);
         if (var18 != null && var18.Hv()) {
            ItemStack var25 = var18.lN().aeS();
            var25.dap = var25.aeN();
            var6.e(var25);
         }
      } else if (var3 == 4 && var6.bO() == null && var1 >= 0) {
         ak var17 = this.cWa.get(var1);
         if (var17 != null && var17.Hv() && var17.G(var4)) {
            ItemStack var24 = var17.cf(var2 == 0 ? 1 : var17.lN().dap);
            var17.a(var4, var24);
            var4.d(var24, true);
         }
      } else if (var3 == 6 && var1 >= 0) {
         ak var16 = this.cWa.get(var1);
         ItemStack var23 = var6.bO();
         if (var23 != null && (var16 == null || !var16.Hv() || !var16.G(var4))) {
            int var30 = var2 == 0 ? 0 : this.cWa.size() - 1;
            int var34 = var2 == 0 ? 1 : -1;

            for (int var40 = 0; var40 < 2; var40++) {
               for (int var43 = var30; var43 >= 0 && var43 < this.cWa.size() && var23.dap < var23.aeN(); var43 += var34) {
                  ak var44 = this.cWa.get(var43);
                  if (var44.Hv() && a(var44, var23, true) && var44.G(var4) && this.a(var23, var44) && (var40 != 0 || var44.lN().dap != var44.lN().aeN())) {
                     int var14 = Math.min(var23.aeN() - var23.dap, var44.lN().dap);
                     ItemStack var15 = var44.cf(var14);
                     var23.dap += var14;
                     if (var15.dap <= 0) {
                        var44.I(null);
                     }

                     var44.a(var4, var15);
                  }
               }
            }
         }

         this.adO();
      }

      return var5;
   }

   public boolean a(ItemStack var1, ak var2) {
      return true;
   }

   protected void a(int var1, int var2, boolean var3, EntityPlayer var4) {
      this.a(var1, var2, 1, var4);
   }

   public void E(EntityPlayer var1) {
      net.minecraft.entity.player.g var2 = var1.cLn;
      if (var2.bO() != null) {
         var1.d(var2.bO(), false);
         var2.e(null);
      }
   }

   public void b(ab var1) {
      this.adO();
   }

   public void i(int var1, ItemStack var2) {
      this.fM(var1).I(var2);
   }

   public void a(ItemStack[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         this.fM(var2).I(var1[var2]);
      }
   }

   public void as(int var1, int var2) {
   }

   public short b(net.minecraft.entity.player.g var1) {
      if (!ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)) {
         this.cWc++;
      }

      return this.cWc;
   }

   public boolean F(EntityPlayer var1) {
      return !this.cWh.contains(var1);
   }

   public void c(EntityPlayer var1, boolean var2) {
      if (var2) {
         this.cWh.remove(var1);
      } else {
         this.cWh.add(var1);
      }
   }

   public abstract boolean i(EntityPlayer var1);

   protected boolean a(ItemStack var1, int var2, int var3, boolean var4) {
      boolean var5 = false;
      int var6 = var2;
      if (var4) {
         var6 = var3 - 1;
      }

      if (var1.aeO()) {
         while (var1.dap > 0 && (!var4 && var6 < var3 || var4 && var6 >= var2)) {
            ak var7 = this.cWa.get(var6);
            ItemStack var8 = var7.lN();
            if (var8 != null && var8.bP() == var1.bP() && (!var1.aee() || var1.yP() == var8.yP()) && ItemStack.c(var1, var8)) {
               int var9 = var8.dap + var1.dap;
               if (var9 <= var1.aeN()) {
                  var1.dap = 0;
                  var8.dap = var9;
                  var7.Hw();
                  var5 = true;
               } else if (var8.dap < var1.aeN()) {
                  var1.dap = var1.dap - (var1.aeN() - var8.dap);
                  var8.dap = var1.aeN();
                  var7.Hw();
                  var5 = true;
               }
            }

            if (var4) {
               var6--;
            } else {
               var6++;
            }
         }
      }

      if (var1.dap > 0) {
         if (var4) {
            var6 = var3 - 1;
         } else {
            var6 = var2;
         }

         while (!var4 && var6 < var3 || var4 && var6 >= var2) {
            ak var11 = this.cWa.get(var6);
            ItemStack var12 = var11.lN();
            if (var12 == null) {
               var11.I(var1.aeS());
               var11.Hw();
               var1.dap = 0;
               var5 = true;
               break;
            }

            if (var4) {
               var6--;
            } else {
               var6++;
            }
         }
      }

      return var5;
   }

   public static int fN(int var0) {
      return var0 >> 2 & 3;
   }

   public static int fO(int var0) {
      return var0 & 3;
   }

   public static int at(int var0, int var1) {
      return var0 & 3 | (var1 & 3) << 2;
   }

   public static boolean a(int var0, EntityPlayer var1) {
      return var0 == 0 || var0 == 1 || var0 == 2 && var1.cLJ.cNc;
   }

   protected void adP() {
      this.cWe = 0;
      this.cWf.clear();
   }

   public static boolean a(ak var0, ItemStack var1, boolean var2) {
      boolean var3 = var0 == null || !var0.Hv();
      if (var0 != null && var0.Hv() && var1 != null && var1.aJ(var0.lN()) && ItemStack.c(var0.lN(), var1)) {
         int var10002 = var2 ? 0 : var1.dap;
         var3 |= var0.lN().dap + var10002 <= var1.aeN();
      }

      return var3;
   }

   public static void a(Set<ak> var0, int var1, ItemStack var2, int var3) {
      switch (var1) {
         case 0:
            var2.dap = bt.bL((float)var2.dap / (float)var0.size());
            break;
         case 1:
            var2.dap = 1;
            break;
         case 2:
            var2.dap = var2.bP().aed();
      }

      var2.dap += var3;
   }

   public boolean b(ak var1) {
      return true;
   }

   public static int d(net.minecraft.tileentity.d var0) {
      return var0 instanceof ab ? c((ab)var0) : 0;
   }

   public static int c(ab var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var1 = 0;
         float var2 = 0.0F;

         for (int var3 = 0; var3 < var0.Zu(); var3++) {
            ItemStack var4 = var0.fi(var3);
            if (var4 != null) {
               var2 += (float)var4.dap / (float)Math.min(var0.Zv(), var4.aeN());
               var1++;
            }
         }

         var2 /= (float)var0.Zu();
         return bt.bL(var2 * 14.0F) + (var1 > 0 ? 1 : 0);
      }
   }
}
