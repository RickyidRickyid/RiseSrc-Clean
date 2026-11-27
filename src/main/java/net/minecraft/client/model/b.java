package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class b extends f {
   public b() {
      this(0.0F);
   }

   public b(float var1) {
      this(var1, 64, 32);
   }

   protected b(float var1, int var2, int var3) {
      super(var1, 0.0F, var2, var3);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      if (var7 instanceof net.minecraft.entity.item.a var8) {
         this.bBY.bFd = (float) (Math.PI / 180.0) * var8.YG().getX();
         this.bBY.bFe = (float) (Math.PI / 180.0) * var8.YG().getY();
         this.bBY.bFf = (float) (Math.PI / 180.0) * var8.YG().getZ();
         this.bBY.g(0.0F, 1.0F, 0.0F);
         this.bCa.bFd = (float) (Math.PI / 180.0) * var8.YH().getX();
         this.bCa.bFe = (float) (Math.PI / 180.0) * var8.YH().getY();
         this.bCa.bFf = (float) (Math.PI / 180.0) * var8.YH().getZ();
         this.bCc.bFd = (float) (Math.PI / 180.0) * var8.YI().getX();
         this.bCc.bFe = (float) (Math.PI / 180.0) * var8.YI().getY();
         this.bCc.bFf = (float) (Math.PI / 180.0) * var8.YI().getZ();
         this.bCb.bFd = (float) (Math.PI / 180.0) * var8.YJ().getX();
         this.bCb.bFe = (float) (Math.PI / 180.0) * var8.YJ().getY();
         this.bCb.bFf = (float) (Math.PI / 180.0) * var8.YJ().getZ();
         this.bCe.bFd = (float) (Math.PI / 180.0) * var8.YK().getX();
         this.bCe.bFe = (float) (Math.PI / 180.0) * var8.YK().getY();
         this.bCe.bFf = (float) (Math.PI / 180.0) * var8.YK().getZ();
         this.bCe.g(1.9F, 11.0F, 0.0F);
         this.bCd.bFd = (float) (Math.PI / 180.0) * var8.YL().getX();
         this.bCd.bFe = (float) (Math.PI / 180.0) * var8.YL().getY();
         this.bCd.bFf = (float) (Math.PI / 180.0) * var8.YL().getZ();
         this.bCd.g(-1.9F, 11.0F, 0.0F);
         a(this.bBY, this.bBZ);
      }
   }
}
