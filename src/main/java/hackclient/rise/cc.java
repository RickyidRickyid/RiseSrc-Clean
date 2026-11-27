package hackclient.rise;

import java.util.Map;
import java.util.function.BiFunction;
import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.aa;
import net.minecraft.network.play.server.w;
import net.minecraft.network.play.server.x;
import net.minecraft.network.play.server.y;
import net.minecraft.network.play.server.z;

public enum cc {
   gM(net.minecraft.network.play.server.q.class, (var0, var1) -> {
      net.minecraft.network.play.server.q var2 = (net.minecraft.network.play.server.q)var0;
      int var3 = var2.getEntityID();
      double var4 = (double)var2.xf() / 32.0;
      double var6 = (double)var2.xg() / 32.0;
      double var8 = (double)var2.xj() / 32.0;
      float var10 = (float)(var2.ahj() * 360) / 256.0F;
      float var11 = (float)(var2.ahk() * 360) / 256.0F;
      cd var12 = new cd(var4, var6, var8, var10, var11);
      var1.put(var3, var12);
      return var1;
   }),
   gN(z.class, (var0, var1) -> {
      z var2 = (z)var0;
      int var3 = var2.getEntityId();
      double var4 = (double)var2.xf() / 32.0;
      double var6 = (double)var2.xg() / 32.0;
      double var8 = (double)var2.xj() / 32.0;
      float var10 = (float)(var2.ahj() * 360) / 256.0F;
      float var11 = (float)(var2.ahk() * 360) / 256.0F;
      cd var12 = new cd(var4, var6, var8, var10, var11);
      var1.put(var3, var12);
      return var1;
   }),
   gO(w.class, (var0, var1) -> {
      w var2 = (w)var0;
      int var3 = var2.cuU;
      cd var4 = var1.get(var3);
      if (var4 != null) {
         double var5 = var4.gW + (double)var2.ahD() / 32.0;
         double var7 = var4.gX + (double)var2.ahE() / 32.0;
         double var9 = var4.gY + (double)var2.ahF() / 32.0;
         float var11 = var4.gZ;
         float var12 = var4.ha;
         cd var13 = new cd(var5, var7, var9, var11, var12);
         var1.put(var3, var13);
         return var1;
      } else {
         return null;
      }
   }),
   gP(y.class, (var0, var1) -> {
      y var2 = (y)var0;
      int var3 = var2.getEntityId();
      double var4 = (double)var2.ahD() / 32.0;
      double var6 = (double)var2.ahE() / 32.0;
      double var8 = (double)var2.ahF() / 32.0;
      float var10 = (float)(var2.ahj() * 360) / 256.0F;
      float var11 = (float)(var2.ahk() * 360) / 256.0F;
      cd var12 = var1.get(var3);
      if (var12 != null) {
         double var13 = var12.gW + var4;
         double var15 = var12.gX + var6;
         double var17 = var12.gY + var8;
         cd var19 = new cd(var13, var15, var17, var10, var11);
         var1.put(var3, var19);
         return var1;
      } else {
         return null;
      }
   }),
   gQ(x.class, (var0, var1) -> {
      x var2 = (x)var0;
      int var3 = var2.getEntityId();
      float var4 = (float)(var2.ahj() * 360) / 256.0F;
      float var5 = (float)(var2.ahk() * 360) / 256.0F;
      cd var6 = var1.get(var3);
      if (var6 != null) {
         cd var7 = new cd(var6.gW, var6.gX, var6.gY, var4, var5);
         var1.put(var3, var7);
         return var1;
      } else {
         return null;
      }
   }),
   gR(net.minecraft.network.play.server.u.class, (var0, var1) -> {
      net.minecraft.network.play.server.u var2 = (net.minecraft.network.play.server.u)var0;
      int[] var3 = var2.ahC();

      for (int var7 : var3) {
         var1.remove(var7);
      }

      return var1;
   }),
   gS(aa.class, (var0, var1) -> {
      aa var2 = (aa)var0;
      int var3 = var2.getEntityId();
      float var4 = (float)(var2.ahj() * 360) / 256.0F;
      cd var5 = var1.get(var3);
      if (var5 != null) {
         cd var6 = new cd(var5.gW, var5.gX, var5.gY, var4, var5.ha);
         var1.put(var3, var6);
         return var1;
      } else {
         return null;
      }
   });

   private final Class<? extends Packet<?>> gT;
   private final BiFunction<Packet<?>, Map<Integer, cd>, Map<Integer, cd>> gU;
   private static final cc[] gV = cf();

   private cc(Class<? extends Packet<?>> var3, BiFunction<Packet<?>, Map<Integer, cd>, Map<Integer, cd>> var4) {
      this.gT = var3;
      this.gU = var4;
   }

   public Map<Integer, cd> a(Packet<?> var1, Map<Integer, cd> var2) {
      return this.gU.apply(var1, var2);
   }

   @Generated
   public Class<? extends Packet<?>> ce() {
      return this.gT;
   }

   private static cc[] cf() {
      return new cc[]{gM, gN, gO, gP, gQ, gR, gS};
   }
}
