package hackclient.rise;

final class gw {
   private final float pn;
   private final float po;
   private final float pp;
   private final float pq;
   private final float pr;
   private final float ps;
   private final float pt;

   gw(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.pn = var1;
      this.po = var2;
      this.pp = var3;
      this.pq = var4;
      this.pr = var5;
      this.ps = var6;
      this.pt = var7;
   }

   void gj() {
      net.minecraft.client.entity.c var1 = net.minecraft.client.d.BL().bki;
      if (var1 != null) {
         var1.pn = this.pn;
         var1.po = this.po;
         var1.pp = this.pp;
         var1.pq = this.pq;
         var1.pr = this.pr;
         var1.ps = this.ps;
         var1.pt = this.pt;
      }
   }
}
