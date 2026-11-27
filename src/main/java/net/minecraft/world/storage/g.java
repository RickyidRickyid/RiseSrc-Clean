package net.minecraft.world.storage;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.be;

public class g {
   public final EntityPlayer dWF;
   private boolean dWG;
   private int dTR;
   private int dTS;
   private int dTU;
   private int dTV;
   private int dWH;
   public int dWI;

   public g(f var1, EntityPlayer var2) {
      this.dWJ = var1;
      this.dWG = true;
      this.dTR = 0;
      this.dTS = 0;
      this.dTU = 127;
      this.dTV = 127;
      this.dWF = var2;
   }

   public Packet aY(ItemStack var1) {
      if (this.dWG) {
         this.dWG = false;
         return new be(var1.yP(), this.dWJ.dWA, this.dWJ.dWE.values(), this.dWJ.dWB, this.dTR, this.dTS, this.dTU + 1 - this.dTR, this.dTV + 1 - this.dTS);
      } else {
         return this.dWH++ % 5 == 0 ? new be(var1.yP(), this.dWJ.dWA, this.dWJ.dWE.values(), this.dWJ.dWB, 0, 0, 0, 0) : null;
      }
   }

   public void bu(int var1, int var2) {
      if (this.dWG) {
         this.dTR = Math.min(this.dTR, var1);
         this.dTS = Math.min(this.dTS, var2);
         this.dTU = Math.max(this.dTU, var1);
         this.dTV = Math.max(this.dTV, var2);
      } else {
         this.dWG = true;
         this.dTR = var1;
         this.dTS = var2;
         this.dTU = var1;
         this.dTV = var2;
      }
   }
}
