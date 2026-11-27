package net.minecraft.entity;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import hackclient.rise.Event_eg;
import hackclient.rise.Event_ei;
import hackclient.rise.Event_em;
import hackclient.rise.Event_ep;
import hackclient.rise.Event_eq;
import hackclient.rise.Event_fd;
import hackclient.rise.Vector3d;
import hackclient.rise.aeh;
import hackclient.rise.aej;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.Block$SoundType;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.client.entity.c;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.command.aw;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.aq;
import net.minecraft.util.as;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.util.ce;
import net.minecraft.util.cl;
import net.minecraft.util.cr;
import net.minecraft.world.World;

public abstract class Entity implements aw {
   private static final AxisAlignedBB cuS = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   private static int cuT;
   private int cuU;
   public int tT;
   public int cuV;
   public double cuW;
   public boolean cuX;
   public transient Entity cuY;
   public boolean cuZ;
   public transient Entity cva;
   public boolean cvb;
   public List<Vector3d> cvc = new aej<>(100);
   public transient World bes;
   public double aTq;
   public double aTr;
   public double aTs;
   public transient aej<Double> cvd = new aej<>(20);
   public double gW;
   public double gX;
   public double gY;
   public double aH;
   public double aI;
   public double aJ;
   public double cve;
   public double cvf;
   public double cvg;
   public double uf;
   public double Hg;
   public double ug;
   public double Hh;
   public double uh;
   public double Hi;
   public float pn;
   public float po;
   public float cvh;
   public float cvi;
   public float cvj;
   public boolean cvk = false;
   public transient AxisAlignedBB jK;
   public boolean aO;
   public boolean im;
   public boolean fX = true;
   public boolean cvl = true;
   public boolean cvm;
   public boolean cvn = false;
   public boolean cvo;
   public int cvp;
   public final rip.vantage.commons.util.time.a cvq = new rip.vantage.commons.util.time.a();
   public boolean cvr;
   public boolean cvs;
   public boolean cvt;
   public boolean cvu;
   private boolean cvv;
   public boolean cvw;
   public float width;
   public float height;
   public float cvx;
   public float cvy;
   public float cvz;
   public float cvA;
   private int cvB;
   public double cvC;
   public double cvD;
   public double cvE;
   public double cvF;
   public double cvG;
   public double cvH;
   public double cvI;
   public float cvJ;
   public boolean cvK;
   public float cvL;
   protected transient Random tc;
   public int aUE;
   public int cvM;
   public int ae;
   public int cvN;
   public int cvO;
   public int aY;
   public double cvP;
   public double cvQ;
   public double cvR;
   public int abP;
   public int cvS;
   private int cvT;
   public boolean cvU;
   public int cvV;
   protected boolean cvW;
   protected boolean cvX;
   protected transient a cvY;
   private double cvZ;
   private double cwa;
   public boolean cwb;
   public int cwc;
   public int cwd;
   public int cwe;
   public int ao;
   public int ap;
   public int aq;
   public boolean cwf;
   public boolean cwg;
   public int cwh;
   protected boolean cwi;
   protected int cwj;
   public int cwk;
   public int cwl;
   protected transient net.minecraft.util.b cwm;
   protected transient Vec3 cwn;
   protected transient ao cwo;
   private boolean cwp;
   protected transient UUID cwq;
   public float pr;
   public float ps;
   public float pt;
   public boolean agt = false;
   public int cwr;
   private final transient net.minecraft.command.ab cws;
   public Render<?> cwt;
   private Optional<net.minecraft.util.b> cwu = Optional.empty();
   private boolean cwv;
   public rip.vantage.commons.util.time.a alk = new rip.vantage.commons.util.time.a();
   public rip.vantage.commons.util.time.a cww = new rip.vantage.commons.util.time.a();
   rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   public Double cwx;
   public Double cwy;

   protected boolean l(Vec3 var1) {
      return false;
   }

   public int getEntityId() {
      return this.cuU;
   }

   public void eu(int var1) {
      this.cuU = var1;
   }

   public void Ua() {
      this.Uf();
   }

   public Entity(World var1) {
      this.cuU = cuT++;
      this.cuW = 1.0;
      this.jK = cuS;
      this.width = 0.6F;
      this.height = 1.8F;
      this.cvB = 1;
      this.tc = new Random();
      this.cvS = 1;
      this.cvW = true;
      this.cwq = bt.h(this.tc);
      this.cws = new net.minecraft.command.ab();
      this.bes = var1;
      this.setPosition(0.0, 0.0, 0.0);
      if (var1 != null) {
         this.cwk = var1.dGB.getDimensionId();
      }

      this.cvY = new a(this);
      this.cvY.a(0, (byte)0);
      this.cvY.a(1, (short)300);
      this.cvY.a(3, (byte)0);
      this.cvY.a(2, "");
      this.cvY.a(4, (byte)0);
      this.Jm();
   }

   protected abstract void Jm();

   public a Ub() {
      return this.cvY;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof Entity ? ((Entity)var1).cuU == this.cuU : false;
   }

   public void Uc() {
      this.alk.aX();
      this.fX = false;
   }

   public void Ud() {
      this.cww.aX();
      this.cvl = false;
   }

   @Override
   public int hashCode() {
      return this.cuU;
   }

   protected void Ue() {
      if (this.bes != null) {
         while (true) {
            if (this.gX > 0.0 && this.gX < 256.0) {
               this.setPosition(this.gW, this.gX, this.gY);
               if (!this.bes.a(this, this.Ve()).isEmpty()) {
                  this.gX++;
                  continue;
               }
            }

            this.uf = this.ug = this.uh = 0.0;
            this.po = 0.0F;
            break;
         }
      }
   }

   public void Uf() {
      this.cvw = true;
   }

   public void p(float var1, float var2) {
      if (var1 != this.width || var2 != this.height) {
         float var3 = this.width;
         this.width = var1;
         this.height = var2;
         this.n(
            new AxisAlignedBB(
               this.Ve().dwX,
               this.Ve().dwY,
               this.Ve().dwZ,
               this.Ve().dwX + (double)this.width,
               this.Ve().dwY + (double)this.height,
               this.Ve().dwZ + (double)this.width
            )
         );
         if (this.width > var3 && !this.cvW && !this.bes.dGM) {
            this.A((double)(var3 - this.width), 0.0, (double)(var3 - this.width));
         }
      }
   }

   protected void setRotation(float var1, float var2) {
      this.pn = var1 % 360.0F;
      this.po = var2 % 360.0F;
   }

   public void setPosition(double var1, double var3, double var5) {
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
      float var7 = this.width / 2.0F;
      float var8 = this.height;
      this.n(new AxisAlignedBB(var1 - (double)var7, var3, var5 - (double)var7, var1 + (double)var7, var3 + (double)var8, var5 + (double)var7));
   }

   public void q(float var1, float var2) {
      float var3 = this.po;
      float var4 = this.pn;
      this.pn = (float)((double)this.pn + (double)var1 * 0.15);
      this.po = (float)((double)this.po - (double)var2 * 0.15);
      this.po = bt.I(this.po, -90.0F, 90.0F);
      this.cvj = this.cvj + (this.po - var3);
      this.cvh = this.cvh + (this.pn - var4);
   }

   public void DY() {
      if (this.isInvisible() || !this.cvo) {
         this.cvM = 0;
      }

      if (this.aO) {
         this.tT = 0;
         this.cuV++;
      } else {
         this.cuV = 0;
         this.tT++;
      }

      if (this.SP().x(new Vec3(this.cvC, this.cvD, this.cvE)) > 0.1) {
         this.agt = true;
      }

      if (this.isSprinting()) {
         this.cwl++;
      } else {
         this.cwl = 0;
      }

      this.Ug();
   }

