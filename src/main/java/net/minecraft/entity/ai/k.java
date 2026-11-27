package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;

public abstract class k extends e {
   protected net.minecraft.entity.p cAC;
   protected net.minecraft.util.b cAD = net.minecraft.util.b.dxd;
   protected BlockDoor cAE;
   boolean cAF;
   float cAG;
   float cAH;

   public k(net.minecraft.entity.p var1) {
      this.cAC = var1;
      if (!(var1.VG() instanceof net.minecraft.pathfinding.f)) {
         throw new IllegalArgumentException("Unsupported mob type for DoorInteractGoal");
      }
   }

   @Override
   public boolean Xo() {
      if (!this.cAC.cvm) {
         return false;
      } else {
         net.minecraft.pathfinding.f var1 = (net.minecraft.pathfinding.f)this.cAC.VG();
         net.minecraft.pathfinding.b var2 = var1.ajt();
         if (var2 != null && !var2.le() && var1.ajE()) {
            for (int var3 = 0; var3 < Math.min(var2.ajq() + 2, var2.ajp()); var3++) {
               net.minecraft.pathfinding.h var4 = var2.gG(var3);
               this.cAD = new net.minecraft.util.b(var4.djA, var4.djB + 1, var4.djC);
               if (this.cAC.O((double)this.cAD.xf(), this.cAC.gX, (double)this.cAD.xj()) <= 2.25) {
                  this.cAE = this.af(this.cAD);
                  if (this.cAE != null) {
                     return true;
                  }
               }
            }

            this.cAD = new net.minecraft.util.b(this.cAC).arJ();
            this.cAE = this.af(this.cAD);
            return this.cAE != null;
         } else {
            return false;
         }
      }
   }

   @Override
   public boolean Xp() {
      return !this.cAF;
   }

   @Override
   public void Xs() {
      this.cAF = false;
      this.cAG = (float)((double)((float)this.cAD.xf() + 0.5F) - this.cAC.gW);
      this.cAH = (float)((double)((float)this.cAD.xj() + 0.5F) - this.cAC.gY);
   }

   @Override
   public void Xr() {
      float var1 = (float)((double)((float)this.cAD.xf() + 0.5F) - this.cAC.gW);
      float var2 = (float)((double)((float)this.cAD.xj() + 0.5F) - this.cAC.gY);
      float var3 = this.cAG * var1 + this.cAH * var2;
      if (var3 < 0.0F) {
         this.cAF = true;
      }
   }

   private BlockDoor af(net.minecraft.util.b var1) {
      Block var2 = this.cAC.bes.L(var1).dg();
      return var2 instanceof BlockDoor && var2.xO() == Material.bhP ? (BlockDoor)var2 : null;
   }
}
