package net.minecraft.world.pathfinder;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.h;
import net.minecraft.util.ao;
import net.minecraft.util.bt;
import net.minecraft.util.g;
import net.minecraft.world.l;

public class b extends a {
   @Override
   public void a(l var1, Entity var2) {
      super.a(var1, var2);
   }

   @Override
   public void azY() {
      super.azY();
   }

   @Override
   public h aG(Entity var1) {
      return this.ag(bt.aI(var1.Ve().dwX), bt.aI(var1.Ve().dwY + 0.5), bt.aI(var1.Ve().dwZ));
   }

   @Override
   public h b(Entity var1, double var2, double var4, double var6) {
      return this.ag(bt.aI(var2 - (double)(var1.width / 2.0F)), bt.aI(var4 + 0.5), bt.aI(var6 - (double)(var1.width / 2.0F)));
   }

   @Override
   public int a(h[] var1, Entity var2, h var3, h var4, float var5) {
      int var6 = 0;

      for (ao var10 : ao.values()) {
         h var11 = this.a(var2, var3.djA + var10.att(), var3.djB + var10.atu(), var3.djC + var10.atv());
         if (var11 != null && !var11.djI && var11.b(var4) < var5) {
            var1[var6++] = var11;
         }
      }

      return var6;
   }

   private h a(Entity var1, int var2, int var3, int var4) {
      int var5 = this.b(var1, var2, var3, var4);
      return var5 == -1 ? this.ag(var2, var3, var4) : null;
   }

   private int b(Entity var1, int var2, int var3, int var4) {
      g var5 = new g();

      for (int var6 = var2; var6 < var2 + this.dWo; var6++) {
         for (int var7 = var3; var7 < var3 + this.dWp; var7++) {
            for (int var8 = var4; var8 < var4 + this.dWq; var8++) {
               Block var9 = this.dWm.L(var5.E(var6, var7, var8)).dg();
               if (var9.xO() != Material.bhT) {
                  return 0;
               }
            }
         }
      }

      return -1;
   }
}
