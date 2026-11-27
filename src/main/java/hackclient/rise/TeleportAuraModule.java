package hackclient.rise;

import com.viaversion.viabackwards.protocol.v1_21_2to1_21.Protocol1_21_2To1_21;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPackets1_21_2;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.awt.Color;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ac;

@gm(
   aliases = {"module.combat.teleportaura.name", "Infinite Aura", "Infinite", "TP Aura"},
   description = "module.combat.teleportaura.description",
   category = Category.COMBAT
)
public final class TeleportAuraModule extends gj {
   private final BooleanModeValue qk = new BooleanModeValue("Mode", this).add(new SubMode("Single")).add(new SubMode("Multiple")).cr("Single");
   private final NumberValue ql = new NumberValue("Range", this, 32, 3, 100, 0.1);
   private final BoundsNumberValue qm = new BoundsNumberValue("CPS", this, 10, 15, 1, 20, 1);
   private final BooleanValue qn = new BooleanValue("1.9 Cooldown", this, false);
   private final BooleanValue qo = new BooleanValue("Render", this, true);
   private final rip.vantage.commons.util.time.a qp = new rip.vantage.commons.util.time.a();
   private KillAuraModule gj;
   private List<aim> qq;
   public EntityLivingBase jF;
   private long nV;
   @EventLink
   public final dk<Event_ek> qr = var1 -> {
      if (this.gj == null) {
         this.gj = this.e(KillAuraModule.class);
      }

      List var2 = bv.a(this.ql.xq().doubleValue(), this.gj.nB.xq(), this.gj.nC.xq(), this.gj.nD.xq(), this.gj.nE.xq(), this.gj.nF.xq());
      if (var2.isEmpty()) {
         this.jF = null;
      } else {
         var2.sort(Comparator.comparingDouble(var0 -> (double)aHu.bki.T((Entity)var0)));
         this.jF = (EntityLivingBase)var2.get(0);
         if (this.jF != null && !aHu.bki.cvw) {
            this.d(var2);
         }
      }
   };
   @EventLink
   public final dk<Event_fu> qs = var1 -> {
      if (this.qo.xq() && this.qq != null && this.jF != null) {
         aim var2 = null;

         for (aim var4 : this.qq) {
            if (var2 != null) {
               RenderUtil.a(var2.getX(), var2.getY() + 0.01, var2.getZ(), var4.getX(), var4.getY() + 0.01, var4.getZ(), Color.WHITE, 1.0F);
            }

            var2 = var4;
         }
      }
   };

   @Override
   public void onDisable() {
      this.jF = null;
   }

   private void d(List<EntityLivingBase> var1) {
      boolean var2;
      if (this.qn.xq()) {
         double var3 = 4.0;
         if (aHu.bki.VW() != null) {
            Item var5 = aHu.bki.VW().bP();
            if (var5 instanceof net.minecraft.item.cp) {
               var3 = 1.6;
            } else if (var5 instanceof net.minecraft.item.cn) {
               var3 = 1.0;
            } else if (var5 instanceof net.minecraft.item.bw) {
               var3 = 1.2;
            } else if (var5 instanceof ac) {
               switch (hd.qt[((ac)var5).aeK().ordinal()]) {
                  case 1:
                  case 2:
                     var3 = 0.8;
                     break;
                  case 3:
                     var3 = 0.9;
                     break;
                  case 4:
                  default:
                     var3 = 1.0;
               }
            } else if (var5 instanceof net.minecraft.item.bj) {
               switch (hd.qt[((net.minecraft.item.bj)var5).aeK().ordinal()]) {
                  case 1:
                  case 5:
                     var3 = 1.0;
                     break;
                  case 2:
                     var3 = 2.0;
                     break;
                  case 3:
                     var3 = 3.0;
                     break;
                  case 4:
                  default:
                     var3 = 4.0;
               }
            }
         }

         double var9 = 1.0 / var3 * 20.0 - 1.0;
         var2 = this.qp.T((long)(var9 * 50.0));
      } else {
         var2 = this.qp.T(this.nV);
      }

      if (var2 && this.jF != null && !aHu.aLB.ckU.RQ() && !aHu.aLB.ckS.RQ()) {
         if (!this.qn.xq()) {
            long var7 = Math.round(ahr.l((double)this.qm.xq().intValue(), (double)this.qm.xC().intValue()));
            this.nV = 1000L / var7;
         }

         label65: {
            double var8 = this.ql.xq().doubleValue();
            String var10 = this.qk.xq().getName();
            byte var6 = -1;
            switch (var10.hashCode()) {
               case -1818398616:
                  if (!var10.equals("Single")) {
                     break label65;
                  }

                  boolean var11 = false;
                  break;
               case 718473776:
                  if (!var10.equals("Multiple")) {
                     break label65;
                  }

                  var6 = 1;
               default:
                  switch (var6) {
                     case 0:
                        break;
                     case 1:
                        var1.removeIf(var2x -> (double)aHu.bki.T((Entity)var2x) > var8);
                        if (!var1.isEmpty()) {
                           var1.forEach(this::e);
                        }
                     default:
                        break label65;
                  }
            }

            if ((double)aHu.bki.T((Entity)this.jF) <= var8) {
               this.e(this.jF);
            }
         }

         this.qp.aX();
      }
   }

   private void e(EntityLivingBase var1) {
      aHu.bjS.If();
      Event_er var2 = new Event_er(var1);
      a.a.e().d(var2);
      if (!var2.isCancelled()) {
         var1 = var2.dd();
         this.qq = aii.a(new aim(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY), new aim(var1.gW, var1.gX, var1.gY), true);
         if (this.qq != null) {
            for (aim var4 : this.qq) {
               ahu.n(new net.minecraft.network.play.client.f(var4.getX(), var4.getY(), var4.getZ(), true));
               if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_2)
                  && aHu.bki != null
                  && aHu.bkd != null
                  && Via.getManager().getConnectionManager() != null
                  && !Via.getManager().getConnectionManager().getConnections().isEmpty()) {
                  PacketWrapper var5 = PacketWrapper.create(
                     ServerboundPackets1_21_2.CLIENT_TICK_END, null, (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next()
                  );
                  var5.sendToServer(Protocol1_21_2To1_21.class);
               }
            }

            if (ViaLoadingBase.getInstance().getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
               a.a.e().d(new Event_dr());
               aHu.bki.swingItem();
            }

            ahu.n(new net.minecraft.network.play.client.c(var1, net.minecraft.network.play.client.d.dek));
            if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
               a.a.e().d(new Event_dr());
               aHu.bki.swingItem();
            }

            Collections.reverse(this.qq);

            for (aim var8 : this.qq) {
               ahu.n(new net.minecraft.network.play.client.f(var8.getX(), var8.getY(), var8.getZ(), true));
               if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_2)
                  && aHu.bki != null
                  && aHu.bkd != null
                  && Via.getManager().getConnectionManager() != null
                  && !Via.getManager().getConnectionManager().getConnections().isEmpty()) {
                  PacketWrapper var9 = PacketWrapper.create(
                     ServerboundPackets1_21_2.CLIENT_TICK_END, null, (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next()
                  );
                  var9.sendToServer(Protocol1_21_2To1_21.class);
               }
            }

            if (this.e(CriticalsModule.class).isEnabled()
               || aHu.bki.cvA > 0.0F
                  && !aHu.bki.aO
                  && !aHu.bki.isOnLadder()
                  && !aHu.bki.isInWater()
                  && !aHu.bki.a(net.minecraft.potion.a.dka)
                  && aHu.bki.cva == null) {
               aHu.bki.F(var1);
            }
         }
      }
   }
}
