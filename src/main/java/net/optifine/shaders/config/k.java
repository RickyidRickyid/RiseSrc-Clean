package net.optifine.shaders.config;

import net.optifine.util.aj;
import org.lwjgl.util.vector.Vector4f;

public class k {
   private final int eJU;
   private final String eJV;
   private final String eJW;
   private final String eJX;
   public static final int eJY = 1;
   public static final int eJZ = 2;
   public static final int eKa = 3;
   public static final int eKb = 4;
   public static final int eKc = 5;
   public static final int eKd = 6;
   public static final int eKe = 7;
   public static final int eKf = 8;

   public k(int var1, String var2, String var3, String var4) {
      this.eJU = var1;
      this.eJV = var2;
      this.eJW = var3;
      this.eJX = var4;
   }

   public int ahs() {
      return this.eJU;
   }

   public String getName() {
      return this.eJV;
   }

   public String Tz() {
      return this.eJW;
   }

   public boolean aIv() {
      return this.eJU == 1;
   }

   public boolean jh(String var1) {
      return this.aIv() && var1.equals(this.eJV);
   }

   public boolean aIw() {
      return this.eJU == 2;
   }

   public boolean ji(String var1) {
      return this.aIw() && var1.equals(this.eJV);
   }

   public boolean aIx() {
      return this.eJU == 6;
   }

   public boolean aIy() {
      return this.eJU == 3;
   }

   public boolean aIz() {
      return this.eJU == 4;
   }

   public boolean aIA() {
      return this.eJU == 5;
   }

   public boolean aIB() {
      return this.eJU == 7;
   }

   public boolean aIC() {
      return this.eJU == 8;
   }

   public boolean jj(String var1) {
      return this.aIx() && var1.equals(this.eJV);
   }

   public boolean am(String var1, String var2) {
      return this.jj(var1) && var2.equals(this.eJW);
   }

   public boolean jk(String var1) {
      return this.aIy() && var1.equals(this.eJV);
   }

   public boolean jl(String var1) {
      return this.aIy() && this.eJV.endsWith(var1);
   }

   public boolean jm(String var1) {
      return this.aIz() && var1.equals(this.eJV);
   }

   public boolean jn(String var1) {
      return this.aIA() && var1.equals(this.eJV);
   }

   public boolean jo(String var1) {
      return this.aIB() && var1.equals(this.eJV);
   }

   public boolean jp(String var1) {
      return this.aIA() && this.eJV.endsWith(var1);
   }

   public boolean r(String var1, boolean var2) {
      return this.jp(var1) && this.aIG() == var2;
   }

   public boolean an(String var1, String var2) {
      return this.jn(var1) || this.jn(var2);
   }

   public boolean g(String var1, String var2, String var3) {
      return this.jn(var1) || this.jn(var2) || this.jn(var3);
   }

   public boolean s(String var1, boolean var2) {
      return this.jn(var1) && this.aIG() == var2;
   }

   public boolean b(String var1, String var2, boolean var3) {
      return this.an(var1, var2) && this.aIG() == var3;
   }

   public boolean a(String var1, String var2, String var3, boolean var4) {
      return this.g(var1, var2, var3) && this.aIG() == var4;
   }

   public boolean jq(String var1) {
      return this.aIC() && this.eJV.endsWith(var1);
   }

   public int aID() {
      try {
         return Integer.parseInt(this.eJW);
      } catch (NumberFormatException var2) {
         throw new NumberFormatException("Invalid integer: " + this.eJW + ", line: " + this.eJX);
      }
   }

   public float aIE() {
      try {
         return Float.parseFloat(this.eJW);
      } catch (NumberFormatException var2) {
         throw new NumberFormatException("Invalid float: " + this.eJW + ", line: " + this.eJX);
      }
   }

   public Vector4f aIF() {
      if (this.eJW == null) {
         return null;
      } else {
         String var1 = this.eJW.trim();
         var1 = aj.ax(var1, "vec4");
         var1 = aj.aB(var1, " ()");
         String[] var2 = net.minecraft.src.a.V(var1, ", ");
         if (var2.length != 4) {
            return null;
         } else {
            float[] var3 = new float[4];

            for (int var4 = 0; var4 < var2.length; var4++) {
               String var5 = var2[var4];
               var5 = aj.e(var5, new String[]{"F", "f"});
               float var6 = net.minecraft.src.a.b(var5, Float.MAX_VALUE);
               if (var6 == Float.MAX_VALUE) {
                  return null;
               }

               var3[var4] = var6;
            }

            return new Vector4f(var3[0], var3[1], var3[2], var3[3]);
         }
      }
   }

   public boolean aIG() {
      String var1 = this.eJW.toLowerCase();
      if (!var1.equals("true") && !var1.equals("false")) {
         throw new RuntimeException("Invalid boolean: " + this.eJW + ", line: " + this.eJX);
      } else {
         return Boolean.valueOf(this.eJW);
      }
   }
}
