package hackclient.rise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.block.BlockAir;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.ad;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.y;
import net.minecraft.network.play.server.z;

public final class m {
   private final net.minecraft.client.entity.b am;
   private final List<d> an;
   private int ao;
   private int ap;
   private int aq;
   private int ar;
   private int as;
   private double x;
   private double y;
   private double z;
   private double at;
   private double au;
   private double av;
   private double aw;
   private double ax;
   private double ay;
   private double az;
   private double aA;
   private double aB;
   private double aC;
   private double aD;
   private double aE;
   private double aF;
   private double aG;
   private double aH;
   private double aI;
   private double aJ;
   private double aK;
   private double aL;
   private double aM;
   private double aN;
   private boolean aO;
   private boolean aP;
   private boolean aQ;
   private int aR;
   private boolean aS;
   private boolean aT;
   private final rip.vantage.commons.util.time.a aU = new rip.vantage.commons.util.time.a();
   private final rip.vantage.commons.util.time.a aV = new rip.vantage.commons.util.time.a();
   private int aW = 20;
   private int aX = 1;
   private int aY;
   private int aZ;
   private EntityPlayer ba;
   private final Map<d, Float> bb = new HashMap<>();
   private boolean bc;
   private final rip.vantage.commons.util.time.a bd = new rip.vantage.commons.util.time.a();
   private final rip.vantage.commons.util.time.a be = new rip.vantage.commons.util.time.a();
   private final rip.vantage.commons.util.time.a bf = new rip.vantage.commons.util.time.a();
   private boolean bg;
   private boolean bh;
   private boolean bi;
   private int bj;
   private Item bk;

   public m(net.minecraft.client.entity.b var1) {
      this.am = var1;
      this.ao = var1.ao;
      this.ap = var1.ap;
      this.aq = var1.aq;
      this.an = l.a(this);
   }

