package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class at extends ae {
   private int bKd;
   private final int bKe = 8;

   protected at(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void DY() {
      for (int var1 = 0; var1 < 6; var1++) {
         double var2 = this.gW + (this.tc.nextDouble() - this.tc.nextDouble()) * 4.0;
         double var4 = this.gX + (this.tc.nextDouble() - this.tc.nextDouble()) * 4.0;
         double var6 = this.gY + (this.tc.nextDouble() - this.tc.nextDouble()) * 4.0;
         this.bes.a(net.minecraft.util.as.dAn, var2, var4, var6, (double)((float)this.bKd / 8.0F), 0.0, 0.0);
      }

      this.bKd++;
      if (this.bKd == 8) {
         this.Uf();
      }
   }

   @Override
   public int Jd() {
      return 1;
   }
}
