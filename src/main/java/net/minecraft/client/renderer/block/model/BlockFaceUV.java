package net.minecraft.client.renderer.block.model;

public class BlockFaceUV {
   public float[] bTW;
   public final int bTX;

   public BlockFaceUV(float[] var1, int var2) {
      this.bTW = var1;
      this.bTX = var2;
   }

   public float dn(int var1) {
      if (this.bTW == null) {
         throw new NullPointerException("uvs");
      } else {
         int var2 = this.dp(var1);
         return var2 != 0 && var2 != 1 ? this.bTW[2] : this.bTW[0];
      }
   }

   public float kw_do(int var1) {
      if (this.bTW == null) {
         throw new NullPointerException("uvs");
      } else {
         int var2 = this.dp(var1);
         return var2 != 0 && var2 != 3 ? this.bTW[3] : this.bTW[1];
      }
   }

   private int dp(int var1) {
      return (var1 + this.bTX / 90) % 4;
   }

   public int dq(int var1) {
      return (var1 + (4 - this.bTX / 90)) % 4;
   }

   public void b(float[] var1) {
      if (this.bTW == null) {
         this.bTW = var1;
      }
   }
}
