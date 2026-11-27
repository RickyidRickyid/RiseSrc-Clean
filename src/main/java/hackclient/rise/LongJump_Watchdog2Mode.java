package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

public class LongJump_Watchdog2Mode extends aks<LongJumpModule> {
   public final BooleanValue Oq = new BooleanValue("Timer", this, false);
   private final BooleanValue Or = new BooleanValue("Fly Mode", this, false);
   private final BooleanValue Os = new BooleanValue("Allow Damage Move", this, false);
   private final NumberValue Ot = new NumberValue("Delay Boost (go further with less height)", this, 2, 0, 8, 1);
   public static boolean Ou;
   public static boolean Ov;
   public static int hQ;
   double jz;
   boolean Ow;
   public static int Ox;
   public static int Oy;
   private final List<net.minecraft.util.b> Oz = new ArrayList<>();
   private boolean OA = false;
   private double OB;
   private double OC;
   private double OD;
   private double OE;
   private double OF;
   public static double OG;
   @EventLink
   public final dk<Event_fi> OH = var0 -> {
      Packet var10000 = var0.ds();
      Objects.requireNonNull(var10000);
      Object var1x = var10000;
      switch (var1x) {
         case t var3:
            if (!var0.isCancelled() && var3.getEntityID() == aHu.bki.getEntityId()) {
               double var4 = (double)var3.ahz() / 8000.0;
               double var6 = (double)var3.ahB() / 8000.0;
               OG = Math.hypot(var4, var6);
               if (hQ > Ox && OG > 0.0 && (double)var3.ahA() / 8000.0 > 0.4) {
                  ChatUtil.c(ait.speed());
                  ait.strafe(0.459999);
                  aHu.bki.ug = (double)var3.ahA() / 8000.0;
                  aHu.bki.ae = 0;
                  Ov = false;
                  Ou = true;
                  ChatUtil.c(ait.speed());
               } else {
                  Ou = false;
                  cg.a("Watchdog Longjump", "Bad knockback detected from the server... Cancelling and trying to save you from the void", 5000);
               }

               var0.cF();
            }
      
         default:
            break;
      }
   };
   @EventLink
   public final dk<Event_ea> OI = var0 -> {
      if (hQ < Oy && hQ > 7) {
         var0.setForward(100.0F);
         var0.setJump(false);
      }
   };
   @EventLink
   public final dk<Event_fa> OJ = var1x -> {
      if (hQ < Oy && (hQ > 7 || !this.Os.xq())) {
         var1x.setPosZ(0.0);
         var1x.setPosX(0.0);
      }
   };
   @EventLink
   public final dk<Event_ep> OK = var1x -> {
      if ((aHu.bki.gX > this.jz || aHu.bki.tT < 14) && this.Or.xq()) {
         cl.cn();
      }

      if (aHu.bki.tT == 1) {
      }

      ait.useDiagonalSpeed();
      if (hQ < 8) {
         if (aHu.bki.aO) {
            ait.strafe();
         }

         if (aHu.bki.tT == 1) {
            ait.strafe();
            aHu.bki.ug += 0.057F;
         }

         if (aHu.bki.tT == 3) {
            aHu.bki.ug -= 0.1309F;
         }

         if (aHu.bki.tT == 4) {
            aHu.bki.ug -= 0.2;
         }
      }
   };
   @EventLink
   public final dk<Event_ek> OL = var0 -> {
      if (hQ > 44 && hQ < 47) {
      }
   };
   @EventLink
   public final dk<ej> OM = var1x -> {
      boolean var2x = false;
      AxisAlignedBB var3 = aHu.bki.Ve();
      net.minecraft.client.multiplayer.j var4 = aHu.bkd;

      for (double var5 = var3.dwX; var5 < var3.dxa; var5 += 0.3) {
         for (double var7 = var3.dwZ; var7 < var3.dxc; var7 += 0.3) {
            net.minecraft.util.b var9 = new net.minecraft.util.b(var5, var3.dwY - 0.05, var7);
            Block var10 = var4.L(var9).dg();
            if (var10 instanceof BlockStairs
               || var10 instanceof BlockSnow
               || var10 instanceof BlockSlab && !(Math.abs(aHu.bki.gX - (double)Math.round(aHu.bki.gX)) > 0.03)) {
               var2x = true;
               break;
            }
         }

         if (var2x) {
            break;
         }
      }

      if (var2x) {
         this.Ow = true;
         Ox = 35;
         Oy = 34;
      } else if (aHu.bki.aO) {
         Ox = 67;
         Oy = 66;
      }

      if (aHu.bki.tT > 10 && !ait.isMoving()) {
         ait.stop();
      }

      if (hQ < 7) {
         this.OE = (double)aHu.bki.pn;
         this.OF = (double)aHu.bki.po;
      } else if (hQ > 8 && hQ <= Ox + this.Ot.xq().intValue()) {
         aHu.bki.pn = (float)this.OE;
      }

      var1x.setPitch((float)this.OF);
      var1x.setYaw((float)this.OE);
      if (hQ == 0) {
      }

      if (aHu.bki.aO && (hQ > 67 && !this.Ow || hQ > 40 && this.Ow) || aHu.bki.abP == 1) {
         ait.stop();
         this.xk().setEnabled(false);
      }

      if (this.Or.xq()) {
         aHu.bki.aTt = 0.1F;
      }

      hQ++;
      if (hQ < Ox + this.Ot.xq().intValue()) {
         bm.a(500, true, true, true, true);
      }

      if (hQ < Ox) {
         if (aHu.bki.aO) {
            double var11;
            if (this.Ow) {
               var11 = 34.0;
            } else {
               var11 = 66.0;
            }

            ci.a((float)((double)hQ / var11));
         }

         if (aHu.bki.aO && hQ > 3) {
            if (!this.Ow) {
               var1x.setPosY(var1x.getPosY() + (hQ % 2 != 0 ? 0.0625 : Math.random() / 5000.0));
            } else {
               var1x.setPosY(var1x.getPosY() + (hQ % 2 != 0 ? 0.145F : Math.random() / 5000.0));
            }

            var1x.setOnGround(false);
         }

         if (hQ == Oy) {
            if (!aHu.bki.a(net.minecraft.potion.a.djM)) {
               ait.strafe(ait.getAllowedHorizontalDistance() - 0.01);
            } else if (aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
               ait.strafe(ait.getAllowedHorizontalDistance() - 0.01);
            } else {
               ait.strafe(ait.getAllowedHorizontalDistance() - 0.045);
            }

            aHu.bki.jump();
         }
      } else if (hQ == Ox) {
         var1x.setPosY(var1x.getPosY() + 1.0E-13);
         ahu.m(new net.minecraft.network.play.client.e(true));
         if (this.Oq.xq()) {
            aHu.bka.dDF = 0.5F;
         }

         Ou = true;
      }

      int var12 = aHu.bki.ae;
      if ((var12 > 3 && var12 < 38 || var12 > 37 && aHu.bki.ug <= 0.0) && hQ > 40) {
         aHu.bki.ug += 0.0283;
      }

      switch (var12) {
         case 1:
            aHu.bki.uf *= 2.1;
            aHu.bki.uh *= 2.1;
         case 2:
         case 3:
         case 4:
         case 5:
         case 16:
         case 17:
         default:
            break;
         case 6:
            aHu.bki.ug = 0.031;
            break;
         case 7:
            aHu.bki.uf *= 1.02;
            aHu.bki.uh *= 1.02;
            aHu.bki.ug = 0.01;
            break;
         case 8:
            aHu.bki.uf *= 1.01;
            aHu.bki.uh *= 1.01;
            aHu.bki.ug = 0.0;
            break;
         case 9:
            aHu.bki.ug += 0.015;
            break;
         case 10:
            aHu.bki.uf *= 1.12;
            aHu.bki.uh *= 1.12;
            aHu.bki.ug += 0.015;
            break;
         case 11:
            aHu.bki.ug = 0.0;
            aHu.bki.uf *= 1.04;
            aHu.bki.uh *= 1.04;
            break;
         case 12:
            aHu.bki.ug = 0.0;
            aHu.bki.uf *= 1.04;
            aHu.bki.uh *= 1.04;
            break;
         case 13:
            aHu.bki.ug += 0.01;
            break;
         case 14:
            aHu.bki.ug += 0.015;
            break;
         case 15:
            aHu.bki.ug += 0.01;
            break;
         case 18:
            aHu.bki.ug += 0.032;
      }
   };
   @EventLink
   public final dk<Event_ee> ON = var0 -> {
      if (hQ > 45) {
         var0.setJumpMotion(0.42F);
      }
   };
   @EventLink
   public final dk<Event_fu> OO = var1x -> {
      if (!this.OA) {
         this.hU();
      }

      Runnable var2x = () -> {
         for (net.minecraft.util.b var2xx : this.Oz) {
            AxisAlignedBB var3 = new AxisAlignedBB(var2xx, var2xx.C(1, 1, 1));
            if (RenderUtil.f(var3)) {
               GlStateManager.KH();
               GlStateManager.Ki();
               GlStateManager.uk();
               GlStateManager.KA();
               GlStateManager.Km();
               GL11.glDepthMask(false);
               RenderUtil.e(this.sj().sk());
               RenderUtil.g(var3);
               GlStateManager.Kz();
               GlStateManager.Kl();
               GlStateManager.ul();
               GL11.glDepthMask(true);
               GlStateManager.Kj();
               GlStateManager.KI();
               GlStateManager.KJ();
            }
         }
      };
      this.b(gh.kV).c(var2x);
   };

