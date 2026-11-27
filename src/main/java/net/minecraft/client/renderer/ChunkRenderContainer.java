package net.minecraft.client.renderer;

import com.google.common.collect.Lists;
import java.util.BitSet;
import java.util.List;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.optifine.bi;

public abstract class ChunkRenderContainer {
   private double bMa;
   private double bMb;
   private double bMc;
   protected List<RenderChunk> bMd = Lists.newArrayListWithCapacity(17424);
   protected boolean OA;
   private BitSet bMe;
   private final BitSet bMf = new BitSet();

   public void C(double var1, double var3, double var5) {
      this.OA = true;
      this.bMd.clear();
      this.bMa = var1;
      this.bMb = var3;
      this.bMc = var5;
      if (bi.bd()) {
         if (this.bMe != null) {
            bi.a(this.bMe);
         } else {
            this.bMe = this.bMf;
         }

         this.bMe.clear();
      } else if (this.bMe != null) {
         bi.a(this.bMe);
         this.bMe = null;
      }
   }

   public void a(RenderChunk var1) {
      b var2 = var1.yY();
      GlStateManager.j((float)((double)var2.xf() - this.bMa), (float)((double)var2.xg() - this.bMb), (float)((double)var2.xj() - this.bMc));
   }

   public void a(RenderChunk var1, av var2) {
      this.bMd.add(var1);
      if (this.bMe != null) {
         BitSet var3 = var1.bVR.i(var2);
         if (var3 != null) {
            this.bMe.or(var3);
         }
      }
   }

   public abstract void a(av var1);
}
