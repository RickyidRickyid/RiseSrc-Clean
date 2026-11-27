package net.minecraft.client.resources.model;

import com.google.common.base.Optional;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.bt;
import net.minecraftforge.client.model.a;
import net.minecraftforge.client.model.b;
import net.minecraftforge.client.model.d;
import net.minecraftforge.client.model.e;
import net.optifine.reflect.g;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public enum ModelRotation implements b, d {
   ciQ(0, 0),
   ciR(0, 90),
   ciS(0, 180),
   ciT(0, 270),
   ciU(90, 0),
   ciV(90, 90),
   ciW(90, 180),
   ciX(90, 270),
   ciY(180, 0),
   ciZ(180, 90),
   cja(180, 180),
   cjb(180, 270),
   cjc(270, 0),
   cjd(270, 90),
   cje(270, 180),
   cjf(270, 270);

   private static final Map<Integer, ModelRotation> cjg = Maps.newHashMap();
   private final int cjh;
   private final Matrix4f cji;
   private final int cjj;
   private final int cjk;

   private static int ah(int var0, int var1) {
      return var0 * 360 + var1;
   }

   private ModelRotation(int var3, int var4) {
      this.cjh = ah(var3, var4);
      this.cji = new Matrix4f();
      Matrix4f var5 = new Matrix4f();
      var5.setIdentity();
      Matrix4f.rotate((float)(-var3) * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), var5, var5);
      this.cjj = bt.hN(var3 / 90);
      Matrix4f var6 = new Matrix4f();
      var6.setIdentity();
      Matrix4f.rotate((float)(-var4) * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), var6, var6);
      this.cjk = bt.hN(var4 / 90);
      Matrix4f.mul(var6, var5, this.cji);
   }

   public Matrix4f Ro() {
      return this.cji;
   }

   public ao q(ao var1) {
      ao var2 = var1;

      for (int var3 = 0; var3 < this.cjj; var3++) {
         var2 = var2.c(ap.dzX);
      }

      if (var2.atx() != ap.dzY) {
         for (int var4 = 0; var4 < this.cjk; var4++) {
            var2 = var2.c(ap.dzY);
         }
      }

      return var2;
   }

   public int b(ao var1, int var2) {
      int var3 = var2;
      if (var1.atx() == ap.dzX) {
         var3 = (var2 + this.cjj) % 4;
      }

      ao var4 = var1;

      for (int var5 = 0; var5 < this.cjj; var5++) {
         var4 = var4.c(ap.dzX);
      }

      if (var4.atx() == ap.dzY) {
         var3 = (var3 + this.cjk) % 4;
      }

      return var3;
   }

   public static ModelRotation ai(int var0, int var1) {
      return cjg.get(ah(bt.aI(var0, 360), bt.aI(var1, 360)));
   }

   @Override
   public Optional<e> a(Optional<? extends a> var1) {
      return (Optional<e>)g.g(g.esk, this.Rp(), var1);
   }

   @Override
   public javax.vecmath.Matrix4f Rp() {
      return g.est.aEm() ? (javax.vecmath.Matrix4f)g.g(g.est, this) : new javax.vecmath.Matrix4f();
   }

   @Override
   public ao r(ao var1) {
      return this.q(var1);
   }

   @Override
   public int c(ao var1, int var2) {
      return this.b(var1, var2);
   }

   static {
      for (ModelRotation var3 : values()) {
         cjg.put(var3.cjh, var3);
      }
   }
}
