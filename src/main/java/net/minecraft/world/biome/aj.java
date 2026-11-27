package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.util.cl;
import net.minecraft.world.World;
import net.minecraft.world.ap;

public class aj {
   private net.minecraft.world.gen.layer.a dLz;
   private net.minecraft.world.gen.layer.a dLA;
   private final a dLB = new a(this);
   private final List<j> dLC;
   private String dLD = "";

   protected aj() {
      this.dLC = Lists.newArrayList();
      this.dLC.add(j.dJz);
      this.dLC.add(j.dJw);
      this.dLC.add(j.dJA);
      this.dLC.add(j.dJO);
      this.dLC.add(j.dJN);
      this.dLC.add(j.dJQ);
      this.dLC.add(j.dJR);
   }

   public aj(long var1, ap var3, String var4) {
      this();
      this.dLD = var4;
      net.minecraft.world.gen.layer.a[] var5 = net.minecraft.world.gen.layer.a.a(var1, var3, var4);
      this.dLz = var5[0];
      this.dLA = var5[1];
   }

   public aj(World var1) {
      this(var1.awp(), var1.awt().axo(), var1.awt().aAy());
   }

   public List<j> axV() {
      return this.dLC;
   }

   public j bl(net.minecraft.util.b var1) {
      return this.b(var1, null);
   }

   public j b(net.minecraft.util.b var1, j var2) {
      return this.dLB.a(var1.xf(), var1.xj(), var2);
   }

   public float[] a(float[] var1, int var2, int var3, int var4, int var5) {
      net.minecraft.world.gen.layer.x.azn();
      if (var1 == null || var1.length < var4 * var5) {
         var1 = new float[var4 * var5];
      }

      int[] var6 = this.dLA.B(var2, var3, var4, var5);

      for (int var7 = 0; var7 < var4 * var5; var7++) {
         try {
            float var8 = (float)j.a(var6[var7], j.dKj).axM() / 65536.0F;
            if (var8 > 1.0F) {
               var8 = 1.0F;
            }

            var1[var7] = var8;
         } catch (Throwable var11) {
            net.minecraft.crash.a var9 = net.minecraft.crash.a.a(var11, "Invalid Biome id");
            net.minecraft.crash.i var10 = var9.eb("DownfallBlock");
            var10.b("biome id", var7);
            var10.b("downfalls[] size", var1.length);
            var10.b("x", var2);
            var10.b("z", var3);
            var10.b("w", var4);
            var10.b("h", var5);
            throw new cl(var9);
         }
      }

      return var1;
   }

   public float g(float var1, int var2) {
      return var1;
   }

   public j[] a(j[] var1, int var2, int var3, int var4, int var5) {
      net.minecraft.world.gen.layer.x.azn();
      if (var1 == null || var1.length < var4 * var5) {
         var1 = new j[var4 * var5];
      }

      int[] var6 = this.dLz.B(var2, var3, var4, var5);

      try {
         for (int var7 = 0; var7 < var4 * var5; var7++) {
            var1[var7] = j.a(var6[var7], j.dKj);
         }

         return var1;
      } catch (Throwable var10) {
         net.minecraft.crash.a var8 = net.minecraft.crash.a.a(var10, "Invalid Biome id");
         net.minecraft.crash.i var9 = var8.eb("RawBiomeBlock");
         var9.b("biomes[] size", var1.length);
         var9.b("x", var2);
         var9.b("z", var3);
         var9.b("w", var4);
         var9.b("h", var5);
         throw new cl(var8);
      }
   }

   public j[] b(j[] var1, int var2, int var3, int var4, int var5) {
      return this.a(var1, var2, var3, var4, var5, true);
   }

   public j[] a(j[] var1, int var2, int var3, int var4, int var5, boolean var6) {
      net.minecraft.world.gen.layer.x.azn();
      if (var1 == null || var1.length < var4 * var5) {
         var1 = new j[var4 * var5];
      }

      if (var6 && var4 == 16 && var5 == 16 && (var2 & 15) == 0 && (var3 & 15) == 0) {
         j[] var9 = this.dLB.aT(var2, var3);
         System.arraycopy(var9, 0, var1, 0, var4 * var5);
         return var1;
      } else {
         int[] var7 = this.dLA.B(var2, var3, var4, var5);

         for (int var8 = 0; var8 < var4 * var5; var8++) {
            var1[var8] = j.a(var7[var8], j.dKj);
         }

         return var1;
      }
   }

   public boolean a(int var1, int var2, int var3, List<j> var4) {
      net.minecraft.world.gen.layer.x.azn();
      int var5 = var1 - var3 >> 2;
      int var6 = var2 - var3 >> 2;
      int var7 = var1 + var3 >> 2;
      int var8 = var2 + var3 >> 2;
      int var9 = var7 - var5 + 1;
      int var10 = var8 - var6 + 1;
      int[] var11 = this.dLz.B(var5, var6, var9, var10);

      try {
         for (int var12 = 0; var12 < var9 * var10; var12++) {
            j var16 = j.io(var11[var12]);
            if (!var4.contains(var16)) {
               return false;
            }
         }

         return true;
      } catch (Throwable var15) {
         net.minecraft.crash.a var13 = net.minecraft.crash.a.a(var15, "Invalid Biome id");
         net.minecraft.crash.i var14 = var13.eb("Layer");
         var14.b("Layer", this.dLz.toString());
         var14.b("x", var1);
         var14.b("z", var2);
         var14.b("radius", var3);
         var14.b("allowed", var4);
         throw new cl(var13);
      }
   }

   public net.minecraft.util.b a(int var1, int var2, int var3, List<j> var4, Random var5) {
      net.minecraft.world.gen.layer.x.azn();
      int var6 = var1 - var3 >> 2;
      int var7 = var2 - var3 >> 2;
      int var8 = var1 + var3 >> 2;
      int var9 = var2 + var3 >> 2;
      int var10 = var8 - var6 + 1;
      int var11 = var9 - var7 + 1;
      int[] var12 = this.dLz.B(var6, var7, var10, var11);
      net.minecraft.util.b var13 = null;
      int var14 = 0;

      for (int var15 = 0; var15 < var10 * var11; var15++) {
         int var16 = var6 + var15 % var10 << 2;
         int var17 = var7 + var15 / var10 << 2;
         j var18 = j.io(var12[var15]);
         if (var4.contains(var18) && (var13 == null || var5.nextInt(var14 + 1) == 0)) {
            var13 = new net.minecraft.util.b(var16, 0, var17);
            var14++;
         }
      }

      return var13;
   }

   public void sM() {
      this.dLB.sM();
   }
}
