package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.as;
import net.minecraft.util.ct;
import net.minecraft.util.de;
import net.minecraft.world.World;

public abstract class b {
   private int duc = 20;
   private String dud = "Pig";
   private final List<c> due = Lists.newArrayList();
   private c duf;
   private double dug;
   private double duh;
   private int dui = 200;
   private int duj = 800;
   private int duk = 4;
   private Entity dul;
   private int dum = 6;
   private int dun = 16;
   private int duo = 4;

   private String aqs() {
      if (this.aqw() == null) {
         if (this.dud != null && this.dud.equals("Minecart")) {
            this.dud = "MinecartRideable";
         }

         return this.dud;
      } else {
         return this.aqw().duq;
      }
   }

   public void fY(String var1) {
      this.dud = var1;
   }

   private boolean aqt() {
      net.minecraft.util.b var1 = this.XW();
      return this.XV().p((double)var1.xf() + 0.5, (double)var1.xg() + 0.5, (double)var1.xj() + 0.5, (double)this.dun);
   }

   public void aqu() {
      if (this.aqt()) {
         net.minecraft.util.b var1 = this.XW();
         if (this.XV().dGM) {
            double var2 = (double)((float)var1.xf() + this.XV().dGA.nextFloat());
            double var4 = (double)((float)var1.xg() + this.XV().dGA.nextFloat());
            double var6 = (double)((float)var1.xj() + this.XV().dGA.nextFloat());
            this.XV().a(as.dAx, var2, var4, var6, 0.0, 0.0, 0.0);
            this.XV().a(as.dAM, var2, var4, var6, 0.0, 0.0, 0.0);
            if (this.duc > 0) {
               this.duc--;
            }

            this.duh = this.dug;
            this.dug = (this.dug + (double)(1000.0F / ((float)this.duc + 200.0F))) % 360.0;
         } else {
            if (this.duc == -1) {
               this.aqv();
            }

            if (this.duc > 0) {
               this.duc--;
               return;
            }

            boolean var13 = false;

            for (int var3 = 0; var3 < this.duk; var3++) {
               Entity var14 = net.minecraft.entity.n.a(this.aqs(), this.XV());
               if (var14 == null) {
                  return;
               }

               int var5 = this.XV()
                  .a(
                     var14.getClass(),
                     new AxisAlignedBB(
                           (double)var1.xf(), (double)var1.xg(), (double)var1.xj(), (double)(var1.xf() + 1), (double)(var1.xg() + 1), (double)(var1.xj() + 1)
                        )
                        .af((double)this.duo, (double)this.duo, (double)this.duo)
                  )
                  .size();
               if (var5 >= this.dum) {
                  this.aqv();
                  return;
               }

               double var15 = (double)var1.xf() + (this.XV().dGA.nextDouble() - this.XV().dGA.nextDouble()) * (double)this.duo + 0.5;
               double var8 = (double)(var1.xg() + this.XV().dGA.nextInt(3) - 1);
               double var10 = (double)var1.xj() + (this.XV().dGA.nextDouble() - this.XV().dGA.nextDouble()) * (double)this.duo + 0.5;
               net.minecraft.entity.p var12 = var14 instanceof net.minecraft.entity.p ? (net.minecraft.entity.p)var14 : null;
               var14.b(var15, var8, var10, this.XV().dGA.nextFloat() * 360.0F, 0.0F);
               if (var12 == null || var12.Vn() && var12.VT()) {
                  this.c(var14, true);
                  this.XV().e(2004, var1, 0);
                  if (var12 != null) {
                     var12.VM();
                  }

                  var13 = true;
               }
            }

            if (var13) {
               this.aqv();
            }
         }
      }
   }

