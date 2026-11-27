package net.minecraft.client.util;

import com.google.gson.JsonObject;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.bn;
import org.lwjgl.opengl.GL14;

public class a {
   private static a cqR = null;
   private final int cqS;
   private final int cqT;
   private final int cqU;
   private final int cqV;
   private final int cqW;
   private final boolean cqX;
   private final boolean cqY;

   private a(boolean var1, boolean var2, int var3, int var4, int var5, int var6, int var7) {
      this.cqX = var1;
      this.cqS = var3;
      this.cqU = var4;
      this.cqT = var5;
      this.cqV = var6;
      this.cqY = var2;
      this.cqW = var7;
   }

   public a() {
      this(false, true, 1, 0, 1, 0, 32774);
   }

   public a(int var1, int var2, int var3) {
      this(false, false, var1, var2, var1, var2, var3);
   }

   public a(int var1, int var2, int var3, int var4, int var5) {
      this(true, false, var1, var2, var3, var4, var5);
   }

   public void SB() {
      if (!this.equals(cqR)) {
         if (cqR == null || this.cqY != cqR.SC()) {
            cqR = this;
            if (this.cqY) {
               GlStateManager.ul();
               return;
            }

            GlStateManager.uk();
         }

         GL14.glBlendEquation(this.cqW);
         if (this.cqX) {
            GlStateManager.h(this.cqS, this.cqU, this.cqT, this.cqV);
         } else {
            GlStateManager.R(this.cqS, this.cqU);
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof a var2)
            ? false
            : this.cqW == var2.cqW
               && this.cqV == var2.cqV
               && this.cqU == var2.cqU
               && this.cqY == var2.cqY
               && this.cqX == var2.cqX
               && this.cqT == var2.cqT
               && this.cqS == var2.cqS;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.cqS;
      var1 = 31 * var1 + this.cqT;
      var1 = 31 * var1 + this.cqU;
      var1 = 31 * var1 + this.cqV;
      var1 = 31 * var1 + this.cqW;
      var1 = 31 * var1 + (this.cqX ? 1 : 0);
      return 31 * var1 + (this.cqY ? 1 : 0);
   }

   public boolean SC() {
      return this.cqY;
   }

   public static a w(JsonObject var0) {
      if (var0 == null) {
         return new a();
      } else {
         int var1 = 32774;
         int var2 = 1;
         int var3 = 0;
         int var4 = 1;
         int var5 = 0;
         boolean var6 = true;
         boolean var7 = false;
         if (bn.h(var0, "func")) {
            var1 = dK(var0.get("func").getAsString());
            if (var1 != 32774) {
               var6 = false;
            }
         }

         if (bn.h(var0, "srcrgb")) {
            var2 = dL(var0.get("srcrgb").getAsString());
            if (var2 != 1) {
               var6 = false;
            }
         }

         if (bn.h(var0, "dstrgb")) {
            var3 = dL(var0.get("dstrgb").getAsString());
            if (var3 != 0) {
               var6 = false;
            }
         }

         if (bn.h(var0, "srcalpha")) {
            var4 = dL(var0.get("srcalpha").getAsString());
            if (var4 != 1) {
               var6 = false;
            }

            var7 = true;
         }

         if (bn.h(var0, "dstalpha")) {
            var5 = dL(var0.get("dstalpha").getAsString());
            if (var5 != 0) {
               var6 = false;
            }

            var7 = true;
         }

         return var6 ? new a() : (var7 ? new a(var2, var3, var4, var5, var1) : new a(var2, var3, var1));
      }
   }

   private static int dK(String var0) {
      String var1 = var0.trim().toLowerCase();
      return var1.equals("add")
         ? 32774
         : (
            var1.equals("subtract")
               ? 32778
               : (
                  var1.equals("reversesubtract")
                     ? 32779
                     : (var1.equals("reverse_subtract") ? 32779 : (var1.equals("min") ? 32775 : (var1.equals("max") ? 32776 : 32774)))
               )
         );
   }

   private static int dL(String var0) {
      String var1 = var0.trim().toLowerCase();
      var1 = var1.replaceAll("_", "");
      var1 = var1.replaceAll("one", "1");
      var1 = var1.replaceAll("zero", "0");
      var1 = var1.replaceAll("minus", "-");
      return var1.equals("0")
         ? 0
         : (
            var1.equals("1")
               ? 1
               : (
                  var1.equals("srccolor")
                     ? 768
                     : (
                        var1.equals("1-srccolor")
                           ? 769
                           : (
                              var1.equals("dstcolor")
                                 ? 774
                                 : (
                                    var1.equals("1-dstcolor")
                                       ? 775
                                       : (
                                          var1.equals("srcalpha")
                                             ? 770
                                             : (var1.equals("1-srcalpha") ? 771 : (var1.equals("dstalpha") ? 772 : (var1.equals("1-dstalpha") ? 773 : -1)))
                                       )
                                 )
                           )
                     )
               )
         );
   }
}
