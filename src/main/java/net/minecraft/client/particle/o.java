package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class o extends ae {
   float bJm;

   protected o(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      float var14 = 2.5F;
      this.uf *= 0.1F;
      this.ug *= 0.1F;
      this.uh *= 0.1F;
      this.uf += var8;
      this.ug += var10;
      this.uh += var12;
      this.bJE = this.bJF = this.bJG = 1.0F - (float)(Math.random() * 0.3F);
      this.bJC *= 0.75F;
      this.bJC *= 2.5F;
      this.bJm = this.bJC;
      this.bJB = (int)(8.0 / (Math.random() * 0.8 + 0.3));
      this.bJB = (int)((float)this.bJB * 2.5F);
      this.cvK = false;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB * 32.0F;
      var9 = net.minecraft.util.bt.I(var9, 0.0F, 1.0F);
      this.bJC = this.bJm * var9;
      super.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }

      this.ct(7 - this.bJA * 8 / this.bJB);
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.96F;
      this.ug *= 0.96F;
      this.uh *= 0.96F;
      EntityPlayer var1 = this.bes.f(this, 2.0);
      if (var1 != null && this.gX > var1.Ve().dwY) {
         this.gX = this.gX + (var1.Ve().dwY - this.gX) * 0.2;
         this.ug = this.ug + (var1.ug - this.ug) * 0.2;
         this.setPosition(this.gW, this.gX, this.gY);
      }

      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }
}