   private Entity c(Entity var1, boolean var2) {
      if (this.aqw() != null) {
         net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
         var1.k(var3);

         for (String var5 : this.aqw().dup.afC()) {
            net.minecraft.nbt.g var6 = this.aqw().dup.eE(var5);
            var3.b(var5, var6.afs());
         }

         var1.a(var3);
         if (var1.bes != null && var2) {
            var1.bes.H(var1);
         }

         Entity var12 = var1;

         while (var3.C("Riding", 10)) {
            net.minecraft.nbt.n var11 = var3.eQ("Riding");
            Entity var13 = net.minecraft.entity.n.a(var11.eN("id"), var1.bes);
            if (var13 != null) {
               net.minecraft.nbt.n var7 = new net.minecraft.nbt.n();
               var13.k(var7);

               for (String var9 : var11.afC()) {
                  net.minecraft.nbt.g var10 = var11.eE(var9);
                  var7.b(var9, var10.afs());
               }

               var13.a(var7);
               var13.b(var12.gW, var12.gX, var12.gY, var12.pn, var12.po);
               if (var1.bes != null && var2) {
                  var1.bes.H(var13);
               }

               var12.E(var13);
            }

            var12 = var13;
            var3 = var11;
         }
      } else if (var1 instanceof EntityLivingBase && var1.bes != null && var2) {
         if (var1 instanceof net.minecraft.entity.p) {
            ((net.minecraft.entity.p)var1).a(var1.bes.bg(new net.minecraft.util.b(var1)), null);
         }

         var1.bes.H(var1);
      }

      return var1;
   }

   private void aqv() {
      if (this.duj <= this.dui) {
         this.duc = this.dui;
      } else {
         int var1 = this.duj - this.dui;
         this.duc = this.dui + this.XV().dGA.nextInt(var1);
      }

      if (this.due.size() > 0) {
         this.a(de.a(this.XV().dGA, this.due));
      }

      this.eQ(1);
   }

   public void a(net.minecraft.nbt.n var1) {
      this.dud = var1.eN("EntityId");
      this.duc = var1.eI("Delay");
      this.due.clear();
      if (var1.C("SpawnPotentials", 9)) {
         net.minecraft.nbt.v var2 = var1.D("SpawnPotentials", 10);

         for (int var3 = 0; var3 < var2.afE(); var3++) {
            this.due.add(new c(this, var2.gi(var3)));
         }
      }

      if (var1.C("SpawnData", 10)) {
         this.a(new c(this, var1.eQ("SpawnData"), this.dud));
      } else {
         this.a(null);
      }

      if (var1.C("MinSpawnDelay", 99)) {
         this.dui = var1.eI("MinSpawnDelay");
         this.duj = var1.eI("MaxSpawnDelay");
         this.duk = var1.eI("SpawnCount");
      }

      if (var1.C("MaxNearbyEntities", 99)) {
         this.dum = var1.eI("MaxNearbyEntities");
         this.dun = var1.eI("RequiredPlayerRange");
      }

      if (var1.C("SpawnRange", 99)) {
         this.duo = var1.eI("SpawnRange");
      }

      if (this.XV() != null) {
         this.dul = null;
      }
   }

   public void b(net.minecraft.nbt.n var1) {
      String var2 = this.aqs();
      if (!ct.cX(var2)) {
         var1.R("EntityId", var2);
         var1.a("Delay", (short)this.duc);
         var1.a("MinSpawnDelay", (short)this.dui);
         var1.a("MaxSpawnDelay", (short)this.duj);
         var1.a("SpawnCount", (short)this.duk);
         var1.a("MaxNearbyEntities", (short)this.dum);
         var1.a("RequiredPlayerRange", (short)this.dun);
         var1.a("SpawnRange", (short)this.duo);
         if (this.aqw() != null) {
            var1.b("SpawnData", this.aqw().dup.afs());
         }

         if (this.aqw() != null || this.due.size() > 0) {
            net.minecraft.nbt.v var3 = new net.minecraft.nbt.v();
            if (this.due.size() > 0) {
               for (c var5 : this.due) {
                  var3.a(var5.aqz());
               }
            } else {
               var3.a(this.aqw().aqz());
            }

            var1.b("SpawnPotentials", var3);
         }
      }
   }

   public Entity m(World var1) {
      if (this.dul == null) {
         Entity var2 = net.minecraft.entity.n.a(this.aqs(), var1);
         if (var2 != null) {
            var2 = this.c(var2, false);
            this.dul = var2;
         }
      }

      return this.dul;
   }

   public boolean hk(int var1) {
      if (var1 == 1 && this.XV().dGM) {
         this.duc = this.dui;
         return true;
      } else {
         return false;
      }
   }

   private c aqw() {
      return this.duf;
   }

   public void a(c var1) {
      this.duf = var1;
   }

   public abstract void eQ(int var1);

   public abstract World XV();

   public abstract net.minecraft.util.b XW();

   public double aqx() {
      return this.dug;
   }

   public double aqy() {
      return this.duh;
   }
}
