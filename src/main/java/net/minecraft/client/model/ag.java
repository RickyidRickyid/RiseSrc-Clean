package net.minecraft.client.model;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class ag {
   public float bEW;
   public float bEX;
   private int bEY;
   private int bEZ;
   public float bFa;
   public float bFb;
   public float bFc;
   public float bFd;
   public float bFe;
   public float bFf;
   private boolean bFg;
   private int bFh;
   public boolean bFi;
   public boolean bFj;
   public boolean bFk;
   public List<j> bFl;
   public List<ag> bFm;
   public final String bFn;
   private final d bFo;
   public float bFp;
   public float bFq;
   public float bFr;
   public List bFs = new ArrayList();
   public boolean bFt = false;
   public float bFu = 1.0F;
   public float bFv = 1.0F;
   public float bFw = 1.0F;
   private int bFx;
   private ResourceLocation bFy = null;
   private String aIn = null;
   private net.optifine.entity.model.anim.d bFz;
   private final RenderGlobal bFA = net.minecraft.src.a.aoD();

   public ag(d var1, String var2) {
      this.bEW = 64.0F;
      this.bEX = 32.0F;
      this.bFj = true;
      this.bFl = Lists.newArrayList();
      this.bFo = var1;
      var1.bBO.add(this);
      this.bFn = var2;
      this.F(var1.bBQ, var1.bBR);
   }

   public ag(d var1) {
      this(var1, null);
   }

   public ag(d var1, int var2, int var3) {
      this(var1);
      this.E(var2, var3);
   }

   public void a(ag var1) {
      if (this.bFm == null) {
         this.bFm = Lists.newArrayList();
      }

      this.bFm.add(var1);
   }

   public ag E(int var1, int var2) {
      this.bEY = var1;
      this.bEZ = var2;
      return this;
   }

   public ag a(String var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      var1 = this.bFn + "." + var1;
      ay var8 = this.bFo.cY(var1);
      this.E(var8.bGA, var8.bGB);
      this.bFl.add(new j(this, this.bEY, this.bEZ, var2, var3, var4, var5, var6, var7, 0.0F).cZ(var1));
      return this;
   }

   public ag a(float var1, float var2, float var3, int var4, int var5, int var6) {
      this.bFl.add(new j(this, this.bEY, this.bEZ, var1, var2, var3, var4, var5, var6, 0.0F));
      return this;
   }

   public ag a(float var1, float var2, float var3, int var4, int var5, int var6, boolean var7) {
      this.bFl.add(new j(this, this.bEY, this.bEZ, var1, var2, var3, var4, var5, var6, 0.0F, var7));
      return this;
   }

   public void a(float var1, float var2, float var3, int var4, int var5, int var6, float var7) {
      this.bFl.add(new j(this, this.bEY, this.bEZ, var1, var2, var3, var4, var5, var6, var7));
   }

   public void g(float var1, float var2, float var3) {
      this.bFa = var1;
      this.bFb = var2;
      this.bFc = var3;
   }

   public void aa(float var1) {
      if (!this.bFk && this.bFj) {
         this.HR();
         if (!this.bFg) {
            this.ad(var1);
         }

         int var2 = 0;
         if (this.bFy != null && !this.bFA.bSB) {
            if (this.bFA.bSC) {
               return;
            }

            var2 = GlStateManager.KO();
            net.minecraft.src.a.Cc().a(this.bFy);
         }

         if (this.bFz != null) {
            this.bFz.jR();
         }

         boolean var3 = this.bFu != 1.0F || this.bFv != 1.0F || this.bFw != 1.0F;
         GlStateManager.j(this.bFp, this.bFq, this.bFr);
         if (this.bFd != 0.0F || this.bFe != 0.0F || this.bFf != 0.0F) {
            GlStateManager.KH();
            GlStateManager.j(this.bFa * var1, this.bFb * var1, this.bFc * var1);
            if (this.bFf != 0.0F) {
               GlStateManager.d(this.bFf * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            if (this.bFe != 0.0F) {
               GlStateManager.d(this.bFe * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (this.bFd != 0.0F) {
               GlStateManager.d(this.bFd * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            if (var3) {
               GlStateManager.i(this.bFu, this.bFv, this.bFw);
            }

            GlStateManager.cU(this.bFh);
            if (this.bFm != null) {
               for (int var6 = 0; var6 < this.bFm.size(); var6++) {
                  this.bFm.get(var6).aa(var1);
               }
            }

            GlStateManager.KI();
         } else if (this.bFa == 0.0F && this.bFb == 0.0F && this.bFc == 0.0F) {
            if (var3) {
               GlStateManager.i(this.bFu, this.bFv, this.bFw);
            }

            GlStateManager.cU(this.bFh);
            if (this.bFm != null) {
               for (int var5 = 0; var5 < this.bFm.size(); var5++) {
                  this.bFm.get(var5).aa(var1);
               }
            }

            if (var3) {
               GlStateManager.i(1.0F / this.bFu, 1.0F / this.bFv, 1.0F / this.bFw);
            }
         } else {
            GlStateManager.j(this.bFa * var1, this.bFb * var1, this.bFc * var1);
            if (var3) {
               GlStateManager.i(this.bFu, this.bFv, this.bFw);
            }

            GlStateManager.cU(this.bFh);
            if (this.bFm != null) {
               for (int var4 = 0; var4 < this.bFm.size(); var4++) {
                  this.bFm.get(var4).aa(var1);
               }
            }

            if (var3) {
               GlStateManager.i(1.0F / this.bFu, 1.0F / this.bFv, 1.0F / this.bFw);
            }

            GlStateManager.j(-this.bFa * var1, -this.bFb * var1, -this.bFc * var1);
         }

         GlStateManager.j(-this.bFp, -this.bFq, -this.bFr);
         if (var2 != 0) {
            GlStateManager.ap(var2);
         }
      }
   }

   public void ab(float var1) {
      if (!this.bFk && this.bFj) {
         this.HR();
         if (!this.bFg) {
            this.ad(var1);
         }

         int var2 = 0;
         if (this.bFy != null && !this.bFA.bSB) {
            if (this.bFA.bSC) {
               return;
            }

            var2 = GlStateManager.KO();
            net.minecraft.src.a.Cc().a(this.bFy);
         }

         if (this.bFz != null) {
            this.bFz.jR();
         }

         boolean var3 = this.bFu != 1.0F || this.bFv != 1.0F || this.bFw != 1.0F;
         GlStateManager.KH();
         GlStateManager.j(this.bFa * var1, this.bFb * var1, this.bFc * var1);
         if (this.bFe != 0.0F) {
            GlStateManager.d(this.bFe * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         }

         if (this.bFd != 0.0F) {
            GlStateManager.d(this.bFd * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }

         if (this.bFf != 0.0F) {
            GlStateManager.d(this.bFf * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
         }

         if (var3) {
            GlStateManager.i(this.bFu, this.bFv, this.bFw);
         }

         GlStateManager.cU(this.bFh);
         if (this.bFm != null) {
            for (int var4 = 0; var4 < this.bFm.size(); var4++) {
               this.bFm.get(var4).aa(var1);
            }
         }

         GlStateManager.KI();
         if (var2 != 0) {
            GlStateManager.ap(var2);
         }
      }
   }

   public void ac(float var1) {
      if (!this.bFk && this.bFj) {
         this.HR();
         if (!this.bFg) {
            this.ad(var1);
         }

         if (this.bFd != 0.0F || this.bFe != 0.0F || this.bFf != 0.0F) {
            GlStateManager.j(this.bFa * var1, this.bFb * var1, this.bFc * var1);
            if (this.bFf != 0.0F) {
               GlStateManager.d(this.bFf * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            if (this.bFe != 0.0F) {
               GlStateManager.d(this.bFe * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (this.bFd != 0.0F) {
               GlStateManager.d(this.bFd * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }
         } else if (this.bFa != 0.0F || this.bFb != 0.0F || this.bFc != 0.0F) {
            GlStateManager.j(this.bFa * var1, this.bFb * var1, this.bFc * var1);
         }
      }
   }

   private void ad(float var1) {
      if (this.bFh == 0) {
         this.bFh = GLAllocation.cC(1);
      }

      GL11.glNewList(this.bFh, 4864);
      WorldRenderer var2 = Tessellator.LU().LV();

      for (int var3 = 0; var3 < this.bFl.size(); var3++) {
         this.bFl.get(var3).a(var2, var1);
      }

      for (int var5 = 0; var5 < this.bFs.size(); var5++) {
         net.optifine.model.d var4 = (net.optifine.model.d)this.bFs.get(var5);
         var4.a(Tessellator.LU(), var1);
      }

      GL11.glEndList();
      this.bFg = true;
   }

   public ag F(int var1, int var2) {
      this.bEW = (float)var1;
      this.bEX = (float)var2;
      return this;
   }

   public void b(float var1, float var2, float var3, int var4, int var5, int var6, float var7) {
      this.bFs.add(new net.optifine.model.d(this, this.bEY, this.bEZ, var1, var2, var3, var4, var5, var6, var7));
   }

   public boolean HP() {
      return this.bFg;
   }

   public int HQ() {
      return this.bFh;
   }

   private void HR() {
      if (this.bFx != net.optifine.shaders.ah.eBl) {
         this.bFg = false;
         this.bFx = net.optifine.shaders.ah.eBl;
      }
   }

   public ResourceLocation HS() {
      return this.bFy;
   }

   public void g(ResourceLocation var1) {
      this.bFy = var1;
   }

   public String tH() {
      return this.aIn;
   }

   public void da(String var1) {
      this.aIn = var1;
   }

   public void a(int[][] var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.bFl.add(new j(this, var1, var2, var3, var4, var5, var6, var7, var8, this.bFi));
   }

   public ag db(String var1) {
      if (var1 == null) {
         return null;
      } else {
         if (this.bFm != null) {
            for (int var2 = 0; var2 < this.bFm.size(); var2++) {
               ag var3 = this.bFm.get(var2);
               if (var1.equals(var3.tH())) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public ag dc(String var1) {
      if (var1 == null) {
         return null;
      } else {
         ag var2 = this.db(var1);
         if (var2 != null) {
            return var2;
         } else {
            if (this.bFm != null) {
               for (int var3 = 0; var3 < this.bFm.size(); var3++) {
                  ag var4 = this.bFm.get(var3);
                  ag var5 = var4.dc(var1);
                  if (var5 != null) {
                     return var5;
                  }
               }
            }

            return null;
         }
      }
   }

   public void a(net.optifine.entity.model.anim.d var1) {
      this.bFz = var1;
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();
      var1.append("id: ")
         .append(this.aIn)
         .append(", boxes: ")
         .append(this.bFl != null ? this.bFl.size() : null)
         .append(", submodels: ")
         .append(this.bFm != null ? this.bFm.size() : null);
      return var1.toString();
   }
}
