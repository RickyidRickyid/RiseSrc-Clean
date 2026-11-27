package net.minecraft.block.state;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockPistonStructureHelper {
   private final World biI;
   private final b biJ;
   private final b biK;
   private final ao biL;
   private final List<b> biM = Lists.newArrayList();
   private final List<b> biN = Lists.newArrayList();

   public BlockPistonStructureHelper(World var1, b var2, ao var3, boolean var4) {
      this.biI = var1;
      this.biJ = var2;
      if (var4) {
         this.biL = var3;
         this.biK = var2.x(var3);
      } else {
         this.biL = var3.ato();
         this.biK = var2.d(var3, 2);
      }
   }

   public boolean Az() {
      this.biM.clear();
      this.biN.clear();
      Block var1 = this.biI.L(this.biK).dg();
      if (!BlockPistonBase.a(var1, this.biI, this.biK, this.biL, false)) {
         if (var1.yr() != 1) {
            return false;
         } else {
            this.biN.add(this.biK);
            return true;
         }
      } else if (!this.D(this.biK)) {
         return false;
      } else {
         for (b var3 : this.biM) {
            if (this.biI.L(var3).dg() == Blocks.cRW && !this.E(var3)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean D(b var1) {
      Block var2 = this.biI.L(var1).dg();
      if (var2.xO() == Material.bhM) {
         return true;
      } else if (!BlockPistonBase.a(var2, this.biI, var1, this.biL, false)) {
         return true;
      } else if (var1.equals(this.biJ)) {
         return true;
      } else if (this.biM.contains(var1)) {
         return true;
      } else {
         int var3 = 1;
         if (var3 + this.biM.size() > 12) {
            return false;
         } else {
            while (var2 == Blocks.cRW) {
               b var4 = var1.d(this.biL.ato(), var3);
               var2 = this.biI.L(var4).dg();
               if (var2.xO() == Material.bhM || !BlockPistonBase.a(var2, this.biI, var4, this.biL, false) || var4.equals(this.biJ)) {
                  break;
               }

               if (++var3 + this.biM.size() > 12) {
                  return false;
               }
            }

            int var11 = 0;

            for (int var5 = var3 - 1; var5 >= 0; var5--) {
               this.biM.add(var1.d(this.biL.ato(), var5));
               var11++;
            }

            int var12 = 1;

            while (true) {
               b var6 = var1.d(this.biL, var12);
               int var7 = this.biM.indexOf(var6);
               if (var7 > -1) {
                  this.r(var11, var7);

                  for (int var8 = 0; var8 <= var7 + var11; var8++) {
                     b var9 = this.biM.get(var8);
                     if (this.biI.L(var9).dg() == Blocks.cRW && !this.E(var9)) {
                        return false;
                     }
                  }

                  return true;
               }

               var2 = this.biI.L(var6).dg();
               if (var2.xO() == Material.bhM) {
                  return true;
               }

               if (!BlockPistonBase.a(var2, this.biI, var6, this.biL, true) || var6.equals(this.biJ)) {
                  return false;
               }

               if (var2.yr() == 1) {
                  this.biN.add(var6);
                  return true;
               }

               if (this.biM.size() >= 12) {
                  return false;
               }

               this.biM.add(var6);
               var11++;
               var12++;
            }
         }
      }
   }

   private void r(int var1, int var2) {
      ArrayList var3 = Lists.newArrayList();
      ArrayList var4 = Lists.newArrayList();
      ArrayList var5 = Lists.newArrayList();
      var3.addAll(this.biM.subList(0, var2));
      var4.addAll(this.biM.subList(this.biM.size() - var1, this.biM.size()));
      var5.addAll(this.biM.subList(var2, this.biM.size() - var1));
      this.biM.clear();
      this.biM.addAll(var3);
      this.biM.addAll(var4);
      this.biM.addAll(var5);
   }

   private boolean E(b var1) {
      for (ao var5 : ao.values()) {
         if (var5.atx() != this.biL.atx() && !this.D(var1.x(var5))) {
            return false;
         }
      }

      return true;
   }

   public List<b> AA() {
      return this.biM;
   }

   public List<b> AB() {
      return this.biN;
   }
}
