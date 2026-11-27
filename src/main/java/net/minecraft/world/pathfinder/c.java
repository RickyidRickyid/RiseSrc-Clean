package net.minecraft.world.pathfinder;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.pathfinding.h;
import net.minecraft.util.bt;
import net.minecraft.util.g;
import net.minecraft.world.l;

public class c extends a {
   private boolean dWr;
   private boolean dWs;
   private boolean dWt;
   private boolean dWu;
   private boolean dWv;

   @Override
   public void a(l var1, Entity var2) {
      super.a(var1, var2);
      this.dWv = this.dWt;
   }

   @Override
   public void azY() {
      super.azY();
      this.dWt = this.dWv;
   }

   @Override
   public h aG(Entity var1) {
      int var2;
      if (this.dWu && var1.isInWater()) {
         var2 = (int)var1.Ve().dwY;
         g var3 = new g(bt.aI(var1.gW), var2, bt.aI(var1.gY));

         for (Block var4 = this.dWm.L(var3).dg(); var4 == Blocks.cOA || var4 == Blocks.cOB; var4 = this.dWm.L(var3).dg()) {
            var3.E(bt.aI(var1.gW), ++var2, bt.aI(var1.gY));
         }

         this.dWt = false;
      } else {
         var2 = bt.aI(var1.Ve().dwY + 0.5);
      }

      return this.ag(bt.aI(var1.Ve().dwX), var2, bt.aI(var1.Ve().dwZ));
   }

   @Override
   public h b(Entity var1, double var2, double var4, double var6) {
      return this.ag(bt.aI(var2 - (double)(var1.width / 2.0F)), bt.aI(var4), bt.aI(var6 - (double)(var1.width / 2.0F)));
   }

   @Override
   public int a(h[] var1, Entity var2, h var3, h var4, float var5) {
      int var6 = 0;
      byte var7 = 0;
      if (this.c(var2, var3.djA, var3.djB + 1, var3.djC) == 1) {
         var7 = 1;
      }

      h var8 = this.a(var2, var3.djA, var3.djB, var3.djC + 1, var7);
      h var9 = this.a(var2, var3.djA - 1, var3.djB, var3.djC, var7);
      h var10 = this.a(var2, var3.djA + 1, var3.djB, var3.djC, var7);
      h var11 = this.a(var2, var3.djA, var3.djB, var3.djC - 1, var7);
      if (var8 != null && !var8.djI && var8.b(var4) < var5) {
         var1[var6++] = var8;
      }

      if (var9 != null && !var9.djI && var9.b(var4) < var5) {
         var1[var6++] = var9;
      }

      if (var10 != null && !var10.djI && var10.b(var4) < var5) {
         var1[var6++] = var10;
      }

      if (var11 != null && !var11.djI && var11.b(var4) < var5) {
         var1[var6++] = var11;
      }

      return var6;
   }

   private h a(Entity var1, int var2, int var3, int var4, int var5) {
      h var6 = null;
      int var7 = this.c(var1, var2, var3, var4);
      if (var7 == 2) {
         return this.ag(var2, var3, var4);
      } else {
         if (var7 == 1) {
            var6 = this.ag(var2, var3, var4);
         }

         if (var6 == null && var5 > 0 && var7 != -3 && var7 != -4 && this.c(var1, var2, var3 + var5, var4) == 1) {
            var6 = this.ag(var2, var3 + var5, var4);
            var3 += var5;
         }

         if (var6 != null) {
            int var8 = 0;

            int var9;
            for (var9 = 0; var3 > 0; var6 = this.ag(var2, var3, var4)) {
               var9 = this.c(var1, var2, var3 - 1, var4);
               if (this.dWt && var9 == -1) {
                  return null;
               }

               if (var9 != 1) {
                  break;
               }

               if (var8++ >= var1.US()) {
                  return null;
               }

               if (--var3 <= 0) {
                  return null;
               }
            }

            if (var9 == -2) {
               return null;
            }
         }

         return var6;
      }
   }

   private int c(Entity var1, int var2, int var3, int var4) {
      return a(this.dWm, var1, var2, var3, var4, this.dWo, this.dWp, this.dWq, this.dWt, this.dWs, this.dWr);
   }

   public static int a(l var0, Entity var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10) {
      boolean var11 = false;
      net.minecraft.util.b var12 = new net.minecraft.util.b(var1);
      g var13 = new g();

      for (int var14 = var2; var14 < var2 + var5; var14++) {
         for (int var15 = var3; var15 < var3 + var6; var15++) {
            for (int var16 = var4; var16 < var4 + var7; var16++) {
               var13.E(var14, var15, var16);
               Block var17 = var0.L(var13).dg();
               if (var17.xO() != Material.bhM) {
                  if (var17 == Blocks.cQv || var17 == Blocks.cRO) {
                     var11 = true;
                  } else if (var17 != Blocks.cOA && var17 != Blocks.cOB) {
                     if (!var10 && var17 instanceof BlockDoor && var17.xO() == Material.bhP) {
                        return 0;
                     }
                  } else {
                     if (var8) {
                        return -1;
                     }

                     var11 = true;
                  }

                  if (var1.bes.L(var13).dg() instanceof BlockRailBase) {
                     if (!(var1.bes.L(var12).dg() instanceof BlockRailBase) && !(var1.bes.L(var12.arK()).dg() instanceof BlockRailBase)) {
                        return -3;
                     }
                  } else if (!var17.a(var0, var13) && (!var9 || !(var17 instanceof BlockDoor) || var17.xO() != Material.bhP)) {
                     if (var17 instanceof BlockFence || var17 instanceof BlockFenceGate || var17 instanceof BlockWall) {
                        return -3;
                     }

                     if (var17 == Blocks.cQv || var17 == Blocks.cRO) {
                        return -4;
                     }

                     Material var18 = var17.xO();
                     if (var18 != Material.bhU) {
                        return 0;
                     }

                     if (!var1.isInLava()) {
                        return -2;
                     }
                  }
               }
            }
         }
      }

      return var11 ? 2 : 1;
   }

   public void bT(boolean var1) {
      this.dWr = var1;
   }

   public void bS(boolean var1) {
      this.dWs = var1;
   }

   public void bR(boolean var1) {
      this.dWt = var1;
   }

   public void bU(boolean var1) {
      this.dWu = var1;
   }

   public boolean ajE() {
      return this.dWr;
   }

   public boolean ajF() {
      return this.dWu;
   }

   public boolean ajD() {
      return this.dWt;
   }
}
