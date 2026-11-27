package net.minecraft.entity.player;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import hackclient.rise.Event_ed;
import hackclient.rise.ScaffoldModule;
import hackclient.rise.aeh;
import hackclient.rise.bu;
import hackclient.rise.cl;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.l;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ac;
import net.minecraft.entity.ae;
import net.minecraft.entity.aj;
import net.minecraft.entity.o;
import net.minecraft.entity.p;
import net.minecraft.entity.z;
import net.minecraft.entity.monster.aa;
import net.minecraft.entity.passive.k;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ag;
import net.minecraft.inventory.t;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.item.y;
import net.minecraft.nbt.v;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.n;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.aw;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.util.s;
import net.minecraft.world.World;
import net.minecraft.world.m;
import net.minecraft.world.q;
import rip.vantage.commons.util.time.a;

public abstract class EntityPlayer extends EntityLivingBase implements aeh, Serializable {
   public g cLn = new g(this);
   private ag cLo = new ag();
   public net.minecraft.inventory.b cLp;
   public net.minecraft.inventory.b cLq;
   protected aw cLr = new aw();
   protected int cLs;
   public float aTu;
   public float aTt;
   public int cLt;
   public double cLu;
   public double cLv;
   public double cLw;
   public double cLx;
   public double cLy;
   public double cLz;
   protected boolean cLA;
   public net.minecraft.util.b cLB;
   private int cLC;
   public float cLD;
   public float cLE;
   public float cLF;
   private net.minecraft.util.b cLG;
   private boolean cLH;
   private net.minecraft.util.b cLI;
   public i cLJ = new i();
   public int cLK;
   public int cLL;
   public float cLM;
   private int cLN;
   public ItemStack cLO;
   public int cLP;
   protected float cLQ = 0.1F;
   public float cLR = 0.02F;
   private int cLS;
   public GameProfile bIf;
   private boolean cLT = false;
   public net.minecraft.entity.projectile.d cLU;
   public a cLV = new a();

   public EntityPlayer(World var1, GameProfile var2) {
      super(var1);
      this.cwq = e(var2);
      this.bIf = var2;
      this.cLp = new t(this.cLn, !var1.dGM, this);
      this.cLq = this.cLp;
      net.minecraft.util.b var3 = var1.awq();
      this.b((double)var3.xf() + 0.5, (double)(var3.xg() + 1), (double)var3.xj() + 0.5, 0.0F, 0.0F);
      this.cyk = 180.0F;
      this.cvS = 20;
   }

