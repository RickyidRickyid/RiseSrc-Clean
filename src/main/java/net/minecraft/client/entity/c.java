package net.minecraft.client.entity;

import com.viaversion.viabackwards.protocol.v1_21_2to1_21.Protocol1_21_2To1_21;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPackets1_21_2;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import hackclient.rise.Event_dq;
import hackclient.rise.Event_eh;
import hackclient.rise.Event_ek;
import hackclient.rise.Event_el;
import hackclient.rise.Event_en;
import hackclient.rise.Event_eo;
import hackclient.rise.Event_fa;
import hackclient.rise.Vector2f;
import hackclient.rise.aeh;
import hackclient.rise.ej;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.bl;
import net.minecraft.client.gui.bs;
import net.minecraft.client.gui.s;
import net.minecraft.client.gui.y;
import net.minecraft.client.gui.inventory.r;
import net.minecraft.client.network.h;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ae;
import net.minecraft.entity.item.i;
import net.minecraft.entity.item.k;
import net.minecraft.init.Items;
import net.minecraft.inventory.ab;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.e;
import net.minecraft.network.play.client.f;
import net.minecraft.network.play.client.g;
import net.minecraft.network.play.client.j;
import net.minecraft.network.play.client.n;
import net.minecraft.network.play.client.o;
import net.minecraft.network.play.client.p;
import net.minecraft.network.play.client.q;
import net.minecraft.network.play.client.w;
import net.minecraft.network.play.client.z;
import net.minecraft.stats.m;
import net.minecraft.tileentity.ag;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.util.cc;
import net.minecraft.world.World;

public class c extends a implements aeh {
   public h bnB;
   private final m bnC;
   public UserConnection user;
   private d bnD = new d(false, false, false, false, false, false, false);
   public double bnE;
   public double bnF;
   public double bnG;
   public float bnH;
   public float bnI;
   public boolean bnJ;
   public boolean bnK;
   public boolean bnL;
   public int bnM;
   private boolean bnN;
   private String bnO;
   public cc bnP;
   protected net.minecraft.client.d P;
   protected int bnQ;
   public int bnR;
   public float bnS;
   public float bnT;
   public float pq;
   public float bnU;
   public float bnV;
   public float bnW;
   private int bnX;
   private float bnY;
   public float bnZ;
   public float boa;
   public boolean bob;

   public c(net.minecraft.client.d var1, World var2, h var3, m var4) {
      super(var2, var3.IQ());
      this.bnB = var3;
      this.bnC = var4;
      this.P = var1;
      this.cwk = 0;
   }

   @Override
   public boolean a(ad var1, float var2) {
      return false;
   }

   @Override
   public void P(float var1) {
   }

   @Override
   public void E(Entity var1) {
      super.E(var1);
      if (var1 instanceof k) {
         this.P.Cj().a(new MovingSoundMinecartRiding(this, (k)var1));
      }
   }

