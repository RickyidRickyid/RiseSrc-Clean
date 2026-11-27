package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.world.l;

public class c {
   private final a djn = new a();
   private final h[] djo = new h[32];
   private final net.minecraft.world.pathfinder.a djp;

   public c(net.minecraft.world.pathfinder.a var1) {
      this.djp = var1;
   }

   public b a(l var1, Entity var2, Entity var3, float var4) {
      return this.a(var1, var2, var3.gW, var3.Ve().dwY, var3.gY, var4);
   }

   public b a(l var1, Entity var2, net.minecraft.util.b var3, float var4) {
      return this.a(var1, var2, (double)((float)var3.xf() + 0.5F), (double)((float)var3.xg() + 0.5F), (double)((float)var3.xj() + 0.5F), var4);
   }

   private b a(l var1, Entity var2, double var3, double var5, double var7, float var9) {
      this.djn.ajk();
      this.djp.a(var1, var2);
      h var10 = this.djp.aG(var2);
      h var11 = this.djp.b(var2, var3, var5, var7);
      b var12 = this.a(var2, var10, var11, var9);
      this.djp.azY();
      return var12;
   }

   private b a(Entity var1, h var2, h var3, float var4) {
      var2.djE = 0.0F;
      var2.djF = var2.c(var3);
      var2.djG = var2.djF;
      this.djn.ajk();
      this.djn.a(var2);
      h var5 = var2;

      while (!this.djn.ajm()) {
         h var6 = this.djn.ajl();
         if (var6.equals(var3)) {
            return this.a(var2, var3);
         }

         if (var6.c(var3) < var5.c(var3)) {
            var5 = var6;
         }

         var6.djI = true;
         int var7 = this.djp.a(this.djo, var1, var6, var3, var4);

         for (int var8 = 0; var8 < var7; var8++) {
            h var9 = this.djo[var8];
            float var10 = var6.djE + var6.c(var9);
            if (var10 < var4 * 2.0F && (!var9.ajG() || var10 < var9.djE)) {
               var9.djH = var6;
               var9.djE = var10;
               var9.djF = var9.c(var3);
               if (var9.ajG()) {
                  this.djn.a(var9, var9.djE + var9.djF);
               } else {
                  var9.djG = var9.djE + var9.djF;
                  this.djn.a(var9);
               }
            }
         }
      }

      return var5 == var2 ? null : this.a(var2, var5);
   }

   private b a(h var1, h var2) {
      int var3 = 1;

      for (h var4 = var2; var4.djH != null; var4 = var4.djH) {
         var3++;
      }

      h[] var7 = new h[var3];
      h var5 = var2;
      var3--;

      for (var7[var3] = var2; var5.djH != null; var7[var3] = var5) {
         var5 = var5.djH;
         var3--;
      }

      return new b(var7);
   }
}
