package hackclient.rise;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"XRay", "X-Ray", "Ore ESP"},
   description = "Shows ores through walls with ESP and tracers",
   category = Category.RENDER
)
public final class XRayModule extends gj {
   public static int atk;
   public static boolean atl;
   public static List<Integer> atm = Arrays.asList(
      10, 11, 8, 9, 14, 15, 16, 21, 41, 42, 46, 48, 52, 56, 57, 61, 62, 73, 74, 84, 89, 103, 116, 117, 118, 120, 129, 133, 137, 145, 152, 153, 154
   );
   public static List<net.minecraft.util.b> atn = new CopyOnWriteArrayList<>();
   private final rip.vantage.commons.util.time.a ato = new rip.vantage.commons.util.time.a();
   private final NumberValue atp = new NumberValue("Opacity", this, 160, 0, 255, 1);
   private final NumberValue atq = new NumberValue("World Opacity", this, 50, 0, 255, 1);
   private final BooleanValue atr = new BooleanValue("ESP", this, true);
   private final BooleanValue ats = new BooleanValue("Tracers", this, true);
   private final BooleanValue att = new BooleanValue("Diamond", this, true);
   private final BooleanValue atu = new BooleanValue("Redstone", this, false);
   private final BooleanValue atv = new BooleanValue("Emerald", this, false);
   private final BooleanValue atw = new BooleanValue("Lapis", this, false);
   private final BooleanValue atx = new BooleanValue("Iron", this, false);
   private final BooleanValue aty = new BooleanValue("Coal", this, false);
   private final BooleanValue atz = new BooleanValue("Gold", this, false);
   private final NumberValue atA = new NumberValue("Distance", this, 42, 16, 64, 1);
   private final BooleanValue atB = new BooleanValue("Chunk Update", this, false);
   private final NumberValue atC = new NumberValue("Update Delay", this, 10.0, 1.0, 30.0, 0.5);
   @EventLink
   public final dk<Event_ek> atD = var1 -> {
      if (atk != this.atp.xq().intValue()) {
         aHu.bke.Lu();
         atk = this.atp.xq().intValue();
      } else if (this.atB.xq() && this.ato.T(this.atC.xq().longValue() * 1000L)) {
         aHu.bke.Lu();
         this.ato.aX();
      }

      this.mT();
   };
   @EventLink
   public final dk<Event_fu> atE = var1 -> {
      if (this.atr.xq() || this.ats.xq()) {
         for (net.minecraft.util.b var3 : atn) {
            Block var4 = aHu.bkd.L(var3).dg();
            Color var5 = this.f(var4);
            if (var5 != null) {
               this.a(var3, var5.getRed(), var5.getGreen(), var5.getBlue());
            }
         }
      }
   };

   @Override
   public void onEnable() {
      this.x(true);
   }

   @Override
   public void onDisable() {
      this.x(false);
      this.ato.aX();
   }

   private void x(boolean var1) {
      atn.clear();
      aHu.bke.Lu();
      atl = var1;
   }

