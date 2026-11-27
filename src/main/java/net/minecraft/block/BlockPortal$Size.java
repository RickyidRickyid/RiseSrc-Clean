package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockPortal$Size {
   private final World bbu;
   private final ap bbv;
   final ao bbw;
   private final ao bbx;
   int bby = 0;
   b bbz;
   int bbA;
   int bbB;

   public BlockPortal$Size(World var1, b var2, ap var3) {
      this.bbu = var1;
      this.bbv = var3;
      if (var3 == ap.dzX) {
         this.bbx = ao.dzL;
         this.bbw = ao.dzK;
      } else {
         this.bbx = ao.dzI;
         this.bbw = ao.dzJ;
      }

      b var4 = var2;

      while (var2.xg() > var4.xg() - 21 && var2.xg() > 0 && this.p(var1.L(var2.arK()).dg())) {
         var2 = var2.arK();
      }

      int var5 = this.c(var2, this.bbx) - 1;
      if (var5 >= 0) {
         this.bbz = var2.d(this.bbx, var5);
         this.bbB = this.c(this.bbz, this.bbw);
         if (this.bbB < 2 || this.bbB > 21) {
            this.bbz = null;
            this.bbB = 0;
         }
      }

      if (this.bbz != null) {
         this.bbA = this.zr();
      }
   }

   protected int c(b var1, ao var2) {
      int var3;
      for (var3 = 0; var3 < 22; var3++) {
         b var4 = var1.d(var2, var3);
         if (!this.p(this.bbu.L(var4).dg()) || this.bbu.L(var4.arK()).dg() != Blocks.cPr) {
            break;
         }
      }

      Block var5 = this.bbu.L(var1.d(var2, var3)).dg();
      return var5 == Blocks.cPr ? var3 : 0;
   }

   public int zp() {
      return this.bbA;
   }

   public int zq() {
      return this.bbB;
   }

   protected int zr() {
      label56:
      for (this.bbA = 0; this.bbA < 21; this.bbA++) {
         for (int var1 = 0; var1 < this.bbB; var1++) {
            b var2 = this.bbz.d(this.bbw, var1).hq(this.bbA);
            Block var3 = this.bbu.L(var2).dg();
            if (!this.p(var3)) {
               break label56;
            }

            if (var3 == Blocks.cQq) {
               this.bby++;
            }

            if (var1 == 0) {
               var3 = this.bbu.L(var2.x(this.bbx)).dg();
               if (var3 != Blocks.cPr) {
                  break label56;
               }
            } else if (var1 == this.bbB - 1) {
               var3 = this.bbu.L(var2.x(this.bbw)).dg();
               if (var3 != Blocks.cPr) {
                  break label56;
               }
            }
         }
      }

      for (int var4 = 0; var4 < this.bbB; var4++) {
         if (this.bbu.L(this.bbz.d(this.bbw, var4).hq(this.bbA)).dg() != Blocks.cPr) {
            this.bbA = 0;
            break;
         }
      }

      if (this.bbA <= 21 && this.bbA >= 3) {
         return this.bbA;
      } else {
         this.bbz = null;
         this.bbB = 0;
         this.bbA = 0;
         return 0;
      }
   }

   protected boolean p(Block var1) {
      return var1.aWb == Material.bhM || var1 == Blocks.cPt || var1 == Blocks.cQq;
   }

   public boolean zs() {
      return this.bbz != null && this.bbB >= 2 && this.bbB <= 21 && this.bbA >= 3 && this.bbA <= 21;
   }

   public void zt() {
      for (int var1 = 0; var1 < this.bbB; var1++) {
         b var2 = this.bbz.d(this.bbw, var1);

         for (int var3 = 0; var3 < this.bbA; var3++) {
            this.bbu.a(var2.hq(var3), Blocks.cQq.yz().a(BlockPortal.bbt, this.bbv), 2);
         }
      }
   }
}
