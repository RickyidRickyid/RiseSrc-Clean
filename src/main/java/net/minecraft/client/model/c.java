package net.minecraft.client.model;

public class c extends d {
   public ag bBJ;
   public ag bBK;
   public ag bBL;

   public c() {
      this.bBQ = 64;
      this.bBR = 64;
      this.bBJ = new ag(this, 0, 0);
      this.bBJ.a(-10.0F, 0.0F, -2.0F, 20, 40, 1, 0.0F);
      this.bBK = new ag(this, 44, 0);
      this.bBK.a(-1.0F, -30.0F, -1.0F, 2, 42, 2, 0.0F);
      this.bBL = new ag(this, 0, 42);
      this.bBL.a(-10.0F, -32.0F, -1.0F, 20, 2, 2, 0.0F);
   }

   public void HK() {
      this.bBJ.bFb = -32.0F;
      this.bBJ.aa(0.0625F);
      this.bBK.aa(0.0625F);
      this.bBL.aa(0.0625F);
   }
}
