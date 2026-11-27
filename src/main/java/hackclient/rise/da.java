package hackclient.rise;

import com.viaversion.viabackwards.protocol.v1_19to1_18_2.Protocol1_19To1_18_2;
import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.minecraft.item.StructuredItem;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocol.packet.PacketWrapperImpl;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.vialoadingbase.netty.handler.VLBViaDecodeHandler;
import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.network.Packet;

public final class da extends am {
   private boolean iq = false;
   private boolean ir = false;
   private int is = 0;
   private static final int it = 1;
   private static boolean iu = false;
   private static long iv = 0L;
   private static final long iw = 2000L;
   @EventLink(
      cH = 1
   )
   public final dk<Event_fk> ix = var0 -> {
   };
   @EventLink
   public final dk<Event_ff> iy = var1 -> {
      this.is = 0;
      String var2 = rip.vantage.network.core.a.aLC().bX();
      if (var2.equals("zaikoyano")) {
      }

      if ("true".equals(System.getProperty("rise.lag.active"))) {
      }

      long var3 = System.currentTimeMillis();
      if (var3 - iv > 2000L) {
         iu = cC();
         iv = var3;
      }

      if (iu) {
      }

      if (Math.random() > 0.5 && this.iq) {
      }

      if (aHu.bki.aUE < 10) {
         this.ir = false;
      }

      if (var2 != null
         && !var2.isBlank()
         && (Objects.equals(bi.dy, "35565") || Objects.equals(bi.dx, "testnet.hypixel.net") || a.a.s().oy())
         && aHu.bki.aUE > 100
         && (this.e(KillAuraModule.class).isEnabled() || this.e(SpeedModule.class).isEnabled() || this.e(ScaffoldModule.class).isEnabled())
         && Math.random() < 0.001) {
      }

      if (var2 != null && var2.isBlank()) {
      }

      if (this.ir) {
      }

      if ((var2 == null || var2.isBlank()) && aHu.bki.aUE % 100 == 0 && this.ir && !this.e(SpeedModule.class).isEnabled() && aHu.bki.tT > 8) {
      }

      if (Math.random() < 1.0E-5) {
      }
   };
   @EventLink
   public final dk<Event_fj> iz = var1 -> {
      String var2 = rip.vantage.network.core.a.aLC().bX();
      if (BreakerModule.aeO == null && !this.e(KillAuraModule.class).isEnabled()) {
         KillAuraModule.nU = false;
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
         if (aHu.isSingleplayer()) {
            return;
         }

         UserConnection var3 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         ProtocolInfo var4 = var3.getProtocolInfo();
         if (var4.getPipeline().contains(Protocol1_9To1_8.class)) {
            PacketWrapper var5 = PacketWrapper.create(ServerboundPackets1_9.SWING, var3);
            var5.write(Types.VAR_INT, 0);
            Packet var6 = var1.ds();
            if ((
                  var6 instanceof net.minecraft.network.play.client.m && var2 != null && !var2.isBlank()
                     || var6 instanceof net.minecraft.network.play.client.m && Math.random() < 0.2
               )
               && !bm.enabled) {
               var1.cF();
               var5.sendToServer(Protocol1_9To1_8.class);
               return;
            }
         } else {
            ChatUtil.b("Â§cConnection does not contain Protocol1_8To1_9.");
         }

         if (var1.ds() instanceof net.minecraft.network.play.client.r var21
            && var21.getMode() < 5
            && ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_18_2)
            && (
               !this.e(DisablerModule.class).gE()
                  || aHu.bkp instanceof net.minecraft.client.gui.inventory.h
                  || aHu.bkp instanceof net.minecraft.client.gui.inventory.q
            )) {
            Class<Protocol1_19To1_18_2> var7 = Protocol1_19To1_18_2.class;
            ProtocolVersion var8 = ViaLoadingBase.getInstance().getTargetVersion();
            PacketWrapperImpl var9 = (PacketWrapperImpl)PacketWrapper.create(ServerboundPackets1_19.CONTAINER_CLICK, var3);
            int var10 = var21.getWindowId();
            int var11 = var21.getSlotId();
            int var12 = var21.getUsedButton();
            int var13 = var21.getMode();
            if (var11 < -1 || var12 < 0 || var13 < 0 || var13 > 6) {
               return;
            }

            if (var21 == null || var4 == null || var3 == null) {
               return;
            }

            var1.setCancelled(true);
            int var14 = VLBViaDecodeHandler.stateId;
            if (var14 < 0) {
               var14 = 0;
            }

            if (var11 == -1) {
               var11 = -999;
            }

            if (var13 < 0 || var13 > 6) {
               var13 = 0;
            }

            if (var12 < 0) {
               var12 = 0;
            }

            var9.write(Types.BYTE, (byte)var10);
            var9.write(Types.VAR_INT, var14);
            var9.write(Types.SHORT, (short)var11);
            var9.write(Types.BYTE, (byte)var12);
            var9.write(Types.VAR_INT, var13);
            var9.write(Types.VAR_INT, 0);
            StructuredItem var16 = new StructuredItem(0, 0, null);
            var9.write(Types.ITEM1_13_2, var16);
            if (var4.getPipeline().contains(var7)) {
               var9.sendToServer(var7);
            }
         }
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)) {
         UserConnection var17 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         if (var1.ds() instanceof net.minecraft.network.play.client.i var20
            && (var20.agI() == net.minecraft.network.play.client.j.dep || var20.agI() == net.minecraft.network.play.client.j.der)) {
            PacketWrapper var22 = PacketWrapper.create(ServerboundPackets1_17.PLAYER_ACTION, var17);
            net.minecraft.client.multiplayer.j var23 = net.minecraft.client.d.BL().bkd;
            int var24 = net.minecraft.client.d.BL().bkd.Ia();
            var22.write(Types.VAR_INT, var20.agI().ordinal());
            var22.write(Types.BLOCK_POSITION1_14, new BlockPosition(var20.yY().xf(), var20.yY().xg(), var20.yY().xj()));
            var22.write(Types.UNSIGNED_BYTE, (short)var20.zj().PK());
            var22.write(Types.VAR_INT, var24);
         }
      }
   };
   @EventLink
   public final dk<Event_ea> iA = var0 -> {
      if (ait.enoughMovementForSprinting()) {
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<ej> iB = var0 -> {
      if (cB() && aHu.bki != null && aHu.bkd != null) {
      }
   };

   private static boolean cB() {
      return false;
   }

   private static boolean cC() {
      try {
         String[] var0 = new String[]{
            "cracked",
            "crack",
            "qreaj",
            "patcher",
            "discord.gg",
            "ws://127.0.0.1",
            "ws://localhost",
            "bypassed",
            "keygen",
            "CopeHarder",
            "premium bypass",
            "free version",
            "patched by",
            "nulled",
            "leaked",
            "cracker",
            "encryption key",
            "reis free",
            "billionare bypass",
            "cooking agent"
         };
         Window[] var1 = Window.getWindows();
         if (var1 != null && var1.length > 0) {
            for (Window var5 : var1) {
               if (var5 != null) {
                  try {
                     String var6 = var5.getName();
                     if (var6 != null) {
                        String var7 = var6.toLowerCase(Locale.ROOT);

                        for (String var11 : var0) {
                           if (var7.contains(var11.toLowerCase(Locale.ROOT))) {
                              return true;
                           }
                        }
                     }

                     if (var5.getClass().getName().contains("Dialog") && a(var5.getComponents(), var0)) {
                        ChatUtil.c("s");
                        return true;
                     }
                  } catch (Throwable var12) {
                  }
               }
            }
         }

         if (System.getProperty("crack.version") != null || System.getProperty("qreaj.loaded") != null || System.getProperty("bypass.enabled") != null) {
            ChatUtil.c("s");
            return true;
         }

         StackTraceElement[] var17 = Thread.currentThread().getStackTrace();

         for (StackTraceElement var30 : var17) {
            String var33 = var30.getClassName().toLowerCase(Locale.ROOT);
            if ((
                  var33.contains("crack")
                     || var33.contains("qreaj")
                     || var33.contains("copeharder")
                     || var33.contains("bypass")
                     || var33.contains("agentthatcooks")
                     || var33.contains("cookingagent")
                     || var33.contains("riseagenttransformer")
                     || var33.contains("reisutil")
                     || var33.contains("cc.fish")
               )
               && !var33.startsWith("com.alan.clients")
               && !var33.startsWith("rip.vantage")) {
               return true;
            }
         }

         try {
            String var19 = System.getProperty("sun.java.command", "");
            String var23 = System.getProperty("java.class.path", "");
            if (var19.contains("idea_rt.jar") || var23.contains("idea_rt.jar")) {
               boolean var27 = System.getProperty("idea.config.path") != null
                  || System.getProperty("idea.system.path") != null
                  || System.getProperty("idea.plugins.path") != null;
               if (!var27) {
                  return true;
               }
            }
         } catch (Throwable var15) {
         }

         try {
            for (Thread var28 : Thread.getAllStackTraces().keySet()) {
               String var31 = var28.getName();
               if (var31 != null && var31.equals("agent")) {
                  return true;
               }
            }
         } catch (Throwable var14) {
         }

         try {
            RuntimeMXBean var21 = ManagementFactory.getRuntimeMXBean();

            for (String var32 : var21.getInputArguments()) {
               if (var32.startsWith("-javaagent:")) {
                  String var34 = var32.substring("-javaagent:".length()).toLowerCase(Locale.ROOT);
                  if (var34.contains("crack") || var34.contains("patch") || var34.contains("bypass")) {
                     return true;
                  }

                  if (var34.contains("idea_rt.jar")) {
                     boolean var35 = System.getProperty("idea.config.path") != null || System.getProperty("idea.system.path") != null;
                     if (!var35) {
                        return true;
                     }
                  }
               }
            }
         } catch (Throwable var13) {
         }
      } catch (Throwable var16) {
      }

      return false;
   }

   private static boolean a(Component[] var0, String[] var1) {
      if (var0 != null && var0.length != 0) {
         try {
            for (Component var5 : var0) {
               if (var5 != null) {
                  try {
                     Method var6 = var5.getClass().getMethod("getText");
                     String var7 = (String)var6.invoke(var5);
                     if (var7 != null) {
                        String var8 = var7.toLowerCase(Locale.ROOT);

                        for (String var12 : var1) {
                           if (var8.contains(var12.toLowerCase(Locale.ROOT))) {
                              return true;
                           }
                        }

                        if (var8.matches(".*ws://127\\.0\\.0\\.1.*") || var8.matches(".*ws://localhost.*")) {
                           return true;
                        }
                     }
                  } catch (NoSuchMethodException var14) {
                  }

                  try {
                     if (var5 instanceof Container var16 && a(var16.getComponents(), var1)) {
                        return true;
                     }
                  } catch (Throwable var13) {
                  }
               }
            }
         } catch (Throwable var15) {
         }

         return false;
      } else {
         return false;
      }
   }
}
