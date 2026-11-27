package net.minecraft.client.renderer.block.model;

import net.minecraft.client.renderer.EnumFaceDirection;
import net.minecraft.client.renderer.EnumFaceDirection$Constants;
import net.minecraft.client.renderer.EnumFaceDirection$VertexInformation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.src.a;
import net.minecraft.util.Vec3i;
import net.minecraft.util.ao;
import net.minecraft.util.bt;
import net.minecraftforge.client.model.d;
import net.optifine.model.b;
import net.optifine.reflect.g;
import net.optifine.shaders.ah;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class FaceBakery {
   private static final float bUp = 1.0F / (float)Math.cos((float) (Math.PI / 8)) - 1.0F;
   private static final float bUq = 1.0F / (float)Math.cos(Math.PI / 4) - 1.0F;

   public BakedQuad a(
      Vector3f var1,
      Vector3f var2,
      BlockPartFace var3,
      TextureAtlasSprite var4,
      ao var5,
      ModelRotation var6,
      BlockPartRotation var7,
      boolean var8,
      boolean var9
   ) {
      return this.a(var1, var2, var3, var4, var5, (d)var6, var7, var8, var9);
   }

   public BakedQuad a(
      Vector3f var1, Vector3f var2, BlockPartFace var3, TextureAtlasSprite var4, ao var5, d var6, BlockPartRotation var7, boolean var8, boolean var9
   ) {
      int[] var10 = this.a(var3, var4, var5, this.a(var1, var2), var6, var7, var8, var9);
      ao var11 = g(var10);
      if (var8) {
         this.a(var10, var11, var3.bUi, var4);
      }

      if (var7 == null) {
         this.a(var10, var11);
      }

      if (g.esn.aEm()) {
         g.g(g.esn, var10, var11);
      }

      return new BakedQuad(var10, var3.bUg, var11);
   }

   private int[] a(BlockPartFace var1, TextureAtlasSprite var2, ao var3, float[] var4, d var5, BlockPartRotation var6, boolean var7, boolean var8) {
      byte var9 = 28;
      if (a.aps()) {
         var9 = 56;
      }

      int[] var10 = new int[var9];

      for (int var11 = 0; var11 < 4; var11++) {
         this.a(var10, var11, var3, var1, var4, var2, var5, var6, var7, var8);
      }

      return var10;
   }

   private int k(ao var1) {
      float var2 = l(var1);
      int var3 = bt.F((int)(var2 * 255.0F), 0, 255);
      return 0xFF000000 | var3 << 16 | var3 << 8 | var3;
   }

   public static float l(ao var0) {
      switch (var0) {
         case dzG:
            if (a.aps()) {
               return ah.eHz;
            }

            return 0.5F;
         case dzH:
            return 1.0F;
         case dzI:
         case dzJ:
            if (a.aps()) {
               return ah.eHB;
            }

            return 0.8F;
         case dzK:
         case dzL:
            if (a.aps()) {
               return ah.eHA;
            }

            return 0.6F;
         default:
            return 1.0F;
      }
   }

   private float[] a(Vector3f var1, Vector3f var2) {
      float[] var3 = new float[ao.values().length];
      var3[EnumFaceDirection$Constants.bNS] = var1.x / 16.0F;
      var3[EnumFaceDirection$Constants.bNR] = var1.y / 16.0F;
      var3[EnumFaceDirection$Constants.bNQ] = var1.z / 16.0F;
      var3[EnumFaceDirection$Constants.bNP] = var2.x / 16.0F;
      var3[EnumFaceDirection$Constants.bNO] = var2.y / 16.0F;
      var3[EnumFaceDirection$Constants.bNN] = var2.z / 16.0F;
      return var3;
   }

   private void a(
      int[] var1, int var2, ao var3, BlockPartFace var4, float[] var5, TextureAtlasSprite var6, d var7, BlockPartRotation var8, boolean var9, boolean var10
   ) {
      ao var11 = var7.r(var3);
      int var12 = var10 ? this.k(var11) : -1;
      EnumFaceDirection$VertexInformation var13 = EnumFaceDirection.h(var3).cB(var2);
      Vector3f var14 = new Vector3f(var5[var13.bNT], var5[var13.bNU], var5[var13.bNV]);
      this.a(var14, var8);
      int var15 = this.a(var14, var3, var2, var7, var9);
      b.a(var14);
      this.a(var1, var15, var2, var14, var12, var6, var4.bUi);
   }

   private void a(int[] var1, int var2, int var3, Vector3f var4, int var5, TextureAtlasSprite var6, BlockFaceUV var7) {
      int var8 = var1.length / 4;
      int var9 = var2 * var8;
      var1[var9] = Float.floatToRawIntBits(var4.x);
      var1[var9 + 1] = Float.floatToRawIntBits(var4.y);
      var1[var9 + 2] = Float.floatToRawIntBits(var4.z);
      var1[var9 + 3] = var5;
      var1[var9 + 4] = Float.floatToRawIntBits(var6.ao((double)var7.dn(var3) * 0.999 + (double)var7.dn((var3 + 2) % 4) * 0.001));
      var1[var9 + 4 + 1] = Float.floatToRawIntBits(var6.ap((double)var7.kw_do(var3) * 0.999 + (double)var7.kw_do((var3 + 2) % 4) * 0.001));
   }

   private void a(Vector3f var1, BlockPartRotation var2) {
      if (var2 != null) {
         Matrix4f var3 = this.MR();
         Vector3f var4 = new Vector3f(0.0F, 0.0F, 0.0F);
         switch (var2.bUk) {
            case dzX:
               Matrix4f.rotate(var2.bUl * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), var3, var3);
               var4.set(0.0F, 1.0F, 1.0F);
               break;
            case dzY:
               Matrix4f.rotate(var2.bUl * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), var3, var3);
               var4.set(1.0F, 0.0F, 1.0F);
               break;
            case dzZ:
               Matrix4f.rotate(var2.bUl * (float) (Math.PI / 180.0), new Vector3f(0.0F, 0.0F, 1.0F), var3, var3);
               var4.set(1.0F, 1.0F, 0.0F);
         }

         if (var2.bUm) {
            if (Math.abs(var2.bUl) == 22.5F) {
               var4.scale(bUp);
            } else {
               var4.scale(bUq);
            }

            Vector3f.add(var4, new Vector3f(1.0F, 1.0F, 1.0F), var4);
         } else {
            var4.set(1.0F, 1.0F, 1.0F);
         }

         this.a(var1, new Vector3f(var2.bUj), var3, var4);
      }
   }

   public int a(Vector3f var1, ao var2, int var3, ModelRotation var4, boolean var5) {
      return this.a(var1, var2, var3, var4, var5);
   }

   public int a(Vector3f var1, ao var2, int var3, d var4, boolean var5) {
      if (var4 == ModelRotation.ciQ) {
         return var3;
      } else {
         if (g.esG.aEm()) {
            g.g(g.esG, var1, var4.Rp());
         } else {
            this.a(var1, new Vector3f(0.5F, 0.5F, 0.5F), ((ModelRotation)var4).Ro(), new Vector3f(1.0F, 1.0F, 1.0F));
         }

         return var4.c(var2, var3);
      }
   }

   private void a(Vector3f var1, Vector3f var2, Matrix4f var3, Vector3f var4) {
      Vector4f var5 = new Vector4f(var1.x - var2.x, var1.y - var2.y, var1.z - var2.z, 1.0F);
      Matrix4f.transform(var3, var5, var5);
      var5.x = var5.x * var4.x;
      var5.y = var5.y * var4.y;
      var5.z = var5.z * var4.z;
      var1.set(var5.x + var2.x, var5.y + var2.y, var5.z + var2.z);
   }

   private Matrix4f MR() {
      Matrix4f var1 = new Matrix4f();
      var1.setIdentity();
      return var1;
   }

   public static ao g(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 * 2;
      int var3 = var1 * 3;
      Vector3f var4 = new Vector3f(Float.intBitsToFloat(var0[0]), Float.intBitsToFloat(var0[1]), Float.intBitsToFloat(var0[2]));
      Vector3f var5 = new Vector3f(Float.intBitsToFloat(var0[var1]), Float.intBitsToFloat(var0[var1 + 1]), Float.intBitsToFloat(var0[var1 + 2]));
      Vector3f var6 = new Vector3f(Float.intBitsToFloat(var0[var2]), Float.intBitsToFloat(var0[var2 + 1]), Float.intBitsToFloat(var0[var2 + 2]));
      Vector3f var7 = new Vector3f();
      Vector3f var8 = new Vector3f();
      Vector3f var9 = new Vector3f();
      Vector3f.sub(var4, var5, var7);
      Vector3f.sub(var6, var5, var8);
      Vector3f.cross(var8, var7, var9);
      float var10 = (float)Math.sqrt((double)(var9.x * var9.x + var9.y * var9.y + var9.z * var9.z));
      var9.x /= var10;
      var9.y /= var10;
      var9.z /= var10;
      ao var11 = null;
      float var12 = 0.0F;

      for (ao var16 : ao.values()) {
         Vec3i var17 = var16.aty();
         Vector3f var18 = new Vector3f((float)var17.xf(), (float)var17.xg(), (float)var17.xj());
         float var19 = Vector3f.dot(var9, var18);
         if (var19 >= 0.0F && var19 > var12) {
            var12 = var19;
            var11 = var16;
         }
      }

      return var11 == null ? ao.dzH : var11;
   }

   public void a(int[] var1, ao var2, BlockFaceUV var3, TextureAtlasSprite var4) {
      for (int var5 = 0; var5 < 4; var5++) {
         this.a(var5, var1, var2, var3, var4);
      }
   }

   private void a(int[] var1, ao var2) {
      int[] var3 = new int[var1.length];
      System.arraycopy(var1, 0, var3, 0, var1.length);
      float[] var4 = new float[ao.values().length];
      var4[EnumFaceDirection$Constants.bNS] = 999.0F;
      var4[EnumFaceDirection$Constants.bNR] = 999.0F;
      var4[EnumFaceDirection$Constants.bNQ] = 999.0F;
      var4[EnumFaceDirection$Constants.bNP] = -999.0F;
      var4[EnumFaceDirection$Constants.bNO] = -999.0F;
      var4[EnumFaceDirection$Constants.bNN] = -999.0F;
      int var5 = var1.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var5 * var6;
         float var8 = Float.intBitsToFloat(var3[var7]);
         float var9 = Float.intBitsToFloat(var3[var7 + 1]);
         float var10 = Float.intBitsToFloat(var3[var7 + 2]);
         if (var8 < var4[EnumFaceDirection$Constants.bNS]) {
            var4[EnumFaceDirection$Constants.bNS] = var8;
         }

         if (var9 < var4[EnumFaceDirection$Constants.bNR]) {
            var4[EnumFaceDirection$Constants.bNR] = var9;
         }

         if (var10 < var4[EnumFaceDirection$Constants.bNQ]) {
            var4[EnumFaceDirection$Constants.bNQ] = var10;
         }

         if (var8 > var4[EnumFaceDirection$Constants.bNP]) {
            var4[EnumFaceDirection$Constants.bNP] = var8;
         }

         if (var9 > var4[EnumFaceDirection$Constants.bNO]) {
            var4[EnumFaceDirection$Constants.bNO] = var9;
         }

         if (var10 > var4[EnumFaceDirection$Constants.bNN]) {
            var4[EnumFaceDirection$Constants.bNN] = var10;
         }
      }

      EnumFaceDirection var18 = EnumFaceDirection.h(var2);

      for (int var19 = 0; var19 < 4; var19++) {
         int var20 = var5 * var19;
         EnumFaceDirection$VertexInformation var21 = var18.cB(var19);
         float var22 = var4[var21.bNT];
         float var11 = var4[var21.bNU];
         float var12 = var4[var21.bNV];
         var1[var20] = Float.floatToRawIntBits(var22);
         var1[var20 + 1] = Float.floatToRawIntBits(var11);
         var1[var20 + 2] = Float.floatToRawIntBits(var12);

         for (int var13 = 0; var13 < 4; var13++) {
            int var14 = var5 * var13;
            float var15 = Float.intBitsToFloat(var3[var14]);
            float var16 = Float.intBitsToFloat(var3[var14 + 1]);
            float var17 = Float.intBitsToFloat(var3[var14 + 2]);
            if (bt.y(var22, var15) && bt.y(var11, var16) && bt.y(var12, var17)) {
               var1[var20 + 4] = var3[var14 + 4];
               var1[var20 + 4 + 1] = var3[var14 + 4 + 1];
            }
         }
      }
   }

   private void a(int var1, int[] var2, ao var3, BlockFaceUV var4, TextureAtlasSprite var5) {
      int var6 = var2.length / 4;
      int var7 = var6 * var1;
      float var8 = Float.intBitsToFloat(var2[var7]);
      float var9 = Float.intBitsToFloat(var2[var7 + 1]);
      float var10 = Float.intBitsToFloat(var2[var7 + 2]);
      if (var8 < -0.1F || var8 >= 1.1F) {
         var8 -= (float)bt.bL(var8);
      }

      if (var9 < -0.1F || var9 >= 1.1F) {
         var9 -= (float)bt.bL(var9);
      }

      if (var10 < -0.1F || var10 >= 1.1F) {
         var10 -= (float)bt.bL(var10);
      }

      float var11 = 0.0F;
      float var12 = 0.0F;
      switch (var3) {
         case dzG:
            var11 = var8 * 16.0F;
            var12 = (1.0F - var10) * 16.0F;
            break;
         case dzH:
            var11 = var8 * 16.0F;
            var12 = var10 * 16.0F;
            break;
         case dzI:
            var11 = (1.0F - var8) * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case dzJ:
            var11 = var8 * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case dzK:
            var11 = var10 * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
            break;
         case dzL:
            var11 = (1.0F - var10) * 16.0F;
            var12 = (1.0F - var9) * 16.0F;
      }

      int var13 = var4.dq(var1) * var6;
      var2[var13 + 4] = Float.floatToRawIntBits(var5.ao((double)var11));
      var2[var13 + 4 + 1] = Float.floatToRawIntBits(var5.ap((double)var12));
   }
}