   public void Ug() {
      this.cvc.add(new Vector3d(this.gW, this.gX, this.gY));
      this.bes.dGJ.fb("entityBaseTick");
      if (this.cva != null && this.cva.cvw) {
         this.cva = null;
      }

      if (this.aUE > 10 && (Math.abs(this.aTq - this.gW) > 0.2 || Math.abs(this.aTr - this.gX) > 0.2 || Math.abs(this.aTs - this.gY) > 0.2)) {
         this.agt = true;
      }

      this.cvx = this.cvy;
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.cvj = this.po;
      this.cvi = this.cvh;
      this.cvh = this.pn;
      if (!this.bes.dGM && this.bes instanceof net.minecraft.world.ai) {
         this.bes.dGJ.fb("portal");
         MinecraftServer var1 = ((net.minecraft.world.ai)this.bes).axf();
         int var2 = this.Uh();
         if (this.cwi) {
            if (var1.alN()) {
               if (this.cva == null && this.cwj++ >= var2) {
                  this.cwj = var2;
                  this.cwh = this.UL();
                  byte var3;
                  if (this.bes.dGB.getDimensionId() == -1) {
                     var3 = 0;
                  } else {
                     var3 = -1;
                  }

                  this.ez(var3);
               }

               this.cwi = false;
            }
         } else {
            if (this.cwj > 0) {
               this.cwj -= 4;
            }

            if (this.cwj < 0) {
               this.cwj = 0;
            }
         }

         if (this.cwh > 0) {
            this.cwh--;
         }

         this.bes.dGJ.akh();
      }

      this.Uv();
      this.cwx = null;
      this.cwy = null;
      this.Ut();
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)) {
         this.bes.a(this.Ve().ah(0.001, 0.001, 0.001), Material.bhU, this, this.bes.dGB.awQ() ? 0.007 : 0.0023333333333333335);
      }

      if (this.bes.dGM) {
         this.cvT = 0;
      } else if (this.cvT > 0) {
         if (this.cvX) {
            this.cvT -= 4;
            if (this.cvT < 0) {
               this.cvT = 0;
            }
         } else {
            if (this.cvT % 20 == 0) {
               this.a(net.minecraft.util.ad.dyt, 1.0F);
            }

            this.cvT--;
         }
      }

      if (this.isInLava()) {
         this.Ui();
         this.cvA *= 0.5F;
      }

      if (this.gX < -64.0) {
         this.Uk();
      }

      if (!this.bes.dGM) {
         this.l(0, this.cvT > 0);
      }

      this.cvW = false;
      this.bes.dGJ.akh();
   }

   public int Uh() {
      return 0;
   }

   protected void Ui() {
      if (!this.cvX) {
         this.a(net.minecraft.util.ad.dyu, 4.0F);
         this.ev(15);
      }
   }

   public void ev(int var1) {
      int var2 = var1 * 20;
      var2 = net.minecraft.enchantment.u.a(this, var2);
      if (this.cvT < var2) {
         this.cvT = var2;
      }
   }

   public void Uj() {
      this.cvT = 0;
   }

   protected void Uk() {
      this.Uf();
   }

   public boolean N(double var1, double var3, double var5) {
      AxisAlignedBB var7 = this.Ve().ag(var1, var3, var5);
      return this.l(var7);
   }

   private boolean l(AxisAlignedBB var1) {
      return this.bes.a(this, var1).isEmpty() && !this.bes.u(var1);
   }

   public net.minecraft.util.b Ul() {
      return this.aP(0.2F);
   }

   public net.minecraft.util.b Um() {
      return this.aP(0.500001F);
   }

   protected net.minecraft.util.b aP(float var1) {
      if (!ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_20) && !this.cwu.isEmpty()) {
         net.minecraft.util.b var2 = this.cwu.get();
         if (var1 <= 1.0E-5F) {
            return var2;
         } else {
            Block var3 = this.bes.L(var2).dg();
            return (!(var1 <= 0.5F) || !(var3 instanceof BlockFence)) && !(var3 instanceof BlockWall) && !(var3 instanceof BlockFenceGate)
               ? new net.minecraft.util.b(var2.xf(), bt.aI(this.gX - (double)var1), var2.xj())
               : var2;
         }
      } else {
         return new net.minecraft.util.b(this.gW, this.gX - (double)var1, this.gY);
      }
   }

   private Optional<net.minecraft.util.b> m(AxisAlignedBB var1) {
      net.minecraft.util.g var2 = null;
      double var3 = Double.MAX_VALUE;

      for (int var5 = bt.aI(var1.dwX - 1.0E-7) - 1; var5 < bt.aI(var1.dxa + 1.0E-7) + 1; var5++) {
         for (int var6 = bt.aI(var1.dwY - 1.0E-7) - 1; var6 < bt.aI(var1.dxb + 1.0E-7) + 1; var6++) {
            for (int var7 = bt.aI(var1.dwZ - 1.0E-7) - 1; var7 < bt.aI(var1.dxc + 1.0E-7) + 1; var7++) {
               net.minecraft.util.b var8 = new net.minecraft.util.b(var5, var6, var7);
               IBlockState var9 = this.bes.L(var8);
               AxisAlignedBB var10 = var9.dg().a(this.bes, var8, var9);
               if (var10 != null) {
                  double var11 = var8.aq(this.gW, this.gX, this.gY);
                  if (var11 < var3 || var11 == var3 && (var2 == null || var2.h(var8) < 0)) {
                     var2 = new net.minecraft.util.g(var8.xf(), var8.xg(), var8.xj());
                     var3 = var11;
                  }
               }
            }
         }
      }

      return Optional.ofNullable(var2);
   }

   protected void a(boolean var1, Vec3 var2) {
      if (!var1) {
         this.cwv = false;
         if (this.cwu.isPresent()) {
            this.cwu = Optional.empty();
         }
      } else {
         AxisAlignedBB var3 = new AxisAlignedBB(this.jK.dwX, this.jK.dwY - 1.0E-6, this.jK.dwZ, this.jK.dxa, this.jK.dwY, this.jK.dxc);
         Optional var4 = this.m(var3);
         if (!var4.isEmpty() || this.cwv) {
            this.cwu = var4;
         } else if (var2 != null) {
            var4 = this.m(var3.ag(-var2.dDW, 0.0, -var2.dDY));
            this.cwu = var4;
         }

         this.cwv = var4.isEmpty();
      }
   }

   public void A(double var1, double var3, double var5) {
      Event_eg var7 = new Event_eg(new Vec3(this.uf, this.ug, this.uh));
      hackclient.rise.a.a.e().d(var7);
      if (!var7.isCancelled()) {
         Vec3 var8 = var7.cZ();
         this.uf = var8.dDW;
         this.ug = var8.dDX;
         this.uh = var8.dDY;
      }

      if (this.cvK) {
         this.n(this.Ve().ag(var1, var3, var5));
         this.Un();
      } else {
         this.bes.dGJ.fb("move");
         double var58 = this.gW;
         double var10 = this.gX;
         double var12 = this.gY;
         if (this.cvu) {
            this.cvu = false;
            var1 *= 0.25;
            var3 *= 0.05F;
            var5 *= 0.25;
            this.uf = 0.0;
            this.ug = 0.0;
            this.uh = 0.0;
         }

         double var14 = var1;
         double var16 = var3;
         double var18 = var5;
         Event_em var20 = new Event_em(-1.0);
         hackclient.rise.a.a.e().d(var20);
         double var21 = var20.db();
         boolean var23 = this.aO && this.isSneaking() && this instanceof EntityPlayer;
         if (var23 || this.cvk) {
            double var24;
            for (var24 = 0.05; var1 != 0.0 && this.bes.a(this, this.Ve().ag(var1, var21, 0.0)).isEmpty(); var14 = var1) {
               if (var1 < var24 && var1 >= -var24) {
                  var1 = 0.0;
               } else if (var1 > 0.0) {
                  var1 -= var24;
               } else {
                  var1 += var24;
               }
            }

            for (; var5 != 0.0 && this.bes.a(this, this.Ve().ag(0.0, var21, var5)).isEmpty(); var18 = var5) {
               if (var5 < var24 && var5 >= -var24) {
                  var5 = 0.0;
               } else if (var5 > 0.0) {
                  var5 -= var24;
               } else {
                  var5 += var24;
               }
            }

            for (; var1 != 0.0 && var5 != 0.0 && this.bes.a(this, this.Ve().ag(var1, var21, var5)).isEmpty(); var18 = var5) {
               if (var1 < var24 && var1 >= -var24) {
                  var1 = 0.0;
               } else if (var1 > 0.0) {
                  var1 -= var24;
               } else {
                  var1 += var24;
               }

               var14 = var1;
               if (var5 < var24 && var5 >= -var24) {
                  var5 = 0.0;
               } else if (var5 > 0.0) {
                  var5 -= var24;
               } else {
                  var5 += var24;
               }
            }
         }

         this.cvk = false;
         List var59 = this.bes.a(this, this.Ve().ae(var1, var3, var5));
         AxisAlignedBB var25 = this.Ve();

         for (AxisAlignedBB var27 : var59) {
            var3 = var27.b(this.Ve(), var3);
         }

         this.n(this.Ve().ag(0.0, var3, 0.0));
         boolean var60 = this.aO || var16 != var3 && var16 < 0.0;
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_13_2) && Math.abs(var1) < Math.abs(var5)) {
            for (AxisAlignedBB var68 : var59) {
               var5 = var68.c(this.Ve(), var5);
            }

            this.n(this.Ve().ag(0.0, 0.0, var5));

            for (AxisAlignedBB var69 : var59) {
               var1 = var69.a(this.Ve(), var1);
            }

            this.n(this.Ve().ag(var1, 0.0, 0.0));
         } else {
            for (AxisAlignedBB var28 : var59) {
               var1 = var28.a(this.Ve(), var1);
            }

            this.n(this.Ve().ag(var1, 0.0, 0.0));

            for (AxisAlignedBB var67 : var59) {
               var5 = var67.c(this.Ve(), var5);
            }

            this.n(this.Ve().ag(0.0, 0.0, var5));
         }

         if (this.cvJ > 0.0F && var60 && (var14 != var1 || var18 != var5)) {
            double var65 = var1;
            double var29 = var3;
            double var31 = var5;
            AxisAlignedBB var33 = this.Ve();
            this.n(var25);
            var3 = (double)this.cvJ;
            List var34 = this.bes.a(this, this.Ve().ae(var14, var3, var18));
            AxisAlignedBB var35 = this.Ve();
            AxisAlignedBB var36 = var35.ae(var14, 0.0, var18);
            double var37 = var3;

            for (AxisAlignedBB var40 : var34) {
               var37 = var40.b(var36, var37);
            }

            var35 = var35.ag(0.0, var37, 0.0);
            double var81 = var14;
            double var41 = var18;
            if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_13_2) && Math.abs(var14) < Math.abs(var18)) {
               for (AxisAlignedBB var91 : var34) {
                  var41 = var91.c(var35, var41);
               }

               var35 = var35.ag(0.0, 0.0, var41);

               for (AxisAlignedBB var92 : var34) {
                  var81 = var92.a(var35, var81);
               }

               var35 = var35.ag(var81, 0.0, 0.0);
            } else {
               for (AxisAlignedBB var44 : var34) {
                  var81 = var44.a(var35, var81);
               }

               var35 = var35.ag(var81, 0.0, 0.0);

               for (AxisAlignedBB var90 : var34) {
                  var41 = var90.c(var35, var41);
               }

               var35 = var35.ag(0.0, 0.0, var41);
            }

            AxisAlignedBB var85 = this.Ve();
            double var93 = var3;

            for (AxisAlignedBB var47 : var34) {
               var93 = var47.b(var85, var93);
            }

            var85 = var85.ag(0.0, var93, 0.0);
            double var94 = var14;
            double var48 = var18;
            if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_13_2) && Math.abs(var14) < Math.abs(var18)) {
               for (AxisAlignedBB var100 : var34) {
                  var48 = var100.c(var85, var48);
               }

               var85 = var85.ag(0.0, 0.0, var48);

               for (AxisAlignedBB var101 : var34) {
                  var94 = var101.a(var85, var94);
               }

               var85 = var85.ag(var94, 0.0, 0.0);
            } else {
               for (AxisAlignedBB var51 : var34) {
                  var94 = var51.a(var85, var94);
               }

               var85 = var85.ag(var94, 0.0, 0.0);

               for (AxisAlignedBB var99 : var34) {
                  var48 = var99.c(var85, var48);
               }

               var85 = var85.ag(0.0, 0.0, var48);
            }

            double var98 = var81 * var81 + var41 * var41;
            double var52 = var94 * var94 + var48 * var48;
            if (var98 > var52) {
               var1 = var81;
               var5 = var41;
               var3 = ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_13_2) ? -var37 + var3 : -var37;
               this.n(var35);
            } else {
               var1 = var94;
               var5 = var48;
               var3 = -var93;
               this.n(var85);
            }

            for (AxisAlignedBB var55 : var34) {
               var3 = var55.b(this.Ve(), var3);
            }

            this.n(this.Ve().ag(0.0, var3, 0.0));
            if (var65 * var65 + var31 * var31 >= var1 * var1 + var5 * var5) {
               var1 = var65;
               var3 = var29;
               var5 = var31;
               this.n(var33);
            }

            if (this instanceof c) {
               this.cwr = 0;
               hackclient.rise.a.a.e().d(new Event_fd(this.Ve().dwY - this.gX));
            }
         }

         this.cwr++;
         this.bes.dGJ.akh();
         this.bes.dGJ.fb("rest");
         this.Un();
         this.cvm = var14 != var1 || var18 != var5;
         this.cvr = var16 != var3;
         this.aO = this.cvr && var16 < 0.0;
         this.a(this.aO, new Vec3(var1, var3, var5));
         this.cuZ = this.cvm && this.l(new Vec3(var1, var3, var5));
         if (this.aO) {
            this.cve = this.aH;
            this.cvf = this.aI;
            this.cvg = this.aJ;
            this.aH = this.gW;
            this.aI = this.gX;
            this.aJ = this.gY;
         }

         this.cvs = this.cvm || this.cvr;
         net.minecraft.util.b var66 = this.Ul();
         Block var70 = this.bes.L(var66).dg();
         this.a(var3, this.aO, var70, var66);
         if (var14 != var1) {
            this.uf = 0.0;
         }

         if (var18 != var5) {
            this.uh = 0.0;
         }

         if (var16 != var3) {
            var70.a(this.bes, this);
         }

         if (this.Jl() && !var23 && this.cva == null) {
            double var71 = this.gW - var58;
            double var73 = this.gX - var10;
            double var75 = this.gY - var12;
            if (var70 != Blocks.cPM) {
               var73 = 0.0;
            }

            if (var70 != null && this.aO) {
               var70.a(this.bes, var66, this);
            }

            this.cvy = (float)((double)this.cvy + (double)bt.aG(var71 * var71 + var75 * var75) * 0.6);
            this.cvz = (float)((double)this.cvz + (double)bt.aG(var71 * var71 + var73 * var73 + var75 * var75) * 0.6);
            if (this.cvz > (float)this.cvB && var70.xO() != Material.bhM) {
               this.cvB = (int)this.cvz + 1;
               if (this.isInWater()) {
                  float var80 = bt.aG(this.uf * this.uf * 0.2F + this.ug * this.ug + this.uh * this.uh * 0.2F) * 0.35F;
                  if (var80 > 1.0F) {
                     var80 = 1.0F;
                  }

                  this.a(this.Uo(), var80, 1.0F + (this.tc.nextFloat() - this.tc.nextFloat()) * 0.4F);
               }

               this.a(var66, var70);
            }
         }

         try {
            this.Up();
         } catch (Throwable var56) {
            net.minecraft.crash.a var30 = net.minecraft.crash.a.a(var56, "Checking entity block collision");
            net.minecraft.crash.i var74 = var30.eb("Entity being checked for collision");
            this.a(var74);
            throw new cl(var30);
         }

         boolean var72 = this.Us();
         if (this.bes.v(this.Ve().ah(0.001, 0.001, 0.001))) {
            this.ew(1);
            if (!var72) {
               this.cvT++;
               if (this.cvT == 0) {
                  this.ev(8);
               }
            }
         } else if (this.cvT <= 0) {
            this.cvT = -this.cvS;
         }

         if (var72 && this.cvT > 0) {
            this.a("random.fizz", 0.7F, 1.6F + (this.tc.nextFloat() - this.tc.nextFloat()) * 0.4F);
            this.cvT = -this.cvS;
         }

         this.bes.dGJ.akh();
      }
   }

   private void Un() {
      this.gW = (this.Ve().dwX + this.Ve().dxa) / 2.0;
      this.gX = this.Ve().dwY;
      this.gY = (this.Ve().dwZ + this.Ve().dxc) / 2.0;
   }

   protected String Uo() {
      return "game.neutral.swim";
   }

   protected void Up() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(this.Ve().dwX + 0.001, this.Ve().dwY + 0.001, this.Ve().dwZ + 0.001);
      net.minecraft.util.b var2 = new net.minecraft.util.b(this.Ve().dxa - 0.001, this.Ve().dxb - 0.001, this.Ve().dxc - 0.001);
      if (this.bes.e(var1, var2)) {
         for (int var3 = var1.xf(); var3 <= var2.xf(); var3++) {
            for (int var4 = var1.xg(); var4 <= var2.xg(); var4++) {
               for (int var5 = var1.xj(); var5 <= var2.xj(); var5++) {
                  net.minecraft.util.b var6 = new net.minecraft.util.b(var3, var4, var5);
                  IBlockState var7 = this.bes.L(var6);

                  try {
                     var7.dg().a(this.bes, var6, var7, this);
                  } catch (Throwable var11) {
                     net.minecraft.crash.a var9 = net.minecraft.crash.a.a(var11, "Colliding entity with block");
                     net.minecraft.crash.i var10 = var9.eb("Block being collided with");
                     net.minecraft.crash.i.a(var10, var6, var7);
                     throw new cl(var9);
                  }
               }
            }
         }
      }
   }

   protected void a(net.minecraft.util.b var1, Block var2) {
      Block$SoundType var3 = var2.aVZ;
      if (this.bes.L(var1.arJ()).dg() == Blocks.cPZ) {
         var3 = Blocks.cPZ.aVZ;
         this.a(var3.yE(), var3.getVolume() * 0.15F, var3.yG());
      } else if (!var2.xO().Ah()) {
         this.a(var3.yE(), var3.getVolume() * 0.15F, var3.yG());
      }
   }

   public void a(String var1, float var2, float var3) {
      if (!this.Uq()) {
         this.bes.a(this, var1, var2, var3);
      }
   }

   public boolean Uq() {
      return this.cvY.el(4) == 1;
   }

   public void aE(boolean var1) {
      this.cvY.b(4, (byte)(var1 ? 1 : 0));
   }

   protected boolean Jl() {
      return true;
   }

   protected void a(double var1, boolean var3, Block var4, net.minecraft.util.b var5) {
      if (var3) {
         if (this.cvA > 0.0F) {
            if (var4 != null) {
               var4.a(this.bes, var5, this, this.cvA);
            } else {
               this.r(this.cvA, 1.0F);
            }

            this.cvA = 0.0F;
         }
      } else if (var1 < 0.0) {
         this.cvA = (float)((double)this.cvA - var1);
      }
   }

   public AxisAlignedBB Jp() {
      return null;
   }

   protected void ew(int var1) {
      if (!this.cvX) {
         this.a(net.minecraft.util.ad.dyr, (float)var1);
      }
   }

   public final boolean Ur() {
      return this.cvX;
   }

   public void r(float var1, float var2) {
      if (this.cuY != null) {
         this.cuY.r(var1, var2);
      }
   }

   public boolean Us() {
      return this.cvU
         || this.bes.be(new net.minecraft.util.b(this.gW, this.gX, this.gY))
         || this.bes.be(new net.minecraft.util.b(this.gW, this.gX + (double)this.height, this.gY));
   }

   public boolean isInWater() {
      if (this == net.minecraft.client.d.BL().bki && this.bN.T(100L)) {
         Event_eq var1 = new Event_eq(this.cvU);
         hackclient.rise.a.a.e().d(var1);
         this.cvU = var1.isWater();
         this.bN.aX();
      }

      return this.cvU;
   }

   public boolean Ut() {
      if (this.bes
         .a(
            this.Ve().af(0.0, ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_13) ? -0.4F : 0.0, 0.0).ah(0.001, 0.001, 0.001),
            Material.bhT,
            this,
            0.014
         )) {
         if (!this.cvU && !this.cvW) {
            this.Uu();
         }

         this.cvA = 0.0F;
         this.cvU = true;
         this.cvT = 0;
      } else {
         this.cvU = false;
      }

      return this.cvU;
   }

   protected void Uu() {
      float var1 = bt.aG(this.uf * this.uf * 0.2F + this.ug * this.ug + this.uh * this.uh * 0.2F) * 0.2F;
      if (var1 > 1.0F) {
         var1 = 1.0F;
      }

      this.a(this.Ux(), var1, 1.0F + (this.tc.nextFloat() - this.tc.nextFloat()) * 0.4F);
      float var2 = (float)bt.aI(this.Ve().dwY);

      for (int var3 = 0; (float)var3 < 1.0F + this.width * 20.0F; var3++) {
         float var4 = (this.tc.nextFloat() * 2.0F - 1.0F) * this.width;
         float var5 = (this.tc.nextFloat() * 2.0F - 1.0F) * this.width;
         this.bes
            .a(as.dAq, this.gW + (double)var4, (double)(var2 + 1.0F), this.gY + (double)var5, this.uf, this.ug - (double)(this.tc.nextFloat() * 0.2F), this.uh);
      }

      for (int var6 = 0; (float)var6 < 1.0F + this.width * 20.0F; var6++) {
         float var7 = (this.tc.nextFloat() * 2.0F - 1.0F) * this.width;
         float var8 = (this.tc.nextFloat() * 2.0F - 1.0F) * this.width;
         this.bes.a(as.dAr, this.gW + (double)var7, (double)(var2 + 1.0F), this.gY + (double)var8, this.uf, this.ug, this.uh);
      }
   }

   public void Uv() {
      if (this.isSprinting() && !this.isInWater()) {
         this.Uw();
      }
   }

   protected void Uw() {
      int var1 = bt.aI(this.gW);
      int var2 = bt.aI(this.gX - 0.2F);
      int var3 = bt.aI(this.gY);
      net.minecraft.util.b var4 = new net.minecraft.util.b(var1, var2, var3);
      IBlockState var5 = this.bes.L(var4);
      Block var6 = var5.dg();
      if (var6.xT() != -1) {
         this.bes
            .a(
               as.dAX,
               this.gW + ((double)this.tc.nextFloat() - 0.5) * (double)this.width,
               this.Ve().dwY + 0.1,
               this.gY + ((double)this.tc.nextFloat() - 0.5) * (double)this.width,
               -this.uf * 4.0,
               1.5,
               -this.uh * 4.0,
               Block.a(var5)
            );
      }
   }

   protected String Ux() {
      return "game.neutral.swim.splash";
   }

   public boolean c(Material var1) {
      double var2 = this.gX + (double)this.getEyeHeight();
      net.minecraft.util.b var4 = new net.minecraft.util.b(this.gW, var2, this.gY);
      IBlockState var5 = this.bes.L(var4);
      Block var6 = var5.dg();
      if (var6.xO() == var1) {
         float var7 = BlockLiquid.bb(var5.dg().c(var5)) - 0.11111111F;
         float var8 = (float)(var4.xg() + 1) - var7;
         return var2 < (double)var8;
      } else {
         return false;
      }
   }

   public boolean isInLava() {
      return ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_13)
         ? this.bes.b(this.Ve().af(-0.1F, -0.4F, -0.1F), Material.bhU)
         : !this.cvW && this.cwy != null && this.cwy > 0.0;
   }

   public Vec3 a(double var1, double var3, float var5) {
      double var6 = var1 * var1 + var3 * var3;
      if (var6 < 1.0E-7) {
         return new Vec3(0.0, 0.0, 0.0);
      } else {
         if (var6 > 1.0) {
            var6 = Math.sqrt(var6);
            if (var6 < 1.0E-4) {
               var1 = 0.0;
               var3 = 0.0;
            } else {
               var1 /= var6;
               var3 /= var6;
            }
         }

         var1 *= (double)var5;
         var3 *= (double)var5;
         float var8 = bt.bx(this.pn * (float) (Math.PI / 180.0));
         float var9 = bt.bB(this.pn * (float) (Math.PI / 180.0));
         return new Vec3(var1 * (double)var9 - var3 * (double)var8, 0.0, var3 * (double)var9 + var1 * (double)var8);
      }
   }

   public void a(double var1, double var3, float var5, float var6) {
      double var7 = var1 * var1 + var3 * var3;
      if (!(var7 < 1.0E-7)) {
         if (var7 > 1.0) {
            var7 = Math.sqrt(var7);
            if (var7 < 1.0E-4) {
               var1 = 0.0;
               var3 = 0.0;
            } else {
               var1 /= var7;
               var3 /= var7;
            }
         }

         var1 *= (double)var5;
         var3 *= (double)var5;
         float var9 = bt.bx(var6 * (float) (Math.PI / 180.0));
         float var10 = bt.bB(var6 * (float) (Math.PI / 180.0));
         this.uf += var1 * (double)var10 - var3 * (double)var9;
         this.uh += var3 * (double)var10 + var1 * (double)var9;
      }
   }

   public void l(float var1, float var2, float var3, float var4) {
      float var5 = var1 * var1 + var2 * var2;
      if (!(var5 < 1.0E-4F)) {
         var5 = bt.bK(var5);
         if (var5 < 1.0F) {
            var5 = 1.0F;
         }

         var5 = var3 / var5;
         var1 *= var5;
         var2 *= var5;
         float var6 = bt.bx(var4 * (float) (Math.PI / 180.0));
         float var7 = bt.bB(var4 * (float) (Math.PI / 180.0));
         this.uf += (double)(var1 * var7 - var2 * var6);
         this.uh += (double)(var2 * var7 + var1 * var6);
      }
   }

   public void s(float var1, float var2, float var3) {
      boolean var4 = this == net.minecraft.client.d.BL().bki;
      boolean var5 = ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_14);
      float var6 = this.pn;
      if (var4) {
         if (var5
            && !this.aO
            && ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19_4)
            && !this.isInWater()
            && !this.isInLava()) {
            var3 = aeh.aHu.bki.cLJ.cNa ? (this.isSprinting() ? 0.1F : 0.05F) : (this.isSprinting() ? 0.025999999F : 0.02F);
         }

         Event_ep var7 = new Event_ep(var2, var1, var3, this.pr);
         hackclient.rise.a.a.e().d(var7);
         var1 = var7.getStrafe();
         var2 = var7.getForward();
         var3 = var7.getFriction();
         var6 = var7.getYaw();
         if (var7.isCancelled()) {
            return;
         }
      }

      if (var4 && var5) {
         this.a((double)var1, (double)var2, var3, var6);
      } else {
         this.l(var1, var2, var3, var6);
      }

      if (var4) {
         hackclient.rise.a.a.e().d(new Event_ei());
      }
   }

   public double[] t(float var1, float var2, float var3) {
      float var4 = this.pn;
      float var5 = var1 * var1 + var2 * var2;
      if (var5 >= 1.0E-4F) {
         var5 = bt.bK(var5);
         if (var5 < 1.0F) {
            var5 = 1.0F;
         }

         var5 = var3 / var5;
         var1 *= var5;
         var2 *= var5;
         float var6 = bt.bx(var4 * (float) Math.PI / 180.0F);
         float var7 = bt.bB(var4 * (float) Math.PI / 180.0F);
         return new double[]{(double)(var1 * var7 - var2 * var6), (double)(var2 * var7 + var1 * var6)};
      } else {
         return new double[]{0.0, 0.0};
      }
   }

   public int af(float var1) {
      net.minecraft.util.b var2 = new net.minecraft.util.b(this.gW, this.gX + (double)this.getEyeHeight(), this.gY);
      return this.bes.aJ(var2) ? this.bes.b(var2, 0) : 0;
   }

   public float ag(float var1) {
      net.minecraft.util.b var2 = new net.minecraft.util.b(this.gW, this.gX + (double)this.getEyeHeight(), this.gY);
      return this.bes.aJ(var2) ? this.bes.aR(var2) : 0.0F;
   }

   public void b(World var1) {
      this.bes = var1;
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.aTq = this.gW = var1;
      this.aTr = this.gX = var3;
      this.aTs = this.gY = var5;
      this.cvh = this.pn = var7;
      this.cvj = this.po = var8;
      double var9 = (double)(this.cvh - var7);
      if (var9 < -180.0) {
         this.cvh += 360.0F;
      }

      if (var9 >= 180.0) {
         this.cvh -= 360.0F;
      }

      this.setPosition(this.gW, this.gX, this.gY);
      this.setRotation(var7, var8);
   }

   public void a(net.minecraft.util.b var1, float var2, float var3) {
      this.b((double)var1.xf() + 0.5, (double)var1.xg(), (double)var1.xj() + 0.5, var2, var3);
   }

   public void b(double var1, double var3, double var5, float var7, float var8) {
      this.cvC = this.aTq = this.gW = var1;
      this.cvD = this.aTr = this.gX = var3;
      this.cvE = this.aTs = this.gY = var5;
      this.pn = var7;
      this.po = var8;
      this.setPosition(this.gW, this.gX, this.gY);
   }

   public float T(Entity var1) {
      float var2 = (float)(this.gW - var1.gW);
      float var3 = (float)(this.gX - var1.gX);
      float var4 = (float)(this.gY - var1.gY);
      return bt.bK(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public double O(double var1, double var3, double var5) {
      double var7 = this.gW - var1;
      double var9 = this.gX - var3;
      double var11 = this.gY - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double aa(net.minecraft.util.b var1) {
      return var1.ao(this.gW, this.gX, this.gY);
   }

   public double ab(net.minecraft.util.b var1) {
      return var1.aq(this.gW, this.gX, this.gY);
   }

   public double getDistance(double var1, double var3, double var5) {
      double var7 = this.gW - var1;
      double var9 = this.gX - var3;
      double var11 = this.gY - var5;
      return (double)bt.aG(var7 * var7 + var9 * var9 + var11 * var11);
   }

   public double U(Entity var1) {
      double var2 = this.gW - var1.gW;
      double var4 = this.gX - var1.gX;
      double var6 = this.gY - var1.gY;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public void n(EntityPlayer var1) {
   }

   public void V(Entity var1) {
      if (var1.cuY != this && var1.cva != this && !var1.cvK && !this.cvK) {
         double var2 = var1.gW - this.gW;
         double var4 = var1.gY - this.gY;
         double var6 = bt.y(var2, var4);
         if (var6 >= 0.01F) {
            var6 = (double)bt.aG(var6);
            var2 /= var6;
            var4 /= var6;
            double var8 = 1.0 / var6;
            if (var8 > 1.0) {
               var8 = 1.0;
            }

            var2 *= var8;
            var4 *= var8;
            var2 *= 0.05F;
            var4 *= 0.05F;
            var2 *= (double)(1.0F - this.cvL);
            var4 *= (double)(1.0F - this.cvL);
            if (this.cuY == null) {
               this.P(-var2, 0.0, -var4);
            }

            if (var1.cuY == null) {
               var1.P(var2, 0.0, var4);
            }
         }
      }
   }

   public void P(double var1, double var3, double var5) {
      this.uf += var1;
      this.ug += var3;
      this.uh += var5;
      this.cwg = true;
   }

   protected void Uy() {
      this.cvt = true;
   }

   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         this.Uy();
         return false;
      }
   }

   public Vec3 O(float var1) {
      if (var1 == 1.0F) {
         return this.t(this.po, this.pn);
      } else {
         float var2 = this.cvj + (this.po - this.cvj) * var1;
         float var3 = this.cvh + (this.pn - this.cvh) * var1;
         return this.t(var2, var3);
      }
   }

   public Vec3 s(float var1, float var2) {
      return this.t(var2, var1);
   }

   public final Vec3 t(float var1, float var2) {
      float var3 = bt.bB(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = bt.bx(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = -bt.bB(-var1 * (float) (Math.PI / 180.0));
      float var6 = bt.bx(-var1 * (float) (Math.PI / 180.0));
      return new Vec3((double)(var4 * var5), (double)var6, (double)(var3 * var5));
   }

   public Vector3d Uz() {
      return new Vector3d(this.gW, this.gX, this.gY);
   }

   public Vec3 aQ(float var1) {
      return new Vec3(this.gW, this.gX + (double)this.getEyeHeight(), this.gY);
   }

   public ce b(double var1, float var3) {
      Vec3 var4 = this.aQ(var3);
      Vec3 var5 = this.O(var3);
      Vec3 var6 = var4.an(var5.dDW * var1, var5.dDX * var1, var5.dDY * var1);
      return this.bes.a(var4, var6, false, false, true);
   }

   public ce a(double var1, float var3, float var4) {
      Vec3 var5 = this.aQ(1.0F);
      Vec3 var6 = this.s(var3, var4);
      Vec3 var7 = var5.an(var6.dDW * var1, var6.dDX * var1, var6.dDY * var1);
      return this.bes.a(var5, var7, false, false, true);
   }

   public boolean UA() {
      return false;
   }

   public boolean Jq() {
      return false;
   }

   public void b(Entity var1, int var2) {
   }

   public boolean Q(double var1, double var3, double var5) {
      double var7 = this.gW - var1;
      double var9 = this.gX - var3;
      double var11 = this.gY - var5;
      double var13 = var7 * var7 + var9 * var9 + var11 * var11;
      return this.aq(var13);
   }

   public boolean aq(double var1) {
      double var3 = this.Ve().arH();
      if (Double.isNaN(var3)) {
         var3 = 1.0;
      }

      var3 = var3 * 64.0 * this.cuW;
      return var1 < var3 * var3;
   }

   public boolean j(net.minecraft.nbt.n var1) {
      String var2 = this.UC();
      if (!this.cvw && var2 != null) {
         var1.R("id", var2);
         this.b(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean k(net.minecraft.nbt.n var1) {
      String var2 = this.UC();
      if (!this.cvw && var2 != null && this.cuY == null) {
         var1.R("id", var2);
         this.b(var1);
         return true;
      } else {
         return false;
      }
   }

   public void b(net.minecraft.nbt.n var1) {
      try {
         var1.b("Pos", this.b(this.gW, this.gX, this.gY));
         var1.b("Motion", this.b(this.uf, this.ug, this.uh));
         var1.b("Rotation", this.e(this.pn, this.po));
         var1.a("FallDistance", this.cvA);
         var1.a("Fire", (short)this.cvT);
         var1.a("Air", (short)this.UO());
         var1.o("OnGround", this.aO);
         var1.B("Dimension", this.cwk);
         var1.o("Invulnerable", this.cwp);
         var1.B("PortalCooldown", this.cwh);
         var1.d("UUIDMost", this.UX().getMostSignificantBits());
         var1.d("UUIDLeast", this.UX().getLeastSignificantBits());
         if (this.UZ() != null && this.UZ().length() > 0) {
            var1.R("CustomName", this.UZ());
            var1.o("CustomNameVisible", this.Va());
         }

         this.cws.g(var1);
         if (this.Uq()) {
            var1.o("Silent", this.Uq());
         }

         this.d(var1);
         if (this.cva != null) {
            net.minecraft.nbt.n var2 = new net.minecraft.nbt.n();
            if (this.cva.j(var2)) {
               var1.b("Riding", var2);
            }
         }
      } catch (Throwable var5) {
         net.minecraft.crash.a var3 = net.minecraft.crash.a.a(var5, "Saving entity NBT");
         net.minecraft.crash.i var4 = var3.eb("Entity being saved");
         this.a(var4);
         throw new cl(var3);
      }
   }

   public void a(net.minecraft.nbt.n var1) {
      try {
         net.minecraft.nbt.v var2 = var1.D("Pos", 6);
         net.minecraft.nbt.v var6 = var1.D("Motion", 6);
         net.minecraft.nbt.v var7 = var1.D("Rotation", 5);
         this.uf = var6.gk(0);
         this.ug = var6.gk(1);
         this.uh = var6.gk(2);
         if (Math.abs(this.uf) > 10.0) {
            this.uf = 0.0;
         }

         if (Math.abs(this.ug) > 10.0) {
            this.ug = 0.0;
         }

         if (Math.abs(this.uh) > 10.0) {
            this.uh = 0.0;
         }

         this.aTq = this.cvC = this.gW = var2.gk(0);
         this.aTr = this.cvD = this.gX = var2.gk(1);
         this.aTs = this.cvE = this.gY = var2.gk(2);
         this.cvh = this.pn = var7.gl(0);
         this.cvj = this.po = var7.gl(1);
         this.aR(this.pn);
         this.aS(this.pn);
         this.cvA = var1.eL("FallDistance");
         this.cvT = var1.eI("Fire");
         this.ey(var1.eI("Air"));
         this.aO = var1.eR("OnGround");
         this.cwk = var1.eJ("Dimension");
         this.cwp = var1.eR("Invulnerable");
         this.cwh = var1.eJ("PortalCooldown");
         if (var1.C("UUIDMost", 4) && var1.C("UUIDLeast", 4)) {
            this.cwq = new UUID(var1.eK("UUIDMost"), var1.eK("UUIDLeast"));
         } else if (var1.C("UUID", 8)) {
            this.cwq = UUID.fromString(var1.eN("UUID"));
         }

         this.setPosition(this.gW, this.gX, this.gY);
         this.setRotation(this.pn, this.po);
         if (var1.C("CustomName", 8) && var1.eN("CustomName").length() > 0) {
            this.ef(var1.eN("CustomName"));
         }

         this.aG(var1.eR("CustomNameVisible"));
         this.cws.f(var1);
         this.aE(var1.eR("Silent"));
         this.e(var1);
         if (this.UB()) {
            this.setPosition(this.gW, this.gX, this.gY);
         }
      } catch (Throwable var5) {
         net.minecraft.crash.a var3 = net.minecraft.crash.a.a(var5, "Loading entity NBT");
         net.minecraft.crash.i var4 = var3.eb("Entity being loaded");
         this.a(var4);
         throw new cl(var3);
      }
   }

   protected boolean UB() {
      return true;
   }

   protected final String UC() {
      return n.ae(this);
   }

   protected abstract void e(net.minecraft.nbt.n var1);

   protected abstract void d(net.minecraft.nbt.n var1);

   public void UD() {
   }

   protected net.minecraft.nbt.v b(double... var1) {
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (double var6 : var1) {
         var2.a(new net.minecraft.nbt.q(var6));
      }

      return var2;
   }

   protected net.minecraft.nbt.v e(float... var1) {
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (float var6 : var1) {
         var2.a(new net.minecraft.nbt.s(var6));
      }

      return var2;
   }

   public net.minecraft.entity.item.i d(Item var1, int var2) {
      return this.a(var1, var2, 0.0F);
   }

   public net.minecraft.entity.item.i a(Item var1, int var2, float var3) {
      return this.a(new ItemStack(var1, var2, 0), var3);
   }

   public net.minecraft.entity.item.i a(ItemStack var1, float var2) {
      if (var1.dap != 0 && var1.bP() != null) {
         net.minecraft.entity.item.i var3 = new net.minecraft.entity.item.i(this.bes, this.gW, this.gX + (double)var2, this.gY, var1);
         var3.YZ();
         this.bes.H(var3);
         return var3;
      } else {
         return null;
      }
   }

   public boolean UE() {
      return !this.cvw;
   }

   public boolean UF() {
      if (this.cvK) {
         return false;
      } else {
         net.minecraft.util.g var1 = new net.minecraft.util.g(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

         for (int var2 = 0; var2 < 8; var2++) {
            int var3 = bt.aI(this.gX + (double)(((float)((var2 >> 0) % 2) - 0.5F) * 0.1F) + (double)this.getEyeHeight());
            int var4 = bt.aI(this.gW + (double)(((float)((var2 >> 1) % 2) - 0.5F) * this.width * 0.8F));
            int var5 = bt.aI(this.gY + (double)(((float)((var2 >> 2) % 2) - 0.5F) * this.width * 0.8F));
            if (var1.xf() != var4 || var1.xg() != var3 || var1.xj() != var5) {
               var1.E(var4, var3, var5);
               if (this.bes.L(var1).dg().xR()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean o(EntityPlayer var1) {
      return false;
   }

   public AxisAlignedBB W(Entity var1) {
      return null;
   }

   public void UG() {
      if (this.cva.cvw) {
         this.cva = null;
      } else {
         this.uf = 0.0;
         this.ug = 0.0;
         this.uh = 0.0;
         this.DY();
         if (this.cva != null) {
            this.cva.UH();
            this.cwa = this.cwa + (double)(this.cva.pn - this.cva.cvh);
            this.cvZ = this.cvZ + (double)(this.cva.po - this.cva.cvj);

            while (this.cwa >= 180.0) {
               this.cwa -= 360.0;
            }

            while (this.cwa < -180.0) {
               this.cwa += 360.0;
            }

            while (this.cvZ >= 180.0) {
               this.cvZ -= 360.0;
            }

            while (this.cvZ < -180.0) {
               this.cvZ += 360.0;
            }

            double var1 = this.cwa * 0.5;
            double var3 = this.cvZ * 0.5;
            float var5 = 10.0F;
            if (var1 > (double)var5) {
               var1 = (double)var5;
            }

            if (var1 < (double)(-var5)) {
               var1 = (double)(-var5);
            }

            if (var3 > (double)var5) {
               var3 = (double)var5;
            }

            if (var3 < (double)(-var5)) {
               var3 = (double)(-var5);
            }

            this.cwa -= var1;
            this.cvZ -= var3;
         }
      }
   }

   public void UH() {
      if (this.cuY != null) {
         this.cuY.setPosition(this.gW, this.gX + this.UI() + this.cuY.Mv(), this.gY);
      }
   }

   public double Mv() {
      return 0.0;
   }

   public double UI() {
      return (double)this.height * 0.75;
   }

   public void E(Entity var1) {
      this.cvZ = 0.0;
      this.cwa = 0.0;
      if (var1 == null) {
         if (this.cva != null) {
            this.b(this.cva.gW, this.cva.Ve().dwY + (double)this.cva.height, this.cva.gY, this.pn, this.po);
            this.cva.cuY = null;
         }

         this.cva = null;
      } else {
         if (this.cva != null) {
            this.cva.cuY = null;
         }

         if (var1 != null) {
            for (Entity var2 = var1.cva; var2 != null; var2 = var2.cva) {
               if (var2 == this) {
                  return;
               }
            }
         }

         this.cva = var1;
         var1.cuY = this;
      }
   }

   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.setPosition(var1, var3, var5);
      this.setRotation(var7, var8);
      List var11 = this.bes.a(this, this.Ve().ah(0.03125, 0.0, 0.03125));
      if (!var11.isEmpty()) {
         double var12 = 0.0;

         for (AxisAlignedBB var15 : var11) {
            if (var15.dxb > var12) {
               var12 = var15.dxb;
            }
         }

         var3 += var12 - this.Ve().dwY;
         this.setPosition(var1, var3, var5);
      }
   }

   public float UJ() {
      return ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47 ? 0.1F : 0.0F;
   }

   public Vec3 UK() {
      return null;
   }

   public void ac(net.minecraft.util.b var1) {
      if (this.cwh > 0) {
         this.cwh = this.UL();
      } else {
         if (!this.bes.dGM && !var1.equals(this.cwm)) {
            this.cwm = var1;
            BlockPattern$PatternHelper var2 = Blocks.cQq.M(this.bes, var1);
            double var3 = var2.AR().atx() == net.minecraft.util.ap.dzX ? (double)var2.AQ().xj() : (double)var2.AQ().xf();
            double var5 = var2.AR().atx() == net.minecraft.util.ap.dzX ? this.gY : this.gW;
            var5 = Math.abs(bt.al(var5 - (double)(var2.AR().atp().atn() == net.minecraft.util.aq.dAf ? 1 : 0), var3, var3 - (double)var2.AT()));
            double var7 = bt.al(this.gX - 1.0, (double)var2.AQ().xg(), (double)(var2.AQ().xg() - var2.AU()));
            this.cwn = new Vec3(var5, var7, 0.0);
            this.cwo = var2.AR();
         }

         this.cwi = true;
      }
   }

   public int UL() {
      return 300;
   }

   public void R(double var1, double var3, double var5) {
      this.uf = var1;
      this.ug = var3;
      this.uh = var5;
   }

   public void a(byte var1) {
   }

   public void UM() {
   }

   public ItemStack[] UN() {
      return null;
   }

   public void c(int var1, ItemStack var2) {
   }

   public boolean isBurning() {
      boolean var1 = this.bes != null && this.bes.dGM;
      return !this.cvX && (this.cvT > 0 || var1 && this.ex(0));
   }

   public boolean isRiding() {
      return this.cva != null;
   }

   public boolean isSneaking() {
      return this.ex(1);
   }

   public void setSneaking(boolean var1) {
      this.l(1, var1);
   }

   public boolean isSprinting() {
      return this.ex(3);
   }

   public void setSprinting(boolean var1) {
      this.l(3, var1);
   }

   public boolean isInvisible() {
      return this.ex(5);
   }

   public boolean p(EntityPlayer var1) {
      return var1.DL() ? false : this.isInvisible();
   }

   public void al(boolean var1) {
      this.l(5, var1);
   }

   public boolean isEating() {
      return this.ex(4);
   }

   public void aF(boolean var1) {
      this.l(4, var1);
   }

   protected boolean ex(int var1) {
      return (this.cvY.el(0) & 1 << var1) != 0;
   }

   public void l(int var1, boolean var2) {
      byte var3 = this.cvY.el(0);
      if (var2) {
         this.cvY.b(0, (byte)(var3 | 1 << var1));
      } else {
         this.cvY.b(0, (byte)(var3 & ~(1 << var1)));
      }
   }

   public int UO() {
      return this.cvY.em(1);
   }

   public void ey(int var1) {
      this.cvY.b(1, (short)var1);
   }

   public void b(net.minecraft.entity.effect.a var1) {
      this.a(net.minecraft.util.ad.dys, 5.0F);
      this.cvT++;
      if (this.cvT == 0) {
         this.ev(8);
      }
   }

   public void R(EntityLivingBase var1) {
   }

   protected boolean z(double var1, double var3, double var5) {
      net.minecraft.util.b var7 = new net.minecraft.util.b(var1, var3, var5);
      double var8 = var1 - (double)var7.xf();
      double var10 = var3 - (double)var7.xg();
      double var12 = var5 - (double)var7.xj();
      List var14 = this.bes.r(this.Ve());
      if (var14.isEmpty() && !this.bes.aV(var7)) {
         return false;
      } else {
         byte var15 = 3;
         double var16 = 9999.0;
         if (!this.bes.aV(var7.arN()) && var8 < var16) {
            var16 = var8;
            var15 = 0;
         }

         if (!this.bes.aV(var7.arO()) && 1.0 - var8 < var16) {
            var16 = 1.0 - var8;
            var15 = 1;
         }

         if (!this.bes.aV(var7.arJ()) && 1.0 - var10 < var16) {
            var16 = 1.0 - var10;
            var15 = 3;
         }

         if (!this.bes.aV(var7.arL()) && var12 < var16) {
            var16 = var12;
            var15 = 4;
         }

         if (!this.bes.aV(var7.arM()) && 1.0 - var12 < var16) {
            var16 = 1.0 - var12;
            var15 = 5;
         }

         float var18 = this.tc.nextFloat() * 0.2F + 0.1F;
         if (var15 == 0) {
            this.uf = (double)(-var18);
         }

         if (var15 == 1) {
            this.uf = (double)var18;
         }

         if (var15 == 3) {
            this.ug = (double)var18;
         }

         if (var15 == 4) {
            this.uh = (double)(-var18);
         }

         if (var15 == 5) {
            this.uh = (double)var18;
         }

         return true;
      }
   }

   public void UP() {
      this.cvu = true;
      this.cvA = 0.0F;
   }

   @Override
   public String yH() {
      if (this.yI()) {
         return this.UZ();
      } else {
         String var1 = n.ae(this);
         if (var1 == null) {
            var1 = "generic";
         }

         return cr.go("entity." + var1 + ".name");
      }
   }

   public Entity[] UQ() {
      return null;
   }

   public boolean X(Entity var1) {
      return this == var1;
   }

   public float UR() {
      return 0.0F;
   }

   public void aR(float var1) {
   }

   public void aS(float var1) {
   }

   public boolean Jo() {
      return true;
   }

   public boolean Y(Entity var1) {
      return false;
   }

   @Override
   public String toString() {
      return String.format(
         "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]",
         this.getClass().getSimpleName(),
         this.yH(),
         this.cuU,
         this.bes == null ? "~NULL~" : this.bes.awt().alZ(),
         this.gW,
         this.gX,
         this.gY
      );
   }

   public boolean a(net.minecraft.util.ad var1) {
      return this.cwp && var1 != net.minecraft.util.ad.dyA && !var1.atc();
   }

   public void Z(Entity var1) {
      this.b(var1.gW, var1.gX, var1.gY, var1.pn, var1.po);
   }

   public void aa(Entity var1) {
      net.minecraft.nbt.n var2 = new net.minecraft.nbt.n();
      var1.b(var2);
      this.a(var2);
      this.cwh = var1.cwh;
      this.cwm = var1.cwm;
      this.cwn = var1.cwn;
      this.cwo = var1.cwo;
   }

   public void ez(int var1) {
      if (!this.bes.dGM && !this.cvw) {
         this.bes.dGJ.fb("changeDimension");
         MinecraftServer var2 = MinecraftServer.age();
         int var3 = this.cwk;
         net.minecraft.world.ai var4 = var2.ha(var3);
         net.minecraft.world.ai var5 = var2.ha(var1);
         this.cwk = var1;
         if (var3 == 1 && var1 == 1) {
            var5 = var2.ha(0);
            this.cwk = 0;
         }

         this.bes.I(this);
         this.cvw = false;
         this.bes.dGJ.fb("reposition");
         var2.amq().a(this, var3, var4, var5);
         this.bes.dGJ.fd("reloading");
         Entity var6 = n.a(n.ae(this), var5);
         if (var6 != null) {
            var6.aa(this);
            if (var3 == 1 && var1 == 1) {
               net.minecraft.util.b var7 = this.bes.aT(var5.awq());
               var6.a(var7, var6.pn, var6.po);
            }

            var5.H(var6);
         }

         this.cvw = true;
         this.bes.dGJ.akh();
         var4.awX();
         var5.awX();
         this.bes.dGJ.akh();
      }
   }

   public float a(net.minecraft.world.h var1, World var2, net.minecraft.util.b var3, IBlockState var4) {
      return var4.dg().B(this);
   }

   public boolean a(net.minecraft.world.h var1, World var2, net.minecraft.util.b var3, IBlockState var4, float var5) {
      return true;
   }

   public int US() {
      return 3;
   }

   public Vec3 UT() {
      return this.cwn;
   }

   public ao UU() {
      return this.cwo;
   }

   public boolean UV() {
      return false;
   }

   public void a(net.minecraft.crash.i var1) {
      var1.a("Entity Type", new d(this));
      var1.b("Entity ID", this.cuU);
      var1.a("Entity Name", new e(this));
      var1.b("Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.gW, this.gX, this.gY));
      var1.b("Entity's Block location", net.minecraft.crash.i.M((double)bt.aI(this.gW), (double)bt.aI(this.gX), (double)bt.aI(this.gY)));
      var1.b("Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.uf, this.ug, this.uh));
      var1.a("Entity's Rider", new f(this));
      var1.a("Entity's Vehicle", new g(this));
   }

   public boolean UW() {
      return this.isBurning();
   }

   public UUID UX() {
      return this.cwq;
   }

   public boolean UY() {
      return true;
   }

   @Override
   public ba yJ() {
      net.minecraft.util.s var1 = new net.minecraft.util.s(this.yH());
      var1.asb().a(this.Vd());
      var1.asb().ge(this.UX().toString());
      return var1;
   }

   public void ef(String var1) {
      this.cvY.b(2, var1);
   }

   public String UZ() {
      return this.cvY.ep(2);
   }

   public boolean yI() {
      return this.cvY.ep(2).length() > 0;
   }

   public void aG(boolean var1) {
      this.cvY.b(3, (byte)(var1 ? 1 : 0));
   }

   public boolean Va() {
      return this.cvY.el(3) == 1;
   }

   public void S(double var1, double var3, double var5) {
      this.b(var1, var3, var5, this.pn, this.po);
   }

   public boolean Vb() {
      return this.Va();
   }

   public void eA(int var1) {
   }

   public ao aT(float var1) {
      return net.minecraft.util.ao.hz(bt.aI((double)(var1 * 4.0F / 360.0F) + 0.5) & 3);
   }

   public ao Vc() {
      return this.aT(this.pn);
   }

   protected net.minecraft.event.c Vd() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      String var2 = n.ae(this);
      var1.R("id", this.UX().toString());
      if (var2 != null) {
         var1.R("type", var2);
      }

      var1.R("name", this.yH());
      return new net.minecraft.event.c(net.minecraft.event.d.cOnn, new net.minecraft.util.s(var1.toString()));
   }

   public boolean a(net.minecraft.entity.player.e var1) {
      return true;
   }

   public AxisAlignedBB Ve() {
      return this.jK;
   }

   public void n(AxisAlignedBB var1) {
      this.jK = var1;
   }

   public float getEyeHeight() {
      return this.height * 0.85F;
   }

   public boolean Vf() {
      return this.cvv;
   }

   public void aH(boolean var1) {
      this.cvv = var1;
   }

   public boolean f(int var1, ItemStack var2) {
      return false;
   }

   @Override
   public void a(ba var1) {
   }

   @Override
   public boolean c(int var1, String var2) {
      return true;
   }

   @Override
   public net.minecraft.util.b yY() {
      return new net.minecraft.util.b(this.gW, this.gX + 0.5, this.gY);
   }

   @Override
   public Vec3 SP() {
      return new Vec3(this.gW, this.gX, this.gY);
   }

   @Override
   public World SQ() {
      return this.bes;
   }

   @Override
   public Entity SR() {
      return this;
   }

   @Override
   public boolean SS() {
      return false;
   }

   @Override
   public void a(net.minecraft.command.ad var1, int var2) {
      this.cws.a(this, var1, var2);
   }

   public net.minecraft.command.ab Vg() {
      return this.cws;
   }

   public void ab(Entity var1) {
      this.cws.a(var1.Vg());
   }

   public net.minecraft.nbt.n Vh() {
      return null;
   }

   public void l(net.minecraft.nbt.n var1) {
   }

   public boolean a(EntityPlayer var1, Vec3 var2) {
      return false;
   }

   public boolean Vi() {
      return false;
   }

   protected void c(EntityLivingBase var1, Entity var2) {
      if (var2 instanceof EntityLivingBase) {
         net.minecraft.enchantment.l.a((EntityLivingBase)var2, var1);
      }

      net.minecraft.enchantment.l.b(var1, var2);
   }
}
