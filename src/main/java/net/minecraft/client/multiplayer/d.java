package net.minecraft.client.multiplayer;

import com.viaversion.viabackwards.protocol.v1_19_1to1_19.Protocol1_19_1To1_19;
import com.viaversion.viabackwards.protocol.v1_19_3to1_19_1.Protocol1_19_3To1_19_1;
import com.viaversion.viabackwards.protocol.v1_19_4to1_19_3.Protocol1_19_4To1_19_3;
import com.viaversion.viabackwards.protocol.v1_19to1_18_2.Protocol1_19To1_18_2;
import com.viaversion.viabackwards.protocol.v1_20to1_19_4.Protocol1_20To1_19_4;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocol.packet.PacketWrapperImpl;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.packet.ServerboundPackets1_19_3;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ServerboundPackets1_19_4;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.packet.ServerboundPackets1_19_1;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.vialoadingbase.netty.handler.VLBViaDecodeHandler;
import hackclient.rise.ChestStealerModule;
import hackclient.rise.Event_ec;
import hackclient.rise.Event_eu;
import hackclient.rise.Event_ev;
import hackclient.rise.InventoryManagerModule;
import hackclient.rise.aeh;
import hackclient.rise.bu;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.inventory.p;
import net.minecraft.client.gui.inventory.q;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.item.cp;
import net.minecraft.network.play.client.r;
import net.minecraft.network.play.client.t;
import net.minecraft.network.play.client.u;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ce;
import net.minecraft.util.cf;
import net.minecraft.world.World;
import net.minecraft.world.ao;

public class d implements aeh {
   private final net.minecraft.client.d bGQ;
   private final net.minecraft.client.network.h bGR;
   private net.minecraft.util.b bGS = new net.minecraft.util.b(-1, -1, -1);
   private ItemStack bGT;
   private int bGU;
   public float bGV;
   private float bGW;
   public int bGX;
   public boolean bGY;
   private ao bGZ = ao.dHN;
   public int bHa;
   public int bHb;

   public d(net.minecraft.client.d var1, net.minecraft.client.network.h var2) {
      this.bGQ = var1;
      this.bGR = var2;
   }

   public static void a(net.minecraft.client.d var0, d var1, net.minecraft.util.b var2, net.minecraft.util.ao var3) {
      if (!var0.bkd.a(var0.bki, var2, var3)) {
         var1.d(var2, var3);
      }
   }

   public void j(EntityPlayer var1) {
      this.bGZ.a(var1.cLJ);
   }

   public int Ia() {
      return ++this.bGU;
   }

   public boolean DL() {
      return this.bGZ == ao.dHQ;
   }

   public void a(ao var1) {
      this.bGZ = var1;
      this.bGZ.a(this.bGQ.bki.cLJ);
   }

   public void k(EntityPlayer var1) {
      var1.pn = -180.0F;
   }

   public boolean Ib() {
      return this.bGZ.axs();
   }

   public boolean d(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      Event_eu var3 = new Event_eu(var1);
      hackclient.rise.a.a.e().d(var3);
      if (var3.isCancelled()) {
         return false;
      } else {
         if (this.bGZ.axr()) {
            if (this.bGZ == ao.dHQ) {
               return false;
            }

            if (!this.bGQ.bki.acM()) {
               Block var4 = this.bGQ.bkd.L(var1).dg();
               bu var10000 = this.d(bu.class);
               ItemStack var5 = bu.bO();
               if (var5 == null) {
                  return false;
               }

               if (!var5.K(var4)) {
                  return false;
               }
            }
         }

         if (this.bGZ.amT() && this.bGQ.bki.VW() != null && this.bGQ.bki.VW().bP() instanceof cp) {
            return false;
         } else {
            j var9 = this.bGQ.bkd;
            IBlockState var10 = var9.L(var1);
            Block var6 = var10.dg();
            if (var6.xO() == Material.bhM) {
               return false;
            } else {
               var9.e(2001, var1, Block.a(var10));
               boolean var7 = var9.aL(var1);
               if (var7) {
                  var6.b(var9, var1, var10);
               }

               this.bGS = new net.minecraft.util.b(this.bGS.xf(), -1, this.bGS.xj());
               if (!this.bGZ.amT()) {
                  ItemStack var12;
                  if (this.bGQ.bki.cLn.cMW) {
                     bu var11 = this.d(bu.class);
                     var12 = bu.bO();
                  } else {
                     var12 = this.bGQ.bki.VW();
                  }

                  ItemStack var8 = var12;
                  if (var8 != null) {
                     var8.a(var9, var6, var1, this.bGQ.bki);
                     if (var8.dap == 0) {
                        this.bGQ.bki.acB();
                     }
                  }
               }

               return var7;
            }
         }
      }
   }

