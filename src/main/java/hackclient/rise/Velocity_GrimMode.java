package hackclient.rise;

import com.viaversion.viabackwards.protocol.v1_19to1_18_2.Protocol1_19To1_18_2;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.ad;
import net.minecraft.network.play.server.t;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.z;

public final class Velocity_GrimMode extends aks<VelocityModule> {
   private final BooleanValue tN = new BooleanValue("Smart Combat (for High Ping)", this, false);
   private final BooleanValue tO = new BooleanValue("Rotate", this, true);
   private int tP;
   private final Set<net.minecraft.util.b> tQ = new HashSet<>();
   private boolean tR = false;
   public static boolean dk;
   public static boolean dj = false;
   public static boolean tv;
   public static boolean tS = false;
   public static float jq;
   public static float jp;
   private int tT;
   public static int tU;
   private final ArrayList<Packet<?>> tV = new ArrayList<>();
   private double tW;
   private final double tX = 0.03;
   private final double tY = 0.053299998353843775;
   private final double tZ = 1.0;
   private int ua;
   private boolean ub;
   private Vector3d uc;
   private boolean gD;
   private float ud;
   private boolean ue;
   private double uf;
   private double ug;
   private double uh;
   private int ui;
   @EventLink
   public final dk<Event_fi> uj = var1x -> {
      SpeedModule var2x = this.e(SpeedModule.class);
      boolean var3 = var2x.isEnabled() && var2x.hn().xq() instanceof Speed_GrimMode && ((Speed_GrimMode)var2x.hn().xq()).Sb.xq();
      if (!tv && aHu.bki.abP >= 7 && !aHu.bki.cvu && !var3) {
         if (var1x.ds() instanceof t var4 && var4.getEntityID() == aHu.bki.getEntityId()) {
            if (!aHu.bki.aO) {
               this.tV.add(var4);
               dj = true;
            } else {
               this.tR = true;
            }

            var1x.cF();
         }

         if (var1x.ds() instanceof net.minecraft.network.play.server.bc var6 && dj) {
            this.tV.add(var6);
            var1x.cF();
         }

         if (var1x.ds() instanceof z var7 && dj) {
            this.tV.add(var7);
            var1x.cF();
         }

         if (var1x.ds() instanceof v var8 && dj) {
            this.tV.add(var8);
            var1x.cF();
         }

         if (var1x.ds() instanceof ad var9 && dj) {
            this.tV.add(var9);
            var1x.cF();
         }

         if (var1x.ds() instanceof net.minecraft.network.play.server.i var10 && dj) {
            this.tV.add(var10);
            var1x.cF();
         }

         if (var1x.ds() instanceof net.minecraft.network.play.server.an var11) {
            net.minecraft.util.b var18 = var11.ahW();
            if (this.tQ.remove(var18) && this.tQ.isEmpty()) {
               this.tR = false;
               this.ui = 0;
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fa> uk = var1x -> {
      SpeedModule var2x = this.e(SpeedModule.class);
      boolean var3 = var2x.isEnabled() && var2x.hn().xq() instanceof Speed_GrimMode && ((Speed_GrimMode)var2x.hn().xq()).Sb.xq();
      if ((aHu.bki.abP < 7 || aHu.bki.cvu || var3) && aHu.bki.aO) {
         if (!this.tV.isEmpty() || this.tR || dj) {
            tv = true;
            this.ui = 0;
            this.tR = false;
            this.tQ.clear();
            dj = false;
            this.ue = false;
            this.tV.forEach(ahu::q);
            this.tV.clear();
            tv = false;
         }
      } else {
         if (this.tR) {
            var1x.cF();
         }

         if (aHu.bki.tT > 25 && dj) {
            dj = false;
            tv = true;
            this.tV.forEach(ahu::q);
            this.tV.clear();
            tv = false;
         }
      }
   };
   @EventLink
   public final dk<Event_ep> ul = var1x -> {
      SpeedModule var2x = this.e(SpeedModule.class);
      if (var2x.isEnabled() && var2x.hn().xq() instanceof Speed_GrimMode && ((Speed_GrimMode)var2x.hn().xq()).Sb.xq()) {
         boolean var3 = true;
      } else {
         boolean var10000 = false;
      }

      if (aHu.bki.abP >= 7 && !aHu.bki.cvu) {
         if (aHu.bki.cuV > 3 && aHu.bki.aO && dj) {
            aHu.bki.jump();
         }

         if (this.tR) {
            if (!this.ue) {
               this.uf = aHu.bki.uf;
               this.ug = aHu.bki.ug;
               this.uh = aHu.bki.uh;
               this.ue = true;
            }
         } else if (this.ue) {
            aHu.bki.uf = this.uf;
            aHu.bki.ug = this.ug;
            aHu.bki.uh = this.uh;
            this.ue = false;
         }
      }
   };
   @EventLink
   public final dk<Event_ee> um = var1x -> {
      SpeedModule var2x = this.e(SpeedModule.class);
      boolean var3 = var2x.isEnabled() && var2x.hn().xq() instanceof Speed_GrimMode && ((Speed_GrimMode)var2x.hn().xq()).Sb.xq();
      if (aHu.bki.abP >= 7 && !aHu.bki.cvu && !var3) {
         if (aHu.bki.aO && dj) {
            this.tR = true;
            dj = false;
            tv = true;
            bm.dispatch();
            Vector2d var4 = new Vector2d(aHu.bki.uf, aHu.bki.uh);
            double var5 = aHu.bki.ug;
            this.tV.forEach(ahu::q);
            this.tV.clear();
            aHu.bki.uf = var4.getX();
            aHu.bki.uh = var4.getY();
            aHu.bki.ug = var5;
            tv = false;
         }
      }
   };
   @EventLink
   public final dk<Event_ff> un = var1x -> {
      SpeedModule var2x = this.e(SpeedModule.class);
      boolean var3 = var2x.isEnabled() && var2x.hn().xq() instanceof Speed_GrimMode && ((Speed_GrimMode)var2x.hn().xq()).Sb.xq();
      if (this.tR && !var3) {
         net.minecraft.util.b var4 = new net.minecraft.util.b(aHu.bki);
         if (this.tO.xq()) {
            tS = true;
            if (!this.tN.xq()) {
               bs.d(false);
               bs.a(new Vector2f(aHu.bki.pn, (float)(90.0 - Math.random() * 0.1)), 10.0, cb.gH);
            }
         } else {
            tS = false;
         }

         net.minecraft.util.ao var5 = net.minecraft.util.ao.dzH;
         float var6 = (float)(aHu.bki.gW - (double)var4.xf());
         float var7 = 1.0F;
         float var8 = (float)(aHu.bki.gY - (double)var4.xj());
         net.minecraft.util.b var9 = var4.arK();
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
            UserConnection var10 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var11 = PacketWrapper.create(ServerboundPackets1_19.USE_ITEM_ON, var10);
            var11.write(Types.VAR_INT, 0);
            var11.write(Types.BLOCK_POSITION1_14, new BlockPosition(var9.xf(), var9.xg(), var9.xj()));
            var11.write(Types.VAR_INT, var5.ordinal());
            var11.write(Types.FLOAT, var6);
            var11.write(Types.FLOAT, var7);
            var11.write(Types.FLOAT, var8);
            var11.write(Types.BOOLEAN, false);
            var11.write(Types.VAR_INT, aHu.bjS.Ia());
            var11.sendToServer(Protocol1_19To1_18_2.class);
         } else {
            aHu.bki.bnB.u(new net.minecraft.network.play.client.k(var9, var5.PK(), aHu.bki.VW(), var6, var7, var8));
         }

         this.tQ.add(var9);
      } else {
         tS = false;
      }
   };

   public Velocity_GrimMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      dk = false;
      tS = false;
      this.tV.forEach(ahu::q);
      this.tV.clear();
      dj = false;
   }

   @Override
   public void onEnable() {
      dk = false;
      tS = false;
      this.tV.forEach(ahu::q);
      this.tV.clear();
      dj = false;
      this.tR = false;
      this.tQ.clear();
   }
}
