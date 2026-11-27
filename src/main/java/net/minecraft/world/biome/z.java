package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.Random;
import net.minecraft.world.World;

public class z extends j {
   protected j dLn;

   public z(int var1, j var2) {
      super(var1);
      this.dLn = var2;
      this.s(var2.lr, true);
      this.dKn = var2.dKn + " M";
      this.dKp = var2.dKp;
      this.dKq = var2.dKq;
      this.dKr = var2.dKr;
      this.dKs = var2.dKs;
      this.dKt = var2.dKt;
      this.dKu = var2.dKu;
      this.dKv = var2.dKv;
      this.dKw = var2.dKw;
      this.dKC = var2.dKC;
      this.dKD = var2.dKD;
      this.dKz = Lists.newArrayList(var2.dKz);
      this.dKy = Lists.newArrayList(var2.dKy);
      this.dKB = Lists.newArrayList(var2.dKB);
      this.dKA = Lists.newArrayList(var2.dKA);
      this.dKu = var2.dKu;
      this.dKv = var2.dKv;
      this.dKs = var2.dKs + 0.1F;
      this.dKt = var2.dKt + 0.2F;
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      this.dLn.dKx.a(var1, var2, this, var3);
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      this.dLn.a(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public float axL() {
      return this.dLn.axL();
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return this.dLn.j(var1);
   }

   @Override
   public int bk(net.minecraft.util.b var1) {
      return this.dLn.bk(var1);
   }

   @Override
   public int bj(net.minecraft.util.b var1) {
      return this.dLn.bj(var1);
   }

   @Override
   public Class<? extends j> axQ() {
      return this.dLn.axQ();
   }

   @Override
   public boolean b(j var1) {
      return this.dLn.b(var1);
   }

   @Override
   public n axR() {
      return this.dLn.axR();
   }
}
