package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bn;
import net.minecraft.network.play.server.bo;
import net.minecraft.network.play.server.bq;
import net.minecraft.network.play.server.br;
import net.minecraft.server.MinecraftServer;

public class k extends i {
   private final MinecraftServer dnz;
   private final Set<g> dnA = Sets.newHashSet();
   private j dnB;

   public k(MinecraftServer var1) {
      this.dnz = var1;
   }

   @Override
   public void e(d var1) {
      super.e(var1);
      if (this.dnA.contains(var1.akZ())) {
         this.dnz.amq().H(new bo(var1));
      }

      this.alv();
   }

   @Override
   public void fw(String var1) {
      super.fw(var1);
      this.dnz.amq().H(new bo(var1));
      this.alv();
   }

   @Override
   public void d(String var1, g var2) {
      super.d(var1, var2);
      this.dnz.amq().H(new bo(var1, var2));
      this.alv();
   }

   @Override
   public void a(int var1, g var2) {
      g var3 = this.gY(var1);
      super.a(var1, var2);
      if (var3 != var2 && var3 != null) {
         if (this.k(var3) > 0) {
            this.dnz.amq().H(new bq(var1, var2));
         } else {
            this.j(var3);
         }
      }

      if (var2 != null) {
         if (this.dnA.contains(var2)) {
            this.dnz.amq().H(new bq(var1, var2));
         } else {
            this.h(var2);
         }
      }

      this.alv();
   }

   @Override
   public boolean T(String var1, String var2) {
      if (super.T(var1, var2)) {
         h var3 = this.ea(var2);
         this.dnz.amq().H(new br(var3, Arrays.asList(var1), 3));
         this.alv();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(String var1, h var2) {
      super.a(var1, var2);
      this.dnz.amq().H(new br(var2, Arrays.asList(var1), 4));
      this.alv();
   }

   @Override
   public void d(g var1) {
      super.d(var1);
      this.alv();
   }

   @Override
   public void e(g var1) {
      super.e(var1);
      if (this.dnA.contains(var1)) {
         this.dnz.amq().H(new bn(var1, 2));
      }

      this.alv();
   }

   @Override
   public void f(g var1) {
      super.f(var1);
      if (this.dnA.contains(var1)) {
         this.j(var1);
      }

      this.alv();
   }

   @Override
   public void b(h var1) {
      super.b(var1);
      this.dnz.amq().H(new br(var1, 0));
      this.alv();
   }

   @Override
   public void c(h var1) {
      super.c(var1);
      this.dnz.amq().H(new br(var1, 2));
      this.alv();
   }

   @Override
   public void d(h var1) {
      super.d(var1);
      this.dnz.amq().H(new br(var1, 1));
      this.alv();
   }

   public void a(j var1) {
      this.dnB = var1;
   }

   protected void alv() {
      if (this.dnB != null) {
         this.dnB.Mi();
      }
   }

   public List<Packet> g(g var1) {
      ArrayList var2 = Lists.newArrayList();
      var2.add(new bn(var1, 0));

      for (int var3 = 0; var3 < 19; var3++) {
         if (this.gY(var3) == var1) {
            var2.add(new bq(var3, var1));
         }
      }

      for (d var4 : this.b(var1)) {
         var2.add(new bo(var4));
      }

      return var2;
   }

   public void h(g var1) {
      List var2 = this.g(var1);

      for (net.minecraft.entity.player.e var4 : this.dnz.amq().ann()) {
         for (Packet var6 : var2) {
            var4.cMn.B(var6);
         }
      }

      this.dnA.add(var1);
   }

   public List<Packet> i(g var1) {
      ArrayList var2 = Lists.newArrayList();
      var2.add(new bn(var1, 1));

      for (int var3 = 0; var3 < 19; var3++) {
         if (this.gY(var3) == var1) {
            var2.add(new bq(var3, var1));
         }
      }

      return var2;
   }

   public void j(g var1) {
      List var2 = this.i(var1);

      for (net.minecraft.entity.player.e var4 : this.dnz.amq().ann()) {
         for (Packet var6 : var2) {
            var4.cMn.B(var6);
         }
      }

      this.dnA.remove(var1);
   }

   public int k(g var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 19; var3++) {
         if (this.gY(var3) == var1) {
            var2++;
         }
      }

      return var2;
   }
}