   public boolean e(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      if (this.bGZ.axr()) {
         if (this.bGZ == ao.dHQ) {
            return false;
         }

         if (!this.bGQ.bki.acM()) {
            Block var3 = this.bGQ.bkd.L(var1).dg();
            ItemStack var12;
            if (this.bGQ.bki.cLn.cMW) {
               bu var10000 = this.d(bu.class);
               var12 = bu.bO();
            } else {
               var12 = this.bGQ.bki.VW();
            }

            ItemStack var4 = var12;
            if (var4 == null) {
               return false;
            }

            if (!var4.K(var3)) {
               return false;
            }
         }
      }

      if (!this.bGQ.bkd.Th().bm(var1)) {
         return false;
      } else {
         if (this.bGZ.amT()) {
            if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
               UserConnection var6 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
               PacketWrapper var9 = PacketWrapper.create(ServerboundPackets1_19.PLAYER_ACTION, var6);
               var9.write(Types.VAR_INT, net.minecraft.network.play.client.j.dep.ordinal());
               var9.write(Types.BLOCK_POSITION1_14, new BlockPosition(var1.xf(), var1.xg(), var1.xj()));
               var9.write(Types.BYTE, (byte)var2.PK());
               var9.write(Types.VAR_INT, this.Ia());
               var9.sendToServer(Protocol1_19To1_18_2.class);
            } else {
               this.bGR.u(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, var1, var2));
            }

            a(this.bGQ, this, var1, var2);
            this.bGX = 5;
         } else if (!this.bGY || !this.I(var1)) {
            if (this.bGY) {
               this.bGR.u(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.deq, this.bGS, var2));
            }

