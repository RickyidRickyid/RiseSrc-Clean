package hackclient.rise;

import java.awt.Color;
import java.util.Iterator;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class cr extends cm implements aeh {
   private static int[] _obf_11;
   private static int Oo0o00000O00;
   private static boolean oO00O0OO0ooO;

   public cr(cn var1) {
      super(var1);
   }

   private static void o0Oo000O0oO() {
      _obf_11 = new int[15];
      _obf_11[5] = -1455319497;
      _obf_11[0] = 17;
      _obf_11[9] = -1;
      _obf_11[8] = -1030792151;
      _obf_11[2] = 21;
      _obf_11[1] = 39;
      _obf_11[11] = -132;
      _obf_11[14] = 3;
      _obf_11[6] = -812561381;
      _obf_11[4] = 3872;
      _obf_11[13] = 29;
      _obf_11[10] = 1736263375;
      _obf_11[12] = 117;
      _obf_11[7] = 37;
      _obf_11[3] = -1;
   }

   public void cu() {
      Object[] var20 = new Object[19];
      long[] var21 = new long[19];
      long var22 = (long)Float.floatToRawIntBits(aHu.bka.caw);
      var21[17] = var22;
      var20[5] = bv.bR().iterator();

      while (((Iterator)var20[5]).hasNext()) {
         var20[2] = (Entity)((Iterator)var20[5]).next();
         var20[10] = aHu.Cr().P((Entity)var20[2]);
         if (aHu.Cr() != null && (Entity)var20[2] instanceof EntityPlayer && (Render)var20[10] != null && RenderUtil.y((Entity)var20[2])) {
            var20[15] = ((EntityPlayer)((Entity)var20[2])).cxN > 0 ? Color.RED : this.a((EntityPlayer)((Entity)var20[2]));
            if (((Color)var20[15]).getAlpha() > 0) {
               var22 = Double.doubleToRawLongBits(
                  ((Entity)var20[2]).aTq + (((Entity)var20[2]).gW - ((Entity)var20[2]).aTq) * (double)Float.intBitsToFloat((int)var21[17])
               );
               var21[6] = var22;
               var22 = Double.doubleToRawLongBits(
                  ((Entity)var20[2]).aTr + (((Entity)var20[2]).gX - ((Entity)var20[2]).aTr) * (double)Float.intBitsToFloat((int)var21[17])
               );
               var21[7] = var22;
               var22 = Double.doubleToRawLongBits(
                  ((Entity)var20[2]).aTs + (((Entity)var20[2]).gY - ((Entity)var20[2]).aTs) * (double)Float.intBitsToFloat((int)var21[17])
               );
               var21[4] = var22;
               var22 = (long)Float.floatToRawIntBits(
                  ((Entity)var20[2]).cvh + (((Entity)var20[2]).pn - ((Entity)var20[2]).cvh) * Float.intBitsToFloat((int)var21[17])
               );
               var21[1] = var22;
               byte var10000 = (byte)(((Entity)var20[2]).isInvisible() ? 1 : 0);
               var22 = 6936930871698439604L;
               var21[12] = var22;
               var22 = var21[12] ^ ((long)var10000 << 32 ^ var21[12]) & -4294967296L;
               var21[12] = var22;
               ((Entity)var20[2]).al(false);
               RendererLivingEntity.f((Color)var20[15]);
               Render var30 = (Render)var20[10];
               EntityPlayer var10001 = (EntityPlayer)((Entity)var20[2]);
               double var10002 = Double.longBitsToDouble(var21[6]);
               aHu.Cr();
               var10002 -= RenderManager.bYY;
               double var10003 = Double.longBitsToDouble(var21[7]);
               aHu.Cr();
               var10003 -= RenderManager.bYZ;
               double var10004 = Double.longBitsToDouble(var21[4]);
               aHu.Cr();
               var30.a(var10001, var10002, var10003, var10004 - RenderManager.bZa, Float.intBitsToFloat((int)var21[1]), Float.intBitsToFloat((int)var21[17]));
               RendererLivingEntity.Op();
               ((Entity)var20[2]).al(((int)(var21[12] >>> 32)) != 0);
            }
         }
      }

      RenderHelper.LR();
      aHu.bkr.JV();
   }

   static {
      o0Oo000O0oO();
   }

   @Override
   public void cp() {
      this.b(gh.kV).c(this::cu);
   }
}
