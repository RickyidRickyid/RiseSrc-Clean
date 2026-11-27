package net.optifine.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelRenderer$AmbientOcclusionFace;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.util.ao;
import net.minecraft.util.av;

public class g {
   private IBlockState cri;
   private net.minecraft.util.b jJ;
   private int biY = -1;
   private int aXg = -1;
   private int exg = -1;
   private int exh = -1;
   private final float[] exi = new float[ao.dzT.length * 2];
   private final BitSet exj = new BitSet(3);
   private final BlockModelRenderer$AmbientOcclusionFace exk = new BlockModelRenderer$AmbientOcclusionFace();
   private net.optifine.d exl = null;
   private boolean[] exm = null;
   private boolean[] exn = null;
   private boolean[] exo = null;
   private ao[] exp = null;
   private final List<BakedQuad> exq = new ArrayList<>();
   private final List<BakedQuad> exr = new ArrayList<>();
   private final BakedQuad[] exs = new BakedQuad[1];
   private final BakedQuad[] ext = new BakedQuad[2];
   private final BakedQuad[] exu = new BakedQuad[3];
   private final BakedQuad[] exv = new BakedQuad[4];
   private RegionRenderCacheBuilder bVQ = null;
   private final net.optifine.model.c[] exw = new net.optifine.model.c[av.values().length];
   private boolean exx = false;
   private static final int exy = -1;
   private static final int exz = 0;
   private static final int exA = 1;

   public g(IBlockState var1, net.minecraft.util.b var2) {
      this.cri = var1;
      this.jJ = var2;
   }

   public void c(IBlockState var1, net.minecraft.util.b var2) {
      if (this.cri != var1 || this.jJ != var2) {
         this.cri = var1;
         this.jJ = var2;
         this.biY = -1;
         this.aXg = -1;
         this.exg = -1;
         this.exh = -1;
         this.exj.clear();
      }
   }

   public int AI() {
      if (this.biY < 0) {
         if (this.cri instanceof BlockStateBase var1) {
            this.biY = var1.AI();
         } else {
            this.biY = Block.i(this.cri.dg());
         }
      }

      return this.biY;
   }

   public int yP() {
      if (this.aXg < 0) {
         if (this.cri instanceof BlockStateBase var1) {
            this.aXg = var1.yP();
         } else {
            this.aXg = this.cri.dg().c(this.cri);
         }
      }

      return this.aXg;
   }

   public float[] aEH() {
      return this.exi;
   }

   public BitSet aEI() {
      return this.exj;
   }

   public BlockModelRenderer$AmbientOcclusionFace aEJ() {
      return this.exk;
   }

   public boolean R(List var1) {
      if (this.exg == -1 && var1.size() > 0) {
         if (var1.get(0) instanceof BreakingFour) {
            this.exg = 1;
         } else {
            this.exg = 0;
         }
      }

      return this.exg == 1;
   }

   public boolean e(BakedQuad var1) {
      if (this.exg < 0) {
         if (var1 instanceof BreakingFour) {
            this.exg = 1;
         } else {
            this.exg = 0;
         }
      }

      return this.exg == 1;
   }

   public boolean aEK() {
      return this.exg == 1;
   }

   public IBlockState zG() {
      return this.cri;
   }

   public net.optifine.d aEL() {
      if (this.exl == null) {
         this.exl = new net.optifine.d(0, 0, 0);
      }

      return this.exl;
   }

   public boolean[] aEM() {
      if (this.exm == null) {
         this.exm = new boolean[4];
      }

      return this.exm;
   }

   public boolean[] aEN() {
      if (this.exn == null) {
         this.exn = new boolean[4];
      }

      return this.exn;
   }

   public boolean[] aEO() {
      if (this.exo == null) {
         this.exo = new boolean[4];
      }

      return this.exo;
   }

   public ao[] aEP() {
      if (this.exp == null) {
         this.exp = new ao[4];
      }

      return this.exp;
   }

   public ao[] a(ao var1, ao var2, ao var3, ao var4) {
      ao[] var5 = this.aEP();
      var5[0] = var1;
      var5[1] = var2;
      var5[2] = var3;
      var5[3] = var4;
      return var5;
   }

   public boolean aEQ() {
      if (this.exh == -1) {
         if (net.minecraft.src.a.aog() && this.cri.dg() instanceof BlockLeaves) {
            this.exh = 1;
         } else {
            this.exh = 0;
         }
      }

      return this.exh == 1;
   }

   public List<BakedQuad> aER() {
      return this.exq;
   }

   public BakedQuad[] f(BakedQuad var1) {
      this.exs[0] = var1;
      return this.exs;
   }

   public BakedQuad[] a(BakedQuad var1, BakedQuad var2) {
      this.ext[0] = var1;
      this.ext[1] = var2;
      return this.ext;
   }

   public BakedQuad[] a(BakedQuad var1, BakedQuad var2, BakedQuad var3) {
      this.exu[0] = var1;
      this.exu[1] = var2;
      this.exu[2] = var3;
      return this.exu;
   }

   public BakedQuad[] a(BakedQuad var1, BakedQuad var2, BakedQuad var3, BakedQuad var4) {
      this.exv[0] = var1;
      this.exv[1] = var2;
      this.exv[2] = var3;
      this.exv[3] = var4;
      return this.exv;
   }

   public List<BakedQuad> a(BakedQuad[] var1) {
      this.exr.clear();
      if (var1 != null) {
         this.exr.addAll(Arrays.asList(var1));
      }

      return this.exr;
   }

   public RegionRenderCacheBuilder Ns() {
      return this.bVQ;
   }

   public void a(RegionRenderCacheBuilder var1) {
      this.bVQ = var1;
   }

   public net.optifine.model.c k(av var1) {
      net.optifine.model.c var2 = this.exw[var1.ordinal()];
      if (var2 == null) {
         var2 = new net.optifine.model.c();
         this.exw[var1.ordinal()] = var2;
      }

      return var2;
   }

   public boolean aES() {
      return this.exx;
   }

   public void cQ(boolean var1) {
      this.exx = var1;
   }
}
