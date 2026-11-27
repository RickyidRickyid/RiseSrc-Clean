package hackclient.rise;

import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.Display;

public class ajs extends ajm {
   private final ajn aUj = new ajn("bloom.frag", "vertex.vsh");
   private net.minecraft.client.shader.a aUg = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
   private net.minecraft.client.shader.a aUk = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
   private akf aUl = new akf(0);
   private InterfaceModule aps;

   @Override
   public void a(ajo var1, float var2, List<Runnable> var3) {
      if (Display.isVisible()) {
         boolean var4 = System.getProperty("os.name").toLowerCase().contains("mac");
         switch (ajt.aUm[var1.ordinal()]) {
            case 1:
               RendererLivingEntity.can = 0.0F;
               RendererLivingEntity.cao = 0.0F;
               this.aUg.aA(true);

               for (Runnable var12 : var3) {
                  var12.run();
               }

               aHu.Bi().aA(true);
               RendererLivingEntity.can = 64.0F;
               RendererLivingEntity.cao = 32.0F;
               RenderHelper.LR();
               aHu.bkr.JV();
               break;
            case 2:
               this.aUg.aA(true);

               for (Runnable var6 : var3) {
                  var6.run();
               }

               if (this.aps == null) {
                  this.aps = this.e(InterfaceModule.class);
               }

               int var9 = this.aps != null ? this.aps.mm() : 14;
               float var11 = this.aps != null ? this.aps.mn() : 2.0F;
               int var7 = this.aUj.wP();
               this.aUk.aA(true);
               this.aUj.kw_if();
               if (this.aUl.getSize() != var9) {
                  this.aUl = new akf(var9);
                  this.aUl.vL();
                  FloatBuffer var8 = BufferUtils.createFloatBuffer(var9);
                  var8.put(this.aUl.wT());
                  var8.flip();
                  ajp.a(var7, "u_radius", (float)var9);
                  ajp.a(var7, "u_kernel", var8);
                  ajp.a(var7, "u_diffuse_sampler", 0);
                  ajp.a(var7, "u_other_sampler", var4 ? 3 : 16);
               }

               ajp.a(var7, "u_texel_size", 1.0F / (float)aHu.bjX, 1.0F / (float)aHu.bjY);
               ajp.a(var7, "u_direction", var11, 0.0F);
               GlStateManager.uk();
               GlStateManager.R(1, 770);
               GlStateManager.e(516, 0.0F);
               this.aUg.RY();
               ajn.wO();
               aHu.Bi().aA(true);
               GlStateManager.R(770, 771);
               ajp.a(var7, "u_direction", 0.0F, var11);
               this.aUk.RY();
               GlStateManager.cN(var4 ? '蓃' : '蓐');
               this.aUg.RY();
               GlStateManager.cN(33984);
               ajn.wO();
               GlStateManager.cN(var4 ? '蓃' : '蓐');
               this.aUg.RZ();
               GlStateManager.cN(33984);
               GlStateManager.ul();
               ajn.stop();
         }
      }
   }

   @Override
   public void jR() {
      int var1 = aHu.bjX;
      int var2 = aHu.bjY;
      if (this.aUg.aj(var1, var2)) {
         this.aUg.RW();
         this.aUg = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
      } else {
         this.aUg.Sb();
      }

      if (this.aUk.aj(var1, var2)) {
         this.aUk.RW();
         this.aUk = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
      } else {
         this.aUk.Sb();
      }

      this.aUg.i(0.0F, 0.0F, 0.0F, 0.0F);
      this.aUk.i(0.0F, 0.0F, 0.0F, 0.0F);
   }
}
