package net.minecraft.entity.passive;

import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.Block$SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.ao;
import net.minecraft.entity.ai.as;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.management.PreYggdrasilConverter;
import net.minecraft.util.bt;
import net.minecraft.util.cr;
import net.minecraft.world.World;

public class f extends b implements net.minecraft.inventory.aa {
   private static final Predicate<Entity> cJc = new g();
   private static final net.minecraft.entity.ai.attributes.d cJd = new net.minecraft.entity.ai.attributes.g(null, "horse.jumpStrength", 0.7, 0.0, 2.0)
      .ej("Jump Strength")
      .aO(true);
   private static final String[] cJe = new String[]{
      null,
      "textures/entity/horse/armor/horse_armor_iron.png",
      "textures/entity/horse/armor/horse_armor_gold.png",
      "textures/entity/horse/armor/horse_armor_diamond.png"
   };
   private static final String[] cJf = new String[]{"", "meo", "goo", "dio"};
   private static final int[] cJg = new int[]{0, 5, 7, 11};
   private static final String[] cJh = new String[]{
      "textures/entity/horse/horse_white.png",
      "textures/entity/horse/horse_creamy.png",
      "textures/entity/horse/horse_chestnut.png",
      "textures/entity/horse/horse_brown.png",
      "textures/entity/horse/horse_black.png",
      "textures/entity/horse/horse_gray.png",
      "textures/entity/horse/horse_darkbrown.png"
   };
   private static final String[] cJi = new String[]{"hwh", "hcr", "hch", "hbr", "hbl", "hgr", "hdb"};
   private static final String[] cJj = new String[]{
      null,
      "textures/entity/horse/horse_markings_white.png",
      "textures/entity/horse/horse_markings_whitefield.png",
      "textures/entity/horse/horse_markings_whitedots.png",
      "textures/entity/horse/horse_markings_blackdots.png"
   };
   private static final String[] cJk = new String[]{"", "wo_", "wmo", "wdo", "bdo"};
   private int cJl;
   private int cJm;
   private int cJn;
   public int cJo;
   public int cJp;
   protected boolean cJq;
   private net.minecraft.inventory.a cJr;
   private boolean cJs;
   protected int cJt;
   protected float cJu;
   private boolean cJv;
   private float cJw;
   private float cJx;
   private float cJy;
   private float cJz;
   private float cJA;
   private float cJB;
   private int cJC;
   private String cJD;
   private final String[] cJE = new String[3];
   private boolean cJF = false;

