package net.minecraft.inventory;

import java.util.List;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class j extends b {
   public ab cWr = new k(this, "Enchant", true, 2);
   private final World cWs;
   private final net.minecraft.util.b cWt;
   private final Random cWu = new Random();
   public int cLN;
   public int[] cWv = new int[3];
   public int[] cWw = new int[]{-1, -1, -1};

   public j(net.minecraft.entity.player.g var1, World var2) {
      this(var1, var2, net.minecraft.util.b.dxd);
   }

   public j(net.minecraft.entity.player.g var1, World var2, net.minecraft.util.b var3) {
      this.cWs = var2;
      this.cWt = var3;
      this.cLN = var1.blH.acI();
      this.c(new l(this, this.cWr, 0, 15, 47));
      this.c(new m(this, this.cWr, 1, 35, 47));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.c(new ak(var1, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.c(new ak(var1, var6, 8 + var6 * 18, 142));
      }
   }

   @Override
   public void a(z var1) {
      super.a(var1);
      var1.a(this, 0, this.cWv[0]);
      var1.a(this, 1, this.cWv[1]);
      var1.a(this, 2, this.cWv[2]);
      var1.a(this, 3, this.cLN & -16);
      var1.a(this, 4, this.cWw[0]);
      var1.a(this, 5, this.cWw[1]);
      var1.a(this, 6, this.cWw[2]);
   }

   @Override
   public void adO() {
      super.adO();

      for (int var1 = 0; var1 < this.cWg.size(); var1++) {
         z var2 = this.cWg.get(var1);
         var2.a(this, 0, this.cWv[0]);
         var2.a(this, 1, this.cWv[1]);
         var2.a(this, 2, this.cWv[2]);
         var2.a(this, 3, this.cLN & -16);
         var2.a(this, 4, this.cWw[0]);
         var2.a(this, 5, this.cWw[1]);
         var2.a(this, 6, this.cWw[2]);
      }
   }

   @Override
   public void as(int var1, int var2) {
      if (var1 >= 0 && var1 <= 2) {
         this.cWv[var1] = var2;
      } else if (var1 == 3) {
         this.cLN = var2;
      } else if (var1 >= 4 && var1 <= 6) {
         this.cWw[var1 - 4] = var2;
      } else {
         super.as(var1, var2);
      }
   }

   @Override
   public void b(ab var1) {
      if (var1 == this.cWr) {
         ItemStack var2 = var1.fi(0);
         if (var2 != null && var2.afc()) {
            if (!this.cWs.dGM) {
               int var7 = 0;

               for (int var4 = -1; var4 <= 1; var4++) {
                  for (int var5 = -1; var5 <= 1; var5++) {
                     if ((var4 != 0 || var5 != 0) && this.cWs.aG(this.cWt.C(var5, 0, var4)) && this.cWs.aG(this.cWt.C(var5, 1, var4))) {
                        if (this.cWs.L(this.cWt.C(var5 * 2, 0, var4 * 2)).dg() == Blocks.cPp) {
                           var7++;
                        }

                        if (this.cWs.L(this.cWt.C(var5 * 2, 1, var4 * 2)).dg() == Blocks.cPp) {
                           var7++;
                        }

                        if (var5 != 0 && var4 != 0) {
                           if (this.cWs.L(this.cWt.C(var5 * 2, 0, var4)).dg() == Blocks.cPp) {
                              var7++;
                           }

                           if (this.cWs.L(this.cWt.C(var5 * 2, 1, var4)).dg() == Blocks.cPp) {
                              var7++;
                           }

                           if (this.cWs.L(this.cWt.C(var5, 0, var4 * 2)).dg() == Blocks.cPp) {
                              var7++;
                           }

                           if (this.cWs.L(this.cWt.C(var5, 1, var4 * 2)).dg() == Blocks.cPp) {
                              var7++;
                           }
                        }
                     }
                  }
               }

               this.cWu.setSeed((long)this.cLN);

               for (int var8 = 0; var8 < 3; var8++) {
                  this.cWv[var8] = net.minecraft.enchantment.l.a(this.cWu, var8, var7, var2);
                  this.cWw[var8] = -1;
                  if (this.cWv[var8] < var8 + 1) {
                     this.cWv[var8] = 0;
                  }
               }

               for (int var9 = 0; var9 < 3; var9++) {
                  if (this.cWv[var9] > 0) {
                     List var10 = this.a(var2, var9, this.cWv[var9]);
                     if (var10 != null && !var10.isEmpty()) {
                        net.minecraft.enchantment.g var6 = (net.minecraft.enchantment.g)var10.get(this.cWu.nextInt(var10.size()));
                        this.cWw[var9] = var6.cuc.ctU | var6.cud << 8;
                     }
                  }
               }

               this.adO();
            }
         } else {
            for (int var3 = 0; var3 < 3; var3++) {
               this.cWv[var3] = 0;
               this.cWw[var3] = -1;
            }
         }
      }
   }

   @Override
   public boolean c(EntityPlayer var1, int var2) {
      ItemStack var3 = this.cWr.fi(0);
      ItemStack var4 = this.cWr.fi(1);
      int var5 = var2 + 1;
      if ((var4 == null || var4.dap < var5) && !var1.cLJ.cNc) {
         return false;
      } else if (this.cWv[var2] > 0 && var3 != null && (var1.cLK >= var5 && var1.cLK >= this.cWv[var2] || var1.cLJ.cNc)) {
         if (!this.cWs.dGM) {
            List var6 = this.a(var3, var2, this.cWv[var2]);
            boolean var7 = var3.bP() == Items.cUf;
            if (var6 != null) {
               var1.fF(var5);
               if (var7) {
                  var3.r(Items.cVx);
               }

               for (int var8 = 0; var8 < var6.size(); var8++) {
                  net.minecraft.enchantment.g var9 = (net.minecraft.enchantment.g)var6.get(var8);
                  if (var7) {
                     Items.cVx.a(var3, var9);
                  } else {
                     var3.b(var9.cuc, var9.cud);
                  }
               }

               if (!var1.cLJ.cNc) {
                  var4.dap -= var5;
                  if (var4.dap <= 0) {
                     this.cWr.g(1, null);
                  }
               }

               var1.a(net.minecraft.stats.n.dtN);
               this.cWr.Mi();
               this.cLN = var1.acI();
               this.b(this.cWr);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private List<net.minecraft.enchantment.g> a(ItemStack var1, int var2, int var3) {
      this.cWu.setSeed((long)(this.cLN + var2));
      List var4 = net.minecraft.enchantment.l.b(this.cWu, var1, var3);
      if (var1.bP() == Items.cUf && var4 != null && var4.size() > 1) {
         var4.remove(this.cWu.nextInt(var4.size()));
      }

      return var4;
   }

   public int adS() {
      ItemStack var1 = this.cWr.fi(1);
      return var1 == null ? 0 : var1.dap;
   }

   @Override
   public void E(EntityPlayer var1) {
      super.E(var1);
      if (!this.cWs.dGM) {
         for (int var2 = 0; var2 < this.cWr.Zu(); var2++) {
            ItemStack var3 = this.cWr.fj(var2);
            if (var3 != null) {
               var1.d(var3, false);
            }
         }
      }
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWs.L(this.cWt).dg() == Blocks.cQU && var1.O((double)this.cWt.xf() + 0.5, (double)this.cWt.xg() + 0.5, (double)this.cWt.xj() + 0.5) <= 64.0;
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 == 0) {
            if (!this.a(var5, 2, 38, true)) {
               return null;
            }
         } else if (var2 == 1) {
            if (!this.a(var5, 2, 38, true)) {
               return null;
            }
         } else if (var5.bP() == Items.cUq && net.minecraft.item.b.fR(var5.yP()) == net.minecraft.item.b.cYd) {
            if (!this.a(var5, 1, 2, true)) {
               return null;
            }
         } else {
            if (this.cWa.get(0).Hv() || !this.cWa.get(0).H(var5)) {
               return null;
            }

            if (var5.aeV() && var5.dap == 1) {
               this.cWa.get(0).I(var5.aeS());
               var5.dap = 0;
            } else if (var5.dap >= 1) {
               this.cWa.get(0).I(new ItemStack(var5.bP(), 1, var5.yP()));
               var5.dap--;
            }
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
}
