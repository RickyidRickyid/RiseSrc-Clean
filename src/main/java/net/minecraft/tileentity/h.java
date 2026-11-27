package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bf;

public class h extends d {
   private int duz;
   private net.minecraft.nbt.v duA;
   private boolean duB;
   private List<i> duC;
   private List<net.minecraft.item.b> duD;
   private String duE;

   public void aQ(ItemStack var1) {
      this.duA = null;
      if (var1.aeV() && var1.aeW().C("BlockEntityTag", 10)) {
         net.minecraft.nbt.n var2 = var1.aeW().eQ("BlockEntityTag");
         if (var2.eG("Patterns")) {
            this.duA = (net.minecraft.nbt.v)var2.D("Patterns", 10).afs();
         }

         if (var2.C("Base", 99)) {
            this.duz = var2.eJ("Base");
         } else {
            this.duz = var1.yP() & 15;
         }
      } else {
         this.duz = var1.yP() & 15;
      }

      this.duC = null;
      this.duD = null;
      this.duE = "";
      this.duB = true;
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      a(var1, this.duz, this.duA);
   }

   public static void a(net.minecraft.nbt.n var0, int var1, net.minecraft.nbt.v var2) {
      var0.B("Base", var1);
      if (var2 != null) {
         var0.b("Patterns", var2);
      }
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.duz = var1.eJ("Base");
      this.duA = var1.D("Patterns", 10);
      this.duC = null;
      this.duD = null;
      this.duE = null;
      this.duB = true;
   }

   @Override
   public Packet aqC() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      this.b(var1);
      return new bf(this.bcD, 6, var1);
   }

   public int aqI() {
      return this.duz;
   }

   public static int aR(ItemStack var0) {
      net.minecraft.nbt.n var1 = var0.j("BlockEntityTag", false);
      return var1 != null && var1.eG("Base") ? var1.eJ("Base") : var0.yP();
   }

   public static int aS(ItemStack var0) {
      net.minecraft.nbt.n var1 = var0.j("BlockEntityTag", false);
      return var1 != null && var1.eG("Patterns") ? var1.D("Patterns", 10).afE() : 0;
   }

   public List<i> aqJ() {
      this.aqN();
      return this.duC;
   }

   public net.minecraft.nbt.v aqK() {
      return this.duA;
   }

   public List<net.minecraft.item.b> aqL() {
      this.aqN();
      return this.duD;
   }

   public String aqM() {
      this.aqN();
      return this.duE;
   }

   private void aqN() {
      if (this.duC == null || this.duD == null || this.duE == null) {
         if (!this.duB) {
            this.duE = "";
         } else {
            this.duC = Lists.newArrayList();
            this.duD = Lists.newArrayList();
            this.duC.add(i.duF);
            this.duD.add(net.minecraft.item.b.fR(this.duz));
            this.duE = "b" + this.duz;
            if (this.duA != null) {
               for (int var1 = 0; var1 < this.duA.afE(); var1++) {
                  net.minecraft.nbt.n var2 = this.duA.gi(var1);
                  i var3 = i.fZ(var2.eN("Pattern"));
                  if (var3 != null) {
                     this.duC.add(var3);
                     int var4 = var2.eJ("Color");
                     this.duD.add(net.minecraft.item.b.fR(var4));
                     this.duE = this.duE + var3.aqP() + var4;
                  }
               }
            }
         }
      }
   }

   public static void aT(ItemStack var0) {
      net.minecraft.nbt.n var1 = var0.j("BlockEntityTag", false);
      if (var1 != null && var1.C("Patterns", 9)) {
         net.minecraft.nbt.v var2 = var1.D("Patterns", 10);
         if (var2.afE() > 0) {
            var2.gh(var2.afE() - 1);
            if (var2.aft()) {
               var0.aeW().eS("BlockEntityTag");
               if (var0.aeW().aft()) {
                  var0.u(null);
               }
            }
         }
      }
   }
}
