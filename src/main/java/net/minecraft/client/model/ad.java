package net.minecraft.client.model;

import hackclient.rise.Event_fg;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class ad extends f {
   public ag bEy;
   public ag bEz;
   public ag bEA;
   public ag bEB;
   public ag bEC;
   private final ag bED;
   private final ag bEE;
   private final boolean bEF;

   public ad(float var1, boolean var2) {
      super(var1, 0.0F, 64, 64);
      this.bEF = var2;
      this.bEE = new ag(this, 24, 0);
      this.bEE.a(-3.0F, -6.0F, -1.0F, 6, 6, 1, var1);
      this.bED = new ag(this, 0, 0);
      this.bED.F(64, 32);
      this.bED.a(-5.0F, 0.0F, -1.0F, 10, 16, 1, var1);
      if (var2) {
         this.bCc = new ag(this, 32, 48);
         this.bCc.a(-1.0F, -2.0F, -2.0F, 3, 12, 4, var1);
         this.bCc.g(5.0F, 2.5F, 0.0F);
         this.bCb = new ag(this, 40, 16);
         this.bCb.a(-2.0F, -2.0F, -2.0F, 3, 12, 4, var1);
         this.bCb.g(-5.0F, 2.5F, 0.0F);
         this.bEy = new ag(this, 48, 48);
         this.bEy.a(-1.0F, -2.0F, -2.0F, 3, 12, 4, var1 + 0.25F);
         this.bEy.g(5.0F, 2.5F, 0.0F);
         this.bEz = new ag(this, 40, 32);
         this.bEz.a(-2.0F, -2.0F, -2.0F, 3, 12, 4, var1 + 0.25F);
         this.bEz.g(-5.0F, 2.5F, 10.0F);
      } else {
         this.bCc = new ag(this, 32, 48);
         this.bCc.a(-1.0F, -2.0F, -2.0F, 4, 12, 4, var1);
         this.bCc.g(5.0F, 2.0F, 0.0F);
         this.bEy = new ag(this, 48, 48);
         this.bEy.a(-1.0F, -2.0F, -2.0F, 4, 12, 4, var1 + 0.25F);
         this.bEy.g(5.0F, 2.0F, 0.0F);
         this.bEz = new ag(this, 40, 32);
         this.bEz.a(-3.0F, -2.0F, -2.0F, 4, 12, 4, var1 + 0.25F);
         this.bEz.g(-5.0F, 2.0F, 10.0F);
      }

      this.bCe = new ag(this, 16, 48);
      this.bCe.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, var1);
      this.bCe.g(1.9F, 12.0F, 0.0F);
      this.bEA = new ag(this, 0, 48);
      this.bEA.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, var1 + 0.25F);
      this.bEA.g(1.9F, 12.0F, 0.0F);
      this.bEB = new ag(this, 0, 32);
      this.bEB.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, var1 + 0.25F);
      this.bEB.g(-1.9F, 12.0F, 0.0F);
      this.bEC = new ag(this, 16, 32);
      this.bEC.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, var1 + 0.25F);
      this.bEC.g(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      GlStateManager.KH();
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
      } else if (var1.isSneaking()) {
         GlStateManager.j(0.0F, 0.2F, 0.0F);
      }

      GlStateManager.KI();
   }

   public void Y(float var1) {
      a(this.bBY, this.bEE);
      this.bEE.bFa = 0.0F;
      this.bEE.bFb = 0.0F;
      this.bEE.aa(var1);
   }

   public void Z(float var1) {
      this.bED.aa(var1);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      a(this.bCe, this.bEA);
      a(this.bCd, this.bEB);
      a(this.bCc, this.bEy);
      a(this.bCb, this.bEz);
      a(this.bCa, this.bEC);
      if (var7 instanceof EntityPlayer) {
         hackclient.rise.a.a.e().d(new Event_fg((EntityPlayer)var7, this));
      }
   }

   public void HN() {
      this.bCb.aa(0.0625F);
      this.bEz.aa(0.0625F);
   }

   public void HO() {
      this.bCc.aa(0.0625F);
      this.bEy.aa(0.0625F);
   }

   @Override
   public void al(boolean var1) {
      super.al(var1);
      this.bEy.bFj = var1;
      this.bEz.bFj = var1;
      this.bEA.bFj = var1;
      this.bEB.bFj = var1;
      this.bEC.bFj = var1;
      this.bED.bFj = var1;
      this.bEE.bFj = var1;
   }

   @Override
   public void X(float var1) {
      if (this.bEF) {
         this.bCb.bFa++;
         this.bCb.ac(var1);
         this.bCb.bFa--;
      } else {
         this.bCb.ac(var1);
      }
   }
}
