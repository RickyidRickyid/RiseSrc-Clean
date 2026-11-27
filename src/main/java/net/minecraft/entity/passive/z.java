package net.minecraft.entity.passive;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.al;
import net.minecraft.entity.ai.ap;
import net.minecraft.entity.ai.aq;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.ba;
import net.minecraft.entity.ai.bb;
import net.minecraft.entity.ai.bc;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.ai.bf;
import net.minecraft.entity.monster.at;
import net.minecraft.entity.monster.aw;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.as;
import net.minecraft.world.World;

public class z extends net.minecraft.entity.h implements net.minecraft.entity.ae, net.minecraft.entity.af {
   private int cKH;
   private boolean cKI;
   private boolean cKJ;
   net.minecraft.village.c cDv;
   private EntityPlayer cKK;
   private net.minecraft.village.b cKL;
   private int cKM;
   private boolean cKN;
   private boolean cKO;
   private int cKP;
   private String cKQ;
   private int cKR;
   private int cKS;
   private boolean cKT;
   private boolean cKU;
   private final net.minecraft.inventory.ad cKV = new net.minecraft.inventory.ad("Items", false, 8);
   private static final ab[][][][] cKW = new ab[][][][]{
      {
            {
                  {new aa(Items.cTi, new ag(18, 22)), new aa(Items.cVm, new ag(15, 19)), new aa(Items.cVl, new ag(15, 19)), new af(Items.cTj, new ag(-4, -2))},
                  {new aa(Item.I(Blocks.cQm), new ag(8, 13)), new af(Items.cVu, new ag(-3, -2))},
                  {new aa(Item.I(Blocks.cQC), new ag(7, 12)), new af(Items.cSy, new ag(-5, -7))},
                  {new af(Items.cUw, new ag(-6, -10)), new af(Items.cUt, new ag(1, 1))}
            },
            {
                  {new aa(Items.cSZ, new ag(15, 20)), new aa(Items.cSB, new ag(16, 24)), new ac(Items.cUo, new ag(6, 6), Items.cUp, new ag(6, 6))},
                  {new ae(Items.cUl, new ag(7, 8))}
            },
            {
                  {new aa(Item.I(Blocks.cPd), new ag(16, 22)), new af(Items.cUy, new ag(3, 4))},
                  {
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 0), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 1), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 2), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 3), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 4), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 5), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 6), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 7), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 8), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 9), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 10), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 11), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 12), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 13), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 14), new ag(1, 2)),
                        new af(new ItemStack(Item.I(Blocks.cPd), 1, 15), new ag(1, 2))
                  }
            },
            {
                  {new aa(Items.cSZ, new ag(15, 20)), new af(Items.cSA, new ag(-12, -8))},
                  {new af(Items.cSz, new ag(2, 3)), new ac(Item.I(Blocks.cOF), new ag(10, 10), Items.cTE, new ag(6, 10))}
            }
      },
      {
            {
                  {new aa(Items.cUe, new ag(24, 36)), new ad()},
                  {new aa(Items.cUf, new ag(8, 10)), new af(Items.cUk, new ag(10, 12)), new af(Item.I(Blocks.cPp), new ag(3, 4))},
                  {new aa(Items.cVh, new ag(2, 2)), new af(Items.cUm, new ag(10, 12)), new af(Item.I(Blocks.cOO), new ag(-5, -3))},
                  {new ad()},
                  {new ad()},
                  {new af(Items.cVI, new ag(20, 22))}
            }
      },
      {
            {
                  {new aa(Items.cUN, new ag(36, 40)), new aa(Items.cSE, new ag(8, 10))},
                  {new af(Items.cTW, new ag(-4, -1)), new af(new ItemStack(Items.cUq, 1, net.minecraft.item.b.cYd.aea()), new ag(-2, -1))},
                  {new af(Items.cVb, new ag(7, 11)), new af(Item.I(Blocks.cQp), new ag(-3, -1))},
                  {new af(Items.cVe, new ag(3, 11))}
            }
      },
      {
            {
                  {new aa(Items.cSB, new ag(16, 24)), new af(Items.cTs, new ag(4, 6))},
                  {new aa(Items.cSD, new ag(7, 9)), new af(Items.cTt, new ag(10, 14))},
                  {new aa(Items.cSC, new ag(3, 4)), new ae(Items.cTx, new ag(16, 19))},
                  {new af(Items.cTr, new ag(5, 7)), new af(Items.cTq, new ag(9, 11)), new af(Items.cTo, new ag(5, 7)), new af(Items.cTp, new ag(11, 15))}
            },
            {
                  {new aa(Items.cSB, new ag(16, 24)), new af(Items.cSw, new ag(6, 8))},
                  {new aa(Items.cSD, new ag(7, 9)), new ae(Items.cSF, new ag(9, 10))},
                  {new aa(Items.cSC, new ag(3, 4)), new ae(Items.cSO, new ag(12, 15)), new ae(Items.cSR, new ag(9, 12))}
            },
            {
                  {new aa(Items.cSB, new ag(16, 24)), new ae(Items.cSu, new ag(5, 7))},
                  {new aa(Items.cSD, new ag(7, 9)), new ae(Items.cSv, new ag(9, 11))},
                  {new aa(Items.cSC, new ag(3, 4)), new ae(Items.cSQ, new ag(12, 15))}
            }
      },
      {
            {
                  {new aa(Items.cUC, new ag(14, 18)), new aa(Items.cUE, new ag(14, 18))},
                  {new aa(Items.cSB, new ag(16, 24)), new af(Items.cUD, new ag(-7, -5)), new af(Items.cUF, new ag(-8, -6))}
            },
            {{new aa(Items.cTZ, new ag(9, 12)), new af(Items.cTm, new ag(2, 4))}, {new ae(Items.cTl, new ag(7, 12))}, {new af(Items.cTU, new ag(8, 10))}}
      }
   };

   public z(World var1) {
      this(var1, 0);
   }

   public z(World var1, int var2) {
      super(var1);
      this.fA(var2);
      this.p(0.6F, 1.8F);
      ((net.minecraft.pathfinding.f)this.VG()).bS(true);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(0, new au(this));
      this.cxn.a(1, new net.minecraft.entity.ai.c<>(this, net.minecraft.entity.monster.au.class, 8.0F, 0.6, 0.6));
      this.cxn.a(1, new ba(this));
      this.cxn.a(1, new net.minecraft.entity.ai.x(this));
      this.cxn.a(2, new net.minecraft.entity.ai.ab(this));
      this.cxn.a(3, new aq(this));
      this.cxn.a(4, new al(this, true));
      this.cxn.a(5, new net.minecraft.entity.ai.ae(this, 0.6));
      this.cxn.a(6, new bc(this));
      this.cxn.a(7, new net.minecraft.entity.ai.r(this));
      this.cxn.a(9, new bf(this, EntityPlayer.class, 3.0F, 1.0F));
      this.cxn.a(9, new bb(this));
      this.cxn.a(9, new bd(this, 0.6));
      this.cxn.a(10, new be(this, net.minecraft.entity.p.class, 8.0F));
      this.aJ(true);
   }

   private void acb() {
      if (!this.cKU) {
         this.cKU = true;
         if (this.Vl()) {
            this.cxn.a(8, new ap(this, 0.32));
         } else if (this.acc() == 0) {
            this.cxn.a(6, new net.minecraft.entity.ai.u(this, 0.6));
         }
      }
   }

   @Override
   protected void Vk() {
      if (this.acc() == 0) {
         this.cxn.a(8, new net.minecraft.entity.ai.u(this, 0.6));
      }

      super.Vk();
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czI).as(0.5);
   }

   @Override
   protected void VR() {
      if (--this.cKH <= 0) {
         net.minecraft.util.b var1 = new net.minecraft.util.b(this);
         this.bes.awE().aw(var1);
         this.cKH = 70 + this.tc.nextInt(50);
         this.cDv = this.bes.awE().e(var1, 32);
         if (this.cDv == null) {
            this.Vs();
         } else {
            net.minecraft.util.b var2 = this.cDv.auY();
            this.c(var2, (int)((float)this.cDv.auZ() * 1.0F));
            if (this.cKT) {
               this.cKT = false;
               this.cDv.hY(5);
            }
         }
      }

      if (!this.acf() && this.cKM > 0) {
         this.cKM--;
         if (this.cKM <= 0) {
            if (this.cKN) {
               for (net.minecraft.village.a var4 : this.cKL) {
                  if (var4.auR()) {
                     var4.hW(this.tc.nextInt(6) + this.tc.nextInt(6) + 2);
                  }
               }

               this.acg();
               this.cKN = false;
               if (this.cDv != null && this.cKQ != null) {
                  this.bes.a(this, (byte)14);
                  this.cDv.H(this.cKQ, 1);
               }
            }

            this.b(new net.minecraft.potion.d(net.minecraft.potion.a.djV.dkr, 200, 0));
         }
      }

      super.VR();
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      boolean var3 = var2 != null && var2.bP() == Items.cVd;
      if (!var3 && this.UE() && !this.acf() && !this.Vl()) {
         if (!this.bes.dGM && (this.cKL == null || this.cKL.size() > 0)) {
            this.s(var1);
            var1.a(this);
         }

         var1.a(net.minecraft.stats.n.dtw);
         return true;
      } else {
         return super.q(var1);
      }
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, 0);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("Profession", this.acc());
      var1.B("Riches", this.cKP);
      var1.B("Career", this.cKR);
      var1.B("CareerLevel", this.cKS);
      var1.o("Willing", this.cKO);
      if (this.cKL != null) {
         var1.b("Offers", this.cKL.auV());
      }

      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.cKV.Zu(); var3++) {
         ItemStack var4 = this.cKV.fi(var3);
         if (var4 != null) {
            var2.a(var4.t(new net.minecraft.nbt.n()));
         }
      }

      var1.b("Inventory", var2);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.fA(var1.eJ("Profession"));
      this.cKP = var1.eJ("Riches");
      this.cKR = var1.eJ("Career");
      this.cKS = var1.eJ("CareerLevel");
      this.cKO = var1.eR("Willing");
      if (var1.C("Offers", 10)) {
         net.minecraft.nbt.n var2 = var1.eQ("Offers");
         this.cKL = new net.minecraft.village.b(var2);
      }

      net.minecraft.nbt.v var5 = var1.D("Inventory", 10);

      for (int var3 = 0; var3 < var5.afE(); var3++) {
         ItemStack var4 = ItemStack.s(var5.gi(var3));
         if (var4 != null) {
            this.cKV.ak(var4);
         }
      }

      this.aJ(true);
      this.acb();
   }

   @Override
   protected boolean VP() {
      return false;
   }

   @Override
   protected String VN() {
      return this.acf() ? "mob.villager.haggle" : "mob.villager.idle";
   }

   @Override
   protected String Wz() {
      return "mob.villager.hit";
   }

   @Override
   protected String WA() {
      return "mob.villager.death";
   }

   public void fA(int var1) {
      this.cvY.b(16, var1);
   }

   public int acc() {
      return Math.max(this.cvY.en(16) % 5, 0);
   }

   public boolean acd() {
      return this.cKI;
   }

   public void bE(boolean var1) {
      this.cKI = var1;
   }

   public void bF(boolean var1) {
      this.cKJ = var1;
   }

   public boolean ace() {
      return this.cKJ;
   }

   @Override
   public void T(EntityLivingBase var1) {
      super.T(var1);
      if (this.cDv != null && var1 != null) {
         this.cDv.ae(var1);
         if (var1 instanceof EntityPlayer) {
            byte var2 = -1;
            if (this.Vl()) {
               var2 = -3;
            }

            this.cDv.H(var1.yH(), var2);
            if (this.UE()) {
               this.bes.a(this, (byte)13);
            }
         }
      }
   }

   @Override
   public void b(net.minecraft.util.ad var1) {
      if (this.cDv != null) {
         Entity var2 = var1.dl();
         if (var2 != null) {
            if (var2 instanceof EntityPlayer) {
               this.cDv.H(var2.yH(), -2);
            } else if (var2 instanceof aw) {
               this.cDv.avi();
            }
         } else {
            EntityPlayer var3 = this.bes.f(this, 16.0);
            if (var3 != null) {
               this.cDv.avi();
            }
         }
      }

      super.b(var1);
   }

   @Override
   public void s(EntityPlayer var1) {
      this.cKK = var1;
   }

   @Override
   public EntityPlayer Xn() {
      return this.cKK;
   }

   public boolean acf() {
      return this.cKK != null;
   }

   public boolean bG(boolean var1) {
      if (!this.cKO && var1 && this.acj()) {
         boolean var2 = false;

         for (int var3 = 0; var3 < this.cKV.Zu(); var3++) {
            ItemStack var4 = this.cKV.fi(var3);
            if (var4 != null) {
               if (var4.bP() == Items.cTj && var4.dap >= 3) {
                  var2 = true;
                  this.cKV.ar(var3, 3);
               } else if ((var4.bP() == Items.cVm || var4.bP() == Items.cVl) && var4.dap >= 12) {
                  var2 = true;
                  this.cKV.ar(var3, 12);
               }
            }

            if (var2) {
               this.bes.a(this, (byte)18);
               this.cKO = true;
               break;
            }
         }
      }

      return this.cKO;
   }

   public void bH(boolean var1) {
      this.cKO = var1;
   }

   @Override
   public void a(net.minecraft.village.a var1) {
      var1.auQ();
      this.cxg = -this.VK();
      this.a("mob.villager.yes", this.WL(), this.WM());
      int var2 = 3 + this.tc.nextInt(4);
      if (var1.auO() == 1 || this.tc.nextInt(5) == 0) {
         this.cKM = 40;
         this.cKN = true;
         this.cKO = true;
         if (this.cKK != null) {
            this.cKQ = this.cKK.yH();
         } else {
            this.cKQ = null;
         }

         var2 += 5;
      }

      if (var1.auK().bP() == Items.cVi) {
         this.cKP = this.cKP + var1.auK().dap;
      }

      if (var1.auT()) {
         this.bes.H(new net.minecraft.entity.item.w(this.bes, this.gW, this.gX + 0.5, this.gY, var2));
      }
   }

   @Override
   public void Y(ItemStack var1) {
      if (!this.bes.dGM && this.cxg > -this.VK() + 20) {
         this.cxg = -this.VK();
         if (var1 != null) {
            this.a("mob.villager.yes", this.WL(), this.WM());
         } else {
            this.a("mob.villager.no", this.WL(), this.WM());
         }
      }
   }

   @Override
   public net.minecraft.village.b t(EntityPlayer var1) {
      if (this.cKL == null) {
         this.acg();
      }

      return this.cKL;
   }

   private void acg() {
      ab[][][] var1 = cKW[this.acc()];
      if (this.cKR != 0 && this.cKS != 0) {
         this.cKS++;
      } else {
         this.cKR = this.tc.nextInt(var1.length) + 1;
         this.cKS = 1;
      }

      if (this.cKL == null) {
         this.cKL = new net.minecraft.village.b();
      }

      int var2 = this.cKR - 1;
      int var3 = this.cKS - 1;
      ab[][] var4 = var1[var2];
      if (var3 >= 0 && var3 < var4.length) {
         ab[] var5 = var4[var3];

         for (ab var9 : var5) {
            var9.a(this.cKL, this.tc);
         }
      }
   }

   @Override
   public void a(net.minecraft.village.b var1) {
   }

   @Override
   public net.minecraft.util.ba yJ() {
      String var1 = this.UZ();
      if (var1 != null && var1.length() > 0) {
         net.minecraft.util.s var4 = new net.minecraft.util.s(var1);
         var4.asb().a(this.Vd());
         var4.asb().ge(this.UX().toString());
         return var4;
      } else {
         if (this.cKL == null) {
            this.acg();
         }

         String var2 = null;
         switch (this.acc()) {
            case 0:
               if (this.cKR == 1) {
                  var2 = "farmer";
               } else if (this.cKR == 2) {
                  var2 = "fisherman";
               } else if (this.cKR == 3) {
                  var2 = "shepherd";
               } else if (this.cKR == 4) {
                  var2 = "fletcher";
               }
               break;
            case 1:
               var2 = "librarian";
               break;
            case 2:
               var2 = "cleric";
               break;
            case 3:
               if (this.cKR == 1) {
                  var2 = "armor";
               } else if (this.cKR == 2) {
                  var2 = "weapon";
               } else if (this.cKR == 3) {
                  var2 = "tool";
               }
               break;
            case 4:
               if (this.cKR == 1) {
                  var2 = "butcher";
               } else if (this.cKR == 2) {
                  var2 = "leather";
               }
         }

         if (var2 != null) {
            net.minecraft.util.t var3 = new net.minecraft.util.t("entity.Villager." + var2);
            var3.asb().a(this.Vd());
            var3.asb().ge(this.UX().toString());
            return var3;
         } else {
            return super.yJ();
         }
      }
   }

   @Override
   public float getEyeHeight() {
      float var1 = 1.62F;
      if (this.Vl()) {
         var1 = (float)((double)var1 - 0.81);
      }

      return var1;
   }

   @Override
   public void a(byte var1) {
      if (var1 == 12) {
         this.a(as.dAU);
      } else if (var1 == 13) {
         this.a(as.dAG);
      } else if (var1 == 14) {
         this.a(as.dAH);
      } else {
         super.a(var1);
      }
   }

   private void a(as var1) {
      for (int var2 = 0; var2 < 5; var2++) {
         double var3 = this.tc.nextGaussian() * 0.02;
         double var5 = this.tc.nextGaussian() * 0.02;
         double var7 = this.tc.nextGaussian() * 0.02;
         this.bes
            .a(
               var1,
               this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
               this.gX + 1.0 + (double)(this.tc.nextFloat() * this.height),
               this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
               var3,
               var5,
               var7
            );
      }
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      this.fA(this.bes.dGA.nextInt(5));
      this.acb();
      return var2;
   }

   public void ach() {
      this.cKT = true;
   }

   public z i(net.minecraft.entity.h var1) {
      z var2 = new z(this.bes);
      var2.a(this.bes.bg(new net.minecraft.util.b(var2)), null);
      return var2;
   }

   @Override
   public boolean Wb() {
      return false;
   }

   @Override
   public void b(net.minecraft.entity.effect.a var1) {
      if (!this.bes.dGM && !this.cvw) {
         at var2 = new at(this.bes);
         var2.b(this.gW, this.gX, this.gY, this.pn, this.po);
         var2.a(this.bes.bg(new net.minecraft.util.b(var2)), null);
         var2.aK(this.Wf());
         if (this.yI()) {
            var2.ef(this.UZ());
            var2.aG(this.Va());
         }

         this.bes.H(var2);
         this.Uf();
      }
   }

   public net.minecraft.inventory.ad aci() {
      return this.cKV;
   }

   @Override
   protected void c(net.minecraft.entity.item.i var1) {
      ItemStack var2 = var1.YW();
      Item var3 = var2.bP();
      if (this.l(var3)) {
         ItemStack var4 = this.cKV.ak(var2);
         if (var4 == null) {
            var1.Uf();
         } else {
            var2.dap = var4.dap;
         }
      }
   }

   private boolean l(Item var1) {
      return var1 == Items.cTj || var1 == Items.cVm || var1 == Items.cVl || var1 == Items.cTi || var1 == Items.cTh;
   }

   public boolean acj() {
      return this.fB(1);
   }

   public boolean ack() {
      return this.fB(2);
   }

   public boolean acl() {
      boolean var1 = this.acc() == 0;
      return var1 ? !this.fB(5) : !this.fB(1);
   }

   private boolean fB(int var1) {
      boolean var2 = this.acc() == 0;

      for (int var3 = 0; var3 < this.cKV.Zu(); var3++) {
         ItemStack var4 = this.cKV.fi(var3);
         if (var4 != null) {
            if (var4.bP() == Items.cTj && var4.dap >= 3 * var1
               || var4.bP() == Items.cVm && var4.dap >= 12 * var1
               || var4.bP() == Items.cVl && var4.dap >= 12 * var1) {
               return true;
            }

            if (var2 && var4.bP() == Items.cTi && var4.dap >= 9 * var1) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean acm() {
      for (int var1 = 0; var1 < this.cKV.Zu(); var1++) {
         ItemStack var2 = this.cKV.fi(var1);
         if (var2 != null && (var2.bP() == Items.cTh || var2.bP() == Items.cVm || var2.bP() == Items.cVl)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean f(int var1, ItemStack var2) {
      if (super.f(var1, var2)) {
         return true;
      } else {
         int var3 = var1 - 300;
         if (var3 >= 0 && var3 < this.cKV.Zu()) {
            this.cKV.g(var3, var2);
            return true;
         } else {
            return false;
         }
      }
   }
}
