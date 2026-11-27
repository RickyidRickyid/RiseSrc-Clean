package net.minecraft.village;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.w;
import net.minecraft.entity.passive.z;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class c {
   private World bes;
   private final List<f> dEu = Lists.newArrayList();
   private net.minecraft.util.b dEv = net.minecraft.util.b.dxd;
   private net.minecraft.util.b dEw = net.minecraft.util.b.dxd;
   private int dEx;
   private int dEy;
   private int qJ;
   private int dEz;
   private int dEA;
   private final TreeMap<String, Integer> dEB = new TreeMap<>();
   private final List<d> dEC = Lists.newArrayList();
   private int dED;

   public c() {
   }

   public c(World var1) {
      this.bes = var1;
   }

   public void b(World var1) {
      this.bes = var1;
   }

   public void hX(int var1) {
      this.qJ = var1;
      this.avg();
      this.avf();
      if (var1 % 20 == 0) {
         this.auXX();
      }

      if (var1 % 30 == 0) {
         this.auW();
      }

      int var2 = this.dEz / 10;
      if (this.dED < var2 && this.dEu.size() > 20 && this.bes.dGA.nextInt(7000) == 0) {
         Vec3 var3 = this.c(this.dEw, 2, 4, 2);
         if (var3 != null) {
            w var4 = new w(this.bes);
            var4.setPosition(var3.dDW, var3.dDX, var3.dDY);
            this.bes.H(var4);
            this.dED++;
         }
      }
   }

   private Vec3 c(net.minecraft.util.b var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < 10; var5++) {
         net.minecraft.util.b var6 = var1.C(this.bes.dGA.nextInt(16) - 8, this.bes.dGA.nextInt(6) - 3, this.bes.dGA.nextInt(16) - 8);
         if (this.ar(var6) && this.d(new net.minecraft.util.b(var2, var3, var4), var6)) {
            return new Vec3((double)var6.xf(), (double)var6.xg(), (double)var6.xj());
         }
      }

      return null;
   }

   private boolean d(net.minecraft.util.b var1, net.minecraft.util.b var2) {
      if (!World.v(this.bes, var2.arK())) {
         return false;
      } else {
         int var3 = var2.xf() - var1.xf() / 2;
         int var4 = var2.xj() - var1.xj() / 2;

         for (int var5 = var3; var5 < var3 + var1.xf(); var5++) {
            for (int var6 = var2.xg(); var6 < var2.xg() + var1.xg(); var6++) {
               for (int var7 = var4; var7 < var4 + var1.xj(); var7++) {
                  if (this.bes.L(new net.minecraft.util.b(var5, var6, var7)).dg().xQ()) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private void auW() {
      List var1 = this.bes
         .a(
            w.class,
            new AxisAlignedBB(
               (double)(this.dEw.xf() - this.dEx),
               (double)(this.dEw.xg() - 4),
               (double)(this.dEw.xj() - this.dEx),
               (double)(this.dEw.xf() + this.dEx),
               (double)(this.dEw.xg() + 4),
               (double)(this.dEw.xj() + this.dEx)
            )
         );
      this.dED = var1.size();
   }

   private void auXX() {
      List var1 = this.bes
         .a(
            z.class,
            new AxisAlignedBB(
               (double)(this.dEw.xf() - this.dEx),
               (double)(this.dEw.xg() - 4),
               (double)(this.dEw.xj() - this.dEx),
               (double)(this.dEw.xf() + this.dEx),
               (double)(this.dEw.xg() + 4),
               (double)(this.dEw.xj() + this.dEx)
            )
         );
      this.dEz = var1.size();
      if (this.dEz == 0) {
         this.dEB.clear();
      }
   }

   public net.minecraft.util.b auY() {
      return this.dEw;
   }

   public int auZ() {
      return this.dEx;
   }

   public int ava() {
      return this.dEu.size();
   }

   public int avb() {
      return this.qJ - this.dEy;
   }

   public int avc() {
      return this.dEz;
   }

   public boolean ar(net.minecraft.util.b var1) {
      return this.dEw.i(var1) < (double)(this.dEx * this.dEx);
   }

   public List<f> avd() {
      return this.dEu;
   }

   public f as(net.minecraft.util.b var1) {
      f var2 = null;
      int var3 = Integer.MAX_VALUE;

      for (f var5 : this.dEu) {
         int var6 = var5.aB(var1);
         if (var6 < var3) {
            var2 = var5;
            var3 = var6;
         }
      }

      return var2;
   }

   public f at(net.minecraft.util.b var1) {
      f var2 = null;
      int var3 = Integer.MAX_VALUE;

      for (f var5 : this.dEu) {
         int var6 = var5.aB(var1);
         if (var6 > 256) {
            var6 *= 1000;
         } else {
            var6 = var5.avq();
         }

         if (var6 < var3) {
            var2 = var5;
            var3 = var6;
         }
      }

      return var2;
   }

   public f au(net.minecraft.util.b var1) {
      if (this.dEw.i(var1) > (double)(this.dEx * this.dEx)) {
         return null;
      } else {
         for (f var3 : this.dEu) {
            if (var3.avr().xf() == var1.xf() && var3.avr().xj() == var1.xj() && Math.abs(var3.avr().xg() - var1.xg()) <= 1) {
               return var3;
            }
         }

         return null;
      }
   }

   public void b(f var1) {
      this.dEu.add(var1);
      this.dEv = this.dEv.b(var1.avr());
      this.avh();
      this.dEy = var1.avv();
   }

   public boolean ave() {
      return this.dEu.isEmpty();
   }

   public void ae(EntityLivingBase var1) {
      for (d var3 : this.dEC) {
         if (var3.dEE == var1) {
            var3.dEF = this.qJ;
            return;
         }
      }

      this.dEC.add(new d(this, var1, this.qJ));
   }

   public EntityLivingBase af(EntityLivingBase var1) {
      double var2 = Double.MAX_VALUE;
      d var4 = null;

      for (int var5 = 0; var5 < this.dEC.size(); var5++) {
         d var6 = this.dEC.get(var5);
         double var7 = var6.dEE.U(var1);
         if (var7 <= var2) {
            var4 = var6;
            var2 = var7;
         }
      }

      return var4 != null ? var4.dEE : null;
   }

   public EntityPlayer ag(EntityLivingBase var1) {
      double var2 = Double.MAX_VALUE;
      EntityPlayer var4 = null;

      for (String var6 : this.dEB.keySet()) {
         if (this.gw(var6)) {
            EntityPlayer var7 = this.bes.gB(var6);
            if (var7 != null) {
               double var8 = var7.U((Entity)var1);
               if (var8 <= var2) {
                  var4 = var7;
                  var2 = var8;
               }
            }
         }
      }

      return var4;
   }

   private void avf() {
      Iterator var1 = this.dEC.iterator();

      while (var1.hasNext()) {
         d var2 = (d)var1.next();
         if (!var2.dEE.UE() || Math.abs(this.qJ - var2.dEF) > 300) {
            var1.remove();
         }
      }
   }

   private void avg() {
      boolean var1 = false;
      boolean var2 = this.bes.dGA.nextInt(50) == 0;
      Iterator var3 = this.dEu.iterator();

      while (var3.hasNext()) {
         f var4 = (f)var3.next();
         if (var2) {
            var4.avo();
         }

         if (!this.av(var4.avr()) || Math.abs(this.qJ - var4.avv()) > 1200) {
            this.dEv = this.dEv.c(var4.avr());
            var1 = true;
            var4.cs(true);
            var3.remove();
         }
      }

      if (var1) {
         this.avh();
      }
   }

   private boolean av(net.minecraft.util.b var1) {
      Block var2 = this.bes.L(var1).dg();
      return var2 instanceof BlockDoor && var2.xO() == Material.bhP;
   }

   private void avh() {
      int var1 = this.dEu.size();
      if (var1 == 0) {
         this.dEw = new net.minecraft.util.b(0, 0, 0);
         this.dEx = 0;
      } else {
         this.dEw = new net.minecraft.util.b(this.dEv.xf() / var1, this.dEv.xg() / var1, this.dEv.xj() / var1);
         int var2 = 0;

         for (f var4 : this.dEu) {
            var2 = Math.max(var4.aB(this.dEw), var2);
         }

         this.dEx = Math.max(32, (int)Math.sqrt((double)var2) + 1);
      }
   }

   public int gv(String var1) {
      Integer var2 = this.dEB.get(var1);
      return var2 != null ? var2 : 0;
   }

   public int H(String var1, int var2) {
      int var3 = this.gv(var1);
      int var4 = bt.F(var3 + var2, -30, 10);
      this.dEB.put(var1, var4);
      return var4;
   }

   public boolean gw(String var1) {
      return this.gv(var1) <= -15;
   }

   public void I(n var1) {
      this.dEz = var1.eJ("PopSize");
      this.dEx = var1.eJ("Radius");
      this.dED = var1.eJ("Golems");
      this.dEy = var1.eJ("Stable");
      this.qJ = var1.eJ("Tick");
      this.dEA = var1.eJ("MTick");
      this.dEw = new net.minecraft.util.b(var1.eJ("CX"), var1.eJ("CY"), var1.eJ("CZ"));
      this.dEv = new net.minecraft.util.b(var1.eJ("ACX"), var1.eJ("ACY"), var1.eJ("ACZ"));
      v var2 = var1.D("Doors", 10);

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         n var4 = var2.gi(var3);
         f var5 = new f(new net.minecraft.util.b(var4.eJ("X"), var4.eJ("Y"), var4.eJ("Z")), var4.eJ("IDX"), var4.eJ("IDZ"), var4.eJ("TS"));
         this.dEu.add(var5);
      }

      v var8 = var1.D("Players", 10);

      for (int var9 = 0; var9 < var8.afE(); var9++) {
         n var10 = var8.gi(var9);
         if (var10.eG("UUID")) {
            PlayerProfileCache var6 = MinecraftServer.age().amE();
            GameProfile var7 = var6.k(UUID.fromString(var10.eN("UUID")));
            if (var7 != null) {
               this.dEB.put(var7.getName(), var10.eJ("S"));
            }
         } else {
            this.dEB.put(var10.eN("Name"), var10.eJ("S"));
         }
      }
   }

   public void J(n var1) {
      var1.B("PopSize", this.dEz);
      var1.B("Radius", this.dEx);
      var1.B("Golems", this.dED);
      var1.B("Stable", this.dEy);
      var1.B("Tick", this.qJ);
      var1.B("MTick", this.dEA);
      var1.B("CX", this.dEw.xf());
      var1.B("CY", this.dEw.xg());
      var1.B("CZ", this.dEw.xj());
      var1.B("ACX", this.dEv.xf());
      var1.B("ACY", this.dEv.xg());
      var1.B("ACZ", this.dEv.xj());
      v var2 = new v();

      for (f var4 : this.dEu) {
         n var5 = new n();
         var5.B("X", var4.avr().xf());
         var5.B("Y", var4.avr().xg());
         var5.B("Z", var4.avr().xj());
         var5.B("IDX", var4.avt());
         var5.B("IDZ", var4.avu());
         var5.B("TS", var4.avv());
         var2.a(var5);
      }

      var1.b("Doors", var2);
      v var9 = new v();

      for (String var11 : this.dEB.keySet()) {
         n var6 = new n();
         PlayerProfileCache var7 = MinecraftServer.age().amE();
         GameProfile var8 = var7.fH(var11);
         if (var8 != null) {
            var6.R("UUID", var8.getId().toString());
            var6.B("S", this.dEB.get(var11));
            var9.a(var6);
         }
      }

      var1.b("Players", var9);
   }

   public void avi() {
      this.dEA = this.qJ;
   }

   public boolean avj() {
      return this.dEA == 0 || this.qJ - this.dEA >= 3600;
   }

   public void hY(int var1) {
      for (String var3 : this.dEB.keySet()) {
         this.H(var3, var1);
      }
   }
}
