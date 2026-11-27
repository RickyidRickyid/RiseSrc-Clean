package net.minecraft.entity;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.entity.passive.ak;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.c;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bo;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.cf;
import net.minecraft.network.play.server.r;
import net.minecraft.util.bt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class y {
   private static final Logger cyQ = LogManager.getLogger();
   public Entity cyR;
   public int cyS;
   public int cyT;
   public int cyU;
   public int cyV;
   public int cyW;
   public int cyX;
   public int cyY;
   public int cyZ;
   public double cza;
   public double czb;
   public double uh;
   public int bqZ;
   private double czc;
   private double czd;
   private double cze;
   private boolean czf;
   private final boolean czg;
   private int czh;
   private Entity czi;
   private boolean czj;
   private boolean aO;
   public boolean czk;
   public Set<net.minecraft.entity.player.e> czl = Sets.newHashSet();

   public y(Entity var1, int var2, int var3, boolean var4) {
      this.cyR = var1;
      this.cyS = var2;
      this.cyT = var3;
      this.czg = var4;
      this.cyU = bt.aI(var1.gW * 32.0);
      this.cyV = bt.aI(var1.gX * 32.0);
      this.cyW = bt.aI(var1.gY * 32.0);
      this.cyX = bt.bL(var1.pn * 256.0F / 360.0F);
      this.cyY = bt.bL(var1.po * 256.0F / 360.0F);
      this.cyZ = bt.bL(var1.UR() * 256.0F / 360.0F);
      this.aO = var1.aO;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof y && ((y)var1).cyR.getEntityId() == this.cyR.getEntityId();
   }

   @Override
   public int hashCode() {
      return this.cyR.getEntityId();
   }

   public void C(List<EntityPlayer> var1) {
      this.czk = false;
      if (!this.czf || this.cyR.O(this.czc, this.czd, this.cze) > 16.0) {
         this.czc = this.cyR.gW;
         this.czd = this.cyR.gX;
         this.cze = this.cyR.gY;
         this.czf = true;
         this.czk = true;
         this.D(var1);
      }

      if (this.czi != this.cyR.cva || this.cyR.cva != null && this.bqZ % 60 == 0) {
         this.czi = this.cyR.cva;
         this.y(new net.minecraft.network.play.server.ac(0, this.cyR, this.cyR.cva));
      }

      if (this.cyR instanceof net.minecraft.entity.item.j && this.bqZ % 10 == 0) {
         net.minecraft.entity.item.j var2 = (net.minecraft.entity.item.j)this.cyR;
         ItemStack var3 = var2.Zf();
         if (var3 != null && var3.bP() instanceof bo) {
            net.minecraft.world.storage.f var4 = Items.cUx.a(var3, this.cyR.bes);

            for (EntityPlayer var6 : var1) {
               net.minecraft.entity.player.e var7 = (net.minecraft.entity.player.e)var6;
               var4.c(var7, var3);
               Packet var8 = Items.cUx.e(var3, this.cyR.bes, var7);
               if (var8 != null) {
                  var7.cMn.B(var8);
               }
            }
         }

         this.Xc();
      }

      if (this.bqZ % this.cyT == 0 || this.cyR.cwg || this.cyR.Ub().TS()) {
         if (this.cyR.cva == null) {
            this.czh++;
            int var24 = bt.aI(this.cyR.gW * 32.0);
            int var27 = bt.aI(this.cyR.gX * 32.0);
            int var29 = bt.aI(this.cyR.gY * 32.0);
            int var30 = bt.bL(this.cyR.pn * 256.0F / 360.0F);
            int var31 = bt.bL(this.cyR.po * 256.0F / 360.0F);
            int var32 = var24 - this.cyU;
            int var33 = var27 - this.cyV;
            int var9 = var29 - this.cyW;
            Object var10 = null;
            boolean var11 = Math.abs(var32) >= 4 || Math.abs(var33) >= 4 || Math.abs(var9) >= 4 || this.bqZ % 60 == 0;
            boolean var12 = Math.abs(var30 - this.cyX) >= 4 || Math.abs(var31 - this.cyY) >= 4;
            if (this.bqZ > 0 || this.cyR instanceof net.minecraft.entity.projectile.a) {
               if (var32 >= -128
                  && var32 < 128
                  && var33 >= -128
                  && var33 < 128
                  && var9 >= -128
                  && var9 < 128
                  && this.czh <= 400
                  && !this.czj
                  && this.aO == this.cyR.aO) {
                  if ((!var11 || !var12) && !(this.cyR instanceof net.minecraft.entity.projectile.a)) {
                     if (var11) {
                        var10 = new net.minecraft.network.play.server.w(this.cyR.getEntityId(), (byte)var32, (byte)var33, (byte)var9, this.cyR.aO);
                     } else if (var12) {
                        var10 = new net.minecraft.network.play.server.x(this.cyR.getEntityId(), (byte)var30, (byte)var31, this.cyR.aO);
                     }
                  } else {
                     var10 = new net.minecraft.network.play.server.y(
                        this.cyR.getEntityId(), (byte)var32, (byte)var33, (byte)var9, (byte)var30, (byte)var31, this.cyR.aO
                     );
                  }
               } else {
                  this.aO = this.cyR.aO;
                  this.czh = 0;
                  var10 = new net.minecraft.network.play.server.z(this.cyR.getEntityId(), var24, var27, var29, (byte)var30, (byte)var31, this.cyR.aO);
               }
            }

            if (this.czg) {
               double var13 = this.cyR.uf - this.cza;
               double var15 = this.cyR.ug - this.czb;
               double var17 = this.cyR.uh - this.uh;
               double var19 = 0.02;
               double var21 = var13 * var13 + var15 * var15 + var17 * var17;
               if (var21 > 4.0E-4 || var21 > 0.0 && this.cyR.uf == 0.0 && this.cyR.ug == 0.0 && this.cyR.uh == 0.0) {
                  this.cza = this.cyR.uf;
                  this.czb = this.cyR.ug;
                  this.uh = this.cyR.uh;
                  this.y(new net.minecraft.network.play.server.t(this.cyR.getEntityId(), this.cza, this.czb, this.uh));
               }
            }

            if (var10 != null) {
               this.y((Packet)var10);
            }

            this.Xc();
            if (var11) {
               this.cyU = var24;
               this.cyV = var27;
               this.cyW = var29;
            }

            if (var12) {
               this.cyX = var30;
               this.cyY = var31;
            }

            this.czj = false;
         } else {
            int var23 = bt.bL(this.cyR.pn * 256.0F / 360.0F);
            int var26 = bt.bL(this.cyR.po * 256.0F / 360.0F);
            boolean var28 = Math.abs(var23 - this.cyX) >= 4 || Math.abs(var26 - this.cyY) >= 4;
            if (var28) {
               this.y(new net.minecraft.network.play.server.x(this.cyR.getEntityId(), (byte)var23, (byte)var26, this.cyR.aO));
               this.cyX = var23;
               this.cyY = var26;
            }

            this.cyU = bt.aI(this.cyR.gW * 32.0);
            this.cyV = bt.aI(this.cyR.gX * 32.0);
            this.cyW = bt.aI(this.cyR.gY * 32.0);
            this.Xc();
            this.czj = true;
         }

         int var25 = bt.bL(this.cyR.UR() * 256.0F / 360.0F);
         if (Math.abs(var25 - this.cyZ) >= 4) {
            this.y(new net.minecraft.network.play.server.aa(this.cyR, (byte)var25));
            this.cyZ = var25;
         }

         this.cyR.cwg = false;
      }

      this.bqZ++;
      if (this.cyR.cvt) {
         this.z(new net.minecraft.network.play.server.t(this.cyR));
         this.cyR.cvt = false;
      }
   }

   private void Xc() {
      a var1 = this.cyR.Ub();
      if (var1.TS()) {
         this.z(new net.minecraft.network.play.server.ad(this.cyR.getEntityId(), var1, false));
      }

      if (this.cyR instanceof EntityLivingBase) {
         net.minecraft.entity.ai.attributes.h var2 = (net.minecraft.entity.ai.attributes.h)((EntityLivingBase)this.cyR).WJ();
         Set var3 = var2.Yq();
         if (!var3.isEmpty()) {
            this.z(new net.minecraft.network.play.server.ah(this.cyR.getEntityId(), var3));
         }

         var3.clear();
      }
   }

   public void y(Packet var1) {
      for (net.minecraft.entity.player.e var3 : this.czl) {
         var3.cMn.B(var1);
      }
   }

   public void z(Packet var1) {
      this.y(var1);
      if (this.cyR instanceof net.minecraft.entity.player.e) {
         ((net.minecraft.entity.player.e)this.cyR).cMn.B(var1);
      }
   }

   public void Xd() {
      for (net.minecraft.entity.player.e var2 : this.czl) {
         var2.I(this.cyR);
      }
   }

   public void d(net.minecraft.entity.player.e var1) {
      if (this.czl.contains(var1)) {
         var1.I(this.cyR);
         this.czl.remove(var1);
      }
   }

   public void e(net.minecraft.entity.player.e var1) {
      if (var1 != this.cyR) {
         if (this.f(var1)) {
            if (!this.czl.contains(var1) && (this.g(var1) || this.cyR.cvb)) {
               this.czl.add(var1);
               Packet var2 = this.Xe();
               var1.cMn.B(var2);
               if (!this.cyR.Ub().TV()) {
                  var1.cMn.B(new net.minecraft.network.play.server.ad(this.cyR.getEntityId(), this.cyR.Ub(), true));
               }

               net.minecraft.nbt.n var3 = this.cyR.Vh();
               if (var3 != null) {
                  var1.cMn.B(new cf(this.cyR.getEntityId(), var3));
               }

               if (this.cyR instanceof EntityLivingBase) {
                  net.minecraft.entity.ai.attributes.h var4 = (net.minecraft.entity.ai.attributes.h)((EntityLivingBase)this.cyR).WJ();
                  Collection var5 = var4.Yr();
                  if (!var5.isEmpty()) {
                     var1.cMn.B(new net.minecraft.network.play.server.ah(this.cyR.getEntityId(), var5));
                  }
               }

               this.cza = this.cyR.uf;
               this.czb = this.cyR.ug;
               this.uh = this.cyR.uh;
               if (this.czg && !(var2 instanceof net.minecraft.network.play.server.q)) {
                  var1.cMn.B(new net.minecraft.network.play.server.t(this.cyR.getEntityId(), this.cyR.uf, this.cyR.ug, this.cyR.uh));
               }

               if (this.cyR.cva != null) {
                  var1.cMn.B(new net.minecraft.network.play.server.ac(0, this.cyR, this.cyR.cva));
               }

               if (this.cyR instanceof p && ((p)this.cyR).Wd() != null) {
                  var1.cMn.B(new net.minecraft.network.play.server.ac(1, this.cyR, ((p)this.cyR).Wd()));
               }

               if (this.cyR instanceof EntityLivingBase) {
                  for (int var7 = 0; var7 < 5; var7++) {
                     ItemStack var10 = ((EntityLivingBase)this.cyR).eG(var7);
                     if (var10 != null) {
                        var1.cMn.B(new net.minecraft.network.play.server.e(this.cyR.getEntityId(), var7, var10));
                     }
                  }
               }

               if (this.cyR instanceof EntityPlayer var8 && var8.WS()) {
                  var1.cMn.B(new net.minecraft.network.play.server.l(var8, new net.minecraft.util.b(this.cyR)));
               }

               if (this.cyR instanceof EntityLivingBase var9) {
                  for (net.minecraft.potion.d var6 : var9.Wx()) {
                     var1.cMn.B(new net.minecraft.network.play.server.ae(this.cyR.getEntityId(), var6));
                  }
               }
            }
         } else if (this.czl.contains(var1)) {
            this.czl.remove(var1);
            var1.I(this.cyR);
         }
      }
   }

   public boolean f(net.minecraft.entity.player.e var1) {
      double var2 = var1.gW - (double)(this.cyU / 32);
      double var4 = var1.gY - (double)(this.cyW / 32);
      return var2 >= (double)(-this.cyS) && var2 <= (double)this.cyS && var4 >= (double)(-this.cyS) && var4 <= (double)this.cyS && this.cyR.a(var1);
   }

   private boolean g(net.minecraft.entity.player.e var1) {
      return var1.add().axh().a(var1, this.cyR.cwc, this.cyR.cwe);
   }

   public void D(List<EntityPlayer> var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         this.e((net.minecraft.entity.player.e)var1.get(var2));
      }
   }

   private Packet Xe() {
      if (this.cyR.cvw) {
         cyQ.warn("Fetching addPacket for removed entity");
      }

      if (this.cyR instanceof net.minecraft.entity.item.i) {
         return new net.minecraft.network.play.server.p(this.cyR, 2, 1);
      } else if (this.cyR instanceof net.minecraft.entity.player.e) {
         return new net.minecraft.network.play.server.n((EntityPlayer)this.cyR);
      } else if (this.cyR instanceof net.minecraft.entity.item.k var9) {
         return new net.minecraft.network.play.server.p(this.cyR, 10, var9.WY().Zs());
      } else if (this.cyR instanceof net.minecraft.entity.item.b) {
         return new net.minecraft.network.play.server.p(this.cyR, 1);
      } else if (this.cyR instanceof ak) {
         this.cyZ = bt.bL(this.cyR.UR() * 256.0F / 360.0F);
         return new net.minecraft.network.play.server.q((EntityLivingBase)this.cyR);
      } else if (this.cyR instanceof net.minecraft.entity.projectile.d) {
         EntityPlayer var8 = ((net.minecraft.entity.projectile.d)this.cyR).cNC;
         return new net.minecraft.network.play.server.p(this.cyR, 90, var8 != null ? var8.getEntityId() : this.cyR.getEntityId());
      } else if (this.cyR instanceof net.minecraft.entity.projectile.a) {
         Entity var7 = ((net.minecraft.entity.projectile.a)this.cyR).cNo;
         return new net.minecraft.network.play.server.p(this.cyR, 60, var7 != null ? var7.getEntityId() : this.cyR.getEntityId());
      } else if (this.cyR instanceof net.minecraft.entity.projectile.h) {
         return new net.minecraft.network.play.server.p(this.cyR, 61);
      } else if (this.cyR instanceof net.minecraft.entity.projectile.f) {
         return new net.minecraft.network.play.server.p(this.cyR, 73, ((net.minecraft.entity.projectile.f)this.cyR).adC());
      } else if (this.cyR instanceof net.minecraft.entity.item.f) {
         return new net.minecraft.network.play.server.p(this.cyR, 75);
      } else if (this.cyR instanceof net.minecraft.entity.item.e) {
         return new net.minecraft.network.play.server.p(this.cyR, 65);
      } else if (this.cyR instanceof net.minecraft.entity.item.d) {
         return new net.minecraft.network.play.server.p(this.cyR, 72);
      } else if (this.cyR instanceof net.minecraft.entity.item.h) {
         return new net.minecraft.network.play.server.p(this.cyR, 76);
      } else if (this.cyR instanceof c var6) {
         net.minecraft.network.play.server.p var11 = null;
         byte var14 = 63;
         if (this.cyR instanceof net.minecraft.entity.projectile.g) {
            var14 = 64;
         } else if (this.cyR instanceof net.minecraft.entity.projectile.j) {
            var14 = 66;
         }

         if (var6.cNt != null) {
            var11 = new net.minecraft.network.play.server.p(this.cyR, var14, ((c)this.cyR).cNt.getEntityId());
         } else {
            var11 = new net.minecraft.network.play.server.p(this.cyR, var14, 0);
         }

         var11.gw((int)(var6.cNv * 8000.0));
         var11.gx((int)(var6.cNw * 8000.0));
         var11.gy((int)(var6.cNx * 8000.0));
         return var11;
      } else if (this.cyR instanceof net.minecraft.entity.projectile.b) {
         return new net.minecraft.network.play.server.p(this.cyR, 62);
      } else if (this.cyR instanceof net.minecraft.entity.item.v) {
         return new net.minecraft.network.play.server.p(this.cyR, 50);
      } else if (this.cyR instanceof net.minecraft.entity.item.c) {
         return new net.minecraft.network.play.server.p(this.cyR, 51);
      } else if (this.cyR instanceof net.minecraft.entity.item.g var5) {
         return new net.minecraft.network.play.server.p(this.cyR, 70, Block.a(var5.YT()));
      } else if (this.cyR instanceof net.minecraft.entity.item.a) {
         return new net.minecraft.network.play.server.p(this.cyR, 78);
      } else if (this.cyR instanceof net.minecraft.entity.item.t) {
         return new r((net.minecraft.entity.item.t)this.cyR);
      } else if (this.cyR instanceof net.minecraft.entity.item.j var4) {
         net.minecraft.network.play.server.p var10 = new net.minecraft.network.play.server.p(this.cyR, 71, var4.cwT.atm());
         net.minecraft.util.b var13 = var4.Vz();
         var10.aG(bt.bL((float)(var13.xf() * 32)));
         var10.aH(bt.bL((float)(var13.xg() * 32)));
         var10.aI(bt.bL((float)(var13.xj() * 32)));
         return var10;
      } else if (this.cyR instanceof m var1) {
         net.minecraft.network.play.server.p var2 = new net.minecraft.network.play.server.p(this.cyR, 77);
         net.minecraft.util.b var3 = var1.Vz();
         var2.aG(bt.bL((float)(var3.xf() * 32)));
         var2.aH(bt.bL((float)(var3.xg() * 32)));
         var2.aI(bt.bL((float)(var3.xj() * 32)));
         return var2;
      } else if (this.cyR instanceof net.minecraft.entity.item.w) {
         return new net.minecraft.network.play.server.s((net.minecraft.entity.item.w)this.cyR);
      } else {
         throw new IllegalArgumentException("Don't know how to add " + this.cyR.getClass() + "!");
      }
   }

   public void h(net.minecraft.entity.player.e var1) {
      if (this.czl.contains(var1)) {
         this.czl.remove(var1);
         var1.I(this.cyR);
      }
   }
}
