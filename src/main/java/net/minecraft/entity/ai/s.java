package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class s extends e {
   private final net.minecraft.entity.passive.y cBj;
   private EntityLivingBase cBk;
   World cBe;
   private final double cBl;
   private final net.minecraft.pathfinding.d cBm;
   private int cBn;
   float cBo;
   float cBp;
   private boolean cBq;

   public s(net.minecraft.entity.passive.y var1, double var2, float var4, float var5) {
      this.cBj = var1;
      this.cBe = var1.bes;
      this.cBl = var2;
      this.cBm = var1.VG();
      this.cBp = var4;
      this.cBo = var5;
      this.eO(3);
      if (!(var1.VG() instanceof net.minecraft.pathfinding.f)) {
         throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
      }
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.cBj.abZ();
      if (var1 == null) {
         return false;
      } else if (var1 instanceof EntityPlayer && ((EntityPlayer)var1).DL()) {
         return false;
      } else if (this.cBj.abY()) {
         return false;
      } else if (this.cBj.U(var1) < (double)(this.cBp * this.cBp)) {
         return false;
      } else {
         this.cBk = var1;
         return true;
      }
   }

   @Override
   public boolean Xp() {
      return !this.cBm.ajw() && this.cBj.U(this.cBk) > (double)(this.cBo * this.cBo) && !this.cBj.abY();
   }

   @Override
   public void Xs() {
      this.cBn = 0;
      this.cBq = ((net.minecraft.pathfinding.f)this.cBj.VG()).ajD();
      ((net.minecraft.pathfinding.f)this.cBj.VG()).bR(false);
   }

   @Override
   public void Xq() {
      this.cBk = null;
      this.cBm.ajx();
      ((net.minecraft.pathfinding.f)this.cBj.VG()).bR(true);
   }

   private boolean ag(net.minecraft.util.b var1) {
      IBlockState var2 = this.cBe.L(var1);
      Block var3 = var2.dg();
      return var3 == Blocks.cOs || !var3.xS();
   }

   @Override
   public void Xr() {
      this.cBj.VD().b(this.cBk, 10.0F, (float)this.cBj.VS());
      if (!this.cBj.abY() && --this.cBn <= 0) {
         this.cBn = 10;
         if (!this.cBm.e(this.cBk, this.cBl) && !this.cBj.Wc() && this.cBj.U(this.cBk) >= 144.0) {
            int var1 = bt.aI(this.cBk.gW) - 2;
            int var2 = bt.aI(this.cBk.gY) - 2;
            int var3 = bt.aI(this.cBk.Ve().dwY);

            for (int var4 = 0; var4 <= 4; var4++) {
               for (int var5 = 0; var5 <= 4; var5++) {
                  if ((var4 < 1 || var5 < 1 || var4 > 3 || var5 > 3)
                     && World.v(this.cBe, new net.minecraft.util.b(var1 + var4, var3 - 1, var2 + var5))
                     && this.ag(new net.minecraft.util.b(var1 + var4, var3, var2 + var5))
                     && this.ag(new net.minecraft.util.b(var1 + var4, var3 + 1, var2 + var5))) {
                     this.cBj.b((double)((float)(var1 + var4) + 0.5F), (double)var3, (double)((float)(var2 + var5) + 0.5F), this.cBj.pn, this.cBj.po);
                     this.cBm.ajx();
                     return;
                  }
               }
            }
         }
      }
   }
}