   public void a(Packet<?> var1) {
      if (this.am.aUE <= 80) {
         this.aV.aX();
      } else if (!a.a.x().a((Entity)this.am) && this.am.agt && !this.am.p(net.minecraft.client.d.BL().bki)) {
         if (o.b(var1)) {
            v var2 = (v)var1;
            if (var2.cuU == this.am.getEntityId()) {
               if (this.am.cxN != 0 && this.as > 9 && this.aZ > 40) {
                  this.as = 0;
               }

               this.ao = this.ao + var2.dgl;
               this.ap = this.ap + var2.dgm;
               this.aq = this.aq + var2.dgn;
               this.at = this.x;
               this.au = this.y;
               this.av = this.z;
               this.x = (double)this.ao / 32.0;
               this.y = (double)this.ap / 32.0;
               this.z = (double)this.aq / 32.0;
               this.aM = this.aK;
               this.aN = this.aL;
               if (var1 instanceof y) {
                  this.aK = (double)var2.dfO;
                  this.aL = (double)var2.dfP;
               }

               this.az = this.aw;
               this.aA = this.ax;
               this.aB = this.ay;
               this.aw = this.x - this.at;
               this.ax = this.y - this.au;
               this.ay = this.z - this.av;
               this.aD = this.aC;
               this.aC = (double)net.minecraft.util.bt.aG(this.aw * this.aw + this.ay * this.ay);
               double var3 = (double)((float)this.aV.aLy() / 50.0F) * 0.2;
               if (this.aV.aLy() / 50L > (long)this.aX && (this.aC > var3 || this.aD > var3)) {
                  this.aX = (int)(this.aV.aLy() / 50L);
               }

               this.aV.aX();
               this.aP = this.aO;
               this.aO = !(aiv.p(this.x - 0.5, this.y - 0.43, this.z - 0.5) instanceof BlockAir)
                  || !(aiv.p(this.x + 0.5, this.y - 0.43, this.z - 0.5) instanceof BlockAir)
                  || !(aiv.p(this.x + 0.5, this.y - 0.43, this.z + 0.5) instanceof BlockAir)
                  || !(aiv.p(this.x - 0.5, this.y - 0.43, this.z + 0.5) instanceof BlockAir);
               this.aT = this.aS;
               this.aS = !(aiv.p(this.x - 0.5, this.y - 0.99, this.z - 0.5) instanceof BlockAir)
                  || !(aiv.p(this.x + 0.5, this.y - 0.99, this.z - 0.5) instanceof BlockAir)
                  || !(aiv.p(this.x + 0.5, this.y - 0.99, this.z + 0.5) instanceof BlockAir)
                  || !(aiv.p(this.x - 0.5, this.y - 0.99, this.z + 0.5) instanceof BlockAir);
               if (this.aO) {
                  this.aH = this.aE;
                  this.aI = this.aF;
                  this.aJ = this.aG;
                  this.aE = this.x;
                  this.aF = this.y;
                  this.aG = this.z;
                  this.aR++;
               } else {
                  this.aR = 0;
               }

               if (this.aF - this.y > 2.5) {
                  this.aZ = 0;
               }

               double var5 = (net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(this.at - this.x, this.av - this.z))) + 180.0) * -1.0;
               double var7 = net.minecraft.util.bt.aM(this.aw());
               double var9 = Math.abs(var7 - var5);
               this.aQ = var9 < 70.0 || var9 > 290.0;
            }
         } else if (var1 instanceof z var11) {
            if (var11.getEntityId() == this.am.getEntityId()) {
               this.ao = var11.xf();
               this.ap = var11.xg();
               this.aq = var11.xj();
               this.at = this.x;
               this.au = this.y;
               this.av = this.z;
               this.x = (double)this.ao / 32.0;
               this.y = (double)this.ap / 32.0;
               this.z = (double)this.aq / 32.0;
               this.ar = 0;
               this.aD = this.aC;
               this.aC = (double)net.minecraft.util.bt.aG(this.aw * this.aw + this.ay * this.ay);
               double var14 = (double)((float)this.aV.aLy() / 50.0F) * 0.2;
               if (this.aV.aLy() / 50L > (long)this.aX && (this.aC > var14 || this.aD > var14)) {
                  this.aX = (int)(this.aV.aLy() / 50L);
               }
            }
         } else if (this.am.cxK) {
            var var12 = new ArrayList<>(net.minecraft.client.d.BL().bkd.dGo);
            List var15 = var12.stream().filter(var1x -> var1x.U((net.minecraft.entity.Entity)this.am) < 36.0).toList();
            if (var15.size() == 2) {
               this.ba = (EntityPlayer)var15.get(0);
               this.aY = 0;
            }
         }

         if (var1 instanceof ad var13 && var13.getEntityId() == this.am.getEntityId() && var13.ahJ() != null) {
            var13.ahJ().forEach(var1x -> {
               if (var1x.TX() == 0 && var1x.TY() instanceof Byte) {
                  byte var2x = (Byte)var1x.TY();
                  boolean var3x = (var2x & 2) != 0;
                  boolean var4 = (var2x & 8) != 0;
                  boolean var5x = (var2x & 16) != 0;
                  this.bg = var3x;
                  this.bh = var4;
                  if (var5x) {
                     if (!this.bi) {
                        this.bi = true;
                     }

                     this.bj++;
                  } else {
                     this.bi = false;
                     this.bj = 0;
                  }
               }
            });
         }

