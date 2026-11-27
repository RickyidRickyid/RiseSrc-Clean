package net.minecraft.client.shader;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import org.lwjgl.util.vector.Matrix4f;

public class b {
   private final h cpI;
   public final a cpJ;
   public final a cpK;
   private final List<Object> cpL = Lists.newArrayList();
   private final List<String> cpM = Lists.newArrayList();
   private final List<Integer> cpN = Lists.newArrayList();
   private final List<Integer> cpO = Lists.newArrayList();
   private Matrix4f cpP;
   private final Tessellator cpQ = Tessellator.LU();
   private final WorldRenderer cpR = this.cpQ.LV();

   public b(IResourceManager var1, String var2, a var3, a var4) {
      this.cpI = new h(var1, var2);
      this.cpJ = var3;
      this.cpK = var4;
   }

   public void Sc() {
      this.cpI.Sc();
   }

   public void a(String var1, Object var2, int var3, int var4) {
      this.cpM.add(this.cpM.size(), var1);
      this.cpL.add(this.cpL.size(), var2);
      this.cpN.add(this.cpN.size(), var3);
      this.cpO.add(this.cpO.size(), var4);
   }

   private void Sd() {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.ul();
      GlStateManager.Kp();
      GlStateManager.Kk();
      GlStateManager.Ks();
      GlStateManager.Km();
      GlStateManager.Ko();
      GlStateManager.Kz();
      GlStateManager.ap(0);
   }

   public void a(Matrix4f var1) {
      this.cpP = var1;
   }

   public void aM(float var1) {
      this.Sd();
      this.cpJ.Sa();
      float var2 = (float)this.cpK.cpy;
      float var3 = (float)this.cpK.cpz;
      GlStateManager.i(0, 0, (int)var2, (int)var3);
      this.cpI.a("DiffuseSampler", this.cpJ);

      for (int var4 = 0; var4 < this.cpL.size(); var4++) {
         this.cpI.a(this.cpM.get(var4), this.cpL.get(var4));
         this.cpI.dI("AuxSize" + var4).o((float)this.cpN.get(var4).intValue(), (float)this.cpO.get(var4).intValue());
      }

      this.cpI.dI("ProjMat").b(this.cpP);
      this.cpI.dI("InSize").o((float)this.cpJ.cpy, (float)this.cpJ.cpz);
      this.cpI.dI("OutSize").o(var2, var3);
      this.cpI.dI("Time").aN(var1);
      net.minecraft.client.d var7 = net.minecraft.client.d.BL();
      this.cpI.dI("ScreenSize").o((float)var7.bjX, (float)var7.bjY);
      this.cpI.Ss();
      this.cpK.Sb();
      this.cpK.aA(false);
      GlStateManager.ao(false);
      GlStateManager.a(true, true, true, true);
      this.cpR.a(7, DefaultVertexFormats.cfd);
      this.cpR.H(0.0, (double)var3, 500.0).s(255, 255, 255, 255).Mj();
      this.cpR.H((double)var2, (double)var3, 500.0).s(255, 255, 255, 255).Mj();
      this.cpR.H((double)var2, 0.0, 500.0).s(255, 255, 255, 255).Mj();
      this.cpR.H(0.0, 0.0, 500.0).s(255, 255, 255, 255).Mj();
      this.cpQ.qu();
      GlStateManager.ao(true);
      GlStateManager.a(true, true, true, true);
      this.cpI.Sr();
      this.cpK.Sa();
      this.cpJ.RZ();

      for (Object var6 : this.cpL) {
         if (var6 instanceof a) {
            ((a)var6).RZ();
         }
      }
   }

   public h Se() {
      return this.cpI;
   }
}
