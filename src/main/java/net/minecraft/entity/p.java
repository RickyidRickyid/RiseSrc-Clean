package net.minecraft.entity;

import java.util.UUID;
import net.minecraft.entity.ai.ax;
import net.minecraft.entity.ai.bg;
import net.minecraft.entity.ai.bh;
import net.minecraft.entity.ai.bk;
import net.minecraft.entity.ai.bl;
import net.minecraft.entity.monster.aw;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.cp;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public abstract class p extends EntityLivingBase {
   public int cxg;
   protected int cxh;
   private final bh cxi;
   protected bk cxj;
   protected bg cxk;
   private final i cxl;
   protected net.minecraft.pathfinding.d cxm;
   protected final ax cxn;
   protected final ax cxo;
   private EntityLivingBase cxp;
   private final bl cxq;
   private final ItemStack[] cxr = new ItemStack[5];
   protected float[] cxs = new float[5];
   private boolean cxt;
   private boolean cxu;
   private boolean cxv;
   private Entity cxw;
   private net.minecraft.nbt.n cxx;
   private UUID cxy = null;
   private String cxz = null;

   public p(World var1) {
      super(var1);
      this.cxn = new ax(var1 != null && var1.dGJ != null ? var1.dGJ : null);
      this.cxo = new ax(var1 != null && var1.dGJ != null ? var1.dGJ : null);
      this.cxi = new bh(this);
      this.cxj = new bk(this);
      this.cxk = new bg(this);
      this.cxl = new i(this);
      this.cxm = this.i(var1);
      this.cxq = new bl(this);

      for (int var2 = 0; var2 < this.cxs.length; var2++) {
         this.cxs[var2] = 0.085F;
      }
   }

   @Override
   protected void VC() {
      super.VC();
      this.WJ().c(aj.czG).as(16.0);
   }

   protected net.minecraft.pathfinding.d i(World var1) {
      return new net.minecraft.pathfinding.f(this, var1);
   }

   public bh VD() {
      return this.cxi;
   }

   public bk VE() {
      return this.cxj;
   }

   public bg VF() {
      return this.cxk;
   }

   public net.minecraft.pathfinding.d VG() {
      return this.cxm;
   }

   public bl VH() {
      return this.cxq;
   }

   public EntityLivingBase VI() {
      return this.cxp;
   }

   public void S(EntityLivingBase var1) {
      this.cxp = var1;
      net.optifine.reflect.g.a(net.optifine.reflect.g.esh, this, var1);
   }

   public boolean i(Class<? extends EntityLivingBase> var1) {
      return var1 != net.minecraft.entity.monster.k.class;
   }

   public void VJ() {
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(15, (byte)0);
   }

   public int VK() {
      return 80;
   }

   public void VL() {
      String var1 = this.VN();
      if (var1 != null) {
         this.a(var1, this.WL(), this.WM());
      }
   }

   @Override
   public void Ug() {
      super.Ug();
      this.bes.dGJ.fb("mobBaseTick");
      if (this.UE() && this.tc.nextInt(1000) < this.cxg++) {
         this.cxg = -this.VK();
         this.VL();
      }

      this.bes.dGJ.akh();
   }

   @Override
   protected int r(EntityPlayer var1) {
      if (this.cxh > 0) {
         int var2 = this.cxh;
         ItemStack[] var3 = this.UN();

         for (int var4 = 0; var4 < var3.length; var4++) {
            if (var3[var4] != null && this.cxs[var4] <= 1.0F) {
               var2 += 1 + this.tc.nextInt(3);
            }
         }

         return var2;
      } else {
         return this.cxh;
      }
   }

   public void VM() {
      if (this.bes.dGM) {
         for (int var1 = 0; var1 < 20; var1++) {
            double var2 = this.tc.nextGaussian() * 0.02;
            double var4 = this.tc.nextGaussian() * 0.02;
            double var6 = this.tc.nextGaussian() * 0.02;
            double var8 = 10.0;
            this.bes
               .a(
                  as.dAm,
                  this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width - var2 * 10.0,
                  this.gX + (double)(this.tc.nextFloat() * this.height) - var4 * 10.0,
                  this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width - var6 * 10.0,
                  var2,
                  var4,
                  var6
               );
         }
      } else {
         this.bes.a(this, (byte)20);
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 20) {
         this.VM();
      } else {
         super.a(var1);
      }
   }

   @Override
   public void DY() {
      if (net.minecraft.src.a.apy() && this.Wg()) {
         this.Wh();
      } else {
         super.DY();
         if (!this.bes.dGM) {
            this.Vu();
         }
      }
   }

   @Override
   protected float v(float var1, float var2) {
      this.cxl.Vm();
      return var2;
   }

   protected String VN() {
      return null;
   }

   protected Item VO() {
      return null;
   }

   @Override
   protected void a(boolean var1, int var2) {
      Item var3 = this.VO();
      if (var3 != null) {
         int var4 = this.tc.nextInt(3);
         if (var2 > 0) {
            var4 += this.tc.nextInt(var2 + 1);
         }

         for (int var5 = 0; var5 < var4; var5++) {
            this.d(var3, 1);
         }
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("CanPickUpLoot", this.VZ());
      var1.o("PersistenceRequired", this.cxu);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.cxr.length; var3++) {
         net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
         if (this.cxr[var3] != null) {
            this.cxr[var3].t(var4);
         }

         var2.a(var4);
      }

      var1.b("Equipment", var2);
      net.minecraft.nbt.v var6 = new net.minecraft.nbt.v();

      for (int var7 = 0; var7 < this.cxs.length; var7++) {
         var6.a(new net.minecraft.nbt.s(this.cxs[var7]));
      }

      var1.b("DropChances", var6);
      var1.o("Leashed", this.cxv);
      if (this.cxw != null) {
         net.minecraft.nbt.n var8 = new net.minecraft.nbt.n();
         if (this.cxw instanceof EntityLivingBase) {
            var8.d("UUIDMost", this.cxw.UX().getMostSignificantBits());
            var8.d("UUIDLeast", this.cxw.UX().getLeastSignificantBits());
         } else if (this.cxw instanceof l) {
            net.minecraft.util.b var5 = ((l)this.cxw).Vz();
            var8.B("X", var5.xf());
            var8.B("Y", var5.xg());
            var8.B("Z", var5.xj());
         }

         var1.b("Leash", var8);
      }

      if (this.Wf()) {
         var1.o("NoAI", this.Wf());
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      if (var1.C("CanPickUpLoot", 1)) {
         this.aJ(var1.eR("CanPickUpLoot"));
      }

      this.cxu = var1.eR("PersistenceRequired");
      if (var1.C("Equipment", 9)) {
         net.minecraft.nbt.v var2 = var1.D("Equipment", 10);

         for (int var3 = 0; var3 < this.cxr.length; var3++) {
            this.cxr[var3] = ItemStack.s(var2.gi(var3));
         }
      }

      if (var1.C("DropChances", 9)) {
         net.minecraft.nbt.v var4 = var1.D("DropChances", 5);

         for (int var5 = 0; var5 < var4.afE(); var5++) {
            this.cxs[var5] = var4.gl(var5);
         }
      }

      this.cxv = var1.eR("Leashed");
      if (this.cxv && var1.C("Leash", 10)) {
         this.cxx = var1.eQ("Leash");
      }

      this.aK(var1.eR("NoAI"));
   }

   public void aW(float var1) {
      this.cyp = var1;
   }

   @Override
   public void aX(float var1) {
      super.aX(var1);
      this.aW(var1);
   }

   @Override
   public void DZ() {
      super.DZ();
      this.bes.dGJ.fb("looting");
      if (!this.bes.dGM && this.VZ() && !this.cye && this.bes.SU().gy("mobGriefing")) {
         for (net.minecraft.entity.item.i var2 : this.bes.a(net.minecraft.entity.item.i.class, this.Ve().af(1.0, 0.0, 1.0))) {
            if (!var2.cvw && var2.YW() != null && !var2.Zc()) {
               this.c(var2);
            }
         }
      }

      this.bes.dGJ.akh();
   }

   protected void c(net.minecraft.entity.item.i var1) {
      ItemStack var2 = var1.YW();
      int var3 = W(var2);
      if (var3 > -1) {
         boolean var4 = true;
         ItemStack var5 = this.eG(var3);
         if (var5 != null) {
            if (var3 == 0) {
               if (var2.bP() instanceof cp && !(var5.bP() instanceof cp)) {
                  var4 = true;
               } else if (var2.bP() instanceof cp && var5.bP() instanceof cp) {
                  cp var8 = (cp)var2.bP();
                  cp var10 = (cp)var5.bP();
                  if (var8.aeu() != var10.aeu()) {
                     var4 = var8.aeu() > var10.aeu();
                  } else {
                     var4 = var2.yP() > var5.yP() || var2.aeV() && !var5.aeV();
                  }
               } else if (var2.bP() instanceof net.minecraft.item.ai && var5.bP() instanceof net.minecraft.item.ai) {
                  var4 = var2.aeV() && !var5.aeV();
               } else {
                  var4 = false;
               }
            } else if (var2.bP() instanceof net.minecraft.item.y && !(var5.bP() instanceof net.minecraft.item.y)) {
               var4 = true;
            } else if (var2.bP() instanceof net.minecraft.item.y && var5.bP() instanceof net.minecraft.item.y) {
               net.minecraft.item.y var6 = (net.minecraft.item.y)var2.bP();
               net.minecraft.item.y var7 = (net.minecraft.item.y)var5.bP();
               if (var6.cYY != var7.cYY) {
                  var4 = var6.cYY > var7.cYY;
               } else {
                  var4 = var2.yP() > var5.yP() || var2.aeV() && !var5.aeV();
               }
            } else {
               var4 = false;
            }
         }

         if (var4 && this.V(var2)) {
            if (var5 != null && this.tc.nextFloat() - 0.1F < this.cxs[var3]) {
               this.a(var5, 0.0F);
            }

            if (var2.bP() == Items.cSC && var1.YY() != null) {
               EntityPlayer var9 = this.bes.gB(var1.YY());
               if (var9 != null) {
                  var9.a(net.minecraft.stats.b.dsm);
               }
            }

            this.c(var3, var2);
            this.cxs[var3] = 2.0F;
            this.cxu = true;
            this.c(var1, 1);
            var1.Uf();
         }
      }
   }

   protected boolean V(ItemStack var1) {
      return true;
   }

   protected boolean VP() {
      return true;
   }

   protected void VQ() {
      Object var1 = null;
      Object var2 = net.optifine.reflect.g.a(net.optifine.reflect.g.erd);
      Object var3 = net.optifine.reflect.g.a(net.optifine.reflect.g.erb);
      if (this.cxu) {
         this.cyf = 0;
      } else if ((this.cyf & 31) != 31 || (var1 = net.optifine.reflect.g.g(net.optifine.reflect.g.erT, this)) == var2) {
         EntityPlayer var4 = this.bes.f(this, -1.0);
         if (var4 != null) {
            double var5 = var4.gW - this.gW;
            double var7 = var4.gX - this.gX;
            double var9 = var4.gY - this.gY;
            double var11 = var5 * var5 + var7 * var7 + var9 * var9;
            if (this.VP() && var11 > 16384.0) {
               this.Uf();
            }

            if (this.cyf > 600 && this.tc.nextInt(800) == 0 && var11 > 1024.0 && this.VP()) {
               this.Uf();
            } else if (var11 < 1024.0) {
               this.cyf = 0;
            }
         }
      } else if (var1 == var3) {
         this.cyf = 0;
      } else {
         this.Uf();
      }
   }

   @Override
   protected final void En() {
      this.cyf++;
      this.bes.dGJ.fb("checkDespawn");
      this.VQ();
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("sensing");
      this.cxq.XZ();
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("targetSelector");
      this.cxo.XI();
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("goalSelector");
      this.cxn.XI();
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("navigation");
      this.cxm.aju();
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("mob tick");
      this.VR();
      this.bes.dGJ.akh();
      this.bes.dGJ.fb("controls");
      this.bes.dGJ.fb("move");
      this.cxj.XY();
      this.bes.dGJ.fd("look");
      this.cxi.XP();
      this.bes.dGJ.fd("jump");
      this.cxk.XO();
      this.bes.dGJ.akh();
      this.bes.dGJ.akh();
   }

   protected void VR() {
   }

   public int VS() {
      return 40;
   }

   public void a(Entity var1, float var2, float var3) {
      double var4 = var1.gW - this.gW;
      double var6 = var1.gY - this.gY;
      double var8;
      if (var1 instanceof EntityLivingBase var10) {
         var8 = var10.gX + (double)var10.getEyeHeight() - (this.gX + (double)this.getEyeHeight());
      } else {
         var8 = (var1.Ve().dwY + var1.Ve().dxb) / 2.0 - (this.gX + (double)this.getEyeHeight());
      }

      double var14 = (double)bt.aG(var4 * var4 + var6 * var6);
      float var12 = (float)(bt.z(var6, var4) * 180.0 / Math.PI) - 90.0F;
      float var13 = (float)(-(bt.z(var8, var14) * 180.0 / Math.PI));
      this.po = this.v(this.po, var13, var3);
      this.pn = this.v(this.pn, var12, var2);
   }

   private float v(float var1, float var2, float var3) {
      float var4 = bt.bN(var2 - var1);
      if (var4 > var3) {
         var4 = var3;
      }

      if (var4 < -var3) {
         var4 = -var3;
      }

      return var1 + var4;
   }

   public boolean Vn() {
      return true;
   }

   public boolean VT() {
      return this.bes.a(this.Ve(), this) && this.bes.a(this, this.Ve()).isEmpty() && !this.bes.u(this.Ve());
   }

   public float VU() {
      return 1.0F;
   }

   public int VV() {
      return 4;
   }

   @Override
   public int US() {
      if (this.VI() == null) {
         return 3;
      } else {
         int var1 = (int)(this.getHealth() - this.getMaxHealth() * 0.33F);
         var1 -= (3 - this.bes.agY().avL()) * 4;
         if (var1 < 0) {
            var1 = 0;
         }

         return var1 + 3;
      }
   }

   @Override
   public ItemStack VW() {
      return this.cxr[0];
   }

   @Override
   public ItemStack eG(int var1) {
      return this.cxr[var1];
   }

   @Override
   public ItemStack eH(int var1) {
      return this.cxr[var1 + 1];
   }

   @Override
   public void c(int var1, ItemStack var2) {
      this.cxr[var1] = var2;
   }

   @Override
   public ItemStack[] UN() {
      return this.cxr;
   }

   @Override
   protected void b(boolean var1, int var2) {
      for (int var3 = 0; var3 < this.UN().length; var3++) {
         ItemStack var4 = this.eG(var3);
         boolean var5 = this.cxs[var3] > 1.0F;
         if (var4 != null && (var1 || var5) && this.tc.nextFloat() - (float)var2 * 0.01F < this.cxs[var3]) {
            if (!var5 && var4.aeP()) {
               int var6 = Math.max(var4.aef() - 25, 1);
               int var7 = var4.aef() - this.tc.nextInt(this.tc.nextInt(var6) + 1);
               if (var7 > var6) {
                  var7 = var6;
               }

               if (var7 < 1) {
                  var7 = 1;
               }

               var4.gf(var7);
            }

            this.a(var4, 0.0F);
         }
      }
   }

   protected void a(net.minecraft.world.e var1) {
      if (this.tc.nextFloat() < 0.15F * var1.avK()) {
         int var2 = this.tc.nextInt(2);
         float var3 = this.bes.agY() == net.minecraft.world.f.dFk ? 0.1F : 0.25F;
         if (this.tc.nextFloat() < 0.095F) {
            var2++;
         }

         if (this.tc.nextFloat() < 0.095F) {
            var2++;
         }

         if (this.tc.nextFloat() < 0.095F) {
            var2++;
         }

         for (int var4 = 3; var4 >= 0; var4--) {
            ItemStack var5 = this.eH(var4);
            if (var4 < 3 && this.tc.nextFloat() < var3) {
               break;
            }

            if (var5 == null) {
               Item var6 = ap(var4 + 1, var2);
               if (var6 != null) {
                  this.c(var4 + 1, new ItemStack(var6));
               }
            }
         }
      }
   }

   public static int W(ItemStack var0) {
      if (var0.bP() == Item.I(Blocks.cQm) || var0.bP() == Items.cVr) {
         return 4;
      } else {
         if (var0.bP() instanceof net.minecraft.item.y) {
            switch (((net.minecraft.item.y)var0.bP()).cYX) {
               case 0:
                  return 4;
               case 1:
                  return 3;
               case 2:
                  return 2;
               case 3:
                  return 1;
            }
         }

         return 0;
      }
   }

   public static Item ap(int var0, int var1) {
      switch (var0) {
         case 4:
            if (var1 == 0) {
               return Items.cTk;
            } else if (var1 == 1) {
               return Items.cTA;
            } else if (var1 == 2) {
               return Items.cTo;
            } else if (var1 == 3) {
               return Items.cTs;
            } else if (var1 == 4) {
               return Items.cTw;
            }
         case 3:
            if (var1 == 0) {
               return Items.cTl;
            } else if (var1 == 1) {
               return Items.cTB;
            } else if (var1 == 2) {
               return Items.cTp;
            } else if (var1 == 3) {
               return Items.cTt;
            } else if (var1 == 4) {
               return Items.cTx;
            }
         case 2:
            if (var1 == 0) {
               return Items.cTm;
            } else if (var1 == 1) {
               return Items.cTC;
            } else if (var1 == 2) {
               return Items.cTq;
            } else if (var1 == 3) {
               return Items.cTu;
            } else if (var1 == 4) {
               return Items.cTy;
            }
         case 1:
            if (var1 == 0) {
               return Items.cTn;
            } else if (var1 == 1) {
               return Items.cTD;
            } else if (var1 == 2) {
               return Items.cTr;
            } else if (var1 == 3) {
               return Items.cTv;
            } else if (var1 == 4) {
               return Items.cTz;
            }
         default:
            return null;
      }
   }

   protected void b(net.minecraft.world.e var1) {
      float var2 = var1.avK();
      if (this.VW() != null && this.tc.nextFloat() < 0.25F * var2) {
         net.minecraft.enchantment.l.a(this.tc, this.VW(), (int)(5.0F + var2 * (float)this.tc.nextInt(18)));
      }

      for (int var3 = 0; var3 < 4; var3++) {
         ItemStack var4 = this.eH(var3);
         if (var4 != null && this.tc.nextFloat() < 0.5F * var2) {
            net.minecraft.enchantment.l.a(this.tc, var4, (int)(5.0F + var2 * (float)this.tc.nextInt(18)));
         }
      }
   }

   public ab a(net.minecraft.world.e var1, ab var2) {
      this.a(aj.czG).c(new net.minecraft.entity.ai.attributes.a("Random spawn bonus", this.tc.nextGaussian() * 0.05, 1));
      return var2;
   }

   public boolean VX() {
      return false;
   }

   public void VY() {
      this.cxu = true;
   }

   public void f(int var1, float var2) {
      this.cxs[var1] = var2;
   }

   public boolean VZ() {
      return this.cxt;
   }

   public void aJ(boolean var1) {
      this.cxt = var1;
   }

   public boolean Wa() {
      return this.cxu;
   }

   @Override
   public final boolean o(EntityPlayer var1) {
      if (this.Wc() && this.Wd() == var1) {
         this.h(true, !var1.cLJ.cNc);
         return true;
      } else {
         ItemStack var2 = var1.cLn.adq();
         if (var2 != null && var2.bP() == Items.cVH && this.Wb()) {
            if (!(this instanceof net.minecraft.entity.passive.y) || !((net.minecraft.entity.passive.y)this).abX()) {
               this.a(var1, true);
               var2.dap--;
               return true;
            }

            if (((net.minecraft.entity.passive.y)this).Z(var1)) {
               this.a(var1, true);
               var2.dap--;
               return true;
            }
         }

         return this.q(var1) ? true : super.o(var1);
      }
   }

   protected boolean q(EntityPlayer var1) {
      return false;
   }

   protected void Vu() {
      if (this.cxx != null) {
         this.We();
      }

      if (this.cxv) {
         if (!this.UE()) {
            this.h(true, true);
         }

         if (this.cxw == null || this.cxw.cvw) {
            this.h(true, true);
         }
      }
   }

   public void h(boolean var1, boolean var2) {
      if (this.cxv) {
         this.cxv = false;
         this.cxw = null;
         if (!this.bes.dGM && var2) {
            this.d(Items.cVH, 1);
         }

         if (!this.bes.dGM && var1 && this.bes instanceof net.minecraft.world.ai) {
            ((net.minecraft.world.ai)this.bes).axg().a(this, new net.minecraft.network.play.server.ac(1, this, null));
         }
      }
   }

   public boolean Wb() {
      return !this.Wc() && !(this instanceof aw);
   }

   public boolean Wc() {
      return this.cxv;
   }

   public Entity Wd() {
      return this.cxw;
   }

   public void a(Entity var1, boolean var2) {
      this.cxv = true;
      this.cxw = var1;
      if (!this.bes.dGM && var2 && this.bes instanceof net.minecraft.world.ai) {
         ((net.minecraft.world.ai)this.bes).axg().a(this, new net.minecraft.network.play.server.ac(1, this, this.cxw));
      }
   }

   private void We() {
      if (this.cxv && this.cxx != null) {
         if (this.cxx.C("UUIDMost", 4) && this.cxx.C("UUIDLeast", 4)) {
            UUID var4 = new UUID(this.cxx.eK("UUIDMost"), this.cxx.eK("UUIDLeast"));

            for (EntityLivingBase var3 : this.bes.a(EntityLivingBase.class, this.Ve().af(10.0, 10.0, 10.0))) {
               if (var3.UX().equals(var4)) {
                  this.cxw = var3;
                  break;
               }
            }
         } else if (this.cxx.C("X", 99) && this.cxx.C("Y", 99) && this.cxx.C("Z", 99)) {
            net.minecraft.util.b var1 = new net.minecraft.util.b(this.cxx.eJ("X"), this.cxx.eJ("Y"), this.cxx.eJ("Z"));
            m var2 = m.aa(this.bes, var1);
            if (var2 == null) {
               var2 = m.Z(this.bes, var1);
            }

            this.cxw = var2;
         } else {
            this.h(false, true);
         }
      }

      this.cxx = null;
   }

   @Override
   public boolean f(int var1, ItemStack var2) {
      int var3;
      if (var1 == 99) {
         var3 = 0;
      } else {
         var3 = var1 - 100 + 1;
         if (var3 < 0 || var3 >= this.cxr.length) {
            return false;
         }
      }

      if (var2 != null && W(var2) != var3 && (var3 != 4 || !(var2.bP() instanceof net.minecraft.item.af))) {
         return false;
      } else {
         this.c(var3, var2);
         return true;
      }
   }

   @Override
   public boolean Ek() {
      return super.Ek() && !this.Wf();
   }

   public void aK(boolean var1) {
      this.cvY.b(15, (byte)(var1 ? 1 : 0));
   }

   public boolean Wf() {
      return this.cvY.el(15) != 0;
   }

   private boolean Wg() {
      if (this.Vl()) {
         return false;
      } else if (this.cxN > 0) {
         return false;
      } else if (this.aUE < 20) {
         return false;
      } else {
         World var1 = this.SQ();
         if (var1 == null) {
            return false;
         } else if (var1.dGo.size() != 1) {
            return false;
         } else {
            Entity var2 = var1.dGo.get(0);
            double var3 = Math.max(Math.abs(this.gW - var2.gW) - 16.0, 0.0);
            double var5 = Math.max(Math.abs(this.gY - var2.gY) - 16.0, 0.0);
            double var7 = var3 * var3 + var5 * var5;
            return !this.aq(var7);
         }
      }
   }

   private void Wh() {
      this.cyf++;
      if (this instanceof net.minecraft.entity.monster.aa) {
         float var1 = this.ag(1.0F);
         if (var1 > 0.5F) {
            this.cyf += 2;
         }
      }

      this.VQ();
   }

   @Override
   public net.minecraft.scoreboard.l Wi() {
      UUID var1 = this.UX();
      if (this.cxy != var1) {
         this.cxy = var1;
         this.cxz = var1.toString();
      }

      return this.bes.Tp().fv(this.cxz);
   }
}
