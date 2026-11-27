package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class al extends av {
   public al() {
      this(0.0F, false);
   }

   public al(float var1, boolean var2) {
      super(var1, 0.0F, 64, 32);
      if (!var2) {
         this.bCb = new ag(this, 40, 16);
         this.bCb.a(-1.0F, -2.0F, -1.0F, 2, 12, 2, var1);
         this.bCb.g(-5.0F, 2.0F, 0.0F);
         this.bCc = new ag(this, 40, 16);
         this.bCc.bFi = true;
         this.bCc.a(-1.0F, -2.0F, -1.0F, 2, 12, 2, var1);
         this.bCc.g(5.0F, 2.0F, 0.0F);
         this.bCd = new ag(this, 0, 16);
         this.bCd.a(-1.0F, 0.0F, -1.0F, 2, 12, 2, var1);
         this.bCd.g(-2.0F, 12.0F, 0.0F);
         this.bCe = new ag(this, 0, 16);
         this.bCe.bFi = true;
         this.bCe.a(-1.0F, 0.0F, -1.0F, 2, 12, 2, var1);
         this.bCe.g(2.0F, 12.0F, 0.0F);
      }
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      this.bCh = ((net.minecraft.entity.monster.ah)var1).aau() == 1;
      super.a(var1, var2, var3, var4);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
   }
}
