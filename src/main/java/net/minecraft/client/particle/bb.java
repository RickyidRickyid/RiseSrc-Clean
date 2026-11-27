package net.minecraft.client.particle;

import hackclient.rise.aeh;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class bb extends ae implements aeh {
   private final Entity bKn;
   private int bKo;
   private final int bKp;
   private final net.minecraft.util.as bKq;

   public bb(World var1, Entity var2, net.minecraft.util.as var3) {
      super(var1, var2.gW, var2.Ve().dwY + (double)(var2.height / 2.0F), var2.gY, var2.uf, var2.ug, var2.uh);
      this.bKn = var2;
      this.bKp = 3;
      this.bKq = var3;
      this.DY();
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void DY() {
      for (int var1 = 0; var1 < 16; var1++) {
         double var2 = (double)(this.tc.nextFloat() * 2.0F - 1.0F);
         double var4 = (double)(this.tc.nextFloat() * 2.0F - 1.0F);
         double var6 = (double)(this.tc.nextFloat() * 2.0F - 1.0F);
         if (var2 * var2 + var4 * var4 + var6 * var6 <= 1.0) {
            double var8 = this.bKn.gW + var2 * (double)this.bKn.width / 4.0;
            double var10 = this.bKn.Ve().dwY + (double)(this.bKn.height / 2.0F) + var4 * (double)this.bKn.height / 4.0;
            double var12 = this.bKn.gY + var6 * (double)this.bKn.width / 4.0;
            this.bes.a(this.bKq, false, var8, var10, var12, var2, var4 + 0.2, var6);
         }
      }

      this.bKo++;
      if (this.bKo >= this.bKp) {
         this.Uf();
      }
   }

   @Override
   public int Jd() {
      return 3;
   }
}
