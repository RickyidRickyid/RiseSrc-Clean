package hackclient.rise;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.combat.tickbase.name"},
   description = "module.combat.legitreach.description",
   category = Category.COMBAT
)
public final class TickBaseModule extends gj {
   private BooleanModeValue lK = new BooleanModeValue("Mode", this).add(new SubMode("Post")).cr("Legit");
   private Vector3d qN = new Vector3d(0.0, 0.0, 0.0);
   private int qO = 0;
   private int qP;
   private int qQ;
   @EventLink
   dk<Event_ff> cA = var1 -> {
      String var2 = this.lK.xq().getName();
      byte var3 = -1;
      switch (var2.hashCode()) {
         case 2493632:
            if (!var2.equals("Post")) {
               return;
            }

            boolean var7 = false;
            break;
         case 73298841:
            if (!var2.equals("Legit")) {
               return;
            }

            var3 = 1;
         default:
            switch (var3) {
               case 0:
                  break;
               case 1:
                  EntityLivingBase var6 = bv.e(8.0);
                  if (var6 != null && !bb.a(false, true, false, false, false) && this.qN.g(var6.Uz()) >= aHu.bki.Uz().g(var6.Uz())) {
                     bm.blink();
                  }

                  return;
               default:
                  return;
            }
      }

      if (aHu.bki.aUE <= 20) {
         aHu.bka.dDF = 0.5F;
      }

      this.qO--;
      if (this.qP > 0) {
         if (this.qQ > 0) {
            this.qQ--;
         } else {
            var1.cF();
            aHu.bka.cancel();
            this.qP--;
         }
      }

      List var4 = bv.f(6.0);
      if (!var4.isEmpty()) {
         EntityLivingBase var5 = (EntityLivingBase)var4.get(0);
         this.qN = this.k(var5);
         if (aHu.bki.getDistance(this.qN.x, this.qN.y, this.qN.z) < 8.0 && aiv.v(var5) > 3.0 && this.qO < 0) {
            int var8 = this.j(var5);
            if (var8 == -1) {
               return;
            }

            aHu.bka.Kw += var8;
            this.qP += var8;
            this.qQ += var8 + 5;
            this.qO = 10;
         }
      }
   };
   @EventLink
   dk<Event_fj> bC = var1 -> {
      Packet var2 = var1.ds();
      if (!var1.isCancelled() && var2 instanceof net.minecraft.network.play.client.e) {
         this.qN = new Vector3d(
            ((net.minecraft.network.play.client.e)var2).getX(),
            ((net.minecraft.network.play.client.e)var2).getY(),
            ((net.minecraft.network.play.client.e)var2).getZ()
         );
      }
   };
   @EventLink
   dk<Event_fu> hf = var1 -> {
      GlStateManager.KH();
      GlStateManager.Ki();
      GlStateManager.uk();
      GlStateManager.KA();
      GlStateManager.Km();
      GL11.glDepthMask(false);
      RenderUtil.e(ajd.d(this.sj().sk(), 50));
      GlStateManager.Kz();
      GlStateManager.Kl();
      GlStateManager.ul();
      GL11.glDepthMask(true);
      GlStateManager.Kj();
      GlStateManager.KI();
      GlStateManager.KJ();
   };

   int j(Entity var1) {
      byte var2 = 10;
      Vector3d var3 = new Vector3d(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);

      int var4;
      for (var4 = 0; var4 < var2 && var1.getDistance(var3.x, var3.y, var3.z) > 4.4; var4++) {
         var3 = ait.a(var3, new Vector3d(aHu.bki.uf, 0.0, aHu.bki.uh), (float)Math.toDegrees(ait.direction()), new Vector2f(aHu.bki.cyo, aHu.bki.cyp));
      }

      return var4 == var2 ? -1 : var4;
   }

   Vector3d k(Entity var1) {
      Vector3d var2 = new Vector3d(var1.gW, var1.gX, var1.gY);

      for (int var3 = 0; (long)var3 <= bl.getPing() / 50L; var3++) {
         double var4 = var1.gW - var1.cvC;
         double var6 = var1.gY - var1.cvE;
         int var8 = var6 == 0.0 && var4 == 0.0 ? 0 : 1;
         var2 = ait.a(var2, new Vector3d(var4, 0.0, var6), var1.pn, new Vector2f(0.0F, (float)var8));
      }

      return var2;
   }
}