   @Override
   protected void VC() {
      super.VC();
      this.WJ().c(aj.czJ).as(1.0);
      this.a(aj.czI).as(0.1F);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, (byte)0);
      this.cvY.a(17, 0.0F);
      this.cvY.a(18, 0);
      this.cvY.a(10, (byte)0);
   }

   public ItemStack acr() {
      return this.cLO;
   }

   public int acs() {
      return this.cLP;
   }

   public boolean isUsingItem() {
      return this.cLO != null;
   }

   public int act() {
      return this.isUsingItem() ? this.cLO.aeT() - this.cLP : 0;
   }

   public void acu() {
      if (this.cLO != null) {
         this.cLO.b(this.bes, this, this.cLP);
      }

      this.acv();
   }

   public void acv() {
      this.cLO = null;
      this.cLP = 0;
      if (!this.bes.dGM) {
         this.aF(false);
      }
   }

   public boolean acw() {
      return this.isUsingItem() && this.cLO.bP().ap(this.cLO) == net.minecraft.item.a.cXP;
   }

   @Override
   public void DY() {
      this.cvK = this.DL();
      if (this.DL()) {
         this.aO = false;
      }

      if (this.cLO != null) {
         ItemStack var1 = this.cLn.adq();
         if (var1 == this.cLO) {
            if (this.cLP <= 25 && this.cLP % 4 == 0) {
               this.b(var1, 5);
            }

            if (--this.cLP == 0 && !this.bes.dGM) {
               this.acx();
            }
         } else {
            this.acv();
         }
      }

      if (this.cLt > 0) {
         this.cLt--;
      }

      if (this.WS()) {
         this.cLC++;
         if (this.cLC > 100) {
            this.cLC = 100;
         }

         if (!this.bes.dGM) {
            if (!this.acC()) {
               this.a(true, true, false);
            } else if (this.bes.awd()) {
               this.a(false, true, true);
            }
         }
      } else if (this.cLC > 0) {
         this.cLC++;
         if (this.cLC >= 110) {
            this.cLC = 0;
         }
      }

      super.DY();
      if (!this.bes.dGM && this.cLq != null && !this.cLq.i(this)) {
         this.Ec();
         this.cLq = this.cLp;
      }

      if (this.isBurning() && this.cLJ.cMZ) {
         this.Uj();
      }

      this.cLu = this.cLx;
      this.cLv = this.cLy;
      this.cLw = this.cLz;
      double var14 = this.gW - this.cLx;
      double var3 = this.gX - this.cLy;
      double var5 = this.gY - this.cLz;
      double var7 = 10.0;
      if (var14 > 10.0) {
         this.cLu = this.cLx = this.gW;
      }

      if (var5 > 10.0) {
         this.cLw = this.cLz = this.gY;
      }

      if (var3 > 10.0) {
         this.cLv = this.cLy = this.gX;
      }

      if (var14 < -10.0) {
         this.cLu = this.cLx = this.gW;
      }

      if (var5 < -10.0) {
         this.cLw = this.cLz = this.gY;
      }

      if (var3 < -10.0) {
         this.cLv = this.cLy = this.gX;
      }

      this.cLx += var14 * 0.25;
      this.cLz += var5 * 0.25;
      this.cLy += var3 * 0.25;
      if (this.cva == null) {
         this.cLI = null;
      }

      if (!this.bes.dGM) {
         this.cLr.M(this);
         this.a(n.dsX);
         if (this.UE()) {
            this.a(n.dsY);
         }
      }

      int var9 = 29999999;
      double var10 = bt.aj(this.gW, -2.9999999E7, 2.9999999E7);
      double var12 = bt.aj(this.gY, -2.9999999E7, 2.9999999E7);
      if (var10 != this.gW || var12 != this.gY) {
         this.setPosition(var10, this.gX, var12);
      }
   }

   @Override
   public int Uh() {
      return this.cLJ.cMZ ? 0 : 80;
   }

   @Override
   protected String Uo() {
      return "game.player.swim";
   }

   @Override
   protected String Ux() {
      return "game.player.swim.splash";
   }

   @Override
   public int UL() {
      return 10;
   }

   @Override
   public void a(String var1, float var2, float var3) {
      this.bes.a(this, var1, var2, var3);
   }

   protected void b(ItemStack var1, int var2) {
      if (var1.aeU() == net.minecraft.item.a.cXO) {
         this.a("random.drink", 0.5F, this.bes.dGA.nextFloat() * 0.1F + 0.9F);
      }

      if (var1.aeU() == net.minecraft.item.a.cXN) {
         for (int var3 = 0; var3 < var2; var3++) {
            Vec3 var4 = new Vec3(((double)this.tc.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            var4 = var4.bO(-this.po * (float) Math.PI / 180.0F);
            var4 = var4.bP(-this.pn * (float) Math.PI / 180.0F);
            double var5 = (double)(-this.tc.nextFloat()) * 0.6 - 0.3;
            Vec3 var7 = new Vec3(((double)this.tc.nextFloat() - 0.5) * 0.3, var5, 0.6);
            var7 = var7.bO(-this.po * (float) Math.PI / 180.0F);
            var7 = var7.bP(-this.pn * (float) Math.PI / 180.0F);
            var7 = var7.an(this.gW, this.gX + (double)this.getEyeHeight(), this.gY);
            if (var1.aee()) {
               this.bes.a(as.dAW, var7.dDW, var7.dDX, var7.dDY, var4.dDW, var4.dDX + 0.05, var4.dDY, Item.p(var1.bP()), var1.yP());
            } else {
               this.bes.a(as.dAW, var7.dDW, var7.dDX, var7.dDY, var4.dDW, var4.dDX + 0.05, var4.dDY, Item.p(var1.bP()));
            }
         }

         this.a("random.eat", 0.5F + 0.5F * (float)this.tc.nextInt(2), (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
      }
   }

   protected void acx() {
      if (this.cLO != null) {
         this.b(this.cLO, 16);
         int var1 = this.cLO.dap;
         ItemStack var2 = this.cLO.b(this.bes, this);
         if (var2 != this.cLO || var2 != null && var2.dap != var1) {
            ItemStack[] var10000 = this.cLn.cMS;
            bu var10001 = this.d(bu.class);
            var10000[bu.bQ()] = var2;
            if (var2.dap == 0) {
               var10000 = this.cLn.cMS;
               var10001 = this.d(bu.class);
               var10000[bu.bQ()] = null;
            }
         }

         this.acv();
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 9) {
         this.acx();
      } else if (var1 == 23) {
         this.cLT = false;
      } else if (var1 == 22) {
         this.cLT = true;
      } else {
         super.a(var1);
      }
   }

   @Override
   protected boolean WN() {
      return this.getHealth() <= 0.0F || this.WS();
   }

   protected void Ec() {
      this.cLq = this.cLp;
   }

   @Override
   public void UG() {
      if (!this.bes.dGM && this.isSneaking()) {
         this.E(null);
         this.setSneaking(false);
      } else {
         double var1 = this.gW;
         double var3 = this.gX;
         double var5 = this.gY;
         float var7 = this.pn;
         float var8 = this.po;
         super.UG();
         this.aTu = this.aTt;
         this.aTt = 0.0F;
         this.W(this.gW - var1, this.gX - var3, this.gY - var5);
         if (this.cva instanceof k) {
            this.po = var8;
            this.pn = var7;
            this.cxY = ((k)this.cva).cxY;
         }
      }
   }

   @Override
   public void Ue() {
      this.p(0.6F, 1.8F);
      super.Ue();
      this.aY(this.getMaxHealth());
      this.cxQ = 0;
   }

   @Override
   protected void En() {
      super.En();
      this.WI();
      this.pp = this.pn;
   }

   @Override
   public void DZ() {
      if (this.cLs > 0) {
         this.cLs--;
      }

      if (this.bes.agY() == net.minecraft.world.f.dFh && this.bes.SU().gy("naturalRegeneration")) {
         if (this.getHealth() < this.getMaxHealth() && this.aUE % 20 == 0) {
            this.P(1.0F);
         }

         if (this.cLr.atR() && this.aUE % 10 == 0) {
            this.cLr.hB(this.cLr.getFoodLevel() + 1);
         }
      }

      this.cLn.adu();
      this.aTu = this.aTt;
      if (this.isInWater() && aHu.bki.bnP.jr) {
         this.ug -= 0.04F;
      }

      super.DZ();
      net.minecraft.entity.ai.attributes.e var1 = this.a(aj.czI);
      if (!this.bes.dGM) {
         var1.as((double)this.cLJ.getWalkSpeed());
      }

      this.cyb = this.cLR;
      if (this.isSprinting()) {
         this.cyb = (float)((double)this.cyb + (double)this.cLR * 0.3);
      }

      this.aX((float)var1.Yn());
      float var2 = bt.aG(this.uf * this.uf + this.uh * this.uh);
      float var3 = (float)(Math.atan(-this.ug * 0.2F) * 15.0);
      if (var2 > 0.1F) {
         var2 = 0.1F;
      }

      if (!this.aO || this.getHealth() <= 0.0F) {
         var2 = 0.0F;
      }

      if (this.aO || this.getHealth() <= 0.0F) {
         var3 = 0.0F;
      }

      this.aTt = this.aTt + (var2 - this.aTt) * 0.4F;
      this.aTv = this.aTv + (var3 - this.aTv) * 0.8F;
      if (this.getHealth() > 0.0F && !this.DL()) {
         AxisAlignedBB var4;
         if (this.cva != null && !this.cva.cvw) {
            var4 = this.Ve().p(this.cva.Ve()).af(1.0, 0.0, 1.0);
         } else {
            var4 = this.Ve().af(1.0, 0.5, 1.0);
         }

         List var5 = this.bes.b(this, var4);

         for (int var6 = 0; var6 < var5.size(); var6++) {
            Entity var7 = (Entity)var5.get(var6);
            if (!var7.cvw) {
               this.ap(var7);
            }
         }
      }
   }

   private void ap(Entity var1) {
      var1.n(this);
   }

   public int acy() {
      return this.cvY.en(18);
   }

   public void fC(int var1) {
      this.cvY.b(18, var1);
   }

   public void fD(int var1) {
      int var2 = this.acy();
      this.cvY.b(18, var2 + var1);
   }

   @Override
   public void b(ad var1) {
      super.b(var1);
      this.p(0.2F, 0.2F);
      this.setPosition(this.gW, this.gX, this.gY);
      this.ug = 0.1F;
      if (this.yH().equals("Notch")) {
         this.a(new ItemStack(Items.cSy, 1), true, false);
      }

      if (!this.bes.SU().gy("keepInventory")) {
         this.cLn.adv();
      }

      this.uf = (double)(-bt.bB((this.cxP + this.pr) * (float) Math.PI / 180.0F) * 0.1F);
      this.uh = (double)(-bt.bx((this.cxP + this.pr) * (float) Math.PI / 180.0F) * 0.1F);
      this.a(n.dtp);
      this.b(n.dsY);
   }

   @Override
   protected String Wz() {
      return "game.player.hurt";
   }

   @Override
   protected String WA() {
      return "game.player.die";
   }

   @Override
   public void b(Entity var1, int var2) {
      this.fD(var2);
      Collection var3 = this.acO().a(net.minecraft.scoreboard.b.dmK);
      if (var1 instanceof EntityPlayer) {
         this.a(n.dts);
         var3.addAll(this.acO().a(net.minecraft.scoreboard.b.dmJ));
         var3.addAll(this.aq(var1));
      } else {
         this.a(n.dtq);
      }

      for (net.minecraft.scoreboard.g var5 : var3) {
         net.minecraft.scoreboard.d var6 = this.acO().b(this.yH(), var5);
         var6.akX();
      }
   }

   private Collection<net.minecraft.scoreboard.g> aq(Entity var1) {
      net.minecraft.scoreboard.h var2 = this.acO().fv(this.yH());
      if (var2 != null) {
         int var3 = var2.all().ath();
         if (var3 >= 0 && var3 < net.minecraft.scoreboard.b.dmN.length) {
            for (net.minecraft.scoreboard.g var5 : this.acO().a(net.minecraft.scoreboard.b.dmN[var3])) {
               net.minecraft.scoreboard.d var6 = this.acO().b(var1.yH(), var5);
               var6.akX();
            }
         }
      }

      net.minecraft.scoreboard.h var7 = this.acO().fv(var1.yH());
      if (var7 != null) {
         int var8 = var7.all().ath();
         if (var8 >= 0 && var8 < net.minecraft.scoreboard.b.dmM.length) {
            return this.acO().a(net.minecraft.scoreboard.b.dmM[var8]);
         }
      }

      return Lists.newArrayList();
   }

   public net.minecraft.entity.item.i W(boolean var1) {
      return this.a(this.cLn.ar(this.cLn.cMU, var1 && this.cLn.adq() != null ? this.cLn.adq().dap : 1), false, true);
   }

   public net.minecraft.entity.item.i d(ItemStack var1, boolean var2) {
      return this.a(var1, false, false);
   }

   public net.minecraft.entity.item.i a(ItemStack var1, boolean var2, boolean var3) {
      if (var1 == null) {
         return null;
      } else if (var1.dap == 0) {
         return null;
      } else {
         double var4 = this.gX - 0.3F + (double)this.getEyeHeight();
         net.minecraft.entity.item.i var6 = new net.minecraft.entity.item.i(this.bes, this.gW, var4, this.gY, var1);
         var6.fc(40);
         if (var3) {
            var6.em(this.yH());
         }

         if (var2) {
            float var7 = this.tc.nextFloat() * 0.5F;
            float var8 = this.tc.nextFloat() * (float) Math.PI * 2.0F;
            var6.uf = (double)(-bt.bx(var8) * var7);
            var6.uh = (double)(bt.bB(var8) * var7);
            var6.ug = 0.2F;
         } else {
            float var9 = 0.3F;
            var6.uf = (double)(-bt.bx(this.pr / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI) * var9);
            var6.uh = (double)(bt.bB(this.pr / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI) * var9);
            var6.ug = (double)(-bt.bx(this.po / 180.0F * (float) Math.PI) * var9 + 0.1F);
            float var11 = this.tc.nextFloat() * (float) Math.PI * 2.0F;
            var9 = 0.02F * this.tc.nextFloat();
            var6.uf = var6.uf + Math.cos((double)var11) * (double)var9;
            var6.ug = var6.ug + (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.1F);
            var6.uh = var6.uh + Math.sin((double)var11) * (double)var9;
         }

         this.a(var6);
         if (var3) {
            this.a(n.dtm);
         }

         return var6;
      }
   }

   protected void a(net.minecraft.entity.item.i var1) {
      this.bes.H(var1);
   }

   public float E(Block var1) {
      float var2 = this.cLn.G(var1);
      if (var2 > 1.0F) {
         int var3 = l.K(this);
         bu var10000 = this.d(bu.class);
         ItemStack var4 = bu.bO();
         if (var3 > 0 && var4 != null) {
            var2 += (float)(var3 * var3 + 1);
         }
      }

      if (this.a(net.minecraft.potion.a.djO)) {
         var2 *= 1.0F + (float)(this.b(net.minecraft.potion.a.djO).ajR() + 1) * 0.2F;
      }

      if (this.a(net.minecraft.potion.a.djP)) {
         float var5 = 1.0F;

         var2 *= switch (this.b(net.minecraft.potion.a.djP).ajR()) {
            case 0 -> 0.3F;
            case 1 -> 0.09F;
            case 2 -> 0.0027F;
            default -> 8.1E-4F;
         };
      }

      if (this.c(Material.bhT) && !l.Q(this)) {
         var2 /= 5.0F;
      }

      if (!this.aO) {
         var2 /= 5.0F;
      }

      return var2;
   }

   public boolean F(Block var1) {
      return this.cLn.H(var1);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cwq = e(this.bIf);
      v var2 = var1.D("Inventory", 10);
      this.cLn.b(var2);
      this.cLn.cMU = var1.eJ("SelectedItemSlot");
      this.cLA = var1.eR("Sleeping");
      this.cLC = var1.eI("SleepTimer");
      this.cLM = var1.eL("XpP");
      this.cLK = var1.eJ("XpLevel");
      this.cLL = var1.eJ("XpTotal");
      this.cLN = var1.eJ("XpSeed");
      if (this.cLN == 0) {
         this.cLN = this.tc.nextInt();
      }

      this.fC(var1.eJ("Score"));
      if (this.cLA) {
         this.cLB = new net.minecraft.util.b(this);
         this.a(true, true, false);
      }

      if (var1.C("SpawnX", 99) && var1.C("SpawnY", 99) && var1.C("SpawnZ", 99)) {
         this.cLG = new net.minecraft.util.b(var1.eJ("SpawnX"), var1.eJ("SpawnY"), var1.eJ("SpawnZ"));
         this.cLH = var1.eR("SpawnForced");
      }

      this.cLr.E(var1);
      this.cLJ.p(var1);
      if (var1.C("EnderItems", 9)) {
         v var3 = var1.D("EnderItems", 10);
         this.cLo.c(var3);
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.b("Inventory", this.cLn.a(new v()));
      var1.B("SelectedItemSlot", this.cLn.cMU);
      var1.o("Sleeping", this.cLA);
      var1.a("SleepTimer", (short)this.cLC);
      var1.a("XpP", this.cLM);
      var1.B("XpLevel", this.cLK);
      var1.B("XpTotal", this.cLL);
      var1.B("XpSeed", this.cLN);
      var1.B("Score", this.acy());
      if (this.cLG != null) {
         var1.B("SpawnX", this.cLG.xf());
         var1.B("SpawnY", this.cLG.xg());
         var1.B("SpawnZ", this.cLG.xj());
         var1.o("SpawnForced", this.cLH);
      }

      this.cLr.F(var1);
      this.cLJ.o(var1);
      var1.b("EnderItems", this.cLo.adW());
      ItemStack var2 = this.cLn.adq();
      if (var2 != null && var2.bP() != null) {
         var1.b("SelectedItem", var2.t(new net.minecraft.nbt.n()));
      }
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if (this.cLJ.cMZ && !var1.asP()) {
         return false;
      } else {
         this.cyf = 0;
         if (this.getHealth() <= 0.0F) {
            return false;
         } else {
            if (this.WS() && !this.bes.dGM) {
               this.a(true, true, false);
            }

            if (var1.asZ()) {
               if (this.bes.agY() == net.minecraft.world.f.dFh) {
                  var2 = 0.0F;
               }

               if (this.bes.agY() == net.minecraft.world.f.dFi) {
                  var2 = var2 / 2.0F + 1.0F;
               }

               if (this.bes.agY() == net.minecraft.world.f.dFk) {
                  var2 = var2 * 3.0F / 2.0F;
               }
            }

            if (var2 == 0.0F) {
               return false;
            } else {
               Entity var3 = var1.dl();
               if (var3 instanceof net.minecraft.entity.projectile.a && ((net.minecraft.entity.projectile.a)var3).cNo != null) {
                  var3 = ((net.minecraft.entity.projectile.a)var3).cNo;
               }

               return super.a(var1, var2);
            }
         }
      }
   }

   public boolean D(EntityPlayer var1) {
      net.minecraft.scoreboard.l var2 = this.Wi();
      net.minecraft.scoreboard.l var3 = var1.Wi();
      return var2 == null || !var2.b(var3) || var2.alg();
   }

   @Override
   protected void aZ(float var1) {
      this.cLn.aZ(var1);
   }

   @Override
   public int WC() {
      return this.cLn.WC();
   }

   public float acz() {
      int var1 = 0;

      for (ItemStack var5 : this.cLn.cMT) {
         if (var5 != null) {
            var1++;
         }
      }

      return (float)var1 / (float)this.cLn.cMT.length;
   }

   @Override
   protected void b(ad var1, float var2) {
      if (!this.a(var1)) {
         if (!var1.asN() && this.acw() && var2 > 0.0F) {
            var2 = (1.0F + var2) * 0.5F;
         }

         var2 = this.c(var1, var2);
         var2 = this.d(var1, var2);
         float var7 = Math.max(var2 - this.WU(), 0.0F);
         this.bb(this.WU() - (var2 - var7));
         if (var7 != 0.0F) {
            this.bs(var1.asO());
            float var4 = this.getHealth();
            this.aY(this.getHealth() - var7);
            this.WD().a(var1, var4, var7);
            if (var7 < 3.4028235E37F) {
               this.a(n.dto, Math.round(var7 * 10.0F));
            }
         }
      }
   }

   public void a(net.minecraft.tileentity.ag var1) {
   }

   public void a(net.minecraft.command.server.e var1) {
   }

   public void a(ae var1) {
   }

   public void a(ab var1) {
   }

   public void a(net.minecraft.entity.passive.f var1, ab var2) {
   }

   public void a(m var1) {
   }

   public void G(ItemStack var1) {
   }

   public boolean ar(Entity var1) {
      if (this.DL()) {
         if (var1 instanceof ab) {
            this.a((ab)var1);
         }

         return false;
      } else {
         ItemStack var2 = this.acA();
         ItemStack var3 = var2 != null ? var2.aeS() : null;
         if (!var1.o(this)) {
            if (var2 != null && var1 instanceof EntityLivingBase) {
               if (this.cLJ.cNc) {
                  var2 = var3;
               }

               if (var2.a(this, (EntityLivingBase)var1)) {
                  if (var2.dap <= 0 && !this.cLJ.cNc) {
                     this.acB();
                  }

                  return true;
               }
            }

            return false;
         } else {
            if (var2 != null && var2 == this.acA()) {
               if (var2.dap <= 0 && !this.cLJ.cNc) {
                  this.acB();
               } else if (var2.dap < var3.dap && this.cLJ.cNc) {
                  var2.dap = var3.dap;
               }
            }

            return true;
         }
      }
   }

   public ItemStack acA() {
      return this.cLn.adq();
   }

   public void acB() {
      g var10000 = this.cLn;
      bu var10001 = this.d(bu.class);
      var10000.g(bu.bQ(), null);
   }

   @Override
   public double Mv() {
      return -0.35;
   }

   public void as(Entity var1) {
      if (var1.Jo() && !var1.Y(this)) {
         float var2 = (float)this.a(aj.czJ).Yn();
         int var3 = 0;
         float var4;
         if (var1 instanceof EntityLivingBase) {
            var4 = l.b(this.VW(), ((EntityLivingBase)var1).WK());
         } else {
            var4 = l.b(this.VW(), z.czm);
         }

         var3 += l.I(this);
         if (this.isSprinting()) {
            var3++;
         }

         if (var2 > 0.0F || var4 > 0.0F) {
            boolean var5 = this.cvA > 0.0F
               && !this.aO
               && !this.isOnLadder()
               && !this.isInWater()
               && !this.a(net.minecraft.potion.a.dka)
               && this.cva == null
               && var1 instanceof EntityLivingBase;
            if (var5 && var2 > 0.0F) {
               var2 *= 1.5F;
            }

            var2 += var4;
            boolean var6 = false;
            int var7 = l.J(this);
            if (var1 instanceof EntityLivingBase && var7 > 0 && !var1.isBurning()) {
               var6 = true;
               var1.ev(1);
            }

            double var8 = var1.uf;
            double var10 = var1.ug;
            double var12 = var1.uh;
            boolean var14 = var1.a(ad.L(this), var2);
            if (var14) {
               if (var3 > 0) {
                  var1.P(
                     (double)(-bt.bx(this.pr * (float) Math.PI / 180.0F) * (float)var3 * 0.5F),
                     0.1,
                     (double)(bt.bB(this.pr * (float) Math.PI / 180.0F) * (float)var3 * 0.5F)
                  );
                  Event_ed var15 = new Event_ed(0.6, false);
                  hackclient.rise.a.a.e().d(var15);
                  this.uf = this.uf * var15.getSlowDown();
                  this.uh = this.uh * var15.getSlowDown();
                  this.setSprinting(var15.isSprint());
               }

               if (var1 instanceof e && var1.cvt) {
                  ((e)var1).cMn.B(new net.minecraft.network.play.server.t(var1));
                  var1.cvt = false;
                  var1.uf = var8;
                  var1.ug = var10;
                  var1.uh = var12;
               }

               if (var5) {
                  this.F(var1);
               }

               if (var4 > 0.0F) {
                  this.G(var1);
               }

               if (var2 >= 18.0F) {
                  this.a(net.minecraft.stats.b.dsu);
               }

               this.af(var1);
               if (var1 instanceof EntityLivingBase) {
                  l.a((EntityLivingBase)var1, this);
               }

               l.b(this, var1);
               ItemStack var20 = this.acA();
               Object var16 = var1;
               if (var1 instanceof net.minecraft.entity.boss.c) {
                  ac var17 = ((net.minecraft.entity.boss.c)var1).cEI;
                  if (var17 instanceof EntityLivingBase) {
                     var16 = (EntityLivingBase)var17;
                  }
               }

               if (var20 != null && var16 instanceof EntityLivingBase) {
                  var20.a((EntityLivingBase)var16, this);
                  if (var20.dap <= 0) {
                     this.acB();
                  }
               }

               if (var1 instanceof EntityLivingBase) {
                  this.a(n.dtn, Math.round(var2 * 10.0F));
                  if (var7 > 0) {
                     var1.ev(var7 * 4);
                  }
               }

               this.bs(0.3F);
            } else if (var6) {
               var1.Uj();
            }
         }
      }
   }

   public void F(Entity var1) {
   }

   public void G(Entity var1) {
   }

   public void Eb() {
   }

   @Override
   public void Uf() {
      super.Uf();
      this.cLp.E(this);
      if (this.cLq != null) {
         this.cLq.E(this);
      }
   }

   @Override
   public boolean UF() {
      return !this.cLA && super.UF();
   }

   public boolean Ef() {
      return false;
   }

   public GameProfile IQ() {
      return this.bIf;
   }

   public d aj(net.minecraft.util.b var1) {
      if (!this.bes.dGM) {
         if (this.WS() || !this.UE()) {
            return d.cMi;
         }

         if (!this.bes.dGB.awI()) {
            return d.cMf;
         }

         if (this.bes.awd()) {
            return d.cMg;
         }

         if (Math.abs(this.gW - (double)var1.xf()) > 3.0 || Math.abs(this.gX - (double)var1.xg()) > 2.0 || Math.abs(this.gY - (double)var1.xj()) > 3.0) {
            return d.cMh;
         }

         double var2 = 8.0;
         double var4 = 5.0;
         List var6 = this.bes
            .a(
               aa.class,
               new AxisAlignedBB(
                  (double)var1.xf() - 8.0,
                  (double)var1.xg() - 5.0,
                  (double)var1.xj() - 8.0,
                  (double)var1.xf() + 8.0,
                  (double)var1.xg() + 5.0,
                  (double)var1.xj() + 8.0
               )
            );
         if (!var6.isEmpty()) {
            return d.cMj;
         }
      }

      if (this.isRiding()) {
         this.E(null);
      }

      this.p(0.2F, 0.2F);
      if (this.bes.aJ(var1)) {
         ao var7 = this.bes.L(var1).b(BlockDirectional.aWZ);
         float var3 = 0.5F;
         float var8 = 0.5F;
         switch (var7) {
            case dzJ:
               var8 = 0.9F;
               break;
            case dzI:
               var8 = 0.1F;
               break;
            case dzK:
               var3 = 0.1F;
               break;
            case dzL:
               var3 = 0.9F;
         }

         this.u(var7);
         this.setPosition((double)((float)var1.xf() + var3), (double)((float)var1.xg() + 0.6875F), (double)((float)var1.xj() + var8));
      } else {
         this.setPosition((double)((float)var1.xf() + 0.5F), (double)((float)var1.xg() + 0.6875F), (double)((float)var1.xj() + 0.5F));
      }

      this.cLA = true;
      this.cLC = 0;
      this.cLB = var1;
      this.uf = this.uh = this.ug = 0.0;
      if (!this.bes.dGM) {
         this.bes.awu();
      }

      return d.cMe;
   }

   private void u(ao var1) {
      this.cLD = 0.0F;
      this.cLF = 0.0F;
      switch (var1) {
         case dzJ:
            this.cLF = -1.8F;
            break;
         case dzI:
            this.cLF = 1.8F;
            break;
         case dzK:
            this.cLD = 1.8F;
            break;
         case dzL:
            this.cLD = -1.8F;
      }
   }

   public void a(boolean var1, boolean var2, boolean var3) {
      this.p(0.6F, 1.8F);
      IBlockState var4 = this.bes.L(this.cLB);
      if (this.cLB != null && var4.dg() == Blocks.cOU) {
         this.bes.a(this.cLB, var4.a(BlockBed.aWB, false), 4);
         net.minecraft.util.b var5 = BlockBed.b(this.bes, this.cLB, 0);
         if (var5 == null) {
            var5 = this.cLB.arJ();
         }

         this.setPosition((double)((float)var5.xf() + 0.5F), (double)((float)var5.xg() + 0.1F), (double)((float)var5.xj() + 0.5F));
      }

      this.cLA = false;
      if (!this.bes.dGM && var2) {
         this.bes.awu();
      }

      this.cLC = var1 ? 0 : 100;
      if (var3) {
         this.a(this.cLB, false);
      }
   }

   private boolean acC() {
      return this.bes.L(this.cLB).dg() == Blocks.cOU;
   }

   public static net.minecraft.util.b c(World var0, net.minecraft.util.b var1, boolean var2) {
      Block var3 = var0.L(var1).dg();
      if (var3 != Blocks.cOU) {
         if (!var2) {
            return null;
         } else {
            boolean var4 = var3.yl();
            boolean var5 = var0.L(var1.arJ()).dg().yl();
            return var4 && var5 ? var1 : null;
         }
      } else {
         return BlockBed.b(var0, var1, 0);
      }
   }

   public float acD() {
      if (this.cLB != null) {
         ao var1 = this.bes.L(this.cLB).b(BlockDirectional.aWZ);
         switch (var1) {
            case dzJ:
               return 90.0F;
            case dzI:
               return 270.0F;
            case dzK:
               return 0.0F;
            case dzL:
               return 180.0F;
         }
      }

      return 0.0F;
   }

   @Override
   public boolean WS() {
      return this.cLA;
   }

   public boolean acE() {
      return this.cLA && this.cLC >= 100;
   }

   public int acF() {
      return this.cLC;
   }

   public void b(ba var1) {
   }

   public net.minecraft.util.b acG() {
      return this.cLG;
   }

   public boolean acH() {
      return this.cLH;
   }

   public void a(net.minecraft.util.b var1, boolean var2) {
      if (var1 != null) {
         this.cLG = var1;
         this.cLH = var2;
      } else {
         this.cLG = null;
         this.cLH = false;
      }
   }

   public void a(net.minecraft.stats.f var1) {
      this.a(var1, 1);
   }

   public void a(net.minecraft.stats.f var1, int var2) {
   }

   public void b(net.minecraft.stats.f var1) {
   }

   @Override
   public void jump() {
      super.jump();
      float var1 = ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47 ? 0.8F : 0.2F;
      float var2 = ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47 ? 0.2F : 0.05F;
      this.a(n.dtl);
      if (this.isSprinting()) {
         this.bs(var1);
      } else {
         this.bs(var2);
      }
   }

   @Override
   public void u(float var1, float var2) {
      double var3 = this.gW;
      double var5 = this.gX;
      double var7 = this.gY;
      if (this.cLJ.cNa && this.cva == null) {
         double var9 = this.ug;
         float var11 = this.cyb;
         this.cyb = this.cLJ.getFlySpeed() * (float)(this.isSprinting() ? 2 : 1);
         super.u(var1, var2);
         this.ug = var9 * 0.6;
         this.cyb = var11;
      } else {
         super.u(var1, var2);
      }

      this.V(this.gW - var3, this.gX - var5, this.gY - var7);
   }

   @Override
   public float WR() {
      if (this instanceof net.minecraft.client.entity.c) {
         ScaffoldModule var1 = hackclient.rise.a.a.g().c(ScaffoldModule.class);
         if (var1 != null && var1.isEnabled() && var1.ajt.xq()) {
            if (net.minecraft.client.d.BL().aLB.ckQ.RQ()) {
               return 0.13000001F;
            }

            return 0.1F;
         }
      }

      return (float)this.a(aj.czI).Yn();
   }

   public void V(double var1, double var3, double var5) {
      if (this.cva == null) {
         if (this.c(Material.bhT)) {
            int var7 = Math.round(bt.aG(var1 * var1 + var3 * var3 + var5 * var5) * 100.0F);
            if (var7 > 0) {
               this.a(n.dtg, var7);
               this.bs(0.015F * (float)var7 * 0.01F);
            }
         } else if (this.isInWater()) {
            int var8 = Math.round(bt.aG(var1 * var1 + var5 * var5) * 100.0F);
            if (var8 > 0) {
               this.a(n.dtc, var8);
               this.bs(0.015F * (float)var8 * 0.01F);
            }
         } else if (this.isOnLadder()) {
            if (var3 > 0.0) {
               this.a(n.dte, (int)Math.round(var3 * 100.0));
            }
         } else if (this.aO) {
            int var9 = Math.round(bt.aG(var1 * var1 + var5 * var5) * 100.0F);
            if (var9 > 0) {
               this.a(n.dsZ, var9);
               if (this.isSprinting()) {
                  this.a(n.dtb, var9);
                  this.bs(0.099999994F * (float)var9 * 0.01F);
               } else {
                  if (this.isSneaking()) {
                     this.a(n.dta, var9);
                  }

                  this.bs(0.01F * (float)var9 * 0.01F);
               }
            }
         } else {
            int var10 = Math.round(bt.aG(var1 * var1 + var5 * var5) * 100.0F);
            if (var10 > 25) {
               this.a(n.dtf, var10);
            }
         }
      }
   }

   private void W(double var1, double var3, double var5) {
      if (this.cva != null) {
         int var7 = Math.round(bt.aG(var1 * var1 + var3 * var3 + var5 * var5) * 100.0F);
         if (var7 > 0) {
            if (this.cva instanceof net.minecraft.entity.item.k) {
               this.a(n.dth, var7);
               if (this.cLI == null) {
                  this.cLI = new net.minecraft.util.b(this);
               } else if (this.cLI.ao((double)bt.aI(this.gW), (double)bt.aI(this.gX), (double)bt.aI(this.gY)) >= 1000000.0) {
                  this.a(net.minecraft.stats.b.dsf);
               }
            } else if (this.cva instanceof net.minecraft.entity.item.b) {
               this.a(n.dti, var7);
            } else if (this.cva instanceof k) {
               this.a(n.dtj, var7);
            } else if (this.cva instanceof net.minecraft.entity.passive.f) {
               this.a(n.dtk, var7);
            }
         }
      }
   }

   @Override
   public void r(float var1, float var2) {
      if (!this.cLJ.cNb) {
         if (var1 >= 2.0F) {
            this.a(n.dtd, (int)Math.round((double)var1 * 100.0));
         }

         super.r(var1, var2);
      }
   }

   @Override
   protected void Uu() {
      if (!this.DL()) {
         super.Uu();
      }
   }

   @Override
   protected String eM(int var1) {
      return var1 > 4 ? "game.player.hurt.fall.big" : "game.player.hurt.fall.small";
   }

   @Override
   public void R(EntityLivingBase var1) {
      if (var1 instanceof net.minecraft.entity.monster.aw) {
         this.a(net.minecraft.stats.b.dsh);
      }

      o var2 = net.minecraft.entity.n.cxa.get(net.minecraft.entity.n.ad(var1));
      if (var2 != null) {
         this.a(var2.cxe);
      }
   }

   @Override
   public void UP() {
      if (!this.cLJ.cNa) {
         super.UP();
      }
   }

   @Override
   public ItemStack eH(int var1) {
      return this.cLn.fJ(var1);
   }

   public void fE(int var1) {
      this.fD(var1);
      int var2 = Integer.MAX_VALUE - this.cLL;
      if (var1 > var2) {
         var1 = var2;
      }

      this.cLM = this.cLM + (float)var1 / (float)this.acJ();

      for (this.cLL += var1; this.cLM >= 1.0F; this.cLM = this.cLM / (float)this.acJ()) {
         this.cLM = (this.cLM - 1.0F) * (float)this.acJ();
         this.fG(1);
      }
   }

   public int acI() {
      return this.cLN;
   }

   public void fF(int var1) {
      this.cLK -= var1;
      if (this.cLK < 0) {
         this.cLK = 0;
         this.cLM = 0.0F;
         this.cLL = 0;
      }

      this.cLN = this.tc.nextInt();
   }

   public void fG(int var1) {
      this.cLK += var1;
      if (this.cLK < 0) {
         this.cLK = 0;
         this.cLM = 0.0F;
         this.cLL = 0;
      }

      if (var1 > 0 && this.cLK % 5 == 0 && (float)this.cLS < (float)this.aUE - 100.0F) {
         float var2 = this.cLK > 30 ? 1.0F : (float)this.cLK / 30.0F;
         this.bes.a((Entity)this, "random.levelup", var2 * 0.75F, 1.0F);
         this.cLS = this.aUE;
      }
   }

   public int acJ() {
      return this.cLK >= 30 ? 112 + (this.cLK - 30) * 9 : (this.cLK >= 15 ? 37 + (this.cLK - 15) * 5 : 7 + this.cLK * 2);
   }

   public void bs(float var1) {
      if (!this.cLJ.cMZ && !this.bes.dGM) {
         this.cLr.bs(var1);
      }
   }

   public aw acK() {
      return this.cLr;
   }

   public boolean bK(boolean var1) {
      return (var1 || this.cLr.atR()) && !this.cLJ.cMZ;
   }

   public boolean acL() {
      return this.getHealth() > 0.0F && this.getHealth() < this.getMaxHealth();
   }

   public void c(ItemStack var1, int var2) {
      if (var1 != this.cLO) {
         this.cLO = var1;
         this.cLP = var2;
         if (!this.bes.dGM) {
            this.aF(true);
         }
      }
   }

   public boolean acM() {
      return this.cLJ.cNd;
   }

   public boolean a(net.minecraft.util.b var1, ao var2, ItemStack var3) {
      if (this.cLJ.cNd) {
         return true;
      } else if (var3 == null) {
         return false;
      } else {
         net.minecraft.util.b var4 = var1.x(var2.ato());
         Block var5 = this.bes.L(var4).dg();
         return var3.w(var5) || var3.afe();
      }
   }

   @Override
   protected int r(EntityPlayer var1) {
      if (this.bes.SU().gy("keepInventory")) {
         return 0;
      } else {
         int var2 = this.cLK * 7;
         return var2 > 100 ? 100 : var2;
      }
   }

   @Override
   protected boolean isPlayer() {
      return true;
   }

   @Override
   public boolean Vb() {
      return true;
   }

   public void b(EntityPlayer var1, boolean var2) {
      if (var2) {
         this.cLn.a(var1.cLn);
         this.aY(var1.getHealth());
         this.cLr = var1.cLr;
         this.cLK = var1.cLK;
         this.cLL = var1.cLL;
         this.cLM = var1.cLM;
         this.fC(var1.acy());
         this.cwm = var1.cwm;
         this.cwn = var1.cwn;
         this.cwo = var1.cwo;
      } else if (this.bes.SU().gy("keepInventory")) {
         this.cLn.a(var1.cLn);
         this.cLK = var1.cLK;
         this.cLL = var1.cLL;
         this.cLM = var1.cLM;
         this.fC(var1.acy());
      }

      this.cLN = var1.cLN;
      this.cLo = var1.cLo;
      this.Ub().b(10, var1.Ub().el(10));
   }

   @Override
   protected boolean Jl() {
      return !this.cLJ.cNa;
   }

   public void Ee() {
   }

   public void a(net.minecraft.world.ao var1) {
   }

   @Override
   public String yH() {
      return this.bIf.getName();
   }

   public ag acN() {
      return this.cLo;
   }

   @Override
   public ItemStack eG(int var1) {
      return var1 == 0 ? this.cLn.adq() : this.cLn.cMT[var1 - 1];
   }

   @Override
   public ItemStack VW() {
      return this.cLn.adq();
   }

   @Override
   public void c(int var1, ItemStack var2) {
      this.cLn.cMT[var1] = var2;
   }

   @Override
   public boolean p(EntityPlayer var1) {
      if (!this.isInvisible()) {
         return false;
      } else if (var1.DL()) {
         return false;
      } else {
         net.minecraft.scoreboard.l var2 = this.Wi();
         return var2 == null || var1 == null || var1.Wi() != var2 || !var2.alh();
      }
   }

   public abstract boolean DL();

   @Override
   public ItemStack[] UN() {
      return this.cLn.cMT;
   }

   @Override
   public boolean UY() {
      return !this.cLJ.cNa;
   }

   public net.minecraft.scoreboard.i acO() {
      return this.bes.Tp();
   }

   @Override
   public net.minecraft.scoreboard.l Wi() {
      return this.acO().fv(this.yH());
   }

   @Override
   public ba yJ() {
      s var1 = new s(net.minecraft.scoreboard.h.a(this.Wi(), this.yH()));
      var1.asb().a(new net.minecraft.event.a(net.minecraft.event.b.cOc, "/msg " + this.yH() + " "));
      var1.asb().a(this.Vd());
      var1.asb().ge(this.yH());
      return var1;
   }

   @Override
   public float getEyeHeight() {
      float var1 = 1.62F;
      if (!cl.bN.T(60L)) {
         var1 = (float)(1.62F - (this.cvD + (this.gX - this.cvD) * (double)net.minecraft.client.d.BL().bka.caw - cl.y));
      }

      if (this.WS()) {
         var1 = 0.2F;
      }

      if (this.isSneaking() && this.cLV.T(100L)) {
         var1 -= 0.08F;
      }

      return var1;
   }

   @Override
   public void bb(float var1) {
      if (var1 < 0.0F) {
         var1 = 0.0F;
      }

      this.Ub().b(17, var1);
   }

   @Override
   public float WU() {
      return this.Ub().eo(17);
   }

   public static UUID e(GameProfile var0) {
      UUID var1 = var0.getId();
      if (var1 == null) {
         var1 = eo(var0.getName());
      }

      return var1;
   }

   public static UUID eo(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(Charsets.UTF_8));
   }

   public boolean b(q var1) {
      if (var1.isEmpty()) {
         return true;
      } else {
         ItemStack var2 = this.acA();
         return var2 != null && var2.aeZ() && var2.getDisplayName().equals(var1.avZ());
      }
   }

   public boolean c(f var1) {
      return (this.Ub().el(10) & var1.adl()) == var1.adl();
   }

   @Override
   public boolean SS() {
      return MinecraftServer.age().dnW[0].SU().gy("sendCommandFeedback");
   }

   @Override
   public boolean f(int var1, ItemStack var2) {
      if (var1 >= 0 && var1 < this.cLn.cMS.length) {
         this.cLn.g(var1, var2);
         return true;
      } else {
         int var3 = var1 - 100;
         if (var3 >= 0 && var3 < this.cLn.cMT.length) {
            int var5 = var3 + 1;
            if (var2 != null && var2.bP() != null) {
               if (var2.bP() instanceof y) {
                  if (p.W(var2) != var5) {
                     return false;
                  }
               } else if (var5 != 4 || var2.bP() != Items.cVr && !(var2.bP() instanceof af)) {
                  return false;
               }
            }

            this.cLn.g(var3 + this.cLn.cMS.length, var2);
            return true;
         } else {
            int var4 = var1 - 200;
            if (var4 >= 0 && var4 < this.cLo.Zu()) {
               this.cLo.g(var4, var2);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public boolean acP() {
      return this.cLT;
   }

   public void bL(boolean var1) {
      this.cLT = var1;
   }
}
