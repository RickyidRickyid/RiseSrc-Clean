package net.minecraft.client.particle;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class c {
   private static final ResourceLocation bJg = new ResourceLocation("textures/particle/particles.png");
   protected World bes;
   private List<ae>[][] bJh = new List[4][];
   private final List<bb> bJi = Lists.newArrayList();
   private final TextureManager bJj;
   private final Random bJk = new Random();
   private final Map<Integer, bx> bJl = Maps.newHashMap();

   public c(World var1, TextureManager var2) {
      this.bes = var1;
      this.bJj = var2;

      for (int var3 = 0; var3 < 4; var3++) {
         this.bJh[var3] = new List[2];

         for (int var4 = 0; var4 < 2; var4++) {
            this.bJh[var3][var4] = Lists.newArrayList();
         }
      }

      this.Je();
   }

   private void Je() {
      this.a(net.minecraft.util.as.dAm.atK(), new ad());
      this.a(net.minecraft.util.as.dAq.atK(), new n());
      this.a(net.minecraft.util.as.dAr.atK(), new bu());
      this.a(net.minecraft.util.as.dAs.atK(), new al());
      this.a(net.minecraft.util.as.dAZ.atK(), new bg());
      this.a(net.minecraft.util.as.dAt.atK(), new bw());
      this.a(net.minecraft.util.as.dAu.atK(), new e());
      this.a(net.minecraft.util.as.dAv.atK(), new r());
      this.a(net.minecraft.util.as.dAw.atK(), new s());
      this.a(net.minecraft.util.as.dAx.atK(), new bk());
      this.a(net.minecraft.util.as.dAy.atK(), new u());
      this.a(net.minecraft.util.as.dAz.atK(), new bp());
      this.a(net.minecraft.util.as.dAA.atK(), new bq());
      this.a(net.minecraft.util.as.dAB.atK(), new br());
      this.a(net.minecraft.util.as.dAC.atK(), new bo());
      this.a(net.minecraft.util.as.dAD.atK(), new bs());
      this.a(net.minecraft.util.as.dAE.atK(), new z());
      this.a(net.minecraft.util.as.dAF.atK(), new y());
      this.a(net.minecraft.util.as.dAG.atK(), new ar());
      this.a(net.minecraft.util.as.dAH.atK(), new f());
      this.a(net.minecraft.util.as.dAI.atK(), new e());
      this.a(net.minecraft.util.as.dAJ.atK(), new ba());
      this.a(net.minecraft.util.as.dAK.atK(), new be());
      this.a(net.minecraft.util.as.dAL.atK(), new ab());
      this.a(net.minecraft.util.as.dAM.atK(), new an());
      this.a(net.minecraft.util.as.dAN.atK(), new ay());
      this.a(net.minecraft.util.as.dAO.atK(), new ap());
      this.a(net.minecraft.util.as.dAP.atK(), new p());
      this.a(net.minecraft.util.as.dAQ.atK(), new bi());
      this.a(net.minecraft.util.as.dAR.atK(), new l());
      this.a(net.minecraft.util.as.dAS.atK(), new bm());
      this.a(net.minecraft.util.as.dAT.atK(), new k());
      this.a(net.minecraft.util.as.dAU.atK(), new as());
      this.a(net.minecraft.util.as.dAV.atK(), new b());
      this.a(net.minecraft.util.as.dAW.atK(), new j());
      this.a(net.minecraft.util.as.dAX.atK(), new w());
      this.a(net.minecraft.util.as.dAY.atK(), new h());
      this.a(net.minecraft.util.as.dAo.atK(), new au());
      this.a(net.minecraft.util.as.dAn.atK(), new aw());
      this.a(net.minecraft.util.as.dAp.atK(), new ag());
      this.a(net.minecraft.util.as.dBb.atK(), new bz());
   }

   public void a(int var1, bx var2) {
      this.bJl.put(var1, var2);
   }

   public void a(Entity var1, net.minecraft.util.as var2) {
      this.bJi.add(new bb(this.bes, var1, var2));
   }

   public ae a(int var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      bx var15 = this.bJl.get(var1);
      if (var15 != null) {
         ae var16 = var15.a(var1, this.bes, var2, var4, var6, var8, var10, var12, var14);
         if (var16 != null) {
            this.a(var16);
            return var16;
         }
      }

      return null;
   }

   public void a(ae var1) {
      if (var1 != null && (!(var1 instanceof ai) || net.minecraft.src.a.aoy())) {
         int var2 = var1.Jd();
         int var3 = var1.mO() != 1.0F ? 0 : 1;
         if (this.bJh[var2][var3].size() >= 4000) {
            try {
               this.bJh[var2][var3].remove(0);
            } catch (NullPointerException var5) {
               System.out.println("Effectrenderer 140");
            }
         }

         this.bJh[var2][var3].add(var1);
      }
   }

   public void Jf() {
      try {
         for (int var1 = 0; var1 < 4; var1++) {
            this.cs(var1);
         }

         ArrayList var5 = Lists.newArrayList();

         for (bb var7 : this.bJi) {
            var7.DY();
            if (var7.cvw) {
               var5.add(var7);
            }
         }

         this.bJi.removeAll(var5);
      } catch (Exception var4) {
         this.bJi.clear();
         this.bJh = new List[4][];

         for (int var2 = 0; var2 < 4; var2++) {
            this.bJh[var2] = new List[2];

            for (int var3 = 0; var3 < 2; var3++) {
               this.bJh[var2][var3] = Lists.newArrayList();
            }
         }

         this.Je();
      }
   }

   private void cs(int var1) {
      for (int var2 = 0; var2 < 2; var2++) {
         this.r(this.bJh[var1][var2]);
      }
   }

   private void r(List<ae> var1) {
      ArrayList var2 = Lists.newArrayList();
      long var3 = System.currentTimeMillis();
      int var5 = var1.size();

      for (ae var7 : var1) {
         this.b(var7);
         if (var7.cvw) {
            var2.add(var7);
         }

         var5--;
         if (System.currentTimeMillis() > var3 + 20L) {
            break;
         }
      }

      if (var5 > 0) {
         int var9 = var5;

         for (Iterator var10 = var1.iterator(); var10.hasNext() && var9 > 0; var9--) {
            ae var8 = (ae)var10.next();
            var8.Uf();
            var10.remove();
         }
      }

      var1.removeAll(var2);
   }

   private void b(ae var1) {
      var1.DY();
   }

   public void b(Entity var1, float var2) {
      try {
         float var3 = ActiveRenderInfo.Jv();
         float var4 = ActiveRenderInfo.Jx();
         float var5 = ActiveRenderInfo.Jy();
         float var6 = ActiveRenderInfo.Jz();
         float var7 = ActiveRenderInfo.Jw();
         ae.bJJ = var1.cvC + (var1.gW - var1.cvC) * (double)var2;
         ae.bJK = var1.cvD + (var1.gX - var1.cvD) * (double)var2;
         ae.bJL = var1.cvE + (var1.gY - var1.cvE) * (double)var2;
         GlStateManager.uk();
         GlStateManager.R(770, 771);
         GlStateManager.e(516, 0.003921569F);

         for (int var8 = 0; var8 < 3; var8++) {
            for (int var9 = 0; var9 < 2; var9++) {
               if (!this.bJh[var8][var9].isEmpty()) {
                  switch (var9) {
                     case 0:
                        GlStateManager.ao(false);
                        break;
                     case 1:
                        GlStateManager.ao(true);
                  }

                  switch (var8) {
                     case 0:
                     default:
                        this.bJj.a(bJg);
                        break;
                     case 1:
                        this.bJj.a(TextureMap.cdc);
                  }

                  GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
                  Tessellator var10 = Tessellator.LU();
                  WorldRenderer var11 = var10.LV();
                  var11.a(7, DefaultVertexFormats.cfb);

                  for (int var12 = 0; var12 < this.bJh[var8][var9].size(); var12++) {
                     ae var13 = this.bJh[var8][var9].get(var12);
                     if (var13 != null) {
                        var13.a(var11, var1, var2, var3, var7, var4, var5, var6);
                     }
                  }

                  var10.qu();
               }
            }
         }

         GlStateManager.ao(true);
         GlStateManager.ul();
         GlStateManager.e(516, 0.1F);
      } catch (Exception var14) {
         var14.printStackTrace();
      }
   }

   public void c(Entity var1, float var2) {
      float var3 = net.minecraft.util.bt.bB(var1.pn * (float) (Math.PI / 180.0));
      float var4 = net.minecraft.util.bt.bx(var1.pn * (float) (Math.PI / 180.0));
      float var5 = -var4 * net.minecraft.util.bt.bx(var1.po * (float) (Math.PI / 180.0));
      float var6 = var3 * net.minecraft.util.bt.bx(var1.po * (float) (Math.PI / 180.0));
      float var7 = net.minecraft.util.bt.bB(var1.po * (float) (Math.PI / 180.0));

      for (int var8 = 0; var8 < 2; var8++) {
         List var9 = this.bJh[3][var8];
         if (!var9.isEmpty()) {
            Tessellator var10 = Tessellator.LU();
            WorldRenderer var11 = var10.LV();

            for (ae var13 : var9) {
               var13.a(var11, var1, var2, var3, var7, var4, var5, var6);
            }
         }
      }
   }

   public void d(World var1) {
      this.bes = var1;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 2; var3++) {
            this.bJh[var2][var3].clear();
         }
      }

      this.bJi.clear();
   }

   public void b(net.minecraft.util.b var1, IBlockState var2) {
      boolean var3;
      if (net.optifine.reflect.g.erw.aEm() && net.optifine.reflect.g.erG.aEm()) {
         Block var4 = var2.dg();
         var3 = !net.optifine.reflect.g.b(var4, net.optifine.reflect.g.erG, this.bes, var1)
            && !net.optifine.reflect.g.b(var4, net.optifine.reflect.g.erw, this.bes, var1, this);
      } else {
         var3 = var2.dg().xO() != Material.bhM;
      }

      if (var3) {
         var2 = var2.dg().a(var2, this.bes, var1);
         byte var15 = 4;

         for (int var5 = 0; var5 < 4; var5++) {
            for (int var6 = 0; var6 < 4; var6++) {
               for (int var7 = 0; var7 < 4; var7++) {
                  double var8 = (double)var1.xf() + ((double)var5 + 0.5) / 4.0;
                  double var10 = (double)var1.xg() + ((double)var6 + 0.5) / 4.0;
                  double var12 = (double)var1.xj() + ((double)var7 + 0.5) / 4.0;
                  this.a(
                     new v(this.bes, var8, var10, var12, var8 - (double)var1.xf() - 0.5, var10 - (double)var1.xg() - 0.5, var12 - (double)var1.xj() - 0.5, var2)
                        .J(var1)
                  );
               }
            }
         }
      }
   }

   public void g(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      IBlockState var3 = this.bes.L(var1);
      Block var4 = var3.dg();
      if (var4.xT() != -1) {
         int var5 = var1.xf();
         int var6 = var1.xg();
         int var7 = var1.xj();
         float var8 = 0.1F;
         double var9 = (double)var5 + this.bJk.nextDouble() * (var4.yc() - var4.yb() - 0.2F) + 0.1F + var4.yb();
         double var11 = (double)var6 + this.bJk.nextDouble() * (var4.ye() - var4.yd() - 0.2F) + 0.1F + var4.yd();
         double var13 = (double)var7 + this.bJk.nextDouble() * (var4.yg() - var4.yf() - 0.2F) + 0.1F + var4.yf();
         if (var2 == net.minecraft.util.ao.dzG) {
            var11 = (double)var6 + var4.yd() - 0.1F;
         }

         if (var2 == net.minecraft.util.ao.dzH) {
            var11 = (double)var6 + var4.ye() + 0.1F;
         }

         if (var2 == net.minecraft.util.ao.dzI) {
            var13 = (double)var7 + var4.yf() - 0.1F;
         }

         if (var2 == net.minecraft.util.ao.dzJ) {
            var13 = (double)var7 + var4.yg() + 0.1F;
         }

         if (var2 == net.minecraft.util.ao.dzK) {
            var9 = (double)var5 + var4.yb() - 0.1F;
         }

         if (var2 == net.minecraft.util.ao.dzL) {
            var9 = (double)var5 + var4.yc() + 0.1F;
         }

         this.a(new v(this.bes, var9, var11, var13, 0.0, 0.0, 0.0, var3).J(var1).ah(0.2F).ai(0.6F));
      }
   }

   public void c(ae var1) {
      this.a(var1, 1, 0);
   }

   public void d(ae var1) {
      this.a(var1, 0, 1);
   }

   private void a(ae var1, int var2, int var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         if (this.bJh[var4][var2].contains(var1)) {
            this.bJh[var4][var2].remove(var1);
            this.bJh[var4][var3].add(var1);
         }
      }
   }

   public String Jg() {
      int var1 = 0;

      try {
         for (int var2 = 0; var2 < 4; var2++) {
            for (int var3 = 0; var3 < 2; var3++) {
               var1 += this.bJh[var2][var3].size();
            }
         }
      } catch (NullPointerException var4) {
         return var1 + "";
      }

      return var1 + "";
   }

   public void a(net.minecraft.util.b var1, ce var2) {
      IBlockState var3 = this.bes.L(var1);
      if (var3 != null) {
         boolean var4 = net.optifine.reflect.g.b(var3.dg(), net.optifine.reflect.g.erx, this.bes, var2, this);
         if (var3 != null && !var4) {
            this.g(var1, var2.dCL);
         }
      }
   }
}