         this.an.forEach(var1x -> var1x.a(var1));
      }
   }

   public void F() {
      this.as++;
      this.ar++;
      this.aY++;
      this.aZ++;
   }

   public d a(Class<?> var1) {
      for (d var3 : this.an) {
         if (var3.getClass() == var1) {
            return var3;
         }
      }

      return null;
   }

   public float c(d var1) {
      return this.a(var1, 1);
   }

   public float a(d var1, int var2) {
      float var3 = this.bb.getOrDefault(var1, 0.0F) + (float)var2;
      this.bb.put(var1, var3);
      return var3;
   }

   public float a(d var1, float var2) {
      float var3 = this.bb.getOrDefault(var1, 0.0F);
      float var4 = var3 * var2;
      if (var4 < 0.0F) {
         var4 = 0.0F;
      }

      this.bb.put(var1, var4);
      return var4;
   }

   public boolean V() {
      return this.bc;
   }

   public boolean isSprinting() {
      return this.bh;
   }

   public boolean isUsingItem() {
      return this.bi;
   }

   public int W() {
      return this.bj;
   }

   public Item X() {
      return this.bk;
   }

   public void a(ItemStack var1) {
      this.bk = var1 != null ? var1.bP() : null;
   }

   @Generated
   public net.minecraft.client.entity.b Y() {
      return this.am;
   }

   @Generated
   public List<d> Z() {
      return this.an;
   }

   @Generated
   public int aa() {
      return this.ao;
   }

   @Generated
   public int ab() {
      return this.ap;
   }

   @Generated
   public int ac() {
      return this.aq;
   }

   @Generated
   public int ad() {
      return this.ar;
   }

   @Generated
   public int ae() {
      return this.as;
   }

   @Generated
   public double getX() {
      return this.x;
   }

   @Generated
   public double getY() {
      return this.y;
   }

   @Generated
   public double getZ() {
      return this.z;
   }

   @Generated
   public double af() {
      return this.at;
   }

   @Generated
   public double ag() {
      return this.au;
   }

   @Generated
   public double ah() {
      return this.av;
   }

   @Generated
   public double ai() {
      return this.aw;
   }

   @Generated
   public double aj() {
      return this.ax;
   }

   @Generated
   public double ak() {
      return this.ay;
   }

   @Generated
   public double al() {
      return this.az;
   }

   @Generated
   public double am() {
      return this.aA;
   }

   @Generated
   public double an() {
      return this.aB;
   }

   @Generated
   public double ao() {
      return this.aC;
   }

   @Generated
   public double ap() {
      return this.aD;
   }

   @Generated
   public double aq() {
      return this.aE;
   }

   @Generated
   public double ar() {
      return this.aF;
   }

   @Generated
   public double as() {
      return this.aG;
   }

   @Generated
   public double at() {
      return this.aH;
   }

   @Generated
   public double au() {
      return this.aI;
   }

   @Generated
   public double av() {
      return this.aJ;
   }

   @Generated
   public double aw() {
      return this.aK;
   }

   @Generated
   public double ax() {
      return this.aL;
   }

   @Generated
   public double ay() {
      return this.aM;
   }

   @Generated
   public double az() {
      return this.aN;
   }

   @Generated
   public boolean isOnGround() {
      return this.aO;
   }

   @Generated
   public boolean aA() {
      return this.aP;
   }

   @Generated
   public boolean aB() {
      return this.aQ;
   }

   @Generated
   public int getGroundTicks() {
      return this.aR;
   }

   @Generated
   public boolean aC() {
      return this.aS;
   }

   @Generated
   public boolean aD() {
      return this.aT;
   }

   @Generated
   public rip.vantage.commons.util.time.a aE() {
      return this.aU;
   }

   @Generated
   public rip.vantage.commons.util.time.a aF() {
      return this.aV;
   }

   @Generated
   public int aG() {
      return this.aW;
   }

   @Generated
   public int aH() {
      return this.aX;
   }

   @Generated
   public int aI() {
      return this.aY;
   }

   @Generated
   public int aJ() {
      return this.aZ;
   }

   @Generated
   public EntityPlayer aK() {
      return this.ba;
   }

   @Generated
   public Map<d, Float> aL() {
      return this.bb;
   }

   @Generated
   public rip.vantage.commons.util.time.a aM() {
      return this.bd;
   }

   @Generated
   public rip.vantage.commons.util.time.a aN() {
      return this.be;
   }

   @Generated
   public rip.vantage.commons.util.time.a aO() {
      return this.bf;
   }

   @Generated
   public boolean isSneaking() {
      return this.bg;
   }
}