   @Override
   public void DY() {
      if (this.bes.aJ(new net.minecraft.util.b(this.gW, 0.0, this.gY))) {
         this.bnU = this.pq;
         this.pq = this.po;
         boolean var1 = this == net.minecraft.client.d.BL().bki;
         if (var1) {
            hackclient.rise.a.a.e().d(new Event_ek());
         }

         super.DY();
         d var2 = new d(this.bnP.cyp > 0.0F, this.bnP.cyp < 0.0F, this.bnP.dCI > 0.0F, this.bnP.dCI < 0.0F, this.bnP.gD, this.bnP.jr, this.P.aLB.ckQ.RQ());
         if (!this.bnD.equals(var2) && ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_2)) {
            UserConnection var3 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var4 = PacketWrapper.create(ServerboundPackets1_21_2.PLAYER_INPUT, var3);
            var4.write(Types.BYTE, var2.Eq());
            var4.sendToServer(Protocol1_21_2To1_21.class);
            this.bnD = var2;
         }

         if (this.isRiding()) {
            this.bnB.u(new g(this.pn, this.po, this.aO));
            this.bnB.u(new p(this.cyo, this.cyp, this.bnP.gD, this.bnP.jr));
         } else {
            this.Ea();
         }

         if (var1) {
            hackclient.rise.a.a.e().d(new Event_eh());
         }
      }
   }

   public void Ea() {
      ej var1 = new ej(this.gW, this.gX, this.gY, this.pn, this.po, this.aO, this.isSprinting());
      if (this == this.P.bki) {
         hackclient.rise.a.a.e().d(var1);
      }

      boolean var2 = var1.isSprinting();
      if (var2 != this.bnK) {
         if (var2) {
            this.bnB.u(new n(this, o.deI));
         } else {
            this.bnB.u(new n(this, o.deJ));
         }

         this.bnK = var2;
      }

      boolean var3 = this.isSneaking();
      if (var3 != this.bnJ) {
         if (var3) {
            this.bnB.u(new n(this, o.deF));
         } else {
            this.bnB.u(new n(this, o.deG));
         }

         this.bnJ = var3;
      }

      if (!var1.isCancelled()) {
         if (this.Eo()) {
            double var4 = var1.getPosX() - this.bnE;
            double var6 = var1.getPosY() - this.bnF;
            double var8 = var1.getPosZ() - this.bnG;
            double var10 = (double)(var1.getYaw() - this.bnH);
            double var12 = (double)(var1.getPitch() - this.bnI);
            if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
               this.bnM++;
            }

            boolean var14 = var1.da()
               || var4 * var4 + var6 * var6 + var8 * var8
                  > (ViaLoadingBase.getInstance().getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18) ? 9.0E-4 : 4.0E-8)
               || this.bnM >= 20;
            boolean var15 = var10 != 0.0 || var12 != 0.0;
            boolean var16 = ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47;
            if (this.cva == null) {
               if (var14 && var15) {
                  this.bnB
                     .u(
                        new net.minecraft.network.play.client.h(
                           var1.getPosX(), var1.getPosY(), var1.getPosZ(), var1.getYaw(), var1.getPitch(), var1.isOnGround()
                        )
                     );
               } else if (var14) {
                  this.bnB.u(new f(var1.getPosX(), var1.getPosY(), var1.getPosZ(), var1.isOnGround()));
               } else if (var15) {
                  this.bnB.u(new g(var1.getYaw(), var1.getPitch(), var1.isOnGround()));
               } else if (this.bnL != this.aO || var16) {
                  this.bnB.u(new e(var1.isOnGround()));
               }
            } else {
               this.bnB.u(new net.minecraft.network.play.client.h(this.uf, -999.0, this.uh, this.pn, this.po, this.aO));
               var14 = false;
            }

            if (!ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
               this.bnM++;
            }

            if (var14) {
               this.bnE = var1.getPosX();
               this.bnF = var1.getPosY();
               this.bnG = var1.getPosZ();
               this.bnM = 0;
            }

            if (var15) {
               this.bnH = var1.getYaw();
               this.bnI = var1.getPitch();
            }

            this.bnL = var1.isOnGround();
         }
      }
   }

   @Override
   public i W(boolean var1) {
      j var2 = var1 ? j.des : j.det;
      this.bnB.u(new net.minecraft.network.play.client.i(var2, net.minecraft.util.b.dxd, net.minecraft.util.ao.dzG));
      return null;
   }

   @Override
   protected void a(i var1) {
   }

   public void sendChatMessage(String var1) {
      Event_dq var2 = new Event_dq(var1);
      hackclient.rise.a.a.e().d(var2);
      if (!var2.isCancelled()) {
         this.bnB.u(new net.minecraft.network.play.client.b(var2.getMessage()));
      }
   }

   @Override
   public void swingItem() {
      super.swingItem();
      this.bnB.u(new net.minecraft.network.play.client.m());
   }

   @Override
   public void Eb() {
      this.bnB.u(new z(aa.dff));
   }

   @Override
   protected void b(ad var1, float var2) {
      if (!this.a(var1)) {
         this.aY(this.getHealth() - var2);
      }
   }

   @Override
   public void Ec() {
      this.bnB.u(new q(this.cLq.cWb));
      this.Ed();
   }

   public void Ed() {
      this.cLn.e(null);
      super.Ec();
      this.P.a(null);
   }

   public void Q(float var1) {
      if (this.bnN) {
         float var2 = this.getHealth() - var1;
         if (var2 <= 0.0F) {
            this.aY(var1);
            if (var2 < 0.0F) {
               this.cvV = this.cxV / 2;
            }
         } else {
            this.cym = var2;
            this.aY(this.getHealth());
            this.cvV = this.cxV;
            this.b(ad.dyB, var2);
            this.cxN = this.cxO = 10;
         }
      } else {
         this.aY(var1);
         this.bnN = true;
      }
   }

   @Override
   public void a(net.minecraft.stats.f var1, int var2) {
      if (var1 != null && var1.dsF) {
         super.a(var1, var2);
      }
   }

   @Override
   public void Ee() {
      this.bnB.u(new w(this.cLJ));
   }

   @Override
   public boolean Ef() {
      return true;
   }

   protected void Eg() {
      this.bnB.u(new n(this, o.deK, (int)(this.Em() * 100.0F)));
   }

   public void Eh() {
      this.bnB.u(new n(this, o.deL));
   }

   public void cI(String var1) {
      this.bnO = var1;
   }

   public String Ei() {
      return this.bnO;
   }

   public m Ej() {
      return this.bnC;
   }

   @Override
   public void b(ba var1) {
      this.P.bky.Fk().c(var1);
   }

   @Override
   protected boolean z(double var1, double var3, double var5) {
      if (this.cvK) {
         return false;
      } else {
         net.minecraft.util.b var7 = new net.minecraft.util.b(var1, var3, var5);
         double var8 = var1 - (double)var7.xf();
         double var10 = var5 - (double)var7.xj();
         if (!this.G(var7)) {
            Event_el var12 = new Event_el();
            hackclient.rise.a.a.e().d(var12);
            if (var12.isCancelled()) {
               return false;
            }

            byte var13 = -1;
            double var14 = 9999.0;
            if (this.G(var7.arN()) && var8 < var14) {
               var14 = var8;
               var13 = 0;
            }

            if (this.G(var7.arO()) && 1.0 - var8 < var14) {
               var14 = 1.0 - var8;
               var13 = 1;
            }

            if (this.G(var7.arL()) && var10 < var14) {
               var14 = var10;
               var13 = 4;
            }

            if (this.G(var7.arM()) && 1.0 - var10 < var14) {
               var14 = 1.0 - var10;
               var13 = 5;
            }

            float var16 = 0.1F;
            if (var13 == 0) {
               this.uf = -0.1F;
            }

            if (var13 == 1) {
               this.uf = 0.1F;
            }

            if (var13 == 4) {
               this.uh = -0.1F;
            }

            if (var13 == 5) {
               this.uh = 0.1F;
            }
         }

         return false;
      }
   }

   private boolean G(net.minecraft.util.b var1) {
      return !this.bes.L(var1).dg().xQ() && !this.bes.L(var1.arJ()).dg().xQ();
   }

   @Override
   public void setSprinting(boolean var1) {
      super.setSprinting(var1);
      this.bnR = var1 ? 600 : 0;
   }

   public void a(float var1, int var2, int var3) {
      this.cLM = var1;
      this.cLL = var2;
      this.cLK = var3;
   }

   @Override
   public void a(ba var1) {
      this.P.bky.Fk().c(var1);
   }

   @Override
   public boolean c(int var1, String var2) {
      return var1 <= 0;
   }

   @Override
   public net.minecraft.util.b yY() {
      return new net.minecraft.util.b(this.gW + 0.5, this.gX + 0.5, this.gY + 0.5);
   }

   @Override
   public void a(String var1, float var2, float var3) {
      this.bes.a(this.gW, this.gX, this.gY, var1, var2, var3, false);
   }

   @Override
   public boolean Ek() {
      return true;
   }

   public boolean El() {
      return this.cva != null && this.cva instanceof net.minecraft.entity.passive.f && ((net.minecraft.entity.passive.f)this.cva).abe();
   }

   public float Em() {
      return this.bnY;
   }

   @Override
   public void a(ag var1) {
      this.P.a(new net.minecraft.client.gui.inventory.o(var1));
   }

   @Override
   public void a(net.minecraft.command.server.e var1) {
      this.P.a(new net.minecraft.client.gui.h(var1));
   }

   @Override
   protected boolean l(Vec3 var1) {
      float var2 = this.pn * (float) (Math.PI / 180.0);
      double var3 = (double)bt.bx(var2);
      double var5 = (double)bt.bB(var2);
      double var7 = (double)this.cyo * var5 - (double)this.cyp * var3;
      double var9 = (double)this.cyp * var5 + (double)this.cyo * var3;
      double var11 = var7 * var7 + var9 * var9;
      double var13 = var1.dDW * var1.dDW + var1.dDY * var1.dDY;
      return !(var11 < 1.0E-5F) && !(var13 < 1.0E-5F) ? Math.acos((var7 * var1.dDW + var9 * var1.dDY) / Math.sqrt(var11 * var13)) < 0.13962634F : false;
   }

   @Override
   public void G(ItemStack var1) {
      Item var2 = var1.bP();
      if (var2 == Items.cVg) {
         this.P.a(new bs(this, var1, true));
      }
   }

   @Override
   public void a(ab var1) {
      String var2 = var1 instanceof net.minecraft.world.m ? ((net.minecraft.world.m)var1).yK() : "minecraft:container";
      if ("minecraft:chest".equals(var2)) {
         this.P.a(new net.minecraft.client.gui.inventory.h(this.cLn, var1));
      } else if ("minecraft:hopper".equals(var2)) {
         this.P.a(new y(this.cLn, var1));
      } else if ("minecraft:furnace".equals(var2)) {
         this.P.a(new net.minecraft.client.gui.inventory.p(this.cLn, var1));
      } else if ("minecraft:brewing_stand".equals(var2)) {
         this.P.a(new net.minecraft.client.gui.inventory.g(this.cLn, var1));
      } else if ("minecraft:beacon".equals(var2)) {
         this.P.a(new net.minecraft.client.gui.inventory.b(this.cLn, var1));
      } else if (!"minecraft:dispenser".equals(var2) && !"minecraft:dropper".equals(var2)) {
         this.P.a(new net.minecraft.client.gui.inventory.h(this.cLn, var1));
      } else {
         this.P.a(new net.minecraft.client.gui.inventory.n(this.cLn, var1));
      }
   }

   @Override
   public void a(net.minecraft.entity.passive.f var1, ab var2) {
      this.P.a(new r(this.cLn, var2, var1));
   }

   @Override
   public void a(net.minecraft.world.m var1) {
      String var2 = var1.yK();
      if ("minecraft:crafting_table".equals(var2)) {
         this.P.a(new net.minecraft.client.gui.inventory.m(this.cLn, this.bes));
      } else if ("minecraft:enchanting_table".equals(var2)) {
         this.P.a(new s(this.cLn, this.bes, var1));
      } else if ("minecraft:anvil".equals(var2)) {
         this.P.a(new bl(this.cLn, this.bes));
      }
   }

   @Override
   public void a(ae var1) {
      this.P.a(new net.minecraft.client.gui.ao(this.cLn, var1, this.bes));
   }

   @Override
   public void F(Entity var1) {
      this.P.bkl.a(var1, as.dAv);
   }

   @Override
   public void G(Entity var1) {
      this.P.bkl.a(var1, as.dAw);
   }

   @Override
   public boolean isSneaking() {
      boolean var1 = this.bnP != null && this.bnP.jr;
      return var1 && !this.cLA;
   }

   @Override
   public void En() {
      super.En();
      if (this.Eo()) {
         this.cyo = this.bnP.dCI;
         this.cyp = this.bnP.cyp;
         this.cyn = this.bnP.gD;
         this.bnV = this.bnS;
         this.bnW = this.bnT;
         this.bnT = (float)((double)this.bnT + (double)(this.po - this.bnT) * 0.5);
         this.bnS = (float)((double)this.bnS + (double)(this.pn - this.bnS) * 0.5);
      }
   }

   protected boolean Eo() {
      return this.P.Co() == this;
   }

   @Override
   public void DZ() {
      if (this.bnR > 0) {
         this.bnR--;
         if (this.bnR == 0) {
            this.setSprinting(false);
         }
      }

      if (this.bnQ > 0) {
         this.bnQ--;
      }

      this.boa = this.bnZ;
      if (this.cwi) {
         if (this.P.bkp != null && !this.P.bkp.doesGuiPauseGame()) {
            this.P.a(null);
         }

         if (this.bnZ == 0.0F) {
            this.P.Cj().a(PositionedSoundRecord.a(new ResourceLocation("portal.trigger"), this.tc.nextFloat() * 0.4F + 0.8F));
         }

         this.bnZ += 0.0125F;
         if (this.bnZ >= 1.0F) {
            this.bnZ = 1.0F;
         }

         this.cwi = false;
      } else if (this.a(net.minecraft.potion.a.djU) && this.b(net.minecraft.potion.a.djU).getDuration() > 60) {
         this.bnZ += 0.006666667F;
         if (this.bnZ > 1.0F) {
            this.bnZ = 1.0F;
         }
      } else {
         if (this.bnZ > 0.0F) {
            this.bnZ -= 0.05F;
         }

         if (this.bnZ < 0.0F) {
            this.bnZ = 0.0F;
         }
      }

      if (this.cwh > 0) {
         this.cwh--;
      }

      boolean var1 = this.bnP.gD;
      boolean var2 = this.bnP.jr;
      float var3 = 0.8F;
      boolean var4 = this.bnP.cyp >= 0.8F;
      this.bnP.auh();
      Event_en var5 = new Event_en(0.2F, 0.2F, this.isUsingItem());
      hackclient.rise.a.a.e().d(var5);
      if (!var5.isCancelled() && var5.dc() && !this.isRiding()) {
         this.bnP.dCI = this.bnP.dCI * var5.getStrafeMultiplier();
         this.bnP.cyp = this.bnP.cyp * var5.getForwardMultiplier();
         this.bnQ = 0;
      }

      this.z(this.gW - (double)this.width * 0.35, this.Ve().dwY + 0.5, this.gY + (double)this.width * 0.35);
      this.z(this.gW - (double)this.width * 0.35, this.Ve().dwY + 0.5, this.gY - (double)this.width * 0.35);
      this.z(this.gW + (double)this.width * 0.35, this.Ve().dwY + 0.5, this.gY - (double)this.width * 0.35);
      this.z(this.gW + (double)this.width * 0.35, this.Ve().dwY + 0.5, this.gY + (double)this.width * 0.35);
      boolean var6 = (float)this.acK().getFoodLevel() > 6.0F || this.cLJ.cNb;
      if (this.aO && !var2 && !var4 && (this.bob || this.bnP.cyp >= 0.8F) && !this.isSprinting() && var6 && !var5.dc() && !this.a(net.minecraft.potion.a.dka)) {
         if (this.bnQ <= 0 && !this.P.aLB.ckQ.RQ()) {
            this.bnQ = 7;
         } else {
            this.setSprinting(true);
         }
      }

      if (!this.isSprinting()
         && (this.bob || this.bnP.cyp >= 0.8F)
         && var6
         && (!var5.dc() || var5.isCancelled())
         && !this.a(net.minecraft.potion.a.dka)
         && this.P.aLB.ckQ.RQ()) {
         this.setSprinting(true);
      }

      if (this.isSprinting()
         && !this.bob
         && (
            this.bnP.cyp < 0.8F
               || this.cvm && (ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_14) || !this.cuZ)
               || !var6
               || this.isInWater()
         )) {
         this.setSprinting(false);
      }

      if (this.cLJ.cNb) {
         if (this.P.bjS.Il()) {
            if (!this.cLJ.cNa) {
               this.cLJ.cNa = true;
               this.Ee();
            }
         } else if (!var1 && this.bnP.gD) {
            if (this.cLs == 0) {
               this.cLs = 7;
            } else {
               this.cLJ.cNa = !this.cLJ.cNa;
               this.Ee();
               this.cLs = 0;
            }
         }
      }

      if (this.cLJ.cNa && this.Eo()) {
         if (this.bnP.jr) {
            this.ug = this.ug - (double)(this.cLJ.getFlySpeed() * 3.0F);
         }

         if (this.bnP.gD) {
            this.ug = this.ug + (double)(this.cLJ.getFlySpeed() * 3.0F);
         }
      }

      if (this.El()) {
         if (this.bnX < 0) {
            this.bnX++;
            if (this.bnX == 0) {
               this.bnY = 0.0F;
            }
         }

         if (var1 && !this.bnP.gD) {
            this.bnX = -10;
            this.Eg();
         } else if (!var1 && this.bnP.gD) {
            this.bnX = 0;
            this.bnY = 0.0F;
         } else if (var1) {
            this.bnX++;
            if (this.bnX < 10) {
               this.bnY = (float)this.bnX * 0.1F;
            } else {
               this.bnY = 0.8F + 2.0F / (float)(this.bnX - 9) * 0.1F;
            }
         }
      } else {
         this.bnY = 0.0F;
      }

      hackclient.rise.a.a.e().d(new Event_eo());
      super.DZ();
      if (this.aO && this.cLJ.cNa && !this.P.bjS.Il()) {
         this.cLJ.cNa = false;
         this.Ee();
      }
   }

   public Vector2f Ep() {
      return new Vector2f(this.bnH, this.bnI);
   }

   @Override
   public void A(double var1, double var3, double var5) {
      Event_fa var7 = new Event_fa(var1, var3, var5);
      if (this == net.minecraft.client.d.BL().bki) {
         hackclient.rise.a.a.e().d(var7);
         if (var7.isCancelled()) {
            return;
         }
      }

      super.A(var7.getPosX(), var7.getPosY(), var7.getPosZ());
   }

   public void B(double var1, double var3, double var5) {
      super.A(var1, var3, var5);
   }
}