   public LongJump_Watchdog2Mode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.OE = (double)aHu.bki.pn;
      this.OF = (double)aHu.bki.po;
      aHu.bki.pn = (float)this.OE;
      if (aHu.bki.aO) {
         aHu.bki.jump();
      } else {
         ChatUtil.b("start on the ground");
         this.xk().setEnabled(false);
      }

      this.OB = aHu.bki.gW;
      this.OC = aHu.bki.gX;
      this.OD = aHu.bki.gY;
      this.jz = aHu.bki.gX;
      Ov = true;
      Ou = false;
      hQ = 0;
   }

   @Override
   public void onDisable() {
      double var1 = aHu.bki.gW - this.OB;
      double var3 = aHu.bki.gX - this.OC;
      double var5 = aHu.bki.gY - this.OD;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      Ou = false;
      this.Ow = false;
      ChatUtil.b(aHu.bki.ae);
      ChatUtil.c("Distance traveled: " + var7);
      if (aHu.bki.aO) {
         ait.stop();
      }

      this.Oz.clear();
      this.OA = false;
   }

   private void hU() {
      this.Oz.clear();
      byte var1 = 30;

      for (int var2 = -var1; var2 < var1; var2++) {
         for (int var3 = -var1; var3 < var1; var3++) {
            for (int var4 = -var1; var4 < var1; var4++) {
               net.minecraft.util.b var5 = new net.minecraft.util.b(aHu.bki.gW + (double)var2, aHu.bki.gX + (double)var3, aHu.bki.gY + (double)var4);
               IBlockState var6 = aHu.bkd.L(var5);
               Block var7 = var6.dg();
               if (var7 != Blocks.cOs) {
                  boolean var8 = false;
                  if (var7 instanceof BlockSlab) {
                     var8 = !var6.AH().containsKey(BlockSlab.bem);
                  }

                  if (var7 instanceof BlockStairs || var7 instanceof BlockSnow || var8) {
                     this.Oz.add(var5);
                  }
               }
            }
         }
      }

      this.OA = true;
   }
}