            if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
               UserConnection var7 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
               PacketWrapper var10 = PacketWrapper.create(ServerboundPackets1_19.PLAYER_ACTION, var7);
               var10.write(Types.VAR_INT, net.minecraft.network.play.client.j.dep.ordinal());
               var10.write(Types.BLOCK_POSITION1_14, new BlockPosition(var1.xf(), var1.xg(), var1.xj()));
               var10.write(Types.BYTE, (byte)var2.PK());
               var10.write(Types.VAR_INT, this.Ia());
               var10.sendToServer(Protocol1_19To1_18_2.class);
            } else {
               this.bGR.u(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, var1, var2));
            }

            Block var8 = this.bGQ.bkd.L(var1).dg();
            boolean var11 = var8.xO() != Material.bhM;
            if (var11 && this.bGV == 0.0F) {
               var8.a(this.bGQ.bkd, var1, (EntityPlayer)this.bGQ.bki);
            }

            if (this.bGQ.bkA != null && this.bGQ.bkA.dCK.equals(cf.dCO) && this.bGQ.bkA.dh().equals(var1)) {
               Event_ev var5 = new Event_ev(this.bGQ.bki, this.bGQ.bki.bes, var1);
               hackclient.rise.a.a.e().d(var5);
            }

            if (var11 && var8.a(this.bGQ.bki, this.bGQ.bki.bes, var1) >= 1.0F) {
               this.d(var1, var2);
            } else {
               this.bGY = true;
               this.bGS = var1;
               ItemStack var13;
               if (this.bGQ.bki.cLn.cMW) {
                  bu var10001 = this.d(bu.class);
                  var13 = bu.bO();
               } else {
                  var13 = this.bGQ.bki.VW();
               }

               this.bGT = var13;
               this.bGV = 0.0F;
               this.bGW = 0.0F;
               this.bGQ.bkd.b(this.bGQ.bki.getEntityId(), this.bGS, (int)(this.bGV * 10.0F) - 1);
            }
         }

         return true;
      }
   }

   public void Ic() {
      if (this.bGY) {
         this.bGR.u(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.deq, this.bGS, net.minecraft.util.ao.dzG));
         this.bGY = false;
         this.bGV = 0.0F;
         this.bGQ.bkd.b(this.bGQ.bki.getEntityId(), this.bGS, -1);
      }
   }

   public boolean f(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      this.If();
      if (this.bGX > 0) {
         this.bGX--;
         return true;
      } else if (this.bGZ.amT() && this.bGQ.bkd.Th().bm(var1)) {
         this.bGX = 5;
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
            UserConnection var6 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var7 = PacketWrapper.create(ServerboundPackets1_19.PLAYER_ACTION, var6);
            var7.write(Types.VAR_INT, net.minecraft.network.play.client.j.dep.ordinal());
            var7.write(Types.BLOCK_POSITION1_14, new BlockPosition(var1.xf(), var1.xg(), var1.xj()));
            var7.write(Types.BYTE, (byte)var2.PK());
            var7.write(Types.VAR_INT, this.Ia());
            var7.sendToServer(Protocol1_19To1_18_2.class);
         } else {
            this.bGR.u(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, var1, var2));
         }

         a(this.bGQ, this, var1, var2);
         return true;
      } else if (this.I(var1)) {
         Block var3 = this.bGQ.bkd.L(var1).dg();
         if (var3.xO() == Material.bhM) {
            this.bGY = false;
            return false;
         } else {
            this.bGV = this.bGV + var3.a(this.bGQ.bki, this.bGQ.bki.bes, var1);
            if (this.bGW % 4.0F == 0.0F) {
               this.bGQ
                  .Cj()
                  .a(
                     new PositionedSoundRecord(
                        new ResourceLocation(var3.aVZ.yE()),
                        (var3.aVZ.getVolume() + 1.0F) / 8.0F,
                        var3.aVZ.yG() * 0.5F,
                        (float)var1.xf() + 0.5F,
                        (float)var1.xg() + 0.5F,
                        (float)var1.xj() + 0.5F
                     )
                  );
            }

            this.bGW++;
            if (this.bGV >= 1.0F) {
               this.bGY = false;
               if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
                  UserConnection var4 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
                  PacketWrapper var5 = PacketWrapper.create(ServerboundPackets1_19.PLAYER_ACTION, var4);
                  var5.write(Types.VAR_INT, net.minecraft.network.play.client.j.der.ordinal());
                  var5.write(Types.BLOCK_POSITION1_14, new BlockPosition(var1.xf(), var1.xg(), var1.xj()));
                  var5.write(Types.BYTE, (byte)var2.PK());
                  var5.write(Types.VAR_INT, this.Ia());
                  var5.sendToServer(Protocol1_19To1_18_2.class);
               } else {
                  this.bGR.u(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.der, var1, var2));
               }

               this.d(var1, var2);
               this.bGV = 0.0F;
               this.bGW = 0.0F;
               this.bGX = 5;
            }

            this.bGQ.bkd.b(this.bGQ.bki.getEntityId(), this.bGS, (int)(this.bGV * 10.0F) - 1);
            return true;
         }
      } else {
         return this.e(var1, var2);
      }
   }

   public float Id() {
      return this.bGZ.amT() ? 5.0F : 4.5F;
   }

   public void Ie() {
      this.If();
      if (this.bGR.dt().afQ()) {
         this.bGR.dt().afM();
      } else {
         this.bGR.dt().afV();
      }
   }

   private boolean I(net.minecraft.util.b var1) {
      ItemStack var4;
      if (this.bGQ.bki.cLn.cMW) {
         bu var10000 = this.d(bu.class);
         var4 = bu.bO();
      } else {
         var4 = this.bGQ.bki.VW();
      }

      ItemStack var2 = var4;
      boolean var3 = this.bGT == null && var2 == null;
      if (this.bGT != null && var2 != null) {
         var3 = var2.bP() == this.bGT.bP() && ItemStack.c(var2, this.bGT) && (var2.aeP() || var2.yP() == this.bGT.yP());
      }

      return var1.equals(this.bGS) && var3;
   }

   public void If() {
      net.minecraft.entity.player.g var1 = this.bGQ.bki.cLn;
      int var2 = var1.cMU;
      Event_ec var3 = new Event_ec(var2);
      hackclient.rise.a.a.e().d(var3);
      var2 = var3.cX();
      if (var2 != this.bHa) {
         this.bHb = this.bHa;
         this.bHa = var2;
         this.bGR.u(new net.minecraft.network.play.client.l(this.bHa));
      }
   }

   public boolean a(net.minecraft.client.entity.c var1, j var2, ItemStack var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, Vec3 var6) {
      this.If();
      float var7 = (float)(var6.dDW - (double)var4.xf());
      float var8 = (float)(var6.dDX - (double)var4.xg());
      float var9 = (float)(var6.dDY - (double)var4.xj());
      boolean var10 = false;
      if (!this.bGQ.bkd.Th().bm(var4)) {
         return false;
      } else {
         if (this.bGZ != ao.dHQ) {
            IBlockState var11 = var2.L(var4);
            if ((!var1.isSneaking() || var1.VW() == null) && var11.dg().a(var2, var4, var11, var1, var5, var7, var8, var9)) {
               var10 = true;
            }

            if (!var10 && var3 != null && var3.bP() instanceof af) {
               af var12 = (af)var3.bP();
               if (!var12.a(var2, var4, var5, var1, var3)) {
                  return false;
               }

               var3.dar = 0;
               var3.daq--;
            }
         }

         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
            UserConnection var14 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var16 = PacketWrapper.create(ServerboundPackets1_19.USE_ITEM_ON, var14);
            var16.write(Types.VAR_INT, 0);
            var16.write(Types.BLOCK_POSITION1_14, new BlockPosition(var4.xf(), var4.xg(), var4.xj()));
            var16.write(Types.VAR_INT, var5.ordinal());
            var16.write(Types.FLOAT, var7);
            var16.write(Types.FLOAT, var8);
            var16.write(Types.FLOAT, var9);
            var16.write(Types.BOOLEAN, false);
            var16.write(Types.VAR_INT, this.Ia());
            var16.sendToServer(Protocol1_19To1_18_2.class);
         } else {
            this.bGR.u(new net.minecraft.network.play.client.k(var4, var5.PK(), var1.cLn.adq(), var7, var8, var9));
         }

         if (var10 || this.bGZ == ao.dHQ) {
            return true;
         } else if (var3 == null) {
            return false;
         } else if (this.bGZ.amT()) {
            int var15 = var3.yP();
            int var17 = var3.dap;
            boolean var13 = var3.a(var1, var2, var4, var5, var7, var8, var9);
            var3.gf(var15);
            var3.dap = var17;
            return var13;
         } else {
            return var3.a(var1, var2, var4, var5, var7, var8, var9);
         }
      }
   }

   public float Ig() {
      return this.bGV;
   }

   public void ae(float var1) {
      this.bGV = var1;
   }

   public boolean a(EntityPlayer var1, World var2, ItemStack var3) {
      if (this.bGZ == ao.dHQ) {
         return false;
      } else {
         this.If();
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
            UserConnection var4 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var5 = PacketWrapper.create(ServerboundPackets1_19.USE_ITEM, var4);
            var5.write(Types.VAR_INT, 0);
            var5.write(Types.VAR_INT, this.Ia());
            var5.sendToServer(Protocol1_19To1_18_2.class);
         } else {
            this.bGR.u(new net.minecraft.network.play.client.k(var1.cLn.adq()));
         }

         int var6 = var3.dap;
         ItemStack var7 = var3.a(var2, var1);
         if (var7 != var3 || var7 != null && var7.dap != var6) {
            ItemStack[] var10000 = var1.cLn.cMS;
            bu var10001 = this.d(bu.class);
            var10000[bu.bQ()] = var7;
            if (var7.dap == 0) {
               var10000 = var1.cLn.cMS;
               var10001 = this.d(bu.class);
               var10000[bu.bQ()] = null;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public net.minecraft.client.entity.c a(World var1, net.minecraft.stats.m var2) {
      return new net.minecraft.client.entity.c(this.bGQ, var1, this.bGR, var2);
   }

   public void a(EntityPlayer var1, Entity var2) {
      this.If();
      this.bGR.u(new net.minecraft.network.play.client.c(var2, net.minecraft.network.play.client.d.dek));
      if (this.bGZ != ao.dHQ) {
         var1.as(var2);
      }
   }

   public boolean b(EntityPlayer var1, Entity var2) {
      this.If();
      this.bGR.u(new net.minecraft.network.play.client.c(var2, net.minecraft.network.play.client.d.dej));
      return this.bGZ != ao.dHQ && var1.ar(var2);
   }

   public boolean a(EntityPlayer var1, Entity var2, ce var3) {
      this.If();
      Vec3 var4 = new Vec3(var3.dei.dDW - var2.gW, var3.dei.dDX - var2.gX, var3.dei.dDY - var2.gY);
      this.bGR.u(new net.minecraft.network.play.client.c(var2, var4));
      return this.bGZ != ao.dHQ && var2.a(var1, var4);
   }

   public ItemStack a(int var1, int var2, int var3, int var4, EntityPlayer var5) {
      short var6 = var5.cLq.b(var5.cLn);
      ItemStack var7 = var5.cLq.a(var2, var3, var4, var5);
      ItemStack var8;
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_12)) {
         var8 = this.bGQ.bki.cLn.bO();
      } else {
         var8 = var7;
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)
         && ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_20_2)
            & (
               !this.e(InventoryManagerModule.class).kp()
                  || this.e(InventoryManagerModule.class).kH()
                  || this.e(ChestStealerModule.class).lf() > 0
                  || var4 < 5 && var4 > 0
                  || !(this.bGQ.bkp instanceof net.minecraft.client.gui.inventory.m)
                     && !(this.bGQ.bkp instanceof q)
                     && !(this.bGQ.bkp instanceof net.minecraft.client.gui.inventory.h)
                     && !(this.bGQ.bkp instanceof p)
            )) {
         UserConnection var9 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         ProtocolInfo var10 = var9.getProtocolInfo();
         Class<Protocol1_20To1_19_4> var11 = null;
         ProtocolVersion var12 = ViaLoadingBase.getInstance().getTargetVersion();
         PacketWrapperImpl var13 = null;
         if (var12 == ProtocolVersion.v1_20) {
            var13 = (PacketWrapperImpl)PacketWrapper.create(ServerboundPackets1_19_4.CONTAINER_CLICK, var9);
            var11 = Protocol1_20To1_19_4.class;
         } else if (var12 == ProtocolVersion.v1_19_4) {
            var13 = (PacketWrapperImpl)PacketWrapper.create(ServerboundPackets1_19_4.CONTAINER_CLICK, var9);
            var11 = Protocol1_19_4To1_19_3.class;
         } else if (var12 == ProtocolVersion.v1_19_3) {
            var13 = (PacketWrapperImpl)PacketWrapper.create(ServerboundPackets1_19_3.CONTAINER_CLICK, var9);
            var11 = Protocol1_19_3To1_19_1.class;
         } else if (var12 == ProtocolVersion.v1_19_1) {
            var13 = (PacketWrapperImpl)PacketWrapper.create(ServerboundPackets1_19_1.CONTAINER_CLICK, var9);
            var11 = Protocol1_19_1To1_19.class;
         } else if (var12 == ProtocolVersion.v1_19) {
            var13 = (PacketWrapperImpl)PacketWrapper.create(ServerboundPackets1_19.CONTAINER_CLICK, var9);
            var11 = Protocol1_19To1_18_2.class;
         }

         int var14 = VLBViaDecodeHandler.stateId;

         assert var13 != null;

         var13.write(Types.BYTE, (byte)var1);
         var13.write(Types.VAR_INT, var14);
         var13.write(Types.SHORT, (short)var2);
         var13.write(Types.BYTE, (byte)var3);
         var13.write(Types.VAR_INT, var4);
         var13.write(Types.VAR_INT, 0);
         var13.write(Types.BYTE, (byte)0);
         if (var10.getPipeline().contains(var11)) {
            var13.sendToServer(var11);
         }
      } else {
         this.bGR.u(new r(var1, var2, var3, var4, var8, var6));
      }

      return var7;
   }

   public void K(int var1, int var2) {
      this.bGR.u(new u(var1, var2));
   }

   public void a(ItemStack var1, int var2) {
      if (this.bGZ.amT()) {
         this.bGR.u(new t(var2, var1));
      }
   }

   public void K(ItemStack var1) {
      if (this.bGZ.amT() && var1 != null) {
         this.bGR.u(new t(-1, var1));
      }
   }

   public void l(EntityPlayer var1) {
      this.If();
      this.bGR.u(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.deu, net.minecraft.util.b.dxd, net.minecraft.util.ao.dzG));
      var1.acu();
   }

   public boolean Ih() {
      return this.bGZ.axs();
   }

   public boolean Ii() {
      return !this.bGZ.amT();
   }

   public boolean Ij() {
      return this.bGZ.amT();
   }

   public boolean Ik() {
      return this.bGZ.amT();
   }

   public boolean El() {
      return this.bGQ.bki.isRiding() && this.bGQ.bki.cva instanceof net.minecraft.entity.passive.f;
   }

   public boolean Il() {
      return this.bGZ == ao.dHQ;
   }

   public ao Im() {
      return this.bGZ;
   }

   public boolean In() {
      return this.bGY;
   }
}
