package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.render.breadcrumbs.name"},
   description = "module.render.breadcrumbs.description",
   category = Category.RENDER
)
public class BreadCrumbsModule extends gj {
   private final List<xc> aqb = new ArrayList<>();
   private final NumberValue aqc = new NumberValue("Time", this, 15, 1, 150, 0.1);
   @EventLink
   public final dk<ej> aqd = var1 -> {
      if (aHu.bki.cvC != aHu.bki.gW || aHu.bki.cvD != aHu.bki.gX || aHu.bki.cvE != aHu.bki.gY) {
         this.aqb.add(new xc(new Vec3(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY), System.currentTimeMillis()));
      }

      long var2 = System.currentTimeMillis();
      this.aqb.removeIf(var3 -> var2 - var3.sm > (long)this.aqc.xq().intValue() * 100L);
   };
   @EventLink
   public final dk<Event_fu> aqe = var1 -> this.m(this.aqb);

   @Override
   public void onEnable() {
      this.aqb.clear();
   }

   public void m(List<xc> var1) {
      GlStateManager.KH();
      GlStateManager.Kp();
      GlStateManager.uk();
      GlStateManager.KA();
      GlStateManager.R(770, 771);
      GL11.glEnable(2848);
      GL11.glLineWidth(2.0F);
      long var2 = System.currentTimeMillis();
      GL11.glBegin(3);

      for (int var4 = 0; var4 < var1.size(); var4++) {
         xc var5 = (xc)var1.get(var4);
         Vec3 var6 = var5.aqf;
         double var7 = var6.dDW - RenderManager.bYY;
         double var9 = var6.dDX - RenderManager.bYZ;
         double var11 = var6.dDY - RenderManager.bZa;
         float var13 = 1.0F - (float)(var2 - var5.sm) / (float)(this.aqc.xq().intValue() * 100);
         var13 = Math.max(0.0F, Math.min(1.0F, var13));
         Color var14 = this.sj().sn();
         GL11.glColor4f((float)var14.getRed() / 255.0F, (float)var14.getGreen() / 255.0F, (float)var14.getBlue() / 255.0F, var13);
         GL11.glVertex3d(var7, var9, var11);
      }

      GL11.glEnd();
      GL11.glDisable(2848);
      GlStateManager.Kz();
      GlStateManager.ul();
      GlStateManager.Kq();
      GlStateManager.KI();
   }
}
