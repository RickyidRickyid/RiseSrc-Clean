package net.minecraft.client.renderer.block.model;

import net.minecraft.client.d;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ao;
import net.minecraftforge.client.model.pipeline.a;
import net.minecraftforge.client.model.pipeline.b;
import net.optifine.model.f;
import net.optifine.reflect.g;

public class BakedQuad implements b {
   protected int[] bTP;
   protected final int bTQ;
   protected ao aeu;
   protected TextureAtlasSprite bTR;
   private int[] bTS = null;
   private f bTT;
   private boolean bTU;
   private BakedQuad bTV;

   public BakedQuad(int[] var1, int var2, ao var3, TextureAtlasSprite var4) {
      this.bTP = var1;
      this.bTQ = var2;
      this.aeu = var3;
      this.bTR = var4;
      this.MG();
   }

   public BakedQuad(int[] var1, int var2, ao var3) {
      this.bTP = var1;
      this.bTQ = var2;
      this.aeu = var3;
      this.MG();
   }

   public TextureAtlasSprite MA() {
      if (this.bTR == null) {
         this.bTR = d(this.MB());
      }

      return this.bTR;
   }

   public int[] MB() {
      this.MG();
      return this.bTP;
   }

   public boolean MC() {
      return this.bTQ != -1;
   }

   public int MD() {
      return this.bTQ;
   }

   public ao ME() {
      if (this.aeu == null) {
         this.aeu = FaceBakery.g(this.MB());
      }

      return this.aeu;
   }

   public int[] MF() {
      if (this.bTS == null) {
         this.bTS = a(this.MB(), this.MA());
      }

      return this.bTS;
   }

   private static int[] a(int[] var0, TextureAtlasSprite var1) {
      int[] var2 = (int[])var0.clone();
      int var3 = var1.ccC / var1.OI();
      int var4 = var1.ccD / var1.OJ();
      int var5 = var2.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var6 * var5;
         float var8 = Float.intBitsToFloat(var2[var7 + 4]);
         float var9 = Float.intBitsToFloat(var2[var7 + 4 + 1]);
         float var10 = var1.aF(var8);
         float var11 = var1.aG(var9);
         var2[var7 + 4] = Float.floatToRawIntBits(var10);
         var2[var7 + 4 + 1] = Float.floatToRawIntBits(var11);
      }

      return var2;
   }

   @Override
   public void a(a var1) {
      g.a(g.etx, var1, this);
   }

   private static TextureAtlasSprite d(int[] var0) {
      float var1 = 1.0F;
      float var2 = 1.0F;
      float var3 = 0.0F;
      float var4 = 0.0F;
      int var5 = var0.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var6 * var5;
         float var8 = Float.intBitsToFloat(var0[var7 + 4]);
         float var9 = Float.intBitsToFloat(var0[var7 + 4 + 1]);
         var1 = Math.min(var1, var8);
         var2 = Math.min(var2, var9);
         var3 = Math.max(var3, var8);
         var4 = Math.max(var4, var9);
      }

      float var10 = (var1 + var3) / 2.0F;
      float var11 = (var2 + var4) / 2.0F;
      return d.BL().Cg().t((double)var10, (double)var11);
   }

   protected void MG() {
      if (net.minecraft.src.a.aps()) {
         if (this.bTP.length == 28) {
            this.bTP = e(this.bTP);
         }
      } else if (this.bTP.length == 56) {
         this.bTP = f(this.bTP);
      }
   }

   private static int[] e(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 * 2;
      int[] var3 = new int[var2 * 4];

      for (int var4 = 0; var4 < 4; var4++) {
         System.arraycopy(var0, var4 * var1, var3, var4 * var2, var1);
      }

      return var3;
   }

   private static int[] f(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 / 2;
      int[] var3 = new int[var2 * 4];

      for (int var4 = 0; var4 < 4; var4++) {
         System.arraycopy(var0, var4 * var1, var3, var4 * var2, var2);
      }

      return var3;
   }

   public f MH() {
      if (this.bTT == null) {
         this.bTT = new f(this.MB());
      }

      return this.bTT;
   }

   public float MI() {
      f var1 = this.MH();
      return (var1.aDW() + var1.aDT()) / 2.0F;
   }

   public double MJ() {
      f var1 = this.MH();
      return (double)((var1.aDX() + var1.aDU()) / 2.0F);
   }

   public double MK() {
      f var1 = this.MH();
      return (double)((var1.aDY() + var1.aDV()) / 2.0F);
   }

   public boolean ML() {
      f var1 = this.MH();
      return var1.C(this.aeu);
   }

   public boolean MM() {
      f var1 = this.MH();
      return var1.D(this.aeu);
   }

   public boolean MN() {
      return this.MM() && this.ML();
   }

   public BakedQuad MO() {
      if (this.bTU) {
         return this.bTV;
      } else {
         if (this.bTV == null && this.bTR != null && this.bTR.ccL != null) {
            this.bTV = new BreakingFour(this, this.bTR.ccL);
         }

         this.bTU = true;
         return this.bTV;
      }
   }

   @Override
   public String toString() {
      return "vertex: " + this.bTP.length / 7 + ", tint: " + this.bTQ + ", facing: " + this.aeu + ", sprite: " + this.bTR;
   }
}