   public f(World var1) {
      super(var1);
      this.p(1.4F, 1.6F);
      this.cvX = false;
      this.bt(false);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(0, new au(this));
      this.cxn.a(1, new ao(this, 1.2));
      this.cxn.a(1, new as(this, 1.2));
      this.cxn.a(2, new net.minecraft.entity.ai.aa(this, 1.0));
      this.cxn.a(4, new net.minecraft.entity.ai.t(this, 1.0));
      this.cxn.a(6, new bd(this, 0.7));
      this.cxn.a(7, new be(this, EntityPlayer.class, 6.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
      this.abb();
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, 0);
      this.cvY.a(19, (byte)0);
      this.cvY.a(20, 0);
      this.cvY.a(21, String.valueOf(""));
      this.cvY.a(22, 0);
   }

   public void fs(int var1) {
      this.cvY.b(19, (byte)var1);
      this.abi();
   }

   public int aaJ() {
      return this.cvY.el(19);
   }

   public void ft(int var1) {
      this.cvY.b(20, var1);
      this.abi();
   }

   public int aaK() {
      return this.cvY.en(20);
   }

   @Override
   public String yH() {
      if (this.yI()) {
         return this.UZ();
      } else {
         int var1 = this.aaJ();
         switch (var1) {
            case 0:
            default:
               return cr.go("entity.horse.name");
            case 1:
               return cr.go("entity.donkey.name");
            case 2:
               return cr.go("entity.mule.name");
            case 3:
               return cr.go("entity.zombiehorse.name");
            case 4:
               return cr.go("entity.skeletonhorse.name");
         }
      }
   }

   private boolean fu(int var1) {
      return (this.cvY.en(16) & var1) != 0;
   }

   private void p(int var1, boolean var2) {
      int var3 = this.cvY.en(16);
      if (var2) {
         this.cvY.b(16, var3 | var1);
      } else {
         this.cvY.b(16, var3 & ~var1);
      }
   }

   public boolean aaL() {
      return !this.Vl();
   }

   public boolean aaM() {
      return this.fu(2);
   }

   public boolean aaN() {
      return this.aaL();
   }

   public String Xl() {
      return this.cvY.ep(21);
   }

   public void en(String var1) {
      this.cvY.b(21, var1);
   }

   public float aaO() {
      return 0.5F;
   }

   @Override
   public void aI(boolean var1) {
      if (var1) {
         this.aU(this.aaO());
      } else {
         this.aU(1.0F);
      }
   }

   public boolean aaP() {
      return this.cJq;
   }

   public void bq(boolean var1) {
      this.p(2, var1);
   }

   public void br(boolean var1) {
      this.cJq = var1;
   }

   @Override
   public boolean Wb() {
      return !this.abp() && super.Wb();
   }

   @Override
   protected void aV(float var1) {
      if (var1 > 6.0F && this.aaS()) {
         this.bw(false);
      }
   }

   public boolean aaQ() {
      return this.fu(8);
   }

   public int aaR() {
      return this.cvY.en(22);
   }

   private int ad(ItemStack var1) {
      if (var1 == null) {
         return 0;
      } else {
         Item var2 = var1.bP();
         return var2 == Items.cVE ? 1 : (var2 == Items.cVF ? 2 : (var2 == Items.cVG ? 3 : 0));
      }
   }

   public boolean aaS() {
      return this.fu(32);
   }

   public boolean aaT() {
      return this.fu(64);
   }

   public boolean aaU() {
      return this.fu(16);
   }

   public boolean aaV() {
      return this.cJs;
   }

   public void ae(ItemStack var1) {
      this.cvY.b(22, this.ad(var1));
      this.abi();
   }

   public void bs(boolean var1) {
      this.p(16, var1);
   }

   public void bt(boolean var1) {
      this.p(8, var1);
   }

   public void bu(boolean var1) {
      this.cJs = var1;
   }

   public void bv(boolean var1) {
      this.p(4, var1);
   }

   public int aaW() {
      return this.cJt;
   }

   public void fv(int var1) {
      this.cJt = var1;
   }

   public int fw(int var1) {
      int var2 = bt.F(this.aaW() + var1, 0, this.abg());
      this.fv(var2);
      return var2;
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      Entity var3 = var1.dl();
      return (this.cuY == null || !this.cuY.equals(var3)) && super.a(var1, var2);
   }

   @Override
   public int WC() {
      return cJg[this.aaR()];
   }

   @Override
   public boolean Jq() {
      return this.cuY == null;
   }

   public boolean aaX() {
      int var1 = bt.aI(this.gW);
      int var2 = bt.aI(this.gY);
      this.bes.aF(new net.minecraft.util.b(var1, 0, var2));
      return true;
   }

   public void aaY() {
      if (!this.bes.dGM && this.aaQ()) {
         this.d(Item.I(Blocks.cPw), 1);
         this.bt(false);
      }
   }

   private void aaZ() {
      this.abs();
      if (!this.Uq()) {
         this.bes.a(this, "eating", 1.0F, 1.0F + (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F);
      }
   }

   @Override
   public void r(float var1, float var2) {
      if (var1 > 1.0F) {
         this.a("mob.horse.land", 0.4F, 1.0F);
      }

      int var3 = bt.bM((var1 * 0.5F - 3.0F) * var2);
      if (var3 > 0) {
         this.a(net.minecraft.util.ad.dyz, (float)var3);
         if (this.cuY != null) {
            this.cuY.a(net.minecraft.util.ad.dyz, (float)var3);
         }

         Block var4 = this.bes.L(new net.minecraft.util.b(this.gW, this.gX - 0.2 - (double)this.cvh, this.gY)).dg();
         if (var4.xO() != Material.bhM && !this.Uq()) {
            Block$SoundType var5 = var4.aVZ;
            this.bes.a(this, var5.yE(), var5.getVolume() * 0.5F, var5.yG() * 0.75F);
         }
      }
   }

   private int aba() {
      int var1 = this.aaJ();
      return this.aaQ() && (var1 == 1 || var1 == 2) ? 17 : 2;
   }

   private void abb() {
      net.minecraft.inventory.a var1 = this.cJr;
      this.cJr = new net.minecraft.inventory.a("HorseChest", this.aba());
      this.cJr.ev(this.yH());
      if (var1 != null) {
         var1.b(this);
         int var2 = Math.min(var1.Zu(), this.cJr.Zu());

         for (int var3 = 0; var3 < var2; var3++) {
            ItemStack var4 = var1.fi(var3);
            if (var4 != null) {
               this.cJr.g(var3, var4.aeS());
            }
         }
      }

      this.cJr.a(this);
      this.abc();
   }

   private void abc() {
      if (!this.bes.dGM) {
         this.bv(this.cJr.fi(0) != null);
         if (this.abn()) {
            this.ae(this.cJr.fi(1));
         }
      }
   }

   @Override
   public void a(net.minecraft.inventory.ad var1) {
      int var2 = this.aaR();
      boolean var3 = this.abe();
      this.abc();
      if (this.aUE > 20) {
         if (var2 == 0 && var2 != this.aaR()) {
            this.a("mob.horse.armor", 0.5F, 1.0F);
         } else if (var2 != this.aaR()) {
            this.a("mob.horse.armor", 0.5F, 1.0F);
         }

         if (!var3 && this.abe()) {
            this.a("mob.horse.leather", 0.5F, 1.0F);
         }
      }
   }

   @Override
   public boolean Vn() {
      this.aaX();
      return super.Vn();
   }

   protected f d(Entity var1, double var2) {
      double var4 = Double.MAX_VALUE;
      Entity var6 = null;

      for (Entity var8 : this.bes.a(var1, var1.Ve().ae(var2, var2, var2), cJc)) {
         double var9 = var8.O(var1.gW, var1.gX, var1.gY);
         if (var9 < var4) {
            var6 = var8;
            var4 = var9;
         }
      }

      return (f)var6;
   }

   public double abd() {
      return this.a(cJd).Yn();
   }

   @Override
   protected String WA() {
      this.abs();
      int var1 = this.aaJ();
      return var1 == 3
         ? "mob.horse.zombie.death"
         : (var1 == 4 ? "mob.horse.skeleton.death" : (var1 != 1 && var1 != 2 ? "mob.horse.death" : "mob.horse.donkey.death"));
   }

   @Override
   protected Item VO() {
      boolean var1 = this.tc.nextInt(4) == 0;
      int var2 = this.aaJ();
      return var2 == 4 ? Items.cUr : (var2 == 3 ? (var1 ? null : Items.cUN) : Items.cTZ);
   }

   @Override
   protected String Wz() {
      this.abs();
      if (this.tc.nextInt(3) == 0) {
         this.abu();
      }

      int var1 = this.aaJ();
      return var1 == 3 ? "mob.horse.zombie.hit" : (var1 == 4 ? "mob.horse.skeleton.hit" : (var1 != 1 && var1 != 2 ? "mob.horse.hit" : "mob.horse.donkey.hit"));
   }

   public boolean abe() {
      return this.fu(4);
   }

   @Override
   protected String VN() {
      this.abs();
      if (this.tc.nextInt(10) == 0 && !this.WN()) {
         this.abu();
      }

      int var1 = this.aaJ();
      return var1 == 3
         ? "mob.horse.zombie.idle"
         : (var1 == 4 ? "mob.horse.skeleton.idle" : (var1 != 1 && var1 != 2 ? "mob.horse.idle" : "mob.horse.donkey.idle"));
   }

   protected String abf() {
      this.abs();
      this.abu();
      int var1 = this.aaJ();
      return var1 != 3 && var1 != 4 ? (var1 != 1 && var1 != 2 ? "mob.horse.angry" : "mob.horse.donkey.angry") : null;
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      Block$SoundType var3 = var2.aVZ;
      if (this.bes.L(var1.arJ()).dg() == Blocks.cPZ) {
         var3 = Blocks.cPZ.aVZ;
      }

      if (!var2.xO().Ah()) {
         int var4 = this.aaJ();
         if (this.cuY != null && var4 != 1 && var4 != 2) {
            this.cJC++;
            if (this.cJC > 5 && this.cJC % 3 == 0) {
               this.a("mob.horse.gallop", var3.getVolume() * 0.15F, var3.yG());
               if (var4 == 0 && this.tc.nextInt(10) == 0) {
                  this.a("mob.horse.breathe", var3.getVolume() * 0.6F, var3.yG());
               }
            } else if (this.cJC <= 5) {
               this.a("mob.horse.wood", var3.getVolume() * 0.15F, var3.yG());
            }
         } else if (var3 == Block.aVx) {
            this.a("mob.horse.wood", var3.getVolume() * 0.15F, var3.yG());
         } else {
            this.a("mob.horse.soft", var3.getVolume() * 0.15F, var3.yG());
         }
      }
   }

   @Override
   protected void VC() {
      super.VC();
      this.WJ().c(cJd);
      this.a(net.minecraft.entity.aj.czF).as(53.0);
      this.a(net.minecraft.entity.aj.czI).as(0.225F);
   }

   @Override
   public int VV() {
      return 6;
   }

   public int abg() {
      return 100;
   }

   @Override
   protected float WL() {
      return 0.8F;
   }

   @Override
   public int VK() {
      return 400;
   }

   public boolean abh() {
      return this.aaJ() == 0 || this.aaR() > 0;
   }

   private void abi() {
      this.cJD = null;
   }

   public boolean abj() {
      return this.cJF;
   }

   private void abk() {
      this.cJD = "horse/";
      this.cJE[0] = null;
      this.cJE[1] = null;
      this.cJE[2] = null;
      int var1 = this.aaJ();
      int var2 = this.aaK();
      if (var1 == 0) {
         int var3 = var2 & 0xFF;
         int var4 = (var2 & 0xFF00) >> 8;
         if (var3 >= cJh.length) {
            this.cJF = false;
            return;
         }

         this.cJE[0] = cJh[var3];
         this.cJD = this.cJD + cJi[var3];
         if (var4 >= cJj.length) {
            this.cJF = false;
            return;
         }

         this.cJE[1] = cJj[var4];
         this.cJD = this.cJD + cJk[var4];
      } else {
         this.cJE[0] = "";
         this.cJD = this.cJD + "_" + var1 + "_";
      }

      int var5 = this.aaR();
      if (var5 >= cJe.length) {
         this.cJF = false;
      } else {
         this.cJE[2] = cJe[var5];
         this.cJD = this.cJD + cJf[var5];
         this.cJF = true;
      }
   }

   public String abl() {
      if (this.cJD == null) {
         this.abk();
      }

      return this.cJD;
   }

   public String[] abm() {
      if (this.cJD == null) {
         this.abk();
      }

      return this.cJE;
   }

   public void A(EntityPlayer var1) {
      if (!this.bes.dGM && (this.cuY == null || this.cuY == var1) && this.aaM()) {
         this.cJr.ev(this.yH());
         var1.a(this, this.cJr);
      }
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null && var2.bP() == Items.cVd) {
         return super.q(var1);
      } else if (!this.aaM() && this.abp()) {
         return false;
      } else if (this.aaM() && this.aaL() && var1.isSneaking()) {
         this.A(var1);
         return true;
      } else if (this.aaN() && this.cuY != null) {
         return super.q(var1);
      } else {
         if (var2 != null) {
            boolean var3 = false;
            if (this.abn()) {
               byte var4 = -1;
               if (var2.bP() == Items.cVE) {
                  var4 = 1;
               } else if (var2.bP() == Items.cVF) {
                  var4 = 2;
               } else if (var2.bP() == Items.cVG) {
                  var4 = 3;
               }

               if (var4 >= 0) {
                  if (!this.aaM()) {
                     this.abv();
                     return true;
                  }

                  this.A(var1);
                  return true;
               }
            }

            if (!var3 && !this.abp()) {
               float var7 = 0.0F;
               short var5 = 0;
               byte var6 = 0;
               if (var2.bP() == Items.cTi) {
                  var7 = 2.0F;
                  var5 = 20;
                  var6 = 3;
               } else if (var2.bP() == Items.cUs) {
                  var7 = 1.0F;
                  var5 = 30;
                  var6 = 3;
               } else if (Block.f(var2.bP()) == Blocks.cRP) {
                  var7 = 20.0F;
                  var5 = 180;
               } else if (var2.bP() == Items.cSy) {
                  var7 = 3.0F;
                  var5 = 60;
                  var6 = 3;
               } else if (var2.bP() == Items.cVq) {
                  var7 = 4.0F;
                  var5 = 60;
                  var6 = 5;
                  if (this.aaM() && this.Vj() == 0) {
                     var3 = true;
                     this.z(var1);
                  }
               } else if (var2.bP() == Items.cTI) {
                  var7 = 10.0F;
                  var5 = 240;
                  var6 = 10;
                  if (this.aaM() && this.Vj() == 0) {
                     var3 = true;
                     this.z(var1);
                  }
               }

               if (this.getHealth() < this.getMaxHealth() && var7 > 0.0F) {
                  this.P(var7);
                  var3 = true;
               }

               if (!this.aaL() && var5 > 0) {
                  this.eB(var5);
                  var3 = true;
               }

               if (var6 > 0 && (var3 || !this.aaM()) && var6 < this.abg()) {
                  var3 = true;
                  this.fw(var6);
               }

               if (var3) {
                  this.aaZ();
               }
            }

            if (!this.aaM() && !var3) {
               if (var2 != null && var2.a(var1, this)) {
                  return true;
               }

               this.abv();
               return true;
            }

            if (!var3 && this.abo() && !this.aaQ() && var2.bP() == Item.I(Blocks.cPw)) {
               this.bt(true);
               this.a("mob.chickenplop", 1.0F, (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
               var3 = true;
               this.abb();
            }

            if (!var3 && this.aaN() && !this.abe() && var2.bP() == Items.cTU) {
               this.A(var1);
               return true;
            }

            if (var3) {
               if (!var1.cLJ.cNc && --var2.dap == 0) {
                  var1.cLn.g(var1.cLn.cMU, null);
               }

               return true;
            }
         }

         if (!this.aaN() || this.cuY != null) {
            return super.q(var1);
         } else if (var2 != null && var2.a(var1, this)) {
            return true;
         } else {
            this.B(var1);
            return true;
         }
      }
   }

   private void B(EntityPlayer var1) {
      var1.pn = this.pn;
      var1.po = this.po;
      this.bw(false);
      this.bx(false);
      if (!this.bes.dGM) {
         var1.E(this);
      }
   }

   public boolean abn() {
      return this.aaJ() == 0;
   }

   public boolean abo() {
      int var1 = this.aaJ();
      return var1 == 2 || var1 == 1;
   }

   @Override
   protected boolean WN() {
      return this.cuY != null && this.abe() || this.aaS() || this.aaT();
   }

   public boolean abp() {
      int var1 = this.aaJ();
      return var1 == 3 || var1 == 4;
   }

   public boolean abq() {
      return this.abp() || this.aaJ() == 2;
   }

   @Override
   public boolean ac(ItemStack var1) {
      return false;
   }

   private void abr() {
      this.cJo = 1;
   }

   @Override
   public void b(net.minecraft.util.ad var1) {
      super.b(var1);
      if (!this.bes.dGM) {
         this.abw();
      }
   }

   @Override
   public void DZ() {
      if (this.tc.nextInt(200) == 0) {
         this.abr();
      }

      super.DZ();
      if (!this.bes.dGM) {
         if (this.tc.nextInt(900) == 0 && this.cxQ == 0) {
            this.P(1.0F);
         }

         if (!this.aaS()
            && this.cuY == null
            && this.tc.nextInt(300) == 0
            && this.bes.L(new net.minecraft.util.b(bt.aI(this.gW), bt.aI(this.gX) - 1, bt.aI(this.gY))).dg() == Blocks.cOu) {
            this.bw(true);
         }

         if (this.aaS() && ++this.cJl > 50) {
            this.cJl = 0;
            this.bw(false);
         }

         if (this.aaU() && !this.aaL() && !this.aaS()) {
            f var1 = this.d(this, 16.0);
            if (var1 != null && this.U(var1) > 4.0) {
               this.cxm.av(var1);
            }
         }
      }
   }

   @Override
   public void DY() {
      super.DY();
      if (this.bes.dGM && this.cvY.TS()) {
         this.cvY.TW();
         this.abi();
      }

      if (this.cJm > 0 && ++this.cJm > 30) {
         this.cJm = 0;
         this.p(128, false);
      }

      if (!this.bes.dGM && this.cJn > 0 && ++this.cJn > 20) {
         this.cJn = 0;
         this.bx(false);
      }

      if (this.cJo > 0 && ++this.cJo > 8) {
         this.cJo = 0;
      }

      if (this.cJp > 0) {
         this.cJp++;
         if (this.cJp > 300) {
            this.cJp = 0;
         }
      }

      this.cJx = this.cJw;
      if (this.aaS()) {
         this.cJw = this.cJw + (1.0F - this.cJw) * 0.4F + 0.05F;
         if (this.cJw > 1.0F) {
            this.cJw = 1.0F;
         }
      } else {
         this.cJw = this.cJw + ((0.0F - this.cJw) * 0.4F - 0.05F);
         if (this.cJw < 0.0F) {
            this.cJw = 0.0F;
         }
      }

      this.cJz = this.cJy;
      if (this.aaT()) {
         this.cJx = this.cJw = 0.0F;
         this.cJy = this.cJy + (1.0F - this.cJy) * 0.4F + 0.05F;
         if (this.cJy > 1.0F) {
            this.cJy = 1.0F;
         }
      } else {
         this.cJv = false;
         this.cJy = this.cJy + ((0.8F * this.cJy * this.cJy * this.cJy - this.cJy) * 0.6F - 0.05F);
         if (this.cJy < 0.0F) {
            this.cJy = 0.0F;
         }
      }

      this.cJB = this.cJA;
      if (this.fu(128)) {
         this.cJA = this.cJA + (1.0F - this.cJA) * 0.7F + 0.05F;
         if (this.cJA > 1.0F) {
            this.cJA = 1.0F;
         }
      } else {
         this.cJA = this.cJA + ((0.0F - this.cJA) * 0.7F - 0.05F);
         if (this.cJA < 0.0F) {
            this.cJA = 0.0F;
         }
      }
   }

   private void abs() {
      if (!this.bes.dGM) {
         this.cJm = 1;
         this.p(128, true);
      }
   }

   private boolean abt() {
      return this.cuY == null && this.cva == null && this.aaM() && this.aaL() && !this.abq() && this.getHealth() >= this.getMaxHealth() && this.aaF();
   }

   @Override
   public void aF(boolean var1) {
      this.p(32, var1);
   }

   public void bw(boolean var1) {
      this.aF(var1);
   }

   public void bx(boolean var1) {
      if (var1) {
         this.bw(false);
      }

      this.p(64, var1);
   }

   private void abu() {
      if (!this.bes.dGM) {
         this.cJn = 1;
         this.bx(true);
      }
   }

   public void abv() {
      this.abu();
      String var1 = this.abf();
      if (var1 != null) {
         this.a(var1, this.WL(), this.WM());
      }
   }

   public void abw() {
      this.a(this, this.cJr);
      this.aaY();
   }

   private void a(Entity var1, net.minecraft.inventory.a var2) {
      if (var2 != null && !this.bes.dGM) {
         for (int var3 = 0; var3 < var2.Zu(); var3++) {
            ItemStack var4 = var2.fi(var3);
            if (var4 != null) {
               this.a(var4, 0.0F);
            }
         }
      }
   }

   public boolean C(EntityPlayer var1) {
      this.en(var1.UX().toString());
      this.bq(true);
      return true;
   }

   @Override
   public void u(float var1, float var2) {
      if (this.cuY != null && this.cuY instanceof EntityLivingBase && this.abe()) {
         this.cvh = this.pn = this.cuY.pn;
         this.po = this.cuY.po * 0.5F;
         this.setRotation(this.pn, this.po);
         this.pp = this.cxY = this.pn;
         var1 = ((EntityLivingBase)this.cuY).cyo * 0.5F;
         var2 = ((EntityLivingBase)this.cuY).cyp;
         if (var2 <= 0.0F) {
            var2 *= 0.25F;
            this.cJC = 0;
         }

         if (this.aO && this.cJu == 0.0F && this.aaT() && !this.cJv) {
            var1 = 0.0F;
            var2 = 0.0F;
         }

         if (this.cJu > 0.0F && !this.aaP() && this.aO) {
            this.ug = this.abd() * (double)this.cJu;
            if (this.a(net.minecraft.potion.a.djT)) {
               this.ug = this.ug + (double)((float)(this.b(net.minecraft.potion.a.djT).ajR() + 1) * 0.1F);
            }

            this.br(true);
            this.cwg = true;
            if (var2 > 0.0F) {
               float var3 = bt.bx(this.pn * (float) Math.PI / 180.0F);
               float var4 = bt.bB(this.pn * (float) Math.PI / 180.0F);
               this.uf = this.uf + (double)(-0.4F * var3 * this.cJu);
               this.uh = this.uh + (double)(0.4F * var4 * this.cJu);
               this.a("mob.horse.jump", 0.4F, 1.0F);
            }

            this.cJu = 0.0F;
         }

         this.cvJ = 1.0F;
         this.cyb = this.WR() * 0.1F;
         if (!this.bes.dGM) {
            this.aX((float)this.a(net.minecraft.entity.aj.czI).Yn());
            super.u(var1, var2);
         }

         if (this.aO) {
            this.cJu = 0.0F;
            this.br(false);
         }

         this.cxS = this.cxT;
         double var10 = this.gW - this.aTq;
         double var5 = this.gY - this.aTs;
         float var7 = bt.aG(var10 * var10 + var5 * var5) * 4.0F;
         if (var7 > 1.0F) {
            var7 = 1.0F;
         }

         this.cxT = this.cxT + (var7 - this.cxT) * 0.4F;
         this.cxU = this.cxU + this.cxT;
      } else {
         this.cvJ = 0.5F;
         this.cyb = 0.02F;
         super.u(var1, var2);
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("EatingHaystack", this.aaS());
      var1.o("ChestedHorse", this.aaQ());
      var1.o("HasReproduced", this.aaV());
      var1.o("Bred", this.aaU());
      var1.B("Type", this.aaJ());
      var1.B("Variant", this.aaK());
      var1.B("Temper", this.aaW());
      var1.o("Tame", this.aaM());
      var1.R("OwnerUUID", this.Xl());
      if (this.aaQ()) {
         net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

         for (int var3 = 2; var3 < this.cJr.Zu(); var3++) {
            ItemStack var4 = this.cJr.fi(var3);
            if (var4 != null) {
               net.minecraft.nbt.n var5 = new net.minecraft.nbt.n();
               var5.a("Slot", (byte)var3);
               var4.t(var5);
               var2.a(var5);
            }
         }

         var1.b("Items", var2);
      }

      if (this.cJr.fi(1) != null) {
         var1.b("ArmorItem", this.cJr.fi(1).t(new net.minecraft.nbt.n()));
      }

      if (this.cJr.fi(0) != null) {
         var1.b("SaddleItem", this.cJr.fi(0).t(new net.minecraft.nbt.n()));
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.bw(var1.eR("EatingHaystack"));
      this.bs(var1.eR("Bred"));
      this.bt(var1.eR("ChestedHorse"));
      this.bu(var1.eR("HasReproduced"));
      this.fs(var1.eJ("Type"));
      this.ft(var1.eJ("Variant"));
      this.fv(var1.eJ("Temper"));
      this.bq(var1.eR("Tame"));
      String var2 = "";
      if (var1.C("OwnerUUID", 8)) {
         var2 = var1.eN("OwnerUUID");
      } else {
         String var3 = var1.eN("Owner");
         var2 = PreYggdrasilConverter.fI(var3);
      }

      if (var2.length() > 0) {
         this.en(var2);
      }

      net.minecraft.entity.ai.attributes.e var9 = this.WJ().ei("Speed");
      if (var9 != null) {
         this.a(net.minecraft.entity.aj.czI).as(var9.Yk() * 0.25);
      }

      if (this.aaQ()) {
         net.minecraft.nbt.v var4 = var1.D("Items", 10);
         this.abb();

         for (int var5 = 0; var5 < var4.afE(); var5++) {
            net.minecraft.nbt.n var6 = var4.gi(var5);
            int var7 = var6.eH("Slot") & 255;
            if (var7 >= 2 && var7 < this.cJr.Zu()) {
               this.cJr.g(var7, ItemStack.s(var6));
            }
         }
      }

      if (var1.C("ArmorItem", 10)) {
         ItemStack var10 = ItemStack.s(var1.eQ("ArmorItem"));
         if (var10 != null && j(var10.bP())) {
            this.cJr.g(1, var10);
         }
      }

      if (var1.C("SaddleItem", 10)) {
         ItemStack var11 = ItemStack.s(var1.eQ("SaddleItem"));
         if (var11 != null && var11.bP() == Items.cTU) {
            this.cJr.g(0, var11);
         }
      } else if (var1.eR("Saddle")) {
         this.cJr.g(0, new ItemStack(Items.cTU));
      }

      this.abc();
   }

   @Override
   public boolean a(b var1) {
      if (var1 == this) {
         return false;
      } else if (var1.getClass() != this.getClass()) {
         return false;
      } else {
         f var2 = (f)var1;
         if (this.abt() && var2.abt()) {
            int var3 = this.aaJ();
            int var4 = var2.aaJ();
            return var3 == var4 || var3 == 0 && var4 == 1 || var3 == 1 && var4 == 0;
         } else {
            return false;
         }
      }
   }

   @Override
   public net.minecraft.entity.h a(net.minecraft.entity.h var1) {
      f var2 = (f)var1;
      f var3 = new f(this.bes);
      int var4 = this.aaJ();
      int var5 = var2.aaJ();
      int var6 = 0;
      if (var4 == var5) {
         var6 = var4;
      } else if (var4 == 0 && var5 == 1 || var4 == 1 && var5 == 0) {
         var6 = 2;
      }

      if (var6 == 0) {
         int var7 = this.tc.nextInt(9);
         int var8;
         if (var7 < 4) {
            var8 = this.aaK() & 0xFF;
         } else if (var7 < 8) {
            var8 = var2.aaK() & 0xFF;
         } else {
            var8 = this.tc.nextInt(7);
         }

         int var9 = this.tc.nextInt(5);
         if (var9 < 2) {
            var8 |= this.aaK() & 0xFF00;
         } else if (var9 < 4) {
            var8 |= var2.aaK() & 0xFF00;
         } else {
            var8 |= this.tc.nextInt(5) << 8 & 0xFF00;
         }

         var3.ft(var8);
      }

      var3.fs(var6);
      double var13 = this.a(net.minecraft.entity.aj.czF).Yk() + var1.a(net.minecraft.entity.aj.czF).Yk() + (double)this.abx();
      var3.a(net.minecraft.entity.aj.czF).as(var13 / 3.0);
      double var15 = this.a(cJd).Yk() + var1.a(cJd).Yk() + this.aby();
      var3.a(cJd).as(var15 / 3.0);
      double var11 = this.a(net.minecraft.entity.aj.czI).Yk() + var1.a(net.minecraft.entity.aj.czI).Yk() + this.abz();
      var3.a(net.minecraft.entity.aj.czI).as(var11 / 3.0);
      return var3;
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      int var3 = 0;
      int var4 = 0;
      if (var2 instanceof h) {
         var3 = ((h)var2).cJG;
         var4 = ((h)var2).cJH & 0xFF | this.tc.nextInt(5) << 8;
      } else {
         if (this.tc.nextInt(10) == 0) {
            var3 = 1;
         } else {
            int var5 = this.tc.nextInt(7);
            int var6 = this.tc.nextInt(5);
            var3 = 0;
            var4 = var5 | var6 << 8;
         }

         var2 = new h(var3, var4);
      }

      this.fs(var3);
      this.ft(var4);
      if (this.tc.nextInt(5) == 0) {
         this.eC(-24000);
      }

      if (var3 != 4 && var3 != 3) {
         this.a(net.minecraft.entity.aj.czF).as((double)this.abx());
         if (var3 == 0) {
            this.a(net.minecraft.entity.aj.czI).as(this.abz());
         } else {
            this.a(net.minecraft.entity.aj.czI).as(0.175F);
         }
      } else {
         this.a(net.minecraft.entity.aj.czF).as(15.0);
         this.a(net.minecraft.entity.aj.czI).as(0.2F);
      }

      if (var3 != 2 && var3 != 1) {
         this.a(cJd).as(this.aby());
      } else {
         this.a(cJd).as(0.5);
      }

      this.aY(this.getMaxHealth());
      return var2;
   }

   public float bk(float var1) {
      return this.cJx + (this.cJw - this.cJx) * var1;
   }

   public float bl(float var1) {
      return this.cJz + (this.cJy - this.cJz) * var1;
   }

   public float bm(float var1) {
      return this.cJB + (this.cJA - this.cJB) * var1;
   }

   public void fx(int var1) {
      if (this.abe()) {
         if (var1 < 0) {
            var1 = 0;
         } else {
            this.cJv = true;
            this.abu();
         }

         if (var1 >= 90) {
            this.cJu = 1.0F;
         } else {
            this.cJu = 0.4F + 0.4F * (float)var1 / 90.0F;
         }
      }
   }

   protected void by(boolean var1) {
      net.minecraft.util.as var2 = var1 ? net.minecraft.util.as.dAU : net.minecraft.util.as.dAx;

      for (int var3 = 0; var3 < 7; var3++) {
         double var4 = this.tc.nextGaussian() * 0.02;
         double var6 = this.tc.nextGaussian() * 0.02;
         double var8 = this.tc.nextGaussian() * 0.02;
         this.bes
            .a(
               var2,
               this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
               this.gX + 0.5 + (double)(this.tc.nextFloat() * this.height),
               this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
               var4,
               var6,
               var8
            );
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 7) {
         this.by(true);
      } else if (var1 == 6) {
         this.by(false);
      } else {
         super.a(var1);
      }
   }

   @Override
   public void UH() {
      super.UH();
      if (this.cJz > 0.0F) {
         float var1 = bt.bx(this.cxY * (float) Math.PI / 180.0F);
         float var2 = bt.bB(this.cxY * (float) Math.PI / 180.0F);
         float var3 = 0.7F * this.cJz;
         float var4 = 0.15F * this.cJz;
         this.cuY.setPosition(this.gW + (double)(var3 * var1), this.gX + this.UI() + this.cuY.Mv() + (double)var4, this.gY - (double)(var3 * var2));
         if (this.cuY instanceof EntityLivingBase) {
            ((EntityLivingBase)this.cuY).cxY = this.cxY;
         }
      }
   }

   private float abx() {
      return 15.0F + (float)this.tc.nextInt(8) + (float)this.tc.nextInt(9);
   }

   private double aby() {
      return 0.4F + this.tc.nextDouble() * 0.2 + this.tc.nextDouble() * 0.2 + this.tc.nextDouble() * 0.2;
   }

   private double abz() {
      return (0.45F + this.tc.nextDouble() * 0.3 + this.tc.nextDouble() * 0.3 + this.tc.nextDouble() * 0.3) * 0.25;
   }

   public static boolean j(Item var0) {
      return var0 == Items.cVE || var0 == Items.cVF || var0 == Items.cVG;
   }

   @Override
   public boolean isOnLadder() {
      return false;
   }

   @Override
   public float getEyeHeight() {
      return this.height;
   }

   @Override
   public boolean f(int var1, ItemStack var2) {
      if (var1 == 499 && this.abo()) {
         if (var2 == null && this.aaQ()) {
            this.bt(false);
            this.abb();
            return true;
         }

         if (var2 != null && var2.bP() == Item.I(Blocks.cPw) && !this.aaQ()) {
            this.bt(true);
            this.abb();
            return true;
         }
      }

      int var3 = var1 - 400;
      if (var3 >= 0 && var3 < 2 && var3 < this.cJr.Zu()) {
         if (var3 == 0 && var2 != null && var2.bP() != Items.cTU) {
            return false;
         } else if (var3 == 1 && (var2 != null && !j(var2.bP()) || !this.abn())) {
            return false;
         } else {
            this.cJr.g(var3, var2);
            this.abc();
            return true;
         }
      } else {
         int var4 = var1 - 500 + 2;
         if (var4 >= 2 && var4 < this.cJr.Zu()) {
            this.cJr.g(var4, var2);
            return true;
         } else {
            return false;
         }
      }
   }
}
