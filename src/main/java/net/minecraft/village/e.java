package net.minecraft.village;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.util.ao;
import net.minecraft.world.World;
import net.minecraft.world.ac;
import net.minecraft.world.ah;

public class e extends ah {
   private World bes;
   private final List<net.minecraft.util.b> dEG = Lists.newArrayList();
   private final List<f> dEH = Lists.newArrayList();
   private final List<c> dEI = Lists.newArrayList();
   private int qJ;

   public e(String var1) {
      super(var1);
   }

   public e(World var1) {
      super(a(var1.dGB));
      this.bes = var1;
      this.Mi();
   }

   public void o(World var1) {
      this.bes = var1;

      for (c var3 : this.dEI) {
         var3.b(var1);
      }
   }

   public void aw(net.minecraft.util.b var1) {
      if (this.dEG.size() <= 64 && !this.aA(var1)) {
         this.dEG.add(var1);
      }
   }

   public void tick() {
      this.qJ++;

      for (c var2 : this.dEI) {
         var2.hX(this.qJ);
      }

      this.avk();
      this.avm();
      this.avn();
      if (this.qJ % 400 == 0) {
         this.Mi();
      }
   }

   private void avk() {
      Iterator var1 = this.dEI.iterator();

      while (var1.hasNext()) {
         c var2 = (c)var1.next();
         if (var2.ave()) {
            var1.remove();
            this.Mi();
         }
      }
   }

   public List<c> avl() {
      return this.dEI;
   }

   public c e(net.minecraft.util.b var1, int var2) {
      c var3 = null;
      double var4 = Float.MAX_VALUE;

      for (c var7 : this.dEI) {
         double var8 = var7.auY().i(var1);
         if (var8 < var4) {
            float var10 = (float)(var2 + var7.auZ());
            if (var8 <= (double)(var10 * var10)) {
               var3 = var7;
               var4 = var8;
            }
         }
      }

      return var3;
   }

   private void avm() {
      if (!this.dEG.isEmpty()) {
         this.ax(this.dEG.remove(0));
      }
   }

   private void avn() {
      for (int var1 = 0; var1 < this.dEH.size(); var1++) {
         f var2 = this.dEH.get(var1);
         c var3 = this.e(var2.avr(), 32);
         if (var3 == null) {
            var3 = new c(this.bes);
            this.dEI.add(var3);
            this.Mi();
         }

         var3.b(var2);
      }

      this.dEH.clear();
   }

   private void ax(net.minecraft.util.b var1) {
      byte var2 = 16;
      byte var3 = 4;
      byte var4 = 16;

      for (int var5 = -16; var5 < 16; var5++) {
         for (int var6 = -4; var6 < 4; var6++) {
            for (int var7 = -16; var7 < 16; var7++) {
               net.minecraft.util.b var8 = var1.C(var5, var6, var7);
               if (this.av(var8)) {
                  f var9 = this.ay(var8);
                  if (var9 == null) {
                     this.az(var8);
                  } else {
                     var9.hZ(this.qJ);
                  }
               }
            }
         }
      }
   }

   private f ay(net.minecraft.util.b var1) {
      for (f var3 : this.dEH) {
         if (var3.avr().xf() == var1.xf() && var3.avr().xj() == var1.xj() && Math.abs(var3.avr().xg() - var1.xg()) <= 1) {
            return var3;
         }
      }

      for (c var6 : this.dEI) {
         f var4 = var6.au(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   private void az(net.minecraft.util.b var1) {
      ao var2 = BlockDoor.g(this.bes, var1);
      ao var3 = var2.ato();
      int var4 = this.a(var1, var2, 5);
      int var5 = this.a(var1, var3, var4 + 1);
      if (var4 != var5) {
         this.dEH.add(new f(var1, var4 < var5 ? var2 : var3, this.qJ));
      }
   }

   private int a(net.minecraft.util.b var1, ao var2, int var3) {
      int var4 = 0;

      for (int var5 = 1; var5 <= 5; var5++) {
         if (this.bes.aM(var1.d(var2, var5))) {
            if (++var4 >= var3) {
               return var4;
            }
         }
      }

      return var4;
   }

   private boolean aA(net.minecraft.util.b var1) {
      for (net.minecraft.util.b var3 : this.dEG) {
         if (var3.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private boolean av(net.minecraft.util.b var1) {
      Block var2 = this.bes.L(var1).dg();
      return var2 instanceof BlockDoor && var2.xO() == Material.bhP;
   }

   @Override
   public void a(n var1) {
      this.qJ = var1.eJ("Tick");
      v var2 = var1.D("Villages", 10);

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         n var4 = var2.gi(var3);
         c var5 = new c();
         var5.I(var4);
         this.dEI.add(var5);
      }
   }

   @Override
   public void b(n var1) {
      var1.B("Tick", this.qJ);
      v var2 = new v();

      for (c var4 : this.dEI) {
         n var5 = new n();
         var4.J(var5);
         var2.a(var5);
      }

      var1.b("Villages", var2);
   }

   public static String a(ac var0) {
      return "villages" + var0.awP();
   }
}
