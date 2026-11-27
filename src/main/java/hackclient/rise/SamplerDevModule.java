package hackclient.rise;

import java.util.HashMap;
import net.minecraft.entity.EntityLivingBase;

@gm(
   aliases = {"Sampler (Dev)"},
   description = "module.other.antiafk.description",
   category = Category.PLAYER
)
public final class SamplerDevModule extends gj {
   private final HashMap<String, Vector2f> Yo = new HashMap<>();
   private Vector2f WP;
   @EventLink
   public final dk<ej> Yp = var1 -> {
      EntityLivingBase var2 = bv.e(6.0);
      net.minecraft.client.entity.c var3 = aHu.bki;
      Vector2f var4 = new Vector2f(var3.pn % 360.0F, var3.po);
      if (var2 != null && this.WP != null) {
         sm var5 = new sm(new Vector3d(var2.gW - var3.gW, var2.gX - var3.gX, var2.gY - var3.gY), new Vector2f(var4.getX(), var4.getY()));
         String var6 = var5.ik();
         if (this.Yo.containsKey(var6)) {
            Vector2f var7 = this.Yo.get(var5.ik());
            aHu.bki.pn = aHu.bki.pn + var7.getX();
            aHu.bki.po = aHu.bki.po + var7.getY();
            ChatUtil.b("Contained: " + var6);
            ChatUtil.b("Yaw: " + var7.getX() + " Pitch: " + var7.getY());
         } else {
            ChatUtil.b("None " + var6);
         }
      }

      this.WP = new Vector2f(var4.getX(), var4.getY());
   };

   @Override
   public void onEnable() {
      if (aHu.aLB.ckP.RQ()) {
         this.Yo.clear();
      }
   }
}
