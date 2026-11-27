package net.minecraft.client.shader;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.util.vector.Matrix4f;

public class i {
   private static final Logger cqJ = LogManager.getLogger();
   private int cqK;
   private final int cqL;
   private final int cqM;
   private final IntBuffer cqN;
   private final FloatBuffer cqO;
   private final String cqP;
   private boolean aEZ;
   private final h cqQ;

   public i(String var1, int var2, int var3, h var4) {
      this.cqP = var1;
      this.cqL = var3;
      this.cqM = var2;
      this.cqQ = var4;
      if (var2 <= 3) {
         this.cqN = BufferUtils.createIntBuffer(var3);
         this.cqO = null;
      } else {
         this.cqN = null;
         this.cqO = BufferUtils.createFloatBuffer(var3);
      }

      this.cqK = -1;
      this.Mi();
   }

   private void Mi() {
      this.aEZ = true;
      if (this.cqQ != null) {
         this.cqQ.Mi();
      }
   }

   public static int dJ(String var0) {
      byte var1 = -1;
      if (var0.equals("int")) {
         var1 = 0;
      } else if (var0.equals("float")) {
         var1 = 4;
      } else if (var0.startsWith("matrix")) {
         if (var0.endsWith("2x2")) {
            var1 = 8;
         } else if (var0.endsWith("3x3")) {
            var1 = 9;
         } else if (var0.endsWith("4x4")) {
            var1 = 10;
         }
      }

      return var1;
   }

   public void ed(int var1) {
      this.cqK = var1;
   }

   public String Sm() {
      return this.cqP;
   }

   public void aN(float var1) {
      this.cqO.position(0);
      this.cqO.put(0, var1);
      this.Mi();
   }

   public void o(float var1, float var2) {
      this.cqO.position(0);
      this.cqO.put(0, var1);
      this.cqO.put(1, var2);
      this.Mi();
   }

   public void r(float var1, float var2, float var3) {
      this.cqO.position(0);
      this.cqO.put(0, var1);
      this.cqO.put(1, var2);
      this.cqO.put(2, var3);
      this.Mi();
   }

   public void j(float var1, float var2, float var3, float var4) {
      this.cqO.position(0);
      this.cqO.put(var1);
      this.cqO.put(var2);
      this.cqO.put(var3);
      this.cqO.put(var4);
      this.cqO.flip();
      this.Mi();
   }

   public void k(float var1, float var2, float var3, float var4) {
      this.cqO.position(0);
      if (this.cqM >= 4) {
         this.cqO.put(0, var1);
      }

      if (this.cqM >= 5) {
         this.cqO.put(1, var2);
      }

      if (this.cqM >= 6) {
         this.cqO.put(2, var3);
      }

      if (this.cqM >= 7) {
         this.cqO.put(3, var4);
      }

      this.Mi();
   }

   public void u(int var1, int var2, int var3, int var4) {
      this.cqN.position(0);
      if (this.cqM >= 0) {
         this.cqN.put(0, var1);
      }

      if (this.cqM >= 1) {
         this.cqN.put(1, var2);
      }

      if (this.cqM >= 2) {
         this.cqN.put(2, var3);
      }

      if (this.cqM >= 3) {
         this.cqN.put(3, var4);
      }

      this.Mi();
   }

   public void d(float[] var1) {
      if (var1.length < this.cqL) {
         cqJ.warn("Uniform.set called with a too-small value array (expected " + this.cqL + ", got " + var1.length + "). Ignoring.");
      } else {
         this.cqO.position(0);
         this.cqO.put(var1);
         this.cqO.position(0);
         this.Mi();
      }
   }

   public void a(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      this.cqO.position(0);
      this.cqO.put(0, var1);
      this.cqO.put(1, var2);
      this.cqO.put(2, var3);
      this.cqO.put(3, var4);
      this.cqO.put(4, var5);
      this.cqO.put(5, var6);
      this.cqO.put(6, var7);
      this.cqO.put(7, var8);
      this.cqO.put(8, var9);
      this.cqO.put(9, var10);
      this.cqO.put(10, var11);
      this.cqO.put(11, var12);
      this.cqO.put(12, var13);
      this.cqO.put(13, var14);
      this.cqO.put(14, var15);
      this.cqO.put(15, var16);
      this.Mi();
   }

   public void b(Matrix4f var1) {
      this.a(
         var1.m00,
         var1.m01,
         var1.m02,
         var1.m03,
         var1.m10,
         var1.m11,
         var1.m12,
         var1.m13,
         var1.m20,
         var1.m21,
         var1.m22,
         var1.m23,
         var1.m30,
         var1.m31,
         var1.m32,
         var1.m33
      );
   }

   public void Sx() {
      if (!this.aEZ) {
      }

      this.aEZ = false;
      if (this.cqM <= 3) {
         this.Sy();
      } else if (this.cqM <= 7) {
         this.Sz();
      } else {
         if (this.cqM > 10) {
            cqJ.warn("Uniform.upload called, but type value (" + this.cqM + ") is not a valid type. Ignoring.");
            return;
         }

         this.SA();
      }
   }

   private void Sy() {
      switch (this.cqM) {
         case 0:
            OpenGlHelper.a(this.cqK, this.cqN);
            break;
         case 1:
            OpenGlHelper.b(this.cqK, this.cqN);
            break;
         case 2:
            OpenGlHelper.c(this.cqK, this.cqN);
            break;
         case 3:
            OpenGlHelper.d(this.cqK, this.cqN);
            break;
         default:
            cqJ.warn("Uniform.upload called, but count value (" + this.cqL + ") is  not in the range of 1 to 4. Ignoring.");
      }
   }

   private void Sz() {
      switch (this.cqM) {
         case 4:
            OpenGlHelper.b(this.cqK, this.cqO);
            break;
         case 5:
            OpenGlHelper.c(this.cqK, this.cqO);
            break;
         case 6:
            OpenGlHelper.d(this.cqK, this.cqO);
            break;
         case 7:
            OpenGlHelper.e(this.cqK, this.cqO);
            break;
         default:
            cqJ.warn("Uniform.upload called, but count value (" + this.cqL + ") is not in the range of 1 to 4. Ignoring.");
      }
   }

   private void SA() {
      switch (this.cqM) {
         case 8:
            OpenGlHelper.a(this.cqK, true, this.cqO);
            break;
         case 9:
            OpenGlHelper.b(this.cqK, true, this.cqO);
            break;
         case 10:
            OpenGlHelper.c(this.cqK, true, this.cqO);
      }
   }
}
