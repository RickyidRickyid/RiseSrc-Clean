package hackclient.rise;

import net.minecraft.entity.EntityLivingBase;

public class Mimic_RotationsMode extends aks<MimicModule> {
   Vector2f si = new Vector2f(0.0F, 0.0F);
   Vector2f fu = new Vector2f(0.0F, 0.0F);
   afq sj = new afq(afr.aJz, 150L);
   afq sk = new afq(afr.aJz, 150L);
   @EventLink
   public final dk<Event_ek> sl = var1x -> {
      EntityLivingBase var2x = bv.e(6.0);
      if (var2x != null && aHu.aLB.ckU.RQ()) {
         float var3 = var2x.pn;
         float var4 = var2x.po;
         var3 -= 180.0F;
         var4 = -var4;
         this.sj.S((double)var3);
         this.si.x = (float)this.sj.tp();
         this.sk.S((double)var4);
         this.si.y = (float)this.sk.tp();
         Vector2f var5 = ajj.a(new Vector2f(var3, var4), ajj.z(var2x), 1000.0);
         Vector2f var6 = ajj.a(
            new Vector2f(var3, var4), ajj.z(var2x), (double)(Math.abs(var5.getX()) + Math.abs(var5.getY())) / (var5.getX() > 90.0F ? 1.05 : 1.5)
         );
         var3 += var6.x;
         var4 += var6.y;
         this.fu = new Vector2f(net.minecraft.util.bt.bN(var3 - aHu.bki.pn), var4 - aHu.bki.po);
         this.fu.x = this.fu.x + (float)((Math.random() - 0.5) * (double)this.fu.getX() / 10.0);
         this.fu.y = this.fu.y + (float)((Math.random() - 0.5) * (double)this.fu.getY() / 10.0);
      } else {
         this.sj.V((double)aHu.bki.pn);
         this.sk.V((double)aHu.bki.po);
         this.fu = new Vector2f(0.0F, 0.0F);
      }
   };
   private long sm;
   @EventLink
   public final dk<ft> sn = var1x -> {
      double var2x = 50.0 / (double)(System.currentTimeMillis() - this.sm);
      this.sm = System.currentTimeMillis();
      double var4 = (double)aHu.aLB.cjO * 0.6F + 0.2F;
      double var6 = var4 * var4 * var4;
      double var8 = var6 * 8.0;
      double var10 = (double)((int)((double)this.fu.getX() / var8));
      double var12 = (double)((int)((double)this.fu.getY() / var8));
      var10 = var10 * (1.0 / var8) * 6.6666665F;
      var12 = var12 * (1.0 / var8) * 6.6666665F;
      var10 /= var2x;
      var12 /= var2x;
      aHu.bki.q((float)var10, (float)(var12 * (aHu.aLB.cjP ? 1.0 : -1.0)));
   };

   public Mimic_RotationsMode(String var1, MimicModule var2) {
      super(var1, var2);
   }
}
