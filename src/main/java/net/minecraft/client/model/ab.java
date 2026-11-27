package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class ab extends d {
   ag bEp;
   ag bEq;
   ag bEr;
   ag bEs;
   ag bEt;
   ag bEu;
   ag bEv;
   ag bEw;
   int bEx = 1;

   public ab() {
      this.f("head.main", 0, 0);
      this.f("head.nose", 0, 24);
      this.f("head.ear1", 0, 10);
      this.f("head.ear2", 6, 10);
      this.bEv = new ag(this, "head");
      this.bEv.a("main", -2.5F, -2.0F, -3.0F, 5, 4, 5);
      this.bEv.a("nose", -1.5F, 0.0F, -4.0F, 3, 2, 2);
      this.bEv.a("ear1", -2.0F, -3.0F, 0.0F, 1, 1, 2);
      this.bEv.a("ear2", 1.0F, -3.0F, 0.0F, 1, 1, 2);
      this.bEv.g(0.0F, 15.0F, -9.0F);
      this.bEw = new ag(this, 20, 0);
      this.bEw.a(-2.0F, 3.0F, -8.0F, 4, 16, 6, 0.0F);
      this.bEw.g(0.0F, 12.0F, -10.0F);
      this.bEt = new ag(this, 0, 15);
      this.bEt.a(-0.5F, 0.0F, 0.0F, 1, 8, 1);
      this.bEt.bFd = 0.9F;
      this.bEt.g(0.0F, 15.0F, 8.0F);
      this.bEu = new ag(this, 4, 15);
      this.bEu.a(-0.5F, 0.0F, 0.0F, 1, 8, 1);
      this.bEu.g(0.0F, 20.0F, 14.0F);
      this.bEp = new ag(this, 8, 13);
      this.bEp.a(-1.0F, 0.0F, 1.0F, 2, 6, 2);
      this.bEp.g(1.1F, 18.0F, 5.0F);
      this.bEq = new ag(this, 8, 13);
      this.bEq.a(-1.0F, 0.0F, 1.0F, 2, 6, 2);
      this.bEq.g(-1.1F, 18.0F, 5.0F);
      this.bEr = new ag(this, 40, 0);
      this.bEr.a(-1.0F, 0.0F, 0.0F, 2, 10, 2);
      this.bEr.g(1.2F, 13.8F, -5.0F);
      this.bEs = new ag(this, 40, 0);
      this.bEs.a(-1.0F, 0.0F, 0.0F, 2, 10, 2);
      this.bEs.g(-1.2F, 13.8F, -5.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.KH();
         GlStateManager.i(0.75F, 0.75F, 0.75F);
         GlStateManager.j(0.0F, 10.0F * var7, 4.0F * var7);
         this.bEv.aa(var7);
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
         this.bEw.aa(var7);
         this.bEp.aa(var7);
         this.bEq.aa(var7);
         this.bEr.aa(var7);
         this.bEs.aa(var7);
         this.bEt.aa(var7);
         this.bEu.aa(var7);
         GlStateManager.KI();
      } else {
         this.bEv.aa(var7);
         this.bEw.aa(var7);
         this.bEt.aa(var7);
         this.bEu.aa(var7);
         this.bEp.aa(var7);
         this.bEq.aa(var7);
         this.bEr.aa(var7);
         this.bEs.aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      this.bEv.bFd = var5 / (180.0F / (float)Math.PI);
      this.bEv.bFe = var4 / (180.0F / (float)Math.PI);
      if (this.bEx != 3) {
         this.bEw.bFd = (float) (Math.PI / 2);
         if (this.bEx == 2) {
            this.bEp.bFd = bt.bB(var1 * 0.6662F) * 1.0F * var2;
            this.bEq.bFd = bt.bB(var1 * 0.6662F + 0.3F) * 1.0F * var2;
            this.bEr.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI + 0.3F) * 1.0F * var2;
            this.bEs.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.0F * var2;
            this.bEu.bFd = 1.7278761F + (float) (Math.PI / 10) * bt.bB(var1) * var2;
         } else {
            this.bEp.bFd = bt.bB(var1 * 0.6662F) * 1.0F * var2;
            this.bEq.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.0F * var2;
            this.bEr.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.0F * var2;
            this.bEs.bFd = bt.bB(var1 * 0.6662F) * 1.0F * var2;
            if (this.bEx == 1) {
               this.bEu.bFd = 1.7278761F + (float) (Math.PI / 4) * bt.bB(var1) * var2;
            } else {
               this.bEu.bFd = 1.7278761F + 0.47123894F * bt.bB(var1) * var2;
            }
         }
      }
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      net.minecraft.entity.passive.j var5 = (net.minecraft.entity.passive.j)var1;
      this.bEw.bFb = 12.0F;
      this.bEw.bFc = -10.0F;
      this.bEv.bFb = 15.0F;
      this.bEv.bFc = -9.0F;
      this.bEt.bFb = 15.0F;
      this.bEt.bFc = 8.0F;
      this.bEu.bFb = 20.0F;
      this.bEu.bFc = 14.0F;
      this.bEr.bFb = this.bEs.bFb = 13.8F;
      this.bEr.bFc = this.bEs.bFc = -5.0F;
      this.bEp.bFb = this.bEq.bFb = 18.0F;
      this.bEp.bFc = this.bEq.bFc = 5.0F;
      this.bEt.bFd = 0.9F;
      if (var5.isSneaking()) {
         this.bEw.bFb++;
         this.bEv.bFb += 2.0F;
         this.bEt.bFb++;
         this.bEu.bFb += -4.0F;
         this.bEu.bFc += 2.0F;
         this.bEt.bFd = (float) (Math.PI / 2);
         this.bEu.bFd = (float) (Math.PI / 2);
         this.bEx = 0;
      } else if (var5.isSprinting()) {
         this.bEu.bFb = this.bEt.bFb;
         this.bEu.bFc += 2.0F;
         this.bEt.bFd = (float) (Math.PI / 2);
         this.bEu.bFd = (float) (Math.PI / 2);
         this.bEx = 2;
      } else if (var5.abY()) {
         this.bEw.bFd = (float) (Math.PI / 4);
         this.bEw.bFb += -4.0F;
         this.bEw.bFc += 5.0F;
         this.bEv.bFb += -3.3F;
         this.bEv.bFc++;
         this.bEt.bFb += 8.0F;
         this.bEt.bFc += -2.0F;
         this.bEu.bFb += 2.0F;
         this.bEu.bFc += -0.8F;
         this.bEt.bFd = 1.7278761F;
         this.bEu.bFd = 2.670354F;
         this.bEr.bFd = this.bEs.bFd = (float) (-Math.PI / 20);
         this.bEr.bFb = this.bEs.bFb = 15.8F;
         this.bEr.bFc = this.bEs.bFc = -7.0F;
         this.bEp.bFd = this.bEq.bFd = (float) (-Math.PI / 2);
         this.bEp.bFb = this.bEq.bFb = 21.0F;
         this.bEp.bFc = this.bEq.bFc = 1.0F;
         this.bEx = 3;
      } else {
         this.bEx = 1;
      }
   }
}
