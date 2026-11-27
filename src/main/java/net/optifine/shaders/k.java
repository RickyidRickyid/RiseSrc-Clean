package net.optifine.shaders;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class k implements l {
   private int eyj = GL11.glGenTextures();
   private final int eyk = 15;

   public k(int var1, int var2) {
      byte[] var3 = this.bM(var1, var2);
      ByteBuffer var4 = BufferUtils.createByteBuffer(var3.length);
      var4.put(var3);
      var4.flip();
      GlStateManager.ap(this.eyj);
      GL11.glTexImage2D(3553, 0, 6407, var1, var2, 0, 6407, 5121, var4);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10241, 9729);
      GlStateManager.ap(0);
   }

   public int axq() {
      return this.eyj;
   }

   @Override
   public void aFe() {
      GlStateManager.cO(this.eyj);
      this.eyj = 0;
   }

   private int jM(int var1) {
      var1 ^= var1 << 13;
      var1 ^= var1 >> 17;
      return var1 ^ var1 << 5;
   }

   private byte al(int var1, int var2, int var3) {
      int var4 = (this.jM(var1) + this.jM(var2 * 19)) * this.jM(var3 * 23) - var3;
      return (byte)(this.jM(var4) % 128);
   }

   private byte[] bM(int var1, int var2) {
      byte[] var3 = new byte[var1 * var2 * 3];
      int var4 = 0;

      for (int var5 = 0; var5 < var2; var5++) {
         for (int var6 = 0; var6 < var1; var6++) {
            for (int var7 = 1; var7 < 4; var7++) {
               var3[var4++] = this.al(var6, var5, var7);
            }
         }
      }

      return var3;
   }

   @Override
   public int aFd() {
      return this.eyj;
   }

   @Override
   public int aFb() {
      return 15;
   }

   @Override
   public int aFf() {
      return 3553;
   }
}
