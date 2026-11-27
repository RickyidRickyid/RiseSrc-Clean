package net.minecraft.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.server.as;
import net.minecraft.network.play.server.at;
import net.minecraft.server.MinecraftServer;

public class ab implements o {
   private final MinecraftServer dGY;
   private final ai dGZ;

   public ab(MinecraftServer var1, ai var2) {
      this.dGY = var1;
      this.dGZ = var2;
   }

   @Override
   public void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
   }

   @Override
   public void J(Entity var1) {
      this.dGZ.axg().ak(var1);
   }

   @Override
   public void K(Entity var1) {
      this.dGZ.axg().al(var1);
      this.dGZ.Tp().aw(var1);
   }

   @Override
   public void a(String var1, double var2, double var4, double var6, float var8, float var9) {
      this.dGY
         .amq()
         .a(var2, var4, var6, var8 > 1.0F ? (double)(16.0F * var8) : 16.0, this.dGZ.dGB.getDimensionId(), new at(var1, var2, var4, var6, var8, var9));
   }

   @Override
   public void a(EntityPlayer var1, String var2, double var3, double var5, double var7, float var9, float var10) {
      this.dGY
         .amq()
         .a(var1, var3, var5, var7, var9 > 1.0F ? (double)(16.0F * var9) : 16.0, this.dGZ.dGB.getDimensionId(), new at(var2, var3, var5, var7, var9, var10));
   }

   @Override
   public void f(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   @Override
   public void P(net.minecraft.util.b var1) {
      this.dGZ.axh().P(var1);
   }

   @Override
   public void Q(net.minecraft.util.b var1) {
   }

   @Override
   public void a(String var1, net.minecraft.util.b var2) {
   }

   @Override
   public void a(EntityPlayer var1, int var2, net.minecraft.util.b var3, int var4) {
      this.dGY.amq().a(var1, (double)var3.xf(), (double)var3.xg(), (double)var3.xj(), 64.0, this.dGZ.dGB.getDimensionId(), new as(var2, var3, var4, false));
   }

   @Override
   public void a(int var1, net.minecraft.util.b var2, int var3) {
      this.dGY.amq().H(new as(var1, var2, var3, true));
   }

   @Override
   public void b(int var1, net.minecraft.util.b var2, int var3) {
      for (net.minecraft.entity.player.e var5 : this.dGY.amq().ann()) {
         if (var5 != null && var5.bes == this.dGZ && var5.getEntityId() != var1) {
            double var6 = (double)var2.xf() - var5.gW;
            double var8 = (double)var2.xg() - var5.gX;
            double var10 = (double)var2.xj() - var5.gY;
            if (var6 * var6 + var8 * var8 + var10 * var10 < 1024.0) {
               var5.cMn.B(new net.minecraft.network.play.server.ap(var1, var2, var3));
            }
         }
      }
   }

   @Override
   public void c(int var1, net.minecraft.util.b var2, int var3) {
      this.b(var1, var2, var3);
   }
}
