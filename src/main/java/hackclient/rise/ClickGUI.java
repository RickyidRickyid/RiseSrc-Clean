package hackclient.rise;

import java.awt.Color;
import java.lang.reflect.Field;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class ClickGUI extends net.minecraft.client.gui.bp implements ahk {
   public Vector2f aAW = new Vector2f(-1.0F, -1.0F);
   public Vector2f aoq = new Vector2f(416.0F, 338.0F);
   public abp aAX = new abp();
   public ach aAY = Category.lf.ee();
   public ach aAZ = this.aAY;
   public ach aBa = this.aAY;
   public float aBb;
   public float aBc;
   public boolean dragging;
   public rip.vantage.commons.util.time.a aBd = new rip.vantage.commons.util.time.a();
   public rip.vantage.commons.util.time.a rI = new rip.vantage.commons.util.time.a();
   public ConcurrentLinkedQueue<abn> aBe = new ConcurrentLinkedQueue<>();
   public Vector2f aBf;
   public double aBg;
   public double aBh;
   public double aBi;
   public int aBj = 7;
   Vector2d aBk;
   public abw aBl;
   public Vector2f aBm = new Vector2f(283.0F, 38.0F);
   public afq hB = new afq(afr.aJP, 300L);
   public afq aBn = new afq(afr.aJP, 300L);
   private final ahg aBo = new ahg();
   private agw aBp;
   gf aBq = new gf(new ajq());
   @EventLink(
      cH = 0
   )
   public final dk<Event_fl> aBr = var1 -> {
      if (this.aBg <= 0.99) {
         this.pE();
      }
   };

   public boolean a(agw var1) {
      if (!ahh.isEnabled()) {
         return false;
      } else if (var1 == null) {
         return false;
      } else if (var1 != this.aBp) {
         return false;
      } else if (!this.aBo.uL()) {
         return false;
      } else {
         String var2 = this.aBo.uX();
         return var2 != null && !var2.isEmpty();
      }
   }

   public void pD() {
      this.aBe.clear();
      System.out.println("PRE RMC");
      if (!a.a.s().oy()) {
         System.out.println("RMC");
         @SuppressWarnings("unchecked")
         ArrayList<gj> var1 = (ArrayList<gj>)(ArrayList<?>)a.a.g().eh();
         var1.sort((var0, var1x) -> Collator.getInstance().compare(var0.getName(), var1x.getName()));
         var1.forEach(var1x -> this.aBe.add(new abn(var1x)));
      }
   }

   @Override
   public void initGui() {
      if (this.aBe == null || this.aBe.isEmpty()) {
         this.pD();
      }

      aQf.execute(
         () -> {
            this.aBj = 12;
            this.hB.aX();
            this.hB.V(0.0);
            ScaledResolution var1 = aHu.ka;
            this.aBa = this.aAY;
            this.aBd.aX();
            this.aBd.i(System.currentTimeMillis() - 150L);
            Keyboard.enableRepeatEvents(true);
            this.rI.aX();
            this.aAY.aT();
            if (this.aAW.x < 0.0F
               || this.aAW.y < 0.0F
               || this.aAW.x + this.aoq.x > (float)var1.getScaledWidth()
               || this.aAW.y + this.aoq.y > (float)var1.getScaledHeight()) {
               this.aAW.x = (float)var1.getScaledWidth() / 2.0F - this.aoq.x / 2.0F;
               this.aAW.y = (float)var1.getScaledHeight() / 2.0F - this.aoq.y / 2.0F;
            }

            this.aBe.forEach(var0 -> var0.ql().forEach(var0x -> {
                  if (var0x instanceof acd) {
                     ((acd)var0x).qF();
                  } else if (var0x instanceof aby) {
                     ((aby)var0x).qF();
                  }
               }));
         }
      );
      if (a.a.s().oy()) {
         this.aBe.clear();
      }
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      this.dragging = false;
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public void cj() {
      this.aoq = new Vector2f(400.0F, 300.0F);
      if (this.aBg > 0.99) {
         this.pE();
      } else {
         ((ajq)this.aBq.dW()).p((float)this.aBh);
         this.aBq.c(this::pE);
         this.aBq.a(ajo.aUd);
         this.aBq.clear();
      }
   }

   public void pE() {
      if (this.aBf != null) {
         net.minecraft.client.d var1 = net.minecraft.client.d.BL();
         int var2 = (int)this.aBf.x;
         int var3 = (int)this.aBf.y;
         float var4 = var1.BY().caw;
         if (this.dragging) {
            if (this.aAY instanceof acq) {
               ((acq)this.aAY).rh();
            }

            this.aAW.x = (float)var2 + this.aBb;
            this.aAW.y = (float)var3 + this.aBc;
         }

         this.aBn.a(var1.bkp == a.a.v() ? afr.aJQ : afr.aJz);
         this.aBn.h(var1.bkp == a.a.v() ? 300L : 100L);
         this.aBn.S(var1.bkp == a.a.v() ? 1.0 : 0.0);
         this.aBh = this.aBn.tp();
         this.hB.a(var1.bkp == a.a.v() ? afr.aJQ : afr.aJz);
         this.hB.S(var1.bkp == a.a.v() ? 1.0 : 0.0);
         this.aBg = this.hB.tp();
         if (var1.bkp == a.a.v() && this.aBg == 0.0) {
            this.aBg = 0.01;
         }

         if (this.aBg == 0.0) {
            a.a.g().c(ClickGUIModule.class).setEnabled(false);
         } else {
            this.aBk = new Vector2d((double)(this.aAW.x + this.aoq.x / 2.0F) * (1.0 - this.aBg), (double)(this.aAW.y + this.aoq.y / 2.0F) * (1.0 - this.aBg));
            Runnable var5 = () -> {
               GlStateManager.KH();
               if (this.aBg != 1.0) {
                  GlStateManager.E(this.aBk.x, this.aBk.y, 0.0);
                  GlStateManager.D(this.aBg, this.aBg, 0.0);
               }
            };
            var5.run();
            this.b(gh.kV, 2).c(var5);
            if (this.aBg > 0.993) {
               RenderUtil.a(18, (double)this.aAW.x, (double)this.aAW.y, (double)this.aoq.x, (double)this.aoq.y, 30.0, (double)this.aBj * 1.3);
            }

            RenderUtil.c((double)this.aAW.x, (double)this.aAW.y, (double)this.aoq.x, (double)this.aoq.y, (double)this.aBj, acg.aCD.qG());
            Runnable var6 = () -> {
               GL11.glEnable(3089);
               byte var1x = 1;
               RenderUtil.g(
                  (double)this.aAW.x * this.aBg + this.aBk.x + (double)var1x,
                  (double)this.aAW.y * this.aBg + this.aBk.y + (double)var1x,
                  (double)this.aoq.x * this.aBg - (double)(var1x * 2),
                  (double)this.aoq.y * this.aBg - (double)(var1x * 2)
               );
            };
            var6.run();
            this.b(gh.kV, 2).c(var6);
            Runnable var7 = () -> {
               GL11.glPushMatrix();
               GL11.glTranslated(0.0, 0.0, 0.0);
            };
            this.b(gh.kV, 2).c(var7);
            short var8 = 200;
            (this.aAZ = this.aBd.T((long)var8) ? this.aAY : this.aBa).b(var2, var3, var4);
            if (ahh.isEnabled()) {
               boolean var9 = true;
               double var10 = (double)this.aAW.x * this.aBg + this.aBk.x + 1.0;
               double var12 = (double)this.aAW.y * this.aBg + this.aBk.y + 1.0;
               double var14 = (double)this.aoq.x * this.aBg - 2.0;
               double var16 = (double)this.aoq.y * this.aBg - 2.0;
               agw var18 = this.pF();
               if (var18 != this.aBp) {
                  this.aBo.aX();
                  this.aBp = var18;
               }

               if (var18 != null && this.aBo.uL()) {
                  String var19 = this.aBo.uX();
                  var var20 = this.aBo.uY();
                  if (var19 != null && !var19.isEmpty()) {
                     float var21 = var18.uu();
                     float var22 = var18.uv();
                     gc.ku.a(16, ge.kI).a(var19, (double)var21, (double)var22, ajd.d(Color.WHITE, 210).getRGB());
                     RenderUtil.d(
                        (double)var21, (double)(var22 + gc.ku.a(16, ge.kI).tZ() + 1.0F), (double)gc.ku.a(16, ge.kI).bQ(var19), 1.0, ajd.d(Color.WHITE, 140)
                     );
                     if (var20 != null && !var20.isEmpty()) {
                        StringBuilder var23 = new StringBuilder();
                        int var24 = Math.min(9, var20.size());
                        int var25 = this.aBo.uW();

                        for (int var26 = 0; var26 < var24; var26++) {
                           if (var26 > 0) {
                              var23.append("  ");
                           }

                           String var27 = var26 + 1 + "." + (String)var20.get(var26);
                           if (var26 == var25) {
                              var23.append('[').append(var27).append(']');
                           } else {
                              var23.append(var27);
                           }
                        }

                        var23.append(this.aBo.vc());
                        String var45 = var23.toString();
                        double var46 = 6.0;
                        double var29 = (double)gc.ku.a(16, ge.kI).bQ(var45) + var46 * 2.0;
                        double var31 = (double)gc.ku.a(16, ge.kI).tZ() + var46 * 2.0 - 5.0;
                        double var33 = (double)(var21 - 2.0F);
                        double var35 = (double)(var22 + gc.ku.a(16, ge.kI).tZ() + 6.0F);
                        double var37 = 8.0;
                        Color var39 = ajd.d(Color.WHITE, 255);
                        this.b(gh.kW).c(() -> RenderUtil.c(var33, var35, var29, var31, var37, var39));
                        this.b(gh.kV, 2).c(() -> {
                           GL11.glDisable(3089);
                           RenderUtil.c(var33, var35, var29, var31, var37 + 2.0, this.sj().so());
                           GL11.glEnable(3089);
                           RenderUtil.g(var10, var12, var14, var16);
                        });
                        boolean var40 = GL11.glIsEnabled(3089);
                        if (var40) {
                           GL11.glDisable(3089);
                        }

                        RenderUtil.c(var33, var35, var29, var31, var37, ajd.d(acg.aCD.qG(), (int)Math.min(220.0, this.aBh * 255.0)));
                        gc.ku.a(16, ge.kI).a(var45, var33 + var46, var35 + var46, ajd.d(Color.WHITE, 240).getRGB());
                        if (var40) {
                           GL11.glEnable(3089);
                           RenderUtil.g(var10, var12, var14, var16);
                        }
                     }
                  }
               }
            }

            int var41 = 255
               - (int)Math.max(
                  0.0F,
                  Math.min(
                     255.0F,
                     this.aBd.aLy() < (long)var8
                        ? 255.0F - (float)this.aBd.aLy() * (255.0F / (float)var8)
                        : (float)(this.aBd.aLy() - (long)var8) * (255.0F / (float)var8)
                  )
               );
            if (this.aBd.aLy() <= (long)(var8 * 2)) {
               RenderUtil.c((double)this.aAW.x, (double)this.aAW.y, (double)this.aoq.x, (double)this.aoq.y, (double)this.aBj, acg.aCD.Y(var41));
            }

            this.aAX.qq();

            for (int var42 = 0; var42 <= 8; var42++) {
               double var11 = (double)(var42 * 50);
               RenderUtil.c(
                  (double)this.aAW.x + this.aAX.aBA - var11 / 2.0, (double)(this.aAW.y + this.aoq.y / 2.0F) - var11 / 2.0, var11, ajd.d(this.sj().sk(), 1)
               );
            }

            this.aAX.d((float)var2, (float)var3);
            Runnable var43 = () -> {
               GL11.glDisable(3089);
               GlStateManager.KI();
            };
            var43.run();
            this.b(gh.kV, 2).c(var43);
            Runnable var44 = GL11::glPopMatrix;
            this.b(gh.kV, 2).c(var44);
            this.rI.aX();
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.aBf = new Vector2f((float)var1, (float)var2);
   }

   public void ci() {
      this.aBk = new Vector2d((double)(this.aAW.x + this.aoq.x / 2.0F) * (1.0 - this.aBg), (double)(this.aAW.y + this.aoq.y / 2.0F) * (1.0 - this.aBg));
      GlStateManager.KH();
      if (this.aBg != 1.0) {
         GlStateManager.E(this.aBk.x, this.aBk.y, 0.0);
         GlStateManager.D(this.aBg, this.aBg, 0.0);
      }

      GL11.glEnable(3089);
      RenderUtil.g(
         (double)this.aAW.x * this.aBg + this.aBk.x,
         (double)this.aAW.y * this.aBg + this.aBk.y,
         (double)this.aoq.x * this.aBg,
         (double)(this.aoq.y - 4.0F) * this.aBg
      );
      this.aAZ.qJ();
      this.aAX.ci();
      GL11.glDisable(3089);
      GlStateManager.KI();
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (agt.c((double)this.aAW.x, (double)this.aAW.y, (double)this.aoq.x, 15.0, (double)var1, (double)var2) && this.aBl == null) {
         this.aBb = this.aAW.x - (float)var1;
         this.aBc = this.aAW.y - (float)var2;
         this.dragging = true;
      } else if (agt.c((double)this.aAW.getX(), (double)this.aAW.getY(), (double)this.aoq.getX(), (double)this.aoq.getY(), (double)var1, (double)var2)) {
         if (this.aBl == null) {
            this.aAX.b((float)var1, (float)var2, var3);
         }

         this.aAY.f(var1, var2, var3);
      }

      this.aBl = null;
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      this.dragging = false;
      this.aAY.pr();
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (ahh.isEnabled()) {
         agw var3 = this.pF();
         if (var3 != this.aBp) {
            this.aBo.aX();
            this.aBp = var3;
         }

         if (var3 != null && this.aBo.a(var3, var1, var2)) {
            return;
         }
      }

      if ("abcdefghijklmnopqrstuvwxyz1234567890 ".contains(String.valueOf(var1).toLowerCase()) && this.aAY.qK() && !this.v().pG()) {
         this.a(Category.lf);
      }

      super.keyTyped(var1, var2);
      this.aAY.a(var1, var2);
   }

   private agw pF() {
      try {
         if (this.aAY instanceof acp var1 && !this.pG()) {
            return var1.aDf;
         }

         try {
            if ("com.alan.clients.ui.click.standard.screen.impl.ConfigScreen".equals(this.aAY.getClass().getName())) {
               Field var8 = this.aAY.getClass().getDeclaredField("searchBar");
               var8.setAccessible(true);
               Object var2 = var8.get(this.aAY);
               if (var2 instanceof agw && !this.pG()) {
                  return (agw)var2;
               }
            }
         } catch (Throwable var6) {
         }

         for (abn var10 : this.aBe) {
            for (abw var4 : var10.ql()) {
               if (var4 instanceof acf var5 && var5.aCC != null && var5.aCC.aCi) {
                  return var5.aCC;
               }
            }
         }
      } catch (Throwable var7) {
      }

      return null;
   }

   public void a(Category var1) {
      if (!var1.ee().equals(this.aAY)) {
         this.aBa = this.v().aAY;
         this.aAY = var1.ee();
         this.aBd.aX();
         this.aAY.aT();
         acp var2 = (acp)Category.lf.ee();
         var2.aCP = var2.aG(var2.aDf.getText());
      }
   }

   public void a(ach var1) {
      if (!this.aAY.getClass().getSimpleName().equals(var1.getClass().getSimpleName())) {
         this.aBa = this.v().aAY;
         this.aAY = var1;
         this.aBd.aX();
         this.aAY.aT();
         acp var2 = (acp)Category.lf.ee();
         var2.aCP = var2.aG(var2.aDf.getText());
      }
   }

   public boolean pG() {
      for (abn var2 : this.aBe) {
         for (abw var4 : var2.ql()) {
            if (var4 instanceof acf && var4.atb != null && ((acf)var4).aCC.aCi && !((acf)var4).aCC.aMJ.T(50L)) {
               return true;
            }

            if (var4 instanceof acd && ((acd)var4).aCA.ux() && !((acd)var4).aCA.aMJ.T(50L)) {
               return true;
            }

            if (var4 instanceof aby && ((aby)var4).aCg.ux() && !((aby)var4).aCg.aMJ.T(50L)) {
               return true;
            }
         }
      }

      return false;
   }

   @Generated
   public Vector2f pH() {
      return this.aAW;
   }

   @Generated
   public Vector2f pI() {
      return this.aoq;
   }

   @Generated
   public abp pJ() {
      return this.aAX;
   }

   @Generated
   public ach pK() {
      return this.aAY;
   }

   @Generated
   public ach pL() {
      return this.aAZ;
   }

   @Generated
   public ach pM() {
      return this.aBa;
   }

   @Generated
   public float pN() {
      return this.aBb;
   }

   @Generated
   public float pO() {
      return this.aBc;
   }

   @Generated
   public boolean pP() {
      return this.dragging;
   }

   @Generated
   public rip.vantage.commons.util.time.a pQ() {
      return this.aBd;
   }

   @Generated
   public rip.vantage.commons.util.time.a mz() {
      return this.rI;
   }

   @Generated
   public ConcurrentLinkedQueue<abn> pR() {
      return this.aBe;
   }

   @Generated
   public Vector2f pS() {
      return this.aBf;
   }

   @Generated
   public double pT() {
      return this.aBg;
   }

   @Generated
   public double pU() {
      return this.aBh;
   }

   @Generated
   public double pV() {
      return this.aBi;
   }

   @Generated
   public int pW() {
      return this.aBj;
   }

   @Generated
   public Vector2d pX() {
      return this.aBk;
   }

   @Generated
   public abw pY() {
      return this.aBl;
   }

   @Generated
   public Vector2f pZ() {
      return this.aBm;
   }

   @Generated
   public afq nq() {
      return this.hB;
   }

   @Generated
   public afq qa() {
      return this.aBn;
   }

   @Generated
   public ahg qb() {
      return this.aBo;
   }

   @Generated
   public agw qc() {
      return this.aBp;
   }

   @Generated
   public gf qd() {
      return this.aBq;
   }

   @Generated
   public dk<Event_fl> qe() {
      return this.aBr;
   }
}
