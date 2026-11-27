package net.optifine.shaders;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class al {
   public static Iterator<RenderChunk> a(net.minecraft.client.multiplayer.j var0, double var1, Entity var3, int var4, ViewFrustum var5) {
      float var6 = ah.aHy();
      if (var6 > 0.0F && var6 < (float)((var4 - 1) * 16)) {
         int var18 = bt.bM(var6 / 16.0F) + 1;
         float var8 = var0.bU((float)var1);
         float var9 = ah.eHD * bt.dCn;
         float var10 = var8 > bt.dCl && var8 < 3.0F * bt.dCl ? var8 + bt.dCj : var8;
         float var11 = -bt.bx(var10);
         float var12 = bt.bB(var10) * bt.bB(var9);
         float var13 = -bt.bB(var10) * bt.bx(var9);
         net.minecraft.util.b var14 = new net.minecraft.util.b(bt.aI(var3.gW) >> 4, bt.aI(var3.gX) >> 4, bt.aI(var3.gY) >> 4);
         net.minecraft.util.b var15 = var14.ai((double)(-var11 * (float)var18), (double)(-var12 * (float)var18), (double)(-var13 * (float)var18));
         net.minecraft.util.b var16 = var14.ai((double)(var11 * (float)var4), (double)(var12 * (float)var4), (double)(var13 * (float)var4));
         return new q(var5, var15, var16, var18, var18);
      } else {
         List var7 = Arrays.asList(var5.bTl);
         return var7.iterator();
      }
   }
}
