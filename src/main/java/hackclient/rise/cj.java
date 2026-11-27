package hackclient.rise;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import javax.vecmath.Vector4d;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.Display;
import org.lwjgl.util.glu.GLU;

public class cj extends am implements ahk {
   private static final HashMap<Entity, ck> hK = new HashMap<>();
   private static HashMap<Entity, ck> hL = new HashMap<>();
   @EventLink(
      cH = 0
   )
   public final dk<ft> hM = var1 -> aQf.execute(() -> {
         HashMap var1x = new HashMap();
         synchronized (hK) {
            for (Entry var4 : hK.entrySet()) {
               ck var5 = (ck)var4.getValue();
               var5.hN = this.f((Entity)var4.getKey());
               var1x.put((Entity)var4.getKey(), var5);
            }

            hK.clear();
         }

         hL = var1x;
      });

   public static Vector4d e(Entity var0) {
      if (var0 == null) {
         return null;
      } else {
         if (!hK.containsKey(var0)) {
            hK.put(var0, new ck());
         }

         ck var1 = hL.get(var0);
         return var1 == null ? null : var1.cm();
      }
   }

   private Vector3d a(int var1, double var2, double var4, double var6) {
      return GLU.gluProject((float)var2, (float)var4, (float)var6, ActiveRenderInfo.bKK, ActiveRenderInfo.bKL, ActiveRenderInfo.bKJ, ActiveRenderInfo.bKM)
         ? new Vector3d(
            (double)(ActiveRenderInfo.bKM.get(0) / (float)var1),
            (double)(((float)Display.getHeight() - ActiveRenderInfo.bKM.get(1)) / (float)var1),
            (double)ActiveRenderInfo.bKM.get(2)
         )
         : null;
   }

   public Vector4d f(Entity var1) {
      aHu.Cr();
      double var2 = RenderManager.bYY;
      aHu.Cr();
      double var4 = RenderManager.bYZ;
      aHu.Cr();
      double var6 = RenderManager.bZa;
      double var8 = var1.cvC + (var1.gW - var1.cvC) * (double)aHu.bka.caw - var2;
      double var10 = var1.cvD + (var1.gX - var1.cvD) * (double)aHu.bka.caw - var4;
      double var12 = var1.cvE + (var1.gY - var1.cvE) * (double)aHu.bka.caw - var6;
      double var14 = ((double)var1.width + 0.14) / 2.0;
      double var16 = (double)var1.height + (var1.isSneaking() ? -0.1 : 0.2) + 0.01;
      AxisAlignedBB var18 = new AxisAlignedBB(var8 - var14, var10, var12 - var14, var8 + var14, var10 + var16, var12 + var14);
      List var19 = Arrays.asList(
         new Vector3d(var18.dwX, var18.dwY, var18.dwZ),
         new Vector3d(var18.dwX, var18.dxb, var18.dwZ),
         new Vector3d(var18.dxa, var18.dwY, var18.dwZ),
         new Vector3d(var18.dxa, var18.dxb, var18.dwZ),
         new Vector3d(var18.dwX, var18.dwY, var18.dxc),
         new Vector3d(var18.dwX, var18.dxb, var18.dxc),
         new Vector3d(var18.dxa, var18.dwY, var18.dxc),
         new Vector3d(var18.dxa, var18.dxb, var18.dxc)
      );
      Vector4d var20 = null;

      for (Vector3d var22 : (Iterable<Vector3d>)(Object)(var19)) {
         var22 = this.a(aHu.ka.getScaleFactor(), var22.getX(), var22.getY(), var22.getZ());
         if (var22 != null && var22.getZ() >= 0.0 && var22.getZ() < 1.0) {
            if (var20 == null) {
               var20 = new Vector4d(var22.getX(), var22.getY(), var22.getZ(), 0.0);
            }

            var20 = new Vector4d(
               Math.min(var22.getX(), var20.x), Math.min(var22.getY(), var20.y), Math.max(var22.getX(), var20.z), Math.max(var22.getY(), var20.w)
            );
         }
      }

      return var20;
   }
}
