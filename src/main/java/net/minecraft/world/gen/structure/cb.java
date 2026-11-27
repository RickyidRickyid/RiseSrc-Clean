package net.minecraft.world.gen.structure;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import net.minecraft.world.World;

public abstract class cb {
   protected LinkedList<y> dVg = new LinkedList<>();
   protected w dTY;
   private int dVh;
   private int dVi;

   public cb() {
   }

   public cb(int var1, int var2) {
      this.dVh = var1;
      this.dVi = var2;
   }

   public w azD() {
      return this.dTY;
   }

   public LinkedList<y> azO() {
      return this.dVg;
   }

   public void b(World var1, Random var2, w var3) {
      Iterator var4 = this.dVg.iterator();

      while (var4.hasNext()) {
         y var5 = (y)var4.next();
         if (var5.azD().b(var3) && !var5.a(var1, var2, var3)) {
            var4.remove();
         }
      }
   }

   protected void Vv() {
      this.dTY = w.azv();

      for (y var2 : this.dVg) {
         this.dTY.c(var2.azD());
      }
   }

   public net.minecraft.nbt.n br(int var1, int var2) {
      net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
      var3.R("id", t.a(this));
      var3.B("ChunkX", var1);
      var3.B("ChunkZ", var2);
      var3.b("BB", this.dTY.azB());
      net.minecraft.nbt.v var4 = new net.minecraft.nbt.v();

      for (y var6 : this.dVg) {
         var4.a(var6.azC());
      }

      var3.b("Children", var4);
      this.b(var3);
      return var3;
   }

   public void b(net.minecraft.nbt.n var1) {
   }

   public void c(World var1, net.minecraft.nbt.n var2) {
      this.dVh = var2.eJ("ChunkX");
      this.dVi = var2.eJ("ChunkZ");
      if (var2.eG("BB")) {
         this.dTY = new w(var2.eP("BB"));
      }

      net.minecraft.nbt.v var3 = var2.D("Children", 10);

      for (int var4 = 0; var4 < var3.afE(); var4++) {
         this.dVg.add(t.c(var3.gi(var4), var1));
      }

      this.a(var2);
   }

   public void a(net.minecraft.nbt.n var1) {
   }

   protected void a(World var1, Random var2, int var3) {
      int var4 = var1.awn() - var3;
      int var5 = this.dTY.azy() + 1;
      if (var5 < var4) {
         var5 += var2.nextInt(var4 - var5);
      }

      int var6 = var5 - this.dTY.dTV;
      this.dTY.ad(0, var6, 0);

      for (y var8 : this.dVg) {
         var8.ae(0, var6, 0);
      }
   }

   protected void b(World var1, Random var2, int var3, int var4) {
      int var5 = var4 - var3 + 1 - this.dTY.azy();
      int var6 = 1;
      if (var5 > 1) {
         var6 = var3 + var2.nextInt(var5);
      } else {
         var6 = var3;
      }

      int var7 = var6 - this.dTY.dTS;
      this.dTY.ad(0, var7, 0);

      for (y var9 : this.dVg) {
         var9.ae(0, var7, 0);
      }
   }

   public boolean azu() {
      return true;
   }

   public boolean b(net.minecraft.world.b var1) {
      return true;
   }

   public void c(net.minecraft.world.b var1) {
   }

   public int azP() {
      return this.dVh;
   }

   public int azQ() {
      return this.dVi;
   }
}
