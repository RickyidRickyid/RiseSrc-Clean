package net.optifine.player;

public class d {
   private h[] epm = new h[0];
   private boolean OA = false;

   public void a(net.minecraft.client.model.f var1, net.minecraft.client.entity.a var2, float var3, float var4) {
      if (this.OA) {
         for (int var5 = 0; var5 < this.epm.length; var5++) {
            h var6 = this.epm[var5];
            var6.b(var1, var2, var3, var4);
         }
      }
   }

   public boolean oT() {
      return this.OA;
   }

   public void cO(boolean var1) {
      this.OA = var1;
   }

   public h[] aEe() {
      return this.epm;
   }

   public void a(h var1) {
      this.epm = (h[])net.minecraft.src.a.a(this.epm, var1);
   }
}
