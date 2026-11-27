package net.optifine.shaders.uniform;

import java.nio.FloatBuffer;
import org.lwjgl.opengl.ARBShaderObjects;

public class o extends n {
   private boolean eNU;
   private FloatBuffer eNV;

   public o(String var1) {
      super(var1);
   }

   public void a(boolean var1, FloatBuffer var2) {
      this.eNU = var1;
      this.eNV = var2;
      int var3 = this.aJA();
      if (var3 >= 0) {
         ARBShaderObjects.glUniformMatrix4ARB(var3, var1, var2);
         this.aJC();
      }
   }

   public float bV(int var1, int var2) {
      if (this.eNV == null) {
         return 0.0F;
      } else {
         int var3 = this.eNU ? var2 * 4 + var1 : var1 * 4 + var2;
         return this.eNV.get(var3);
      }
   }

   @Override
   protected void kq(int var1) {
   }

   @Override
   protected void aIk() {
      this.eNV = null;
   }
}
