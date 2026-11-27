package net.minecraft.entity.player;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ae;
import net.minecraft.init.Items;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.al;
import net.minecraft.inventory.p;
import net.minecraft.inventory.s;
import net.minecraft.inventory.z;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bp;
import net.minecraft.nbt.n;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.network.play.client.y;
import net.minecraft.network.play.server.ac;
import net.minecraft.network.play.server.ag;
import net.minecraft.network.play.server.aj;
import net.minecraft.network.play.server.aq;
import net.minecraft.network.play.server.at;
import net.minecraft.network.play.server.av;
import net.minecraft.network.play.server.ax;
import net.minecraft.network.play.server.ay;
import net.minecraft.network.play.server.az;
import net.minecraft.network.play.server.bb;
import net.minecraft.network.play.server.bg;
import net.minecraft.network.play.server.bl;
import net.minecraft.network.play.server.bs;
import net.minecraft.network.play.server.bv;
import net.minecraft.network.play.server.bw;
import net.minecraft.network.play.server.bx;
import net.minecraft.network.play.server.ce;
import net.minecraft.network.play.server.u;
import net.minecraft.scoreboard.l;
import net.minecraft.scoreboard.m;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.server.management.UserListOpsEntry;
import net.minecraft.stats.o;
import net.minecraft.util.ad;
import net.minecraft.util.af;
import net.minecraft.util.ba;
import net.minecraft.util.bm;
import net.minecraft.util.bt;
import net.minecraft.util.cl;
import net.minecraft.util.t;
import net.minecraft.world.ai;
import net.minecraft.world.ao;
import net.minecraft.world.biome.j;
import net.minecraft.world.chunk.a;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class e extends EntityPlayer implements z {
   private static final Logger cMl = LogManager.getLogger();
   private String cMm = "en_US";
   public net.minecraft.network.h cMn;
   public final MinecraftServer cMo;
   public final ItemInWorldManager cMp;
   public double cMq;
   public double cMr;
   public final List<net.minecraft.world.b> cMs = Lists.newLinkedList();
   private final List<Integer> cMt = Lists.newLinkedList();
   private final o cMu;
   private float cMv = Float.MIN_VALUE;
   private float cMw = -1.0E8F;
   private int cMx = -99999999;
   private boolean cMy = true;
   private int cMz = -99999999;
   private int cMA = 60;
   private c cjX;
   private boolean cjY = true;
   private long cMB = System.currentTimeMillis();
   private Entity cMC = null;
   private int cMD;
   public boolean cME;
   public int aW;
   public boolean cMF;

   public e(MinecraftServer var1, ai var2, GameProfile var3, ItemInWorldManager var4) {
      super(var2, var3);
      var4.dpa = this;
      this.cMp = var4;
      net.minecraft.util.b var5 = var2.awq();
      if (!var2.dGB.awR() && var2.awt().IR() != net.minecraft.world.ao.dHP) {
         int var6 = Math.max(5, var1.amw() - 6);
         int var7 = bt.aI(var2.Th().C((double)var5.xf(), (double)var5.xj()));
         if (var7 < var6) {
            var6 = var7;
         }

         if (var7 <= 1) {
            var6 = 1;
         }

         var5 = var2.aT(var5.C(this.tc.nextInt(var6 * 2) - var6, 0, this.tc.nextInt(var6 * 2) - var6));
      }

      this.cMo = var1;
      this.cMu = var1.amq().H(this);
      this.cvJ = 0.0F;
      this.a(var5, 0.0F, 0.0F);

      while (!var2.a(this, this.Ve()).isEmpty() && this.gX < 255.0) {
         this.setPosition(this.gW, this.gX + 1.0, this.gY);
      }
   }

   @Override
   public void e(n var1) {
      super.e(var1);
      if (var1.C("playerGameType", 99)) {
         if (MinecraftServer.age().amx()) {
            this.cMp.a(MinecraftServer.age().IR());
         } else {
            this.cMp.a(net.minecraft.world.ao.ii(var1.eJ("playerGameType")));
         }
      }
   }

   @Override
   public void d(n var1) {
      super.d(var1);
      var1.B("playerGameType", this.cMp.IR().axq());
   }

   @Override
   public void fG(int var1) {
      super.fG(var1);
      this.cMz = -1;
   }

   @Override
   public void fF(int var1) {
      super.fF(var1);
      this.cMz = -1;
   }

   public void acU() {
      this.cLq.a(this);
   }

   @Override
   public void WV() {
      super.WV();
      this.cMn.B(new bv(this.WD(), bw.diz));
   }

   @Override
   public void WW() {
      super.WW();
      this.cMn.B(new bv(this.WD(), bw.diA));
   }

   @Override
   public void DY() {
      this.cMp.amU();
      this.cMA--;
      if (this.cvV > 0) {
         this.cvV--;
      }

      this.cLq.adO();
      if (!this.bes.dGM && !this.cLq.i(this)) {
         this.Ec();
         this.cLq = this.cLp;
      }

      while (!this.cMt.isEmpty()) {
         int var1 = Math.min(this.cMt.size(), Integer.MAX_VALUE);
         int[] var2 = new int[var1];
         Iterator var3 = this.cMt.iterator();
         int var4 = 0;

         while (var3.hasNext() && var4 < var1) {
            var2[var4++] = (Integer)var3.next();
            var3.remove();
         }

         this.cMn.B(new u(var2));
      }

      if (!this.cMs.isEmpty()) {
         ArrayList var6 = Lists.newArrayList();
         Iterator var8 = this.cMs.iterator();
         ArrayList var9 = Lists.newArrayList();

         while (var8.hasNext() && var6.size() < 10) {
            net.minecraft.world.b var10 = (net.minecraft.world.b)var8.next();
            if (var10 != null) {
               if (this.bes.aJ(new net.minecraft.util.b(var10.dFa << 4, 0, var10.dFb << 4))) {
                  a var5 = this.bes.aN(var10.dFa, var10.dFb);
                  if (var5.ayn()) {
                     var6.add(var5);
                     var9.addAll(((ai)this.bes).h(var10.dFa * 16, 0, var10.dFb * 16, var10.dFa * 16 + 16, 256, var10.dFb * 16 + 16));
                     var8.remove();
                  }
               }
            } else {
               var8.remove();
            }
         }

         if (!var6.isEmpty()) {
            if (var6.size() == 1) {
               this.cMn.B(new aj((a)var6.get(0), true, 65535));
            } else {
               this.cMn.B(new aq(var6));
            }

            for (net.minecraft.tileentity.d var13 : var9) {
               this.c(var13);
            }

            for (a var14 : var6) {
               this.add().axg().a(this, var14);
            }
         }
      }

      Entity var7 = this.adi();
      if (var7 != this) {
         if (!var7.UE()) {
            this.at(this);
         } else {
            this.a(var7.gW, var7.gX, var7.gY, var7.pn, var7.po);
            this.cMo.amq().r(this);
            if (this.isSneaking()) {
               this.at(this);
            }
         }
      }
   }

   public void acV() {
      try {
         super.DY();

         for (int var1 = 0; var1 < this.cLn.Zu(); var1++) {
            ItemStack var6 = this.cLn.fi(var1);
            if (var6 != null && var6.bP().aen()) {
               Packet var8 = ((bp)var6.bP()).e(var6, this.bes, this);
               if (var8 != null) {
                  this.cMn.B(var8);
               }
            }
         }

         if (this.getHealth() != this.cMw || this.cMx != this.cLr.getFoodLevel() || this.cLr.getSaturationLevel() == 0.0F != this.cMy) {
            this.cMn.B(new net.minecraft.network.play.server.g(this.getHealth(), this.cLr.getFoodLevel(), this.cLr.getSaturationLevel()));
            this.cMw = this.getHealth();
            this.cMx = this.cLr.getFoodLevel();
            this.cMy = this.cLr.getSaturationLevel() == 0.0F;
         }

         if (this.getHealth() + this.WU() != this.cMv) {
            this.cMv = this.getHealth() + this.WU();

            for (net.minecraft.scoreboard.g var7 : this.acO().a(net.minecraft.scoreboard.b.dmL)) {
               this.acO().b(this.yH(), var7).I(Arrays.asList(this));
            }
         }

         if (this.cLL != this.cMz) {
            this.cMz = this.cLL;
            this.cMn.B(new ag(this.cLM, this.cLL, this.cLK));
         }

         if (this.aUE % 20 * 5 == 0 && !this.adh().d(net.minecraft.stats.b.dsA)) {
            this.acW();
         }
      } catch (Throwable var4) {
         net.minecraft.crash.a var2 = net.minecraft.crash.a.a(var4, "Ticking player");
         net.minecraft.crash.i var3 = var2.eb("Player being ticked");
         this.a(var3);
         throw new cl(var2);
      }
   }

   protected void acW() {
      j var1 = this.bes.aF(new net.minecraft.util.b(bt.aI(this.gW), 0, bt.aI(this.gY)));
      String var2 = var1.dKn;
      bm var3 = this.adh().d((net.minecraft.stats.f)net.minecraft.stats.b.dsA);
      if (var3 == null) {
         var3 = this.adh().a(net.minecraft.stats.b.dsA, new bm());
      }

      var3.add(var2);
      if (this.adh().e(net.minecraft.stats.b.dsA) && var3.size() >= j.dJt.size()) {
         HashSet var4 = Sets.newHashSet(j.dJt);

         for (String var6 : var3) {
            Iterator var7 = var4.iterator();

            while (var7.hasNext()) {
               j var8 = (j)var7.next();
               if (var8.dKn.equals(var6)) {
                  var7.remove();
               }
            }

            if (var4.isEmpty()) {
               break;
            }
         }

         if (var4.isEmpty()) {
            this.a(net.minecraft.stats.b.dsA);
         }
      }
   }

   @Override
   public void b(ad var1) {
      if (this.bes.SU().gy("showDeathMessages")) {
         l var2 = this.Wi();
         if (var2 == null || var2.alj() == m.dnC) {
            this.cMo.amq().m(this.WD().asB());
         } else if (var2.alj() == m.dnE) {
            this.cMo.amq().a(this, this.WD().asB());
         } else if (var2.alj() == m.dnF) {
            this.cMo.amq().b(this, this.WD().asB());
         }
      }

      if (!this.bes.SU().gy("keepInventory")) {
         this.cLn.adv();
      }

      for (net.minecraft.scoreboard.g var3 : this.bes.Tp().a(net.minecraft.scoreboard.b.dmI)) {
         net.minecraft.scoreboard.d var4 = this.acO().b(this.yH(), var3);
         var4.akX();
      }

      EntityLivingBase var6 = this.WE();
      if (var6 != null) {
         net.minecraft.entity.o var7 = net.minecraft.entity.n.cxa.get(net.minecraft.entity.n.ad(var6));
         if (var7 != null) {
            this.a(var7.cxf);
         }

         var6.b(this, this.cyl);
      }

      this.a(net.minecraft.stats.n.dtp);
      this.b(net.minecraft.stats.n.dsY);
      this.WD().aX();
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         boolean var3 = this.cMo.amf() && this.acX() && "fall".equals(var1.dyP);
         if (!var3 && this.cMA > 0 && var1 != ad.dyA) {
            return false;
         } else {
            if (var1 instanceof af) {
               Entity var4 = var1.dl();
               if (var4 instanceof EntityPlayer && !this.D((EntityPlayer)var4)) {
                  return false;
               }

               if (var4 instanceof net.minecraft.entity.projectile.a var5 && var5.cNo instanceof EntityPlayer && !this.D((EntityPlayer)var5.cNo)) {
                  return false;
               }
            }

            return super.a(var1, var2);
         }
      }
   }

   @Override
   public boolean D(EntityPlayer var1) {
      return this.acX() && super.D(var1);
   }

   private boolean acX() {
      return this.cMo.amk();
   }

   @Override
   public void ez(int var1) {
      if (this.cwk == 1 && var1 == 1) {
         this.a(net.minecraft.stats.b.dss);
         this.bes.I(this);
         this.cMF = true;
         this.cMn.B(new av(4, 0.0F));
      } else {
         if (this.cwk == 0 && var1 == 1) {
            this.a(net.minecraft.stats.b.dsr);
            net.minecraft.util.b var2 = this.cMo.ha(var1).awM();
            if (var2 != null) {
               this.cMn.f((double)var2.xf(), (double)var2.xg(), (double)var2.xj(), 0.0F, 0.0F);
            }

            var1 = 1;
         } else {
            this.a(net.minecraft.stats.b.dsn);
         }

         this.cMo.amq().a(this, var1);
         this.cMz = -1;
         this.cMw = -1.0F;
         this.cMx = -1;
      }
   }

   @Override
   public boolean a(e var1) {
      return var1.DL() ? this.adi() == this : !this.DL() && super.a(var1);
   }

   private void c(net.minecraft.tileentity.d var1) {
      if (var1 != null) {
         Packet var2 = var1.aqC();
         if (var2 != null) {
            this.cMn.B(var2);
         }
      }
   }

   @Override
   public void c(Entity var1, int var2) {
      super.c(var1, var2);
      this.cLq.adO();
   }

   @Override
   public d aj(net.minecraft.util.b var1) {
      d var2 = super.aj(var1);
      if (var2 == d.cMe) {
         net.minecraft.network.play.server.l var3 = new net.minecraft.network.play.server.l(this, var1);
         this.add().axg().a(this, var3);
         this.cMn.f(this.gW, this.gX, this.gY, this.pn, this.po);
         this.cMn.B(var3);
      }

      return var2;
   }

   @Override
   public void a(boolean var1, boolean var2, boolean var3) {
      if (this.WS()) {
         this.add().axg().b(this, new net.minecraft.network.play.server.m(this, 2));
      }

      super.a(var1, var2, var3);
      if (this.cMn != null) {
         this.cMn.f(this.gW, this.gX, this.gY, this.pn, this.po);
      }
   }

   @Override
   public void E(Entity var1) {
      Entity var2 = this.cva;
      super.E(var1);
      if (var1 != var2) {
         this.cMn.B(new ac(0, this, this.cva));
         this.cMn.f(this.gW, this.gX, this.gY, this.pn, this.po);
      }
   }

   @Override
   protected void a(double var1, boolean var3, Block var4, net.minecraft.util.b var5) {
   }

   public void c(double var1, boolean var3) {
      int var4 = bt.aI(this.gW);
      int var5 = bt.aI(this.gX - 0.2F);
      int var6 = bt.aI(this.gY);
      net.minecraft.util.b var7 = new net.minecraft.util.b(var4, var5, var6);
      Block var8 = this.bes.L(var7).dg();
      if (var8.xO() == Material.bhM) {
         Block var9 = this.bes.L(var7.arK()).dg();
         if (var9 instanceof BlockFence || var9 instanceof BlockWall || var9 instanceof BlockFenceGate) {
            var7 = var7.arK();
            var8 = this.bes.L(var7).dg();
         }
      }

      super.a(var1, var3, var8, var7);
   }

   @Override
   public void a(net.minecraft.tileentity.ag var1) {
      var1.J(this);
      this.cMn.B(new bg(var1.AN()));
   }

   private void acY() {
      this.cMD = this.cMD % 100 + 1;
   }

   @Override
   public void a(net.minecraft.world.m var1) {
      this.acY();
      this.cMn.B(new ax(this.cMD, var1.yK(), var1.yJ()));
      this.cLq = var1.a(this.cLn, this);
      this.cLq.cWb = this.cMD;
      this.cLq.a(this);
   }

   @Override
   public void a(ab var1) {
      if (this.cLq != this.cLp) {
         this.Ec();
      }

      if (var1 instanceof net.minecraft.world.n var2 && var2.Jt() && !this.b(var2.Ju()) && !this.DL()) {
         this.cMn.B(new net.minecraft.network.play.server.c(new t("container.isLocked", var1.yJ()), (byte)2));
         this.cMn.B(new at("random.door_close", this.gW, this.gX, this.gY, 1.0F, 1.0F));
         return;
      }

      this.acY();
      if (var1 instanceof net.minecraft.world.m) {
         this.cMn.B(new ax(this.cMD, ((net.minecraft.world.m)var1).yK(), var1.yJ(), var1.Zu()));
         this.cLq = ((net.minecraft.world.m)var1).a(this.cLn, this);
      } else {
         this.cMn.B(new ax(this.cMD, "minecraft:container", var1.yJ(), var1.Zu()));
         this.cLq = new net.minecraft.inventory.h(this.cLn, var1, this);
      }

      this.cLq.cWb = this.cMD;
      this.cLq.a(this);
   }

   @Override
   public void a(ae var1) {
      this.acY();
      this.cLq = new s(this.cLn, var1, this.bes);
      this.cLq.cWb = this.cMD;
      this.cLq.a(this);
      net.minecraft.inventory.aj var2 = ((s)this.cLq).adU();
      ba var3 = var1.yJ();
      this.cMn.B(new ax(this.cMD, "minecraft:villager", var3, var2.Zu()));
      net.minecraft.village.b var4 = var1.t(this);
      if (var4 != null) {
         ak var5 = new ak(Unpooled.buffer());
         var5.writeInt(this.cMD);
         var4.f(var5);
         this.cMn.B(new bs("MC|TrList", var5));
      }
   }

   @Override
   public void a(net.minecraft.entity.passive.f var1, ab var2) {
      if (this.cLq != this.cLp) {
         this.Ec();
      }

      this.acY();
      this.cMn.B(new ax(this.cMD, "EntityHorse", var2.yJ(), var2.Zu(), var1.getEntityId()));
      this.cLq = new p(this.cLn, var2, var1, this);
      this.cLq.cWb = this.cMD;
      this.cLq.a(this);
   }

   @Override
   public void G(ItemStack var1) {
      Item var2 = var1.bP();
      if (var2 == Items.cVh) {
         this.cMn.B(new bs("MC|BOpen", new ak(Unpooled.buffer())));
      }
   }

   @Override
   public void a(net.minecraft.inventory.b var1, int var2, ItemStack var3) {
      if (!(var1.fM(var2) instanceof al) && !this.cME) {
         this.cMn.B(new az(var1.cWb, var2, var3));
      }
   }

   public void d(net.minecraft.inventory.b var1) {
      this.a(var1, var1.adN());
   }

   @Override
   public void a(net.minecraft.inventory.b var1, List<ItemStack> var2) {
      this.cMn.B(new net.minecraft.network.play.server.ba(var1.cWb, var2));
      this.cMn.B(new az(-1, -1, this.cLn.bO()));
   }

   @Override
   public void a(net.minecraft.inventory.b var1, int var2, int var3) {
      this.cMn.B(new bb(var1.cWb, var2, var3));
   }

   @Override
   public void a(net.minecraft.inventory.b var1, ab var2) {
      for (int var3 = 0; var3 < var2.Js(); var3++) {
         this.cMn.B(new bb(var1.cWb, var3, var2.cx(var3)));
      }
   }

   @Override
   public void Ec() {
      this.cMn.B(new ay(this.cLq.cWb));
      this.ada();
   }

   public void acZ() {
      if (!this.cME) {
         this.cMn.B(new az(-1, -1, this.cLn.bO()));
      }
   }

   public void ada() {
      this.cLq.E(this);
      this.cLq = this.cLp;
   }

   public void b(float var1, float var2, boolean var3, boolean var4) {
      if (this.cva != null) {
         if (var1 >= -1.0F && var1 <= 1.0F) {
            this.cyo = var1;
         }

         if (var2 >= -1.0F && var2 <= 1.0F) {
            this.cyp = var2;
         }

         this.cyn = var3;
         this.setSneaking(var4);
      }
   }

   @Override
   public void a(net.minecraft.stats.f var1, int var2) {
      if (var1 != null) {
         this.cMu.a(this, var1, var2);

         for (net.minecraft.scoreboard.g var4 : this.acO().a(var1.aqg())) {
            this.acO().b(this.yH(), var4).gU(var2);
         }

         if (this.cMu.aqr()) {
            this.cMu.u(this);
         }
      }
   }

   @Override
   public void b(net.minecraft.stats.f var1) {
      if (var1 != null) {
         this.cMu.b(this, var1, 0);

         for (net.minecraft.scoreboard.g var3 : this.acO().a(var1.aqg())) {
            this.acO().b(this.yH(), var3).gW(0);
         }

         if (this.cMu.aqr()) {
            this.cMu.u(this);
         }
      }
   }

   public void adb() {
      if (this.cuY != null) {
         this.cuY.E(this);
      }

      if (this.cLA) {
         this.a(true, false, false);
      }
   }

   public void adc() {
      this.cMw = -1.0E8F;
   }

   @Override
   public void b(ba var1) {
      this.cMn.B(new net.minecraft.network.play.server.c(var1));
   }

   @Override
   protected void acx() {
      this.cMn.B(new net.minecraft.network.play.server.ab(this, (byte)9));
      super.acx();
   }

   @Override
   public void c(ItemStack var1, int var2) {
      super.c(var1, var2);
      if (var1 != null && var1.bP() != null && var1.bP().ap(var1) == net.minecraft.item.a.cXN) {
         this.add().axg().b(this, new net.minecraft.network.play.server.m(this, 3));
      }
   }

   @Override
   public void b(EntityPlayer var1, boolean var2) {
      super.b(var1, var2);
      this.cMz = -1;
      this.cMw = -1.0F;
      this.cMx = -1;
      this.cMt.addAll(((e)var1).cMt);
   }

   @Override
   protected void d(net.minecraft.potion.d var1) {
      super.d(var1);
      this.cMn.B(new net.minecraft.network.play.server.ae(this.getEntityId(), var1));
   }

   @Override
   protected void a(net.minecraft.potion.d var1, boolean var2) {
      super.a(var1, var2);
      this.cMn.B(new net.minecraft.network.play.server.ae(this.getEntityId(), var1));
   }

   @Override
   protected void e(net.minecraft.potion.d var1) {
      super.e(var1);
      this.cMn.B(new net.minecraft.network.play.server.af(this.getEntityId(), var1));
   }

   @Override
   public void S(double var1, double var3, double var5) {
      this.cMn.f(var1, var3, var5, this.pn, this.po);
   }

   @Override
   public void F(Entity var1) {
      this.add().axg().b(this, new net.minecraft.network.play.server.m(var1, 4));
   }

   @Override
   public void G(Entity var1) {
      this.add().axg().b(this, new net.minecraft.network.play.server.m(var1, 5));
   }

   @Override
   public void Ee() {
      if (this.cMn != null) {
         this.cMn.B(new bl(this.cLJ));
         this.Wu();
      }
   }

   public ai add() {
      return (ai)this.bes;
   }

   @Override
   public void a(ao var1) {
      this.cMp.a(var1);
      this.cMn.B(new av(3, (float)var1.axq()));
      if (var1 == net.minecraft.world.ao.dHQ) {
         this.E(null);
      } else {
         this.at(this);
      }

      this.Ee();
      this.WX();
   }

   @Override
   public boolean DL() {
      return this.cMp.IR() == net.minecraft.world.ao.dHQ;
   }

   @Override
   public void a(ba var1) {
      this.cMn.B(new net.minecraft.network.play.server.c(var1));
   }

   @Override
   public boolean c(int var1, String var2) {
      if ("seed".equals(var2) && !this.cMo.amf()) {
         return true;
      } else if (!"tell".equals(var2) && !"help".equals(var2) && !"me".equals(var2) && !"trigger".equals(var2)) {
         if (this.cMo.amq().k(this.IQ())) {
            UserListOpsEntry var3 = this.cMo.amq().anh().r(this.IQ());
            return var3 != null ? var3.ant() >= var1 : this.cMo.alD() >= var1;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   public String ade() {
      String var1 = this.cMn.dck.afN().toString();
      var1 = var1.substring(var1.indexOf("/") + 1);
      return var1.substring(0, var1.indexOf(":"));
   }

   public void a(y var1) {
      this.cMm = var1.agS();
      this.cjX = var1.adf();
      this.cjY = var1.isColorsEnabled();
      this.Ub().b(10, (byte)var1.getModelPartFlags());
   }

   public c adf() {
      return this.cjX;
   }

   public void P(String var1, String var2) {
      this.cMn.B(new ce(var1, var2));
   }

   @Override
   public net.minecraft.util.b yY() {
      return new net.minecraft.util.b(this.gW, this.gX + 0.5, this.gY);
   }

   public void adg() {
      this.cMB = MinecraftServer.amz();
   }

   public o adh() {
      return this.cMu;
   }

   public void I(Entity var1) {
      if (var1 instanceof EntityPlayer) {
         this.cMn.B(new u(var1.getEntityId()));
      } else {
         this.cMt.add(var1.getEntityId());
      }
   }

   @Override
   protected void Wu() {
      if (this.DL()) {
         this.Wv();
         this.al(true);
      } else {
         super.Wu();
      }

      this.add().axg().b(this);
   }

   public Entity adi() {
      return (Entity)(this.cMC == null ? this : this.cMC);
   }

   public void at(Entity var1) {
      Entity var2 = this.adi();
      this.cMC = (Entity)(var1 == null ? this : var1);
      if (var2 != this.cMC) {
         this.cMn.B(new bx(this.cMC));
         this.S(this.cMC.gW, this.cMC.gX, this.cMC.gY);
      }
   }

   @Override
   public void as(Entity var1) {
      if (this.cMp.IR() == net.minecraft.world.ao.dHQ) {
         this.at(var1);
      } else {
         super.as(var1);
      }
   }

   public long adj() {
      return this.cMB;
   }

   public ba adk() {
      return null;
   }
}
