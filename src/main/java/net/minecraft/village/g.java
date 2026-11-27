package net.minecraft.village;

import net.minecraft.entity.q;
import net.minecraft.entity.monster.au;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.t;

public class g {
   private final World dEP;
   private boolean dEQ;
   private int dER = -1;
   private int dES;
   private int dET;
   private c dEU;
   private int dEV;
   private int dEW;
   private int dEX;

   public g(World var1) {
      this.dEP = var1;
   }

   public void tick() {
      if (this.dEP.awd()) {
         this.dER = 0;
      } else if (this.dER != 2) {
         if (this.dER == 0) {
            float var1 = this.dEP.bT(0.0F);
            if ((double)var1 < 0.5 || (double)var1 > 0.501) {
               return;
            }

            this.dER = this.dEP.dGA.nextInt(10) == 0 ? 1 : 2;
            this.dEQ = false;
            if (this.dER == 2) {
               return;
            }
         }

         if (this.dER != -1) {
            if (!this.dEQ) {
               if (!this.avx()) {
                  return;
               }

               this.dEQ = true;
            }

            if (this.dET > 0) {
               this.dET--;
            } else {
               this.dET = 2;
               if (this.dES > 0) {
                  this.avy();
                  this.dES--;
               } else {
                  this.dER = 2;
               }
            }
         }
      }
   }

   private boolean avx() {
      for (EntityPlayer var3 : this.dEP.dGo) {
         if (!var3.DL()) {
            this.dEU = this.dEP.awE().e(new net.minecraft.util.b(var3), 1);
            if (this.dEU != null && this.dEU.ava() >= 10 && this.dEU.avb() >= 20 && this.dEU.avc() >= 20) {
               net.minecraft.util.b var4 = this.dEU.auY();
               float var5 = (float)this.dEU.auZ();
               boolean var6 = false;

               for (int var7 = 0; var7 < 10; var7++) {
                  float var8 = this.dEP.dGA.nextFloat() * (float) Math.PI * 2.0F;
                  this.dEV = var4.xf() + (int)((double)(bt.bB(var8) * var5) * 0.9);
                  this.dEW = var4.xg();
                  this.dEX = var4.xj() + (int)((double)(bt.bx(var8) * var5) * 0.9);
                  var6 = false;

                  for (c var10 : this.dEP.awE().avl()) {
                     if (var10 != this.dEU && var10.ar(new net.minecraft.util.b(this.dEV, this.dEW, this.dEX))) {
                        var6 = true;
                        break;
                     }
                  }

                  if (!var6) {
                     break;
                  }
               }

               if (var6) {
                  return false;
               }

               Vec3 var11 = this.aE(new net.minecraft.util.b(this.dEV, this.dEW, this.dEX));
               if (var11 != null) {
                  this.dET = 0;
                  this.dES = 20;
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean avy() {
      Vec3 var1 = this.aE(new net.minecraft.util.b(this.dEV, this.dEW, this.dEX));
      if (var1 == null) {
         return false;
      } else {
         au var2;
         try {
            var2 = new au(this.dEP);
            var2.a(this.dEP.bg(new net.minecraft.util.b(var2)), null);
            var2.bm(false);
         } catch (Exception var4) {
            var4.printStackTrace();
            return false;
         }

         var2.b(var1.dDW, var1.dDX, var1.dDY, this.dEP.dGA.nextFloat() * 360.0F, 0.0F);
         this.dEP.H(var2);
         net.minecraft.util.b var3 = this.dEU.auY();
         var2.c(var3, this.dEU.auZ());
         return true;
      }
   }

   private Vec3 aE(net.minecraft.util.b var1) {
      for (int var2 = 0; var2 < 10; var2++) {
         net.minecraft.util.b var3 = var1.C(this.dEP.dGA.nextInt(16) - 8, this.dEP.dGA.nextInt(6) - 3, this.dEP.dGA.nextInt(16) - 8);
         if (this.dEU.ar(var3) && t.a(q.cxA, this.dEP, var3)) {
            return new Vec3((double)var3.xf(), (double)var3.xg(), (double)var3.xj());
         }
      }

      return null;
   }
}