   private void mT() {
      if (aHu.bki != null && aHu.bkd != null) {
         atn.clear();
         int var1 = this.atA.xq().intValue();
         net.minecraft.util.b var2 = new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);

         for (int var3 = -var1; var3 <= var1; var3++) {
            for (int var4 = -var1; var4 <= var1; var4++) {
               for (int var5 = -var1; var5 <= var1; var5++) {
                  net.minecraft.util.b var6 = var2.C(var3, var4, var5);
                  Block var7 = aHu.bkd.L(var6).dg();
                  if (this.e(var7)) {
                     atn.add(var6);
                  }
               }
            }
         }
      }
   }

   private boolean e(Block var1) {
      if (this.att.xq() && var1 == Blocks.cPy) {
         return true;
      } else if (this.atx.xq() && var1 == Blocks.cOH) {
         return true;
      } else if (this.atz.xq() && var1 == Blocks.cOG) {
         return true;
      } else if (this.atw.xq() && var1 == Blocks.cOP) {
         return true;
      } else if (!this.atu.xq() || var1 != Blocks.cPU && var1 != Blocks.cPV) {
         return this.aty.xq() && var1 == Blocks.cOI ? true : this.atv.xq() && var1 == Blocks.cRh;
      } else {
         return true;
      }
   }

   private Color f(Block var1) {
      if (var1 == Blocks.cPy) {
         return new Color(0, 255, 255);
      } else if (var1 == Blocks.cOH) {
         return new Color(225, 225, 225);
      } else if (var1 == Blocks.cOP) {
         return new Color(0, 0, 255);
      } else if (var1 == Blocks.cPU || var1 == Blocks.cPV) {
         return new Color(255, 0, 0);
      } else if (var1 == Blocks.cOI) {
         return new Color(64, 64, 64);
      } else if (var1 == Blocks.cRh) {
         return new Color(0, 255, 0);
      } else {
         return var1 == Blocks.cOG ? new Color(255, 255, 0) : null;
      }
   }

   private void a(net.minecraft.util.b var1, int var2, int var3, int var4) {
      int var5 = this.atp.xq().intValue();
      Color var6 = new Color(var2, var3, var4, var5);
      if (this.atr.xq()) {
         this.a(var1, var6);
      }

      if (this.ats.xq()) {
         this.b(var1, var6);
      }
   }

   private void a(net.minecraft.util.b var1, Color var2) {
      double var3 = (double)var1.xf() - aHu.Cr().bZe;
      double var5 = (double)var1.xg() - aHu.Cr().bZf;
      double var7 = (double)var1.xj() - aHu.Cr().bZg;
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      GL11.glDisable(2884);
      ajd.d(var2);
      this.e(new AxisAlignedBB(var3, var5, var7, var3 + 1.0, var5 + 1.0, var7 + 1.0));
      GL11.glEnable(2884);
      GL11.glDepthMask(true);
      GL11.glEnable(2929);
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   private void b(net.minecraft.util.b var1, Color var2) {
      double var3 = (double)var1.xf() + 0.5 - aHu.Cr().bZe;
      double var5 = (double)var1.xg() + 0.5 - aHu.Cr().bZf;
      double var7 = (double)var1.xj() + 0.5 - aHu.Cr().bZg;
      double var9 = aHu.bki.cvC + (aHu.bki.gW - aHu.bki.cvC) * (double)aHu.bka.caw - aHu.Cr().bZe;
      double var11 = aHu.bki.cvD + (aHu.bki.gX - aHu.bki.cvD) * (double)aHu.bka.caw - aHu.Cr().bZf + (double)aHu.bki.getEyeHeight();
      double var13 = aHu.bki.cvE + (aHu.bki.gY - aHu.bki.cvE) * (double)aHu.bka.caw - aHu.Cr().bZg;
      RenderUtil.a(var9, var11, var13, var3, var5, var7, var2, 2.0F);
   }

   private void e(AxisAlignedBB var1) {
      GL11.glBegin(7);
      GL11.glVertex3d(var1.dwX, var1.dwY, var1.dwZ);
      GL11.glVertex3d(var1.dxa, var1.dwY, var1.dwZ);
      GL11.glVertex3d(var1.dxa, var1.dwY, var1.dxc);
      GL11.glVertex3d(var1.dwX, var1.dwY, var1.dxc);
      GL11.glVertex3d(var1.dwX, var1.dxb, var1.dwZ);
      GL11.glVertex3d(var1.dwX, var1.dxb, var1.dxc);
      GL11.glVertex3d(var1.dxa, var1.dxb, var1.dxc);
      GL11.glVertex3d(var1.dxa, var1.dxb, var1.dwZ);
      GL11.glVertex3d(var1.dwX, var1.dwY, var1.dxc);
      GL11.glVertex3d(var1.dxa, var1.dwY, var1.dxc);
      GL11.glVertex3d(var1.dxa, var1.dxb, var1.dxc);
      GL11.glVertex3d(var1.dwX, var1.dxb, var1.dxc);
      GL11.glVertex3d(var1.dxa, var1.dwY, var1.dwZ);
      GL11.glVertex3d(var1.dwX, var1.dwY, var1.dwZ);
      GL11.glVertex3d(var1.dwX, var1.dxb, var1.dwZ);
      GL11.glVertex3d(var1.dxa, var1.dxb, var1.dwZ);
      GL11.glVertex3d(var1.dwX, var1.dwY, var1.dwZ);
      GL11.glVertex3d(var1.dwX, var1.dwY, var1.dxc);
      GL11.glVertex3d(var1.dwX, var1.dxb, var1.dxc);
      GL11.glVertex3d(var1.dwX, var1.dxb, var1.dwZ);
      GL11.glVertex3d(var1.dxa, var1.dwY, var1.dxc);
      GL11.glVertex3d(var1.dxa, var1.dwY, var1.dwZ);
      GL11.glVertex3d(var1.dxa, var1.dxb, var1.dwZ);
      GL11.glVertex3d(var1.dxa, var1.dxb, var1.dxc);
      GL11.glEnd();
   }

   public static boolean mU() {
      XRayModule var0 = a.a.g().c(XRayModule.class);
      return var0 != null && var0.atr.xq();
   }

   public static int mV() {
      XRayModule var0 = a.a.g().c(XRayModule.class);
      return var0 != null ? var0.atA.xq().intValue() : 42;
   }

   public static boolean mW() {
      XRayModule var0 = a.a.g().c(XRayModule.class);
      return var0 != null && var0.isEnabled();
   }

   public static float mX() {
      XRayModule var0 = a.a.g().c(XRayModule.class);
      return var0 != null && var0.isEnabled() ? var0.atq.xq().floatValue() / 255.0F : 1.0F;
   }
}
