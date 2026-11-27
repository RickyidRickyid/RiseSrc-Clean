package net.minecraft.entity;

import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import hackclient.rise.Event_ee;
import hackclient.rise.Event_ef;
import hackclient.rise.Event_ga;
import hackclient.rise.ait;
import hackclient.rise.bs;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.Block$SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.ai.attributes.c;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public abstract class EntityLivingBase extends Entity implements Serializable {
   private static final UUID cxE = UUID.fromString("662A6B8D-DA3E-4C1C-8813-96EA6097278D");
   private static final net.minecraft.entity.ai.attributes.a cxF = new net.minecraft.entity.ai.attributes.a(cxE, "Sprinting speed boost", 0.3F, 2).aN(false);
   private c cxG;
   private final net.minecraft.util.ab cxH = new net.minecraft.util.ab(this);
   private final Map<Integer, net.minecraft.potion.d> cxI = Maps.newHashMap();
   private final ItemStack[] cxJ = new ItemStack[5];
   public boolean cxK;
   public int cxL;
   public int cxM;
   public int cxN;
   public int zd;
   public int cxO;
   public float cxP;
   public int cxQ;
   public float cxR;
   public float ko;
   public float cxS;
   public float cxT;
   public float cxU;
   public int cxV = 20;
   public float aTw;
   public float aTv;
   public float cxW;
   public float cxX;
   public float cxY;
   public float cxZ;
   public float pp;
   public float cya;
   public float cyb = 0.02F;
   protected EntityPlayer cyc;
   protected int cyd;
   protected boolean cye;
   protected int cyf;
   protected float cyg;
   protected float cyh;
   protected float cyi;
   protected float cyj;
   protected float cyk;
   protected int cyl;
   protected float cym;
   public boolean cyn;
   public float cyo;
   public float cyp;
   protected float cyq;
   protected int cyr;
   protected double cys;
   protected double cyt;
   protected double cyu;
   protected double cyv;
   protected double cyw;
   private boolean cyx = true;
   private EntityLivingBase cyy;
   private int cyz;
   private EntityLivingBase cyA;
   private int cyB;
   private float cyC;
   public int cyD;
   public int cyE;
   private float cyF;

   @Override
   public void Ua() {
      this.a(net.minecraft.util.ad.dyA, Float.MAX_VALUE);
   }

   public EntityLivingBase(World var1) {
      super(var1);
      this.VC();
      this.aY(this.getMaxHealth());
      this.cuX = true;
      this.cxX = (float)((Math.random() + 1.0) * 0.01F);
      this.setPosition(this.gW, this.gX, this.gY);
      this.cxW = (float)Math.random() * 12398.0F;
      this.pn = (float)(Math.random() * Math.PI * 2.0);
      this.pp = this.pn;
      this.cvJ = 0.6F;
   }

   @Override
   protected void Jm() {
      this.cvY.a(7, 0);
      this.cvY.a(8, (byte)0);
      this.cvY.a(9, (byte)0);
      this.cvY.a(6, 1.0F);
   }

   protected void VC() {
      this.WJ().c(aj.czF);
      this.WJ().c(aj.czH);
      this.WJ().c(aj.czI);
   }

   @Override
   protected void a(double var1, boolean var3, Block var4, net.minecraft.util.b var5) {
      if (!this.isInWater()) {
         this.Ut();
      }

      if (!this.bes.dGM && this.cvA > 3.0F && var3) {
         IBlockState var6 = this.bes.L(var5);
         Block var7 = var6.dg();
         float var8 = (float)bt.bM(this.cvA - 3.0F);
         if (var7.xO() != Material.bhM) {
            double var9 = (double)Math.min(0.2F + var8 / 15.0F, 10.0F);
            if (var9 > 2.5) {
               var9 = 2.5;
            }

            int var11 = (int)(150.0 * var9);
            ((net.minecraft.world.ai)this.bes).a(as.dAY, this.gW, this.gX, this.gY, var11, 0.0, 0.0, 0.0, 0.15F, Block.a(var6));
         }
      }

      super.a(var1, var3, var4, var5);
   }

   public boolean Wk() {
      return false;
   }

   @Override
   public void Ug() {
      this.zd = this.cxN;
      this.cxR = this.ko;
      super.Ug();
      this.bes.dGJ.fb("livingEntityBaseTick");
      boolean var1 = this instanceof EntityPlayer;
      if (this.UE()) {
         if (this.UF()) {
            this.a(net.minecraft.util.ad.dyv, 1.0F);
         } else if (var1 && !this.bes.Th().w(this.Ve())) {
            double var2 = this.bes.Th().aE(this) + this.bes.Th().aye();
            if (var2 < 0.0) {
               this.a(net.minecraft.util.ad.dyv, (float)Math.max(1, bt.aI(-var2 * this.bes.Th().ayf())));
            }
         }
      }

      if (this.Ur() || this.bes.dGM) {
         this.Uj();
      }

      boolean var7 = var1 && ((EntityPlayer)this).cLJ.cMZ;
      if (this.UE()) {
         if (this.c(Material.bhT)) {
            if (!this.Wk() && !this.isPotionActive(net.minecraft.potion.a.djY.dkr) && !var7) {
               this.ey(this.eI(this.UO()));
               if (this.UO() == -20) {
                  this.ey(0);

                  for (int var3 = 0; var3 < 8; var3++) {
                     float var4 = this.tc.nextFloat() - this.tc.nextFloat();
                     float var5 = this.tc.nextFloat() - this.tc.nextFloat();
                     float var6 = this.tc.nextFloat() - this.tc.nextFloat();
                     this.bes.a(as.dAq, this.gW + (double)var4, this.gX + (double)var5, this.gY + (double)var6, this.uf, this.ug, this.uh);
                  }

                  this.a(net.minecraft.util.ad.dyw, 2.0F);
               }
            }

            if (!this.bes.dGM && this.isRiding() && this.cva instanceof EntityLivingBase) {
               this.E(null);
            }
         } else {
            this.ey(300);
         }
      }

      if (this.UE() && this.Us()) {
         this.Uj();
      }

      this.aTw = this.aTv;
      if (this.cxN > 0) {
         this.cxN--;
      }

      if (this.cvV > 0 && !(this instanceof net.minecraft.entity.player.e)) {
         this.cvV--;
      }

      if (this.getHealth() <= 0.0F) {
         this.Wl();
      }

      if (this.cyd > 0) {
         this.cyd--;
      } else {
         this.cyc = null;
      }

      if (this.cyA != null && !this.cyA.UE()) {
         this.cyA = null;
      }

      if (this.cyy != null) {
         if (!this.cyy.UE()) {
            this.T(null);
         } else if (this.aUE - this.cyz > 100) {
            this.T(null);
         }
      }

      this.Wt();
      this.cyj = this.cyi;
      this.cxZ = this.cxY;
      this.cya = this.pp;
      this.cvh = this.pn;
      this.cvj = this.po;
      this.bes.dGJ.akh();
   }

   public boolean Vl() {
      return false;
   }

   protected void Wl() {
      this.cxQ++;
      if (this.cxQ == 20) {
         if (!this.bes.dGM && (this.cyd > 0 || this.isPlayer()) && this.Wm() && this.bes.SU().gy("doMobLoot")) {
            int var1 = this.r(this.cyc);

            while (var1 > 0) {
               int var2 = net.minecraft.entity.item.w.fl(var1);
               var1 -= var2;
               this.bes.H(new net.minecraft.entity.item.w(this.bes, this.gW, this.gX, this.gY, var2));
            }
         }

         this.Uf();

         for (int var8 = 0; var8 < 20; var8++) {
            double var9 = this.tc.nextGaussian() * 0.02;
            double var4 = this.tc.nextGaussian() * 0.02;
            double var6 = this.tc.nextGaussian() * 0.02;
            this.bes
               .a(
                  as.dAm,
                  this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                  this.gX + (double)(this.tc.nextFloat() * this.height),
                  this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                  var9,
                  var4,
                  var6
               );
         }
      }
   }

   protected boolean Wm() {
      return !this.Vl();
   }

   protected int eI(int var1) {
      int var2 = net.minecraft.enchantment.l.R(this);
      return var2 > 0 && this.tc.nextInt(var2 + 1) > 0 ? var1 : var1 - 1;
   }

   protected int r(EntityPlayer var1) {
      return 0;
   }

   protected boolean isPlayer() {
      return false;
   }

   public Random Wn() {
      return this.tc;
   }

   public EntityLivingBase Wo() {
      return this.cyy;
   }

   public int Wp() {
      return this.cyz;
   }

   public void T(EntityLivingBase var1) {
      this.cyy = var1;
      this.cyz = this.aUE;
   }

   public EntityLivingBase Wq() {
      return this.cyA;
   }

   public int Wr() {
      return this.cyB;
   }

   public void af(Entity var1) {
      if (var1 instanceof EntityLivingBase) {
         this.cyA = (EntityLivingBase)var1;
      } else {
         this.cyA = null;
      }

      this.cyB = this.aUE;
   }

   public int Ws() {
      return this.cyf;
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      var1.a("HealF", this.getHealth());
      var1.a("Health", (short)((int)Math.ceil((double)this.getHealth())));
      var1.a("HurtTime", (short)this.cxN);
      var1.B("HurtByTimestamp", this.cyz);
      var1.a("DeathTime", (short)this.cxQ);
      var1.a("AbsorptionAmount", this.WU());

      for (ItemStack var5 : this.UN()) {
         if (var5 != null) {
            this.cxG.a(var5.afi());
         }
      }

      var1.b("Attributes", aj.a(this.WJ()));

      for (ItemStack var12 : this.UN()) {
         if (var12 != null) {
            this.cxG.b(var12.afi());
         }
      }

      if (!this.cxI.isEmpty()) {
         net.minecraft.nbt.v var7 = new net.minecraft.nbt.v();

         for (net.minecraft.potion.d var11 : this.cxI.values()) {
            var7.a(var11.z(new net.minecraft.nbt.n()));
         }

         var1.b("ActiveEffects", var7);
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      this.bb(var1.eL("AbsorptionAmount"));
      if (var1.C("Attributes", 9) && this.bes != null && !this.bes.dGM) {
         aj.a(this.WJ(), var1.D("Attributes", 10));
      }

      if (var1.C("ActiveEffects", 9)) {
         net.minecraft.nbt.v var2 = var1.D("ActiveEffects", 10);

         for (int var3 = 0; var3 < var2.afE(); var3++) {
            net.minecraft.nbt.n var4 = var2.gi(var3);
            net.minecraft.potion.d var5 = net.minecraft.potion.d.A(var4);
            if (var5 != null) {
               this.cxI.put(var5.ajQ(), var5);
            }
         }
      }

      if (var1.C("HealF", 99)) {
         this.aY(var1.eL("HealF"));
      } else {
         net.minecraft.nbt.g var6 = var1.eE("Health");
         if (var6 == null) {
            this.aY(this.getMaxHealth());
         } else if (var6.afr() == 5) {
            this.aY(((net.minecraft.nbt.s)var6).afA());
         } else if (var6.afr() == 2) {
            this.aY((float)((net.minecraft.nbt.y)var6).afx());
         }
      }

      this.cxN = var1.eI("HurtTime");
      this.cxQ = var1.eI("DeathTime");
      this.cyz = var1.eJ("HurtByTimestamp");
   }

   protected void Wt() {
      Iterator var1 = this.cxI.keySet().iterator();

      while (var1.hasNext()) {
         Integer var2 = (Integer)var1.next();
         net.minecraft.potion.d var3 = this.cxI.get(var2);
         if (!var3.aa(this)) {
            if (!this.bes.dGM) {
               var1.remove();
               this.e(var3);
            }
         } else if (var3.getDuration() % 600 == 0) {
            this.a(var3, false);
         }
      }

      if (this.cyx) {
         if (!this.bes.dGM) {
            this.Wu();
         }

         this.cyx = false;
      }

      int var11 = this.cvY.en(7);
      boolean var12 = this.cvY.el(8) > 0;
      if (var11 > 0) {
         boolean var4 = false;
         if (!this.isInvisible()) {
            var4 = this.tc.nextBoolean();
         } else {
            var4 = this.tc.nextInt(15) == 0;
         }

         if (var12) {
            var4 &= this.tc.nextInt(5) == 0;
         }

         if (var4 && var11 > 0) {
            double var5 = (double)(var11 >> 16 & 0xFF) / 255.0;
            double var7 = (double)(var11 >> 8 & 0xFF) / 255.0;
            double var9 = (double)(var11 >> 0 & 0xFF) / 255.0;
            this.bes
               .a(
                  var12 ? as.dAC : as.dAB,
                  this.gW + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  this.gX + this.tc.nextDouble() * (double)this.height,
                  this.gY + (this.tc.nextDouble() - 0.5) * (double)this.width,
                  var5,
                  var7,
                  var9
               );
         }
      }
   }

   protected void Wu() {
      if (this.cxI.isEmpty()) {
         this.Wv();
         this.al(false);
      } else {
         int var1 = net.minecraft.potion.g.d(this.cxI.values());
         this.cvY.b(8, (byte)(net.minecraft.potion.g.e(this.cxI.values()) ? 1 : 0));
         this.cvY.b(7, var1);
         this.al(this.isPotionActive(net.minecraft.potion.a.djZ.dkr));
      }
   }

   protected void Wv() {
      this.cvY.b(8, (byte)0);
      this.cvY.b(7, 0);
   }

   public void Ww() {
      Iterator var1 = this.cxI.keySet().iterator();

      while (var1.hasNext()) {
         Integer var2 = (Integer)var1.next();
         net.minecraft.potion.d var3 = this.cxI.get(var2);
         if (!this.bes.dGM) {
            var1.remove();
            this.e(var3);
         }
      }
   }

   public Collection<net.minecraft.potion.d> Wx() {
      return this.cxI.values();
   }

   public boolean isPotionActive(int var1) {
      return this.cxI.containsKey(var1);
   }

   public boolean a(net.minecraft.potion.a var1) {
      return this.isPotionActive(var1.dkr);
   }

   public net.minecraft.potion.d b(net.minecraft.potion.a var1) {
      return this.cxI.get(var1.dkr);
   }

   public net.minecraft.potion.d eJ(int var1) {
      return this.cxI.get(var1);
   }

   public void b(net.minecraft.potion.d var1) {
      if (this.c(var1)) {
         if (this.cxI.containsKey(var1.ajQ())) {
            this.cxI.get(var1.ajQ()).g(var1);
            this.a(this.cxI.get(var1.ajQ()), true);
         } else {
            this.cxI.put(var1.ajQ(), var1);
            this.d(var1);
         }
      }
   }

   public boolean c(net.minecraft.potion.d var1) {
      if (this.WK() != z.czn) {
         return true;
      } else {
         int var2 = var1.ajQ();
         return var2 != net.minecraft.potion.a.djV.dkr && var2 != net.minecraft.potion.a.dke.dkr;
      }
   }

   public boolean Wy() {
      return this.WK() == z.czn;
   }

   public void eK(int var1) {
      this.cxI.remove(var1);
   }

   public void eL(int var1) {
      net.minecraft.potion.d var2 = this.cxI.remove(var1);
      if (var2 != null) {
         this.e(var2);
      }
   }

   protected void d(net.minecraft.potion.d var1) {
      this.cyx = true;
      if (!this.bes.dGM) {
         net.minecraft.potion.a.djJ[var1.ajQ()].b(this, this.WJ(), var1.ajR());
      }
   }

   protected void a(net.minecraft.potion.d var1, boolean var2) {
      this.cyx = true;
      if (var2 && !this.bes.dGM) {
         net.minecraft.potion.a.djJ[var1.ajQ()].a(this, this.WJ(), var1.ajR());
         net.minecraft.potion.a.djJ[var1.ajQ()].b(this, this.WJ(), var1.ajR());
      }
   }

   protected void e(net.minecraft.potion.d var1) {
      this.cyx = true;
      if (!this.bes.dGM) {
         net.minecraft.potion.a.djJ[var1.ajQ()].a(this, this.WJ(), var1.ajR());
      }
   }

   public void P(float var1) {
      float var2 = this.getHealth();
      if (var2 > 0.0F) {
         this.aY(var2 + var1);
      }
   }

   public final float getHealth() {
      return this.cvY.eo(6);
   }

   public void aY(float var1) {
      this.cvY.b(6, bt.I(var1, 0.0F, this.getMaxHealth()));
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if (this.bes.dGM) {
         return false;
      } else {
         this.cyf = 0;
         if (this.getHealth() <= 0.0F) {
            return false;
         } else if (var1.asW() && this.a(net.minecraft.potion.a.djX)) {
            return false;
         } else {
            if ((var1 == net.minecraft.util.ad.dyE || var1 == net.minecraft.util.ad.dyF) && this.eG(4) != null) {
               this.eG(4).b((int)(var2 * 4.0F + this.tc.nextFloat() * var2 * 2.0F), this);
               var2 *= 0.75F;
            }

            this.cxT = 1.5F;
            boolean var3 = true;
            if ((float)this.cvV > (float)this.cxV / 2.0F) {
               if (var2 <= this.cym) {
                  return false;
               }

               this.b(var1, var2 - this.cym);
               this.cym = var2;
               var3 = false;
            } else {
               this.cym = var2;
               this.cvV = this.cxV;
               this.b(var1, var2);
               this.cxN = this.cxO = 10;
            }

            this.cxP = 0.0F;
            Entity var4 = var1.dl();
            if (var4 != null) {
               if (var4 instanceof EntityLivingBase) {
                  this.T((EntityLivingBase)var4);
               }

               if (var4 instanceof EntityPlayer) {
                  this.cyd = 100;
                  this.cyc = (EntityPlayer)var4;
               } else if (var4 instanceof net.minecraft.entity.passive.ai var5 && var5.abX()) {
                  this.cyd = 100;
                  this.cyc = null;
               }
            }

            if (var3) {
               this.bes.a(this, (byte)2);
               if (var1 != net.minecraft.util.ad.dyw) {
                  this.Uy();
               }

               if (var4 != null) {
                  double var9 = var4.gW - this.gW;

                  double var7;
                  for (var7 = var4.gY - this.gY; var9 * var9 + var7 * var7 < 1.0E-4; var7 = (Math.random() - Math.random()) * 0.01) {
                     var9 = (Math.random() - Math.random()) * 0.01;
                  }

                  this.cxP = (float)(bt.z(var7, var9) * 180.0 / Math.PI - (double)this.pr);
                  this.a(var4, var2, var9, var7);
               } else {
                  this.cxP = (float)((int)(Math.random() * 2.0) * 180);
               }
            }

            if (this.getHealth() <= 0.0F) {
               String var10 = this.WA();
               if (var3 && var10 != null) {
                  this.a(var10, this.WL(), this.WM());
               }

               this.b(var1);
            } else {
               String var11 = this.Wz();
               if (var3 && var11 != null) {
                  this.a(var11, this.WL(), this.WM());
               }
            }

            return true;
         }
      }
   }

   public void X(ItemStack var1) {
      this.a("random.break", 0.8F, 0.8F + this.bes.dGA.nextFloat() * 0.4F);

      for (int var2 = 0; var2 < 5; var2++) {
         Vec3 var3 = new Vec3(((double)this.tc.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
         var3 = var3.bO(-this.po * (float) Math.PI / 180.0F);
         var3 = var3.bP(-this.pn * (float) Math.PI / 180.0F);
         double var4 = (double)(-this.tc.nextFloat()) * 0.6 - 0.3;
         Vec3 var6 = new Vec3(((double)this.tc.nextFloat() - 0.5) * 0.3, var4, 0.6);
         var6 = var6.bO(-this.po * (float) Math.PI / 180.0F);
         var6 = var6.bP(-this.pn * (float) Math.PI / 180.0F);
         var6 = var6.an(this.gW, this.gX + (double)this.getEyeHeight(), this.gY);
         this.bes.a(as.dAW, var6.dDW, var6.dDX, var6.dDY, var3.dDW, var3.dDX + 0.05, var3.dDY, Item.p(var1.bP()));
      }
   }

   public void b(net.minecraft.util.ad var1) {
      Entity var2 = var1.dl();
      EntityLivingBase var3 = this.WE();
      if (this.cyl >= 0 && var3 != null) {
         var3.b(this, this.cyl);
      }

      if (var2 != null) {
         var2.R(this);
      }

      this.cye = true;
      this.WD().aX();
      if (!this.bes.dGM) {
         int var4 = 0;
         if (var2 instanceof EntityPlayer) {
            var4 = net.minecraft.enchantment.l.P((EntityLivingBase)var2);
         }

         if (this.Wm() && this.bes.SU().gy("doMobLoot")) {
            this.a(this.cyd > 0, var4);
            this.b(this.cyd > 0, var4);
            if (this.cyd > 0 && this.tc.nextFloat() < 0.025F + (float)var4 * 0.01F) {
               this.WB();
            }
         }
      }

      this.bes.a(this, (byte)3);
   }

   protected void b(boolean var1, int var2) {
   }

   public void a(Entity var1, float var2, double var3, double var5) {
      if (this.tc.nextDouble() >= this.a(aj.czH).Yn()) {
         this.cwg = true;
         float var7 = bt.aG(var3 * var3 + var5 * var5);
         float var8 = 0.4F;
         this.uf /= 2.0;
         this.ug /= 2.0;
         this.uh /= 2.0;
         this.uf -= var3 / (double)var7 * 0.4F;
         this.ug += 0.4F;
         this.uh -= var5 / (double)var7 * 0.4F;
         if (this.ug > 0.4F) {
            this.ug = 0.4F;
         }
      }
   }

   protected String Wz() {
      return "game.neutral.hurt";
   }

   protected String WA() {
      return "game.neutral.die";
   }

   protected void WB() {
   }

   protected void a(boolean var1, int var2) {
   }

   public boolean isOnLadder() {
      int var1 = bt.aI(this.gW);
      int var2 = bt.aI(this.Ve().dwY);
      int var3 = bt.aI(this.gY);
      Block var4 = this.bes.L(new net.minecraft.util.b(var1, var2, var3)).dg();
      return (var4 == Blocks.cPM || var4 == Blocks.cQF) && (!(this instanceof EntityPlayer) || !((EntityPlayer)this).DL());
   }

   @Override
   public boolean UE() {
      return !this.cvw && this.getHealth() > 0.0F;
   }

   @Override
   public void r(float var1, float var2) {
      super.r(var1, var2);
      net.minecraft.potion.d var3 = this.b(net.minecraft.potion.a.djT);
      float var4 = var3 != null ? (float)(var3.ajR() + 1) : 0.0F;
      int var5 = bt.bM((var1 - 3.0F - var4) * var2);
      if (var5 > 0) {
         this.a(this.eM(var5), 1.0F, 1.0F);
         this.a(net.minecraft.util.ad.dyz, (float)var5);
         int var6 = bt.aI(this.gW);
         int var7 = bt.aI(this.gX - 0.2F);
         int var8 = bt.aI(this.gY);
         Block var9 = this.bes.L(new net.minecraft.util.b(var6, var7, var8)).dg();
         if (var9.xO() != Material.bhM) {
            Block$SoundType var10 = var9.aVZ;
            this.a(var10.yE(), var10.getVolume() * 0.5F, var10.yG() * 0.75F);
         }
      }
   }

   protected String eM(int var1) {
      return var1 > 4 ? "game.neutral.hurt.fall.big" : "game.neutral.hurt.fall.small";
   }

   @Override
   public void UM() {
      this.cxN = this.cxO = 10;
      this.cxP = 0.0F;
   }

   public int WC() {
      int var1 = 0;

      for (ItemStack var5 : this.UN()) {
         if (var5 != null && var5.bP() instanceof net.minecraft.item.y) {
            int var6 = ((net.minecraft.item.y)var5.bP()).cYY;
            var1 += var6;
         }
      }

      return var1;
   }

   protected void aZ(float var1) {
   }

   protected float c(net.minecraft.util.ad var1, float var2) {
      if (!var1.asN()) {
         int var3 = 25 - this.WC();
         float var4 = var2 * (float)var3;
         this.aZ(var2);
         var2 = var4 / 25.0F;
      }

      return var2;
   }

   protected float d(net.minecraft.util.ad var1, float var2) {
      if (var1.asQ()) {
         return var2;
      } else {
         if (this.a(net.minecraft.potion.a.djW) && var1 != net.minecraft.util.ad.dyA) {
            int var3 = (this.b(net.minecraft.potion.a.djW).ajR() + 1) * 5;
            int var4 = 25 - var3;
            float var5 = var2 * (float)var4;
            var2 = var5 / 25.0F;
         }

         if (var2 <= 0.0F) {
            return 0.0F;
         } else {
            int var6 = net.minecraft.enchantment.l.a(this.UN(), var1);
            if (var6 > 20) {
               var6 = 20;
            }

            if (var6 > 0 && var6 <= 20) {
               int var7 = 25 - var6;
               float var8 = var2 * (float)var7;
               var2 = var8 / 25.0F;
            }

            return var2;
         }
      }
   }

   protected void b(net.minecraft.util.ad var1, float var2) {
      if (!this.a(var1)) {
         var2 = this.c(var1, var2);
         var2 = this.d(var1, var2);
         float var7 = Math.max(var2 - this.WU(), 0.0F);
         this.bb(this.WU() - (var2 - var7));
         if (var7 != 0.0F) {
            float var4 = this.getHealth();
            this.aY(var4 - var7);
            this.WD().a(var1, var4, var7);
            this.bb(this.WU() - var7);
         }
      }
   }

   public net.minecraft.util.ab WD() {
      return this.cxH;
   }

   public EntityLivingBase WE() {
      return (EntityLivingBase)(this.cxH.asC() != null ? this.cxH.asC() : (this.cyc != null ? this.cyc : (this.cyy != null ? this.cyy : null)));
   }

   public final float getMaxHealth() {
      return (float)this.a(aj.czF).Yn();
   }

   public final int WF() {
      return this.cvY.el(9);
   }

   public final void eN(int var1) {
      this.cvY.b(9, (byte)var1);
   }

   public int WG() {
      int var1 = this.a(net.minecraft.potion.a.djO)
         ? 6 - (1 + this.b(net.minecraft.potion.a.djO).ajR())
         : (this.a(net.minecraft.potion.a.djP) ? 6 + (1 + this.b(net.minecraft.potion.a.djP).ajR()) * 2 : 6);
      Event_ga var2 = new Event_ga(var1);
      hackclient.rise.a.a.e().d(var2);
      var1 = var2.dM();
      return (int)((float)var1 * net.minecraft.client.d.BL().bka.dDF);
   }

   public void swingItem() {
      if (!this.cxK || this.cxL >= this.WG() / 2 || this.cxL < 0) {
         this.cxL = -1;
         this.cxK = true;
         if (this.bes instanceof net.minecraft.world.ai) {
            ((net.minecraft.world.ai)this.bes).axg().a(this, new net.minecraft.network.play.server.m(this, 0));
         }
      }
   }

   public void WH() {
      if (this.bes instanceof net.minecraft.world.ai) {
         ((net.minecraft.world.ai)this.bes).axg().a(this, new net.minecraft.network.play.server.m(this, 0));
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 2) {
         this.cxT = 1.5F;
         this.cvV = this.cxV;
         this.cxN = this.cxO = 10;
         this.cxP = 0.0F;
         String var2 = this.Wz();
         if (var2 != null) {
            this.a(this.Wz(), this.WL(), (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
         }

         this.a(net.minecraft.util.ad.dyB, 0.0F);
      } else if (var1 == 3) {
         String var3 = this.WA();
         if (var3 != null) {
            this.a(this.WA(), this.WL(), (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
         }

         this.aY(0.0F);
         this.b(net.minecraft.util.ad.dyB);
      } else {
         super.a(var1);
      }
   }

   @Override
   protected void Uk() {
      this.a(net.minecraft.util.ad.dyA, 4.0F);
   }

   protected void WI() {
      int var1 = this.WG();
      if (this.cxK) {
         this.cxL++;
         if (this.cxL >= var1) {
            this.cxL = 0;
            this.cxK = false;
         }
      } else {
         this.cxL = 0;
      }

      this.ko = (float)this.cxL / (float)var1;
   }

   public net.minecraft.entity.ai.attributes.e a(net.minecraft.entity.ai.attributes.d var1) {
      return this.WJ().b(var1);
   }

   public c WJ() {
      if (this.cxG == null) {
         this.cxG = new net.minecraft.entity.ai.attributes.h();
      }

      return this.cxG;
   }

   public z WK() {
      return z.czm;
   }

   public abstract ItemStack VW();

   public abstract ItemStack eG(int var1);

   public abstract ItemStack eH(int var1);

   @Override
   public abstract void c(int var1, ItemStack var2);

   @Override
   public void setSprinting(boolean var1) {
      super.setSprinting(var1);
      net.minecraft.entity.ai.attributes.e var2 = this.a(aj.czI);
      if (var2.h(cxE) != null) {
         var2.d(cxF);
      }

      if (var1) {
         var2.c(cxF);
      }
   }

   @Override
   public abstract ItemStack[] UN();

   protected float WL() {
      return 1.0F;
   }

   protected float WM() {
      return this.Vl() ? (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.5F : (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F;
   }

   protected boolean WN() {
      return this.getHealth() <= 0.0F;
   }

   public void ag(Entity var1) {
      double var2 = var1.gW;
      double var4 = var1.Ve().dwY + (double)var1.height;
      double var6 = var1.gY;
      boolean var8 = true;

      for (int var9 = -1; var9 <= 1; var9++) {
         for (int var10 = -1; var10 < 1; var10++) {
            if (var9 != 0 || var10 != 0) {
               int var11 = (int)(this.gW + (double)var9);
               int var12 = (int)(this.gY + (double)var10);
               AxisAlignedBB var13 = this.Ve().ag((double)var9, 1.0, (double)var10);
               if (this.bes.r(var13).isEmpty()) {
                  if (World.v(this.bes, new net.minecraft.util.b(var11, (int)this.gX, var12))) {
                     this.S(this.gW + (double)var9, this.gX + 1.0, this.gY + (double)var10);
                     return;
                  }

                  if (World.v(this.bes, new net.minecraft.util.b(var11, (int)this.gX - 1, var12))
                     || this.bes.L(new net.minecraft.util.b(var11, (int)this.gX - 1, var12)).dg().xO() == Material.bhT) {
                     var2 = this.gW + (double)var9;
                     var4 = this.gX + 1.0;
                     var6 = this.gY + (double)var10;
                  }
               }
            }
         }
      }

      this.S(var2, var4, var6);
   }

   @Override
   public boolean Vb() {
      return false;
   }

   protected float WO() {
      return 0.42F;
   }

   protected void jump() {
      if (this.cyE > 1) {
         float var1 = this.WO();
         if (this.a(net.minecraft.potion.a.djT)) {
            var1 += (float)(this.b(net.minecraft.potion.a.djT).ajR() + 1) * 0.1F;
         }

         if (this == net.minecraft.client.d.BL().bki) {
            Event_ee var2 = new Event_ee(var1, this.pr);
            hackclient.rise.a.a.e().d(var2);
            var1 = var2.getJumpMotion();
            this.pr = var2.getYaw();
            this.ps = var2.getYaw();
            if (var2.isCancelled()) {
               return;
            }
         }

         this.cyE = 0;
         this.ug = (double)var1;
         if (this.isSprinting()) {
            float var6 = this.pr * (float) (Math.PI / 180.0);
            double var3 = ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_5) ? 0.2 : 0.2F;
            net.minecraft.client.d var5 = net.minecraft.client.d.BL();
            if (var5.bki.bob) {
               var6 = (float)(ait.direction() * (180.0 / Math.PI));
               var6 *= (float) (Math.PI / 180.0);
            }

            this.uf = this.uf - (double)bt.bx(var6) * var3;
            this.uh = this.uh + (double)bt.bB(var6) * var3;
         }

         this.cwg = true;
      }
   }

   protected void WP() {
      this.ug += 0.04F;
   }

   protected void WQ() {
      this.ug += 0.04F;
   }

   public void u(float var1, float var2) {
      if (this.Ek()) {
         this.cyE++;
         if (!this.isInWater() || this instanceof EntityPlayer && ((EntityPlayer)this).cLJ.cNa) {
            if (!this.isInLava() || this instanceof EntityPlayer && ((EntityPlayer)this).cLJ.cNa) {
               boolean var12 = ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_14);
               float var4 = 0.91F;
               float var16 = this.bes.L(this.Um()).dg().aWd;
               if (this.aO) {
                  var4 = var16 * 0.91F;
               }

               float var18 = var12 ? var16 : var4;
               float var19 = (var12 ? 0.21600002F : 0.16277136F) / (var18 * var18 * var18);
               float var8;
               if (this.aO) {
                  var8 = this.WR() * var19;
               } else {
                  var8 = this.cyb;
               }

               this.s(var1, var2, var8);
               var4 = 0.91F;
               if (this.aO) {
                  var4 = this.bes.L(this.Um()).dg().aWd * 0.91F;
               }

               if (this.isOnLadder()) {
                  float var9 = 0.15F;
                  this.uf = bt.aj(this.uf, -0.15F, 0.15F);
                  this.uh = bt.aj(this.uh, -0.15F, 0.15F);
                  this.cvA = 0.0F;
                  if (this.ug < -0.15) {
                     this.ug = -0.15;
                  }

                  boolean var10 = this.isSneaking() && this instanceof EntityPlayer;
                  if (var10 && this.ug < 0.0) {
                     this.ug = 0.0;
                  }
               }

               this.A(this.uf, this.ug, this.uh);
               if ((this.cvm || ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_14) && this.cyn) && this.isOnLadder()) {
                  this.ug = 0.2;
               }

               if (this.bes.dGM
                  && (
                     !this.bes.aJ(new net.minecraft.util.b((int)this.gW, 0, (int)this.gY))
                        || !this.bes.aK(new net.minecraft.util.b((int)this.gW, 0, (int)this.gY)).isLoaded()
                  )) {
                  if (this.gX > 0.0) {
                     this.ug = -0.1;
                  } else {
                     this.ug = 0.0;
                  }
               } else {
                  this.ug -= 0.08;
               }

               this.ug *= 0.98F;
               this.uf *= (double)var4;
               this.uh *= (double)var4;
            } else {
               double var11 = this.gX;
               this.s(var1, var2, 0.02F);
               this.A(this.uf, this.ug, this.uh);
               boolean var15 = ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13);
               this.uf *= var15 ? 0.5 : 0.5;
               this.uh *= var15 ? 0.5 : 0.5;
               if (var15) {
                  if (this.cwy != null && !(this.cwy <= 0.4)) {
                     this.ug *= 0.5;
                  } else {
                     this.ug *= 0.8F;
                     if (!this.isSprinting()) {
                        this.ug -= 0.005;
                     }
                  }
               } else {
                  this.ug *= 0.5;
               }

               this.ug -= 0.02;
               if (this.cvm && this.N(this.uf, this.ug + 0.6F - this.gX + var11, this.uh)) {
                  this.ug = 0.3F;
               }
            }
         } else {
            double var3 = this.gX;
            float var5 = this.isSprinting() ? 0.9F : 0.8F;
            float var6 = 0.02F;
            float var7 = (float)net.minecraft.enchantment.l.S(this);
            if (var7 > 3.0F) {
               var7 = 3.0F;
            }

            if (!this.aO) {
               var7 *= 0.5F;
            }

            if (var7 > 0.0F) {
               var5 += (0.54600006F - var5) * var7 / 3.0F;
               var6 += (this.WR() * 1.0F - var6) * var7 / 3.0F;
            }

            this.s(var1, var2, var6);
            this.A(this.uf, this.ug, this.uh);
            this.uf *= (double)var5;
            this.ug *= 0.8F;
            this.uh *= (double)var5;
            if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)) {
               if (!this.isSprinting()) {
                  this.ug -= 0.005;
               }
            } else {
               this.ug -= 0.02;
            }

            if (this.cvm && this.N(this.uf, this.ug + 0.6F - this.gX + var3, this.uh)) {
               this.ug = 0.3F;
            }
         }
      }

      this.cxS = this.cxT;
      double var13 = this.gW - this.aTq;
      double var17 = this.gY - this.aTs;
      float var20 = bt.aG(var13 * var13 + var17 * var17) * 4.0F;
      if (var20 > 1.0F) {
         var20 = 1.0F;
      }

      this.cxT = this.cxT + (var20 - this.cxT) * 0.4F;
      this.cxU = this.cxU + this.cxT;
   }

   public float WR() {
      return this.cyC;
   }

   public void aX(float var1) {
      this.cyC = var1;
   }

   public boolean ah(Entity var1) {
      this.af(var1);
      return false;
   }

   public boolean WS() {
      return false;
   }

   @Override
   public void DY() {
      super.DY();
      if (!this.bes.dGM) {
         int var1 = this.WF();
         if (var1 > 0) {
            if (this.cxM <= 0) {
               this.cxM = 20 * (30 - var1);
            }

            this.cxM--;
            if (this.cxM <= 0) {
               this.eN(var1 - 1);
            }
         }

         for (int var2 = 0; var2 < 5; var2++) {
            ItemStack var3 = this.cxJ[var2];
            ItemStack var4 = this.eG(var2);
            if (!ItemStack.d(var4, var3)) {
               ((net.minecraft.world.ai)this.bes).axg().a(this, new net.minecraft.network.play.server.e(this.getEntityId(), var2, var4));
               if (var3 != null) {
                  this.cxG.a(var3.afi());
               }

               if (var4 != null) {
                  this.cxG.b(var4.afi());
               }

               this.cxJ[var2] = var4 == null ? null : var4.aeS();
            }
         }

         if (this.aUE % 20 == 0) {
            this.WD().aX();
         }
      }

      this.DZ();
      float var10 = this.pn;
      if (this == net.minecraft.client.d.BL().bki && bs.fk != null) {
         var10 = bs.fk.x;
      }

      double var11 = this.gW - this.aTq;
      double var12 = this.gY - this.aTs;
      float var6 = (float)(var11 * var11 + var12 * var12);
      float var7 = this.cxY;
      float var8 = 0.0F;
      this.cyg = this.cyh;
      float var9 = 0.0F;
      if (var6 > 0.0025000002F) {
         var9 = 1.0F;
         var8 = (float)Math.sqrt((double)var6) * 3.0F;
         var7 = (float)bt.z(var12, var11) * 180.0F / (float) Math.PI - 90.0F;
      }

      if (this.ko > 0.0F) {
         var7 = var10;
      }

      if (!this.aO) {
         var9 = 0.0F;
      }

      this.cyh = this.cyh + (var9 - this.cyh) * 0.3F;
      this.bes.dGJ.fb("headTurn");
      var8 = this.v(var7, var8);
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("rangeChecks");

      while (this.pn - this.cvh < -180.0F) {
         this.cvh -= 360.0F;
      }

      while (this.pn - this.cvh >= 180.0F) {
         this.cvh += 360.0F;
      }

      while (this.cxY - this.cxZ < -180.0F) {
         this.cxZ -= 360.0F;
      }

      while (this.cxY - this.cxZ >= 180.0F) {
         this.cxZ += 360.0F;
      }

      while (this.po - this.cvj < -180.0F) {
         this.cvj -= 360.0F;
      }

      while (this.po - this.cvj >= 180.0F) {
         this.cvj += 360.0F;
      }

      while (this.pp - this.cya < -180.0F) {
         this.cya -= 360.0F;
      }

      while (this.pp - this.cya >= 180.0F) {
         this.cya += 360.0F;
      }

      this.bes.dGJ.akh();
      this.cyi += var8;
   }

   protected float v(float var1, float var2) {
      float var3 = this.pn;
      if (this == net.minecraft.client.d.BL().bki && bs.fk != null) {
         var3 = bs.fk.x;
      }

      float var4 = bt.bN(var1 - this.cxY);
      this.cxY += var4 * 0.3F;
      float var5 = bt.bN(var3 - this.cxY);
      boolean var6 = var5 < -90.0F || var5 >= 90.0F;
      if (var5 < -75.0F) {
         var5 = -75.0F;
      }

      if (var5 >= 75.0F) {
         var5 = 75.0F;
      }

      this.cxY = var3 - var5;
      if (var5 * var5 > 2500.0F) {
         this.cxY += var5 * 0.2F;
      }

      if (var6) {
         var2 *= -1.0F;
      }

      return var2;
   }

   public void DZ() {
      if (this.cyD > 0) {
         this.cyD--;
      }

      if (this.cyr > 0) {
         double var1 = this.gW + (this.cys - this.gW) / (double)this.cyr;
         double var3 = this.gX + (this.cyt - this.gX) / (double)this.cyr;
         double var5 = this.gY + (this.cyu - this.gY) / (double)this.cyr;
         double var7 = bt.aM(this.cyv - (double)this.pn);
         this.pn = (float)((double)this.pn + var7 / (double)this.cyr);
         this.po = (float)((double)this.po + (this.cyw - (double)this.po) / (double)this.cyr);
         this.cyr--;
         this.setPosition(var1, var3, var5);
         this.setRotation(this.pn, this.po);
      } else if (!this.Ek()) {
         this.uf *= 0.98;
         this.ug *= 0.98;
         this.uh *= 0.98;
      }

      double var9 = 0.005;
      if (this == net.minecraft.client.d.BL().bki) {
         Event_ef var11 = new Event_ef(var9);
         hackclient.rise.a.a.e().d(var11);
         var9 = var11.cY();
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
         if (Math.abs(this.uf) < 0.003) {
            this.uf = 0.0;
         }

         if (Math.abs(this.ug) < 0.003) {
            this.ug = 0.0;
         }

         if (Math.abs(this.uh) < 0.003) {
            this.uh = 0.0;
         }
      } else {
         if (Math.abs(this.uf) < 0.005) {
            this.uf = 0.0;
         }

         if (Math.abs(this.ug) < 0.005) {
            this.ug = 0.0;
         }

         if (Math.abs(this.uh) < 0.005) {
            this.uh = 0.0;
         }
      }

      this.bes.dGJ.fb("ai");
      if (this.WN()) {
         this.cyn = false;
         this.cyo = 0.0F;
         this.cyp = 0.0F;
         this.cyq = 0.0F;
      } else if (this.Ek()) {
         this.bes.dGJ.fb("newAi");
         this.En();
         this.bes.dGJ.akh();
      }

      this.bes.dGJ.akh();
      this.bes.dGJ.fb("jump");
      if (this.cyn) {
         double var12 = this.isInLava() ? (this.cwy != null ? this.cwy : 0.0) : (this.cwx != null ? this.cwx : 0.0);
         boolean var13 = this.isInWater() && var12 > 0.0;
         if (!var13 || this.aO && var12 <= 0.4) {
            if (!this.isInLava() || this.aO && !(var12 > 0.4)) {
               if ((this.aO || var13) && this.cyD == 0) {
                  this.jump();
                  this.cyD = 10;
               }
            } else {
               this.ug += 0.04F;
            }
         } else {
            this.ug += 0.04F;
         }
      } else {
         this.cyD = 0;
      }

      this.bes.dGJ.akh();
      this.bes.dGJ.fb("travel");
      this.cyo *= 0.98F;
      this.cyp *= 0.98F;
      this.cyq *= 0.9F;
      this.u(this.cyo, this.cyp);
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("push");
      if (!this.bes.dGM) {
         this.WT();
      }

      this.bes.dGJ.akh();
   }

   protected void En() {
   }

   protected void WT() {
      List var1 = this.bes.a(this, this.Ve().af(0.2F, 0.0, 0.2F), Predicates.and(net.minecraft.util.ah.dyZ, new s(this)));
      if (!var1.isEmpty()) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            Entity var3 = (Entity)var1.get(var2);
            this.ai(var3);
         }
      }
   }

   protected void ai(Entity var1) {
      var1.V(this);
   }

   @Override
   public void E(Entity var1) {
      if (this.cva != null && var1 == null) {
         if (!this.bes.dGM) {
            this.ag(this.cva);
         }

         if (this.cva != null) {
            this.cva.cuY = null;
         }

         this.cva = null;
      } else {
         super.E(var1);
      }
   }

   @Override
   public void UG() {
      super.UG();
      this.cyg = this.cyh;
      this.cyh = 0.0F;
      this.cvA = 0.0F;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.cys = var1;
      this.cyt = var3;
      this.cyu = var5;
      this.cyv = (double)var7;
      this.cyw = (double)var8;
      this.cyr = var9;
   }

   public void aL(boolean var1) {
      this.cyn = var1;
   }

   public void c(Entity var1, int var2) {
      if (!var1.cvw && !this.bes.dGM) {
         w var3 = ((net.minecraft.world.ai)this.bes).axg();
         if (var1 instanceof net.minecraft.entity.item.i) {
            var3.a(var1, new net.minecraft.network.play.server.o(var1.getEntityId(), this.getEntityId()));
         }

         if (var1 instanceof net.minecraft.entity.projectile.a) {
            var3.a(var1, new net.minecraft.network.play.server.o(var1.getEntityId(), this.getEntityId()));
         }

         if (var1 instanceof net.minecraft.entity.item.w) {
            var3.a(var1, new net.minecraft.network.play.server.o(var1.getEntityId(), this.getEntityId()));
         }
      }
   }

   public boolean aj(Entity var1) {
      return this.bes.d(new Vec3(this.gW, this.gX + (double)this.getEyeHeight(), this.gY), new Vec3(var1.gW, var1.gX + (double)var1.getEyeHeight(), var1.gY))
         == null;
   }

   @Override
   public Vec3 UK() {
      return this.O(1.0F);
   }

   @Override
   public Vec3 O(float var1) {
      if (this instanceof net.minecraft.client.entity.c) {
         return super.O(var1);
      } else if (var1 == 1.0F) {
         return this.t(this.po, this.pp);
      } else {
         float var2 = this.cvj + (this.po - this.cvj) * var1;
         float var3 = this.cya + (this.pp - this.cya) * var1;
         return this.t(var2, var3);
      }
   }

   public float ba(float var1) {
      float var2 = this.ko - this.cxR;
      if (var2 < 0.0F) {
         var2++;
      }

      return this.cxR + var2 * var1;
   }

   public boolean Ek() {
      return !this.bes.dGM;
   }

   @Override
   public boolean UA() {
      return !this.cvw;
   }

   @Override
   public boolean Jq() {
      return !this.cvw;
   }

   @Override
   protected void Uy() {
      this.cvt = this.tc.nextDouble() >= this.a(aj.czH).Yn();
   }

   @Override
   public float UR() {
      return this.pp;
   }

   @Override
   public void aR(float var1) {
      this.pp = var1;
   }

   @Override
   public void aS(float var1) {
      this.cxY = var1;
   }

   public float WU() {
      return this.cyF;
   }

   public void bb(float var1) {
      if (var1 < 0.0F) {
         var1 = 0.0F;
      }

      this.cyF = var1;
   }

   public net.minecraft.scoreboard.l Wi() {
      return this.bes.Tp().fv(this.UX().toString());
   }

   public boolean U(EntityLivingBase var1) {
      return this.a(var1.Wi());
   }

   public boolean a(net.minecraft.scoreboard.l var1) {
      return this.Wi() != null && this.Wi().b(var1);
   }

   public void WV() {
   }

   public void WW() {
   }

   protected void WX() {
      this.cyx = true;
   }
}
