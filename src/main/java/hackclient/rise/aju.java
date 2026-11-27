package hackclient.rise;

import java.nio.FloatBuffer;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.Display;

public class aju extends ajm {
   private final ajn aUn = new ajn("blur.frag", "vertex.vsh");
   private net.minecraft.client.shader.a aUg = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
   private net.minecraft.client.shader.a aUk = new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, true);
   private akf aUl = new akf(0);
   public static final int aUo = 12;
   public static final float aUp = 3.0F;
   int aUq = 12;
   float aUr = 3.0F;
   private InterfaceModule aps;

   @Override
   public void a(ajo var1, float var2, List<Runnable> var3) {
      if (Display.isVisible()) {
         if (this.aps == null) {
            this.aps = this.e(InterfaceModule.class);
         }

         int var4 = this.aps != null ? this.aps.mk() : 12;
         float var5 = this.aps != null ? this.aps.ml() : 3.0F;
         boolean var6 = System.getProperty("os.name").toLowerCase().contains("mac");
         switch (ajv.aUs[var1.ordinal()]) {
            case 1:
               this.aUg.aA(true);
               var3.forEach(Runnable::run);
               aHu.Bi().aA(true);
               break;
            case 2:
               this.aUg.aA(true);
               var3.forEach(Runnable::run);
               int var7 = this.aUn.wP();
               this.aUk.aA(true);
               this.aUn.kw_if();
               if (this.aUl.getSize() != var4) {
                  this.aUl = new akf(var4);
                  this.aUl.vL();
                  FloatBuffer var8 = BufferUtils.createFloatBuffer(var4);
                  var8.put(this.aUl.wT());
                  var8.flip();
                  ajp.a(var7, "u_radius", (float)var4);
                  ajp.a(var7, "u_kernel", var8);
                  ajp.a(var7, "u_diffuse_sampler", 0);
                  ajp.a(var7, "u_other_sampler", var6 ? 2 : 20);
               }

               ajp.a(var7, "u_texel_size", 1.0F / (float)aHu.bjX, 1.0F / (float)aHu.bjY);
               ajp.a(var7, "u_direction", var5, 0.0F);
               GlStateManager.uk();
               GlStateManager.h(770, 771, 1, 0);
               GlStateManager.e(516, 0.0F);
               aHu.Bi().RY();
               ajn.wO();
               aHu.Bi().aA(true);
               ajp.a(var7, "u_direction", 0.0F, var5);
               this.aUk.RY();
               GlStateManager.cN(var6 ? '蓂' : '蓔');
               this.aUg.RY();
               GlStateManager.cN(33984);
               ajn.wO();
               GlStateManager.cN(var6 ? '蓂' : '蓔');
               this.aUg.RZ();
               GlStateManager.cN(33984);
               GlStateManager.ul();
               ajn.stop();
         }
      }
   }

   @Override
   public void jR() {
      this.c(false);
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

   @Generated
   public void aF(int var1) {
      this.aUq = var1;
   }

   @Generated
   public int wR() {
      return this.aUq;
   }

   @Generated
   public float wS() {
      return this.aUr;
   }

   @Generated
   public void I(float var1) {
      this.aUr = var1;
   }
}
