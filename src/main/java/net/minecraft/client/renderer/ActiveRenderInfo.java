package net.minecraft.client.renderer;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public class ActiveRenderInfo {
   public static final IntBuffer bKJ = GLAllocation.cF(16);
   public static final FloatBuffer bKK = GLAllocation.cG(16);
   public static final FloatBuffer bKL = GLAllocation.cG(16);
   public static final FloatBuffer bKM = GLAllocation.cG(3);
   private static Vec3 LA = new Vec3(0.0, 0.0, 0.0);
   private static float bKN;
   private static float bKO;
   private static float bKP;
   private static float bKQ;
   private static float bKR;

   public static void a(EntityPlayer var0, boolean var1) {
      GlStateManager.a(2982, bKK);
      GlStateManager.a(2983, bKL);
      GL11.glGetInteger(2978, bKJ);
      float var2 = (float)((bKJ.get(0) + bKJ.get(2)) / 2);
      float var3 = (float)((bKJ.get(1) + bKJ.get(3)) / 2);
      GLU.gluUnProject(var2, var3, 0.0F, bKK, bKL, bKJ, bKM);
      LA = new Vec3((double)bKM.get(0), (double)bKM.get(1), (double)bKM.get(2));
      int var4 = var1 ? 1 : 0;
      float var5 = var0.po;
      float var6 = var0.pn;
      bKN = bt.bB(var6 * (float) Math.PI / 180.0F) * (float)(1 - var4 * 2);
      bKP = bt.bx(var6 * (float) Math.PI / 180.0F) * (float)(1 - var4 * 2);
      bKQ = -bKP * bt.bx(var5 * (float) Math.PI / 180.0F) * (float)(1 - var4 * 2);
      bKR = bKN * bt.bx(var5 * (float) Math.PI / 180.0F) * (float)(1 - var4 * 2);
      bKO = bt.bB(var5 * (float) Math.PI / 180.0F);
   }

   public static Vec3 a(Entity var0, double var1) {
      double var3 = var0.aTq + (var0.gW - var0.aTq) * var1;
      double var5 = var0.aTr + (var0.gX - var0.aTr) * var1;
      double var7 = var0.aTs + (var0.gY - var0.aTs) * var1;
      double var9 = var3 + LA.dDW;
      double var11 = var5 + LA.dDX;
      double var13 = var7 + LA.dDY;
      return new Vec3(var9, var11, var13);
   }

   public static Block a(World var0, Entity var1, float var2) {
      Vec3 var3 = a(var1, (double)var2);
      b var4 = new b(var3);
      IBlockState var5 = var0.L(var4);
      Block var6 = var5.dg();
      if (var6.xO().Ah()) {
         float var7 = 0.0F;
         if (var5.dg() instanceof BlockLiquid) {
            var7 = BlockLiquid.bb(var5.b(BlockLiquid.bat)) - 0.11111111F;
         }

         float var8 = (float)(var4.xg() + 1) - var7;
         if (var3.dDX >= (double)var8) {
            var6 = var0.L(var4.arJ()).dg();
         }
      }

      return var6;
   }

   public static Vec3 mM() {
      return LA;
   }

   public static float Jv() {
      return bKN;
   }

   public static float Jw() {
      return bKO;
   }

   public static float Jx() {
      return bKP;
   }

   public static float Jy() {
      return bKQ;
   }

   public static float Jz() {
      return bKR;
   }
}
