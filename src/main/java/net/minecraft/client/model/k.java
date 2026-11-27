package net.minecraft.client.model;

public class k extends d {
   public ag bCB = new ag(this, 0, 0).F(64, 64);
   public ag bCC;
   public ag bCD;

   public k() {
      this.bCB.a(0.0F, -5.0F, -14.0F, 14, 5, 14, 0.0F);
      this.bCB.bFa = 1.0F;
      this.bCB.bFb = 7.0F;
      this.bCB.bFc = 15.0F;
      this.bCD = new ag(this, 0, 0).F(64, 64);
      this.bCD.a(-1.0F, -2.0F, -15.0F, 2, 4, 1, 0.0F);
      this.bCD.bFa = 8.0F;
      this.bCD.bFb = 7.0F;
      this.bCD.bFc = 15.0F;
      this.bCC = new ag(this, 0, 19).F(64, 64);
      this.bCC.a(0.0F, 0.0F, 0.0F, 14, 10, 14, 0.0F);
      this.bCC.bFa = 1.0F;
      this.bCC.bFb = 6.0F;
      this.bCC.bFc = 1.0F;
   }

   public void HL() {
      this.bCD.bFd = this.bCB.bFd;
      this.bCB.aa(0.0625F);
      this.bCD.aa(0.0625F);
      this.bCC.aa(0.0625F);
   }
}
