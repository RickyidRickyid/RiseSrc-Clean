package hackclient.rise;

import java.awt.Color;
import java.text.Collator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class abk extends net.minecraft.client.gui.bp implements ahk {
   private final Map<Category, abl> aAv = new HashMap<>();
   private final List<Category> aAw = new ArrayList<>();
   private double aAx = 0.0;
   private double aAy = 0.0;
   private final afq aAz = new afq(afr.aJQ, 300L);
   private abl aAA = null;
   private double aAB;
   private double aAC;
   private double aAD = 0.8;
   private final double aAE = 129.0;
   private final double aAF = 10.0;
   private final double aAG = 3.0;
   private boolean OA = false;

   public void oX() {
      this.aAv.clear();
      this.aAw.clear();
      this.OA = false;
      if (aHu != null && aHu.bkp == this) {
         this.initGui();
      }
   }

   private double oY() {
      return 129.0 * this.aAD;
   }

   private double oZ() {
      return 10.0 * this.aAD;
   }

   @Override
   public void initGui() {
      if (!this.OA) {
         this.pb();
         this.OA = true;
         this.pa();
      }

      this.aAx = 0.0;
      this.aAy = 0.0;
      this.aAz.V(0.0);
      Keyboard.enableRepeatEvents(true);
   }

   private void pa() {
      double var1 = 20.0;
      double var3 = 20.0;
      int var5 = 0;
      int var6 = 0;

      for (Category var8 : this.aAw) {
         abl var9 = this.aAv.get(var8);
         if (var9 != null) {
            double var10 = var1 + (double)var5 * (this.oY() + this.oZ());
            double var12 = var3 + (double)(var6 * 28);
            var9.i(var10, var12);
            if ((double)(++var5) >= 3.0) {
               var5 = 0;
               var6++;
            }
         }
      }
   }

   private void G(double var1) {
      this.aAD = Math.max(0.5, Math.min(1.5, var1));
      this.pa();
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      this.aAx = 0.0;
      this.aAy = 0.0;
      this.aAz.V(0.0);
   }

   private void pb() {
      this.aAw.add(Category.lg);
      this.aAw.add(Category.ll);
      this.aAw.add(Category.lh);
      this.aAw.add(Category.lj);
      this.aAw.add(Category.li);
      this.aAw.add(Category.lk);

      for (Category var2 : this.aAw) {
         ArrayList<abn> var3 = new ArrayList<>();

         for (gj var5 : a.a.g().eh()) {
            if (var5.getModuleInfo().category() == var2) {
               var3.add(new abn(var5));
            }
         }

         var3.sort((var0, var1) -> Collator.getInstance().compare(var0.dm().getName(), var1.dm().getName()));
         this.aAv.put(var2, new abl(var2, var3));
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      drawRect(0, 0, this.width, this.height, new Color(0, 0, 0, 100).getRGB());
      boolean var4 = this.aAv.values().stream().anyMatch(abl::pu);
      if (var4) {
         int var5 = Mouse.getDWheel();
         if (var5 != 0) {
            double var6 = (double)((var5 > 0 ? -1 : 1) * 15);
            this.aAy += var6;
            double var8 = this.pc();
            if (var8 <= 0.0) {
               this.aAy = 0.0;
            } else {
               this.aAy = Math.max(0.0, Math.min(var8, this.aAy));
            }
         }
      } else {
         this.aAy = 0.0;
         this.aAx = 0.0;
         this.aAz.V(0.0);
      }

      this.aAz.S(this.aAy);
      this.aAx = this.aAz.tp();
      if (this.aAA != null) {
         double var10 = (double)var2 + this.aAC + this.aAx;
         this.aAA.i((double)var1 + this.aAB, var10);
      }

      if (a.a.g().c(InterfaceModule.class).arp.xq()) {
         this.b(gh.kW).c(() -> {
            for (Category var2x : this.aAw) {
               abl var3x = this.aAv.get(var2x);
               if (var3x != null) {
                  double var4x = var3x.getX();
                  double var6x = var3x.getY() - this.aAx;
                  if (!(var6x + var3x.db() < 0.0) && !(var6x > (double)this.height)) {
                     RenderUtil.a(var4x, var6x, this.oY(), 24.0 * this.aAD, 6.0 * this.aAD, acg.aCE.qG(), true, true, false, false);
                     if (var3x.pu() && var3x.pv().tp() > 1.0) {
                        RenderUtil.a(var4x, var6x + 24.0 * this.aAD, this.oY(), var3x.pv().tp(), 6.0 * this.aAD, acg.aCD.qG(), false, false, true, true);
                     }
                  }
               }
            }
         });
         this.b(gh.kV).c(() -> {
            for (Category var2x : this.aAw) {
               abl var3x = this.aAv.get(var2x);
               if (var3x != null) {
                  double var4x = var3x.getX();
                  double var6x = var3x.getY() - this.aAx;
                  if (!(var6x + var3x.db() < 0.0) && !(var6x > (double)this.height)) {
                     var3x.j(var4x, var6x, this.aAD);
                  }
               }
            }
         });
      }

      this.b(gh.kX, 1).c(() -> {
         for (Category var5x : this.aAw) {
            abl var6x = this.aAv.get(var5x);
            if (var6x != null) {
               double var7 = var6x.getX();
               double var9 = var6x.getY() - this.aAx;
               if (!(var9 + var6x.db() < 0.0) && !(var9 > (double)this.height)) {
                  var6x.a(var7, var9, this.oY(), var1, var2, var3, this.aAD);
               }
            }
         }
      });
      super.drawScreen(var1, var2, var3);
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      for (Category var5 : this.aAw) {
         abl var6 = this.aAv.get(var5);
         if (var6 != null) {
            double var7 = var6.getX();
            double var9 = var6.getY() - this.aAx;
            if (agt.c(var7, var9, this.oY(), 24.0 * this.aAD, (double)var1, (double)var2) && isShiftKeyDown() && var3 == 0) {
               this.aAA = var6;
               this.aAB = var7 - (double)var1;
               this.aAC = var9 - (double)var2;
               break;
            }

            if (agt.c(var7, var9, this.oY(), var6.db(), (double)var1, (double)var2)) {
               var6.a(var7, var9, var1, var2, var3);
               break;
            }
         }
      }

      super.mouseClicked(var1, var2, var3);
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      this.aAA = null;

      for (abl var5 : this.aAv.values()) {
         var5.pr();
      }

      super.mouseReleased(var1, var2, var3);
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         aHu.a((net.minecraft.client.gui.bp)null);
      } else {
         boolean var3 = isCtrlKeyDown();
         if (var3) {
            if (var2 == 13 || var2 == 78) {
               this.G(this.aAD + 0.1);
               return;
            }

            if (var2 == 12 || var2 == 74) {
               this.G(this.aAD - 0.1);
               return;
            }

            if (var2 == 11) {
               this.G(0.8);
               return;
            }
         }

         for (abl var5 : this.aAv.values()) {
            var5.a(var1, var2);
         }

         super.keyTyped(var1, var2);
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public void cj() {
      if (aHu.bkp == this) {
         ;
      }
   }

   public void ci() {
      if (aHu.bkp == this) {
         ;
      }
   }

   private double pc() {
      double var1 = 0.0;
      double var3 = Double.MAX_VALUE;

      for (abl var6 : this.aAv.values()) {
         double var7 = var6.getY();
         double var9 = var6.getY() + var6.db();
         if (var7 < var3) {
            var3 = var7;
         }

         if (var9 > var1) {
            var1 = var9;
         }
      }

      double var11 = var1 - var3 + 40.0;
      return Math.max(0.0, var11 - (double)this.height);
   }

   @Generated
   public Map<Category, abl> pd() {
      return this.aAv;
   }

   @Generated
   public List<Category> pe() {
      return this.aAw;
   }

   @Generated
   public double pf() {
      return this.aAx;
   }

   @Generated
   public double pg() {
      return this.aAy;
   }

   @Generated
   public afq ph() {
      return this.aAz;
   }

   @Generated
   public abl pi() {
      return this.aAA;
   }

   @Generated
   public double pj() {
      return this.aAB;
   }

   @Generated
   public double pk() {
      return this.aAC;
   }

   @Generated
   public double pl() {
      return this.aAD;
   }

   @Generated
   public double pm() {
      return 129.0;
   }

   @Generated
   public double pn() {
      return 10.0;
   }

   @Generated
   public double po() {
      return 3.0;
   }

   @Generated
   public boolean oT() {
      return this.OA;
   }
}
