package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.util.b;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class f extends bp {
   private String bop = "";
   private int boq = -1;
   private boolean bor;
   private boolean bos;
   private int bot;
   private final List<String> bou = Lists.newArrayList();
   protected cq bov;
   private String bow = "";
   private static final net.minecraft.client.d box = net.minecraft.client.d.BL();

   public f() {
   }

   public f(String var1) {
      this.bow = var1;
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.boq = box.bky.Fk().FF().size();
      this.bov = new cq(0, this.fontRendererObj, 4, this.height - 12, this.width - 4, 12);
      this.bov.bV(100);
      this.bov.ag(false);
      this.bov.ah(true);
      this.bov.bX(this.bow);
      this.bov.ai(false);
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      box.bky.Fk().FG();
   }

   @Override
   public void updateScreen() {
      this.bov.GN();
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      super.keyTyped(var1, var2);
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         if (var1 > 1) {
            var1 = 1;
         }

         if (var1 < -1) {
            var1 = -1;
         }

         if (!isShiftKeyDown()) {
            var1 *= 2;
         }

         box.bky.Fk().scroll(var1);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
   }

   @Override
   protected void setText(String var1, boolean var2) {
      if (var2) {
         this.bov.bX(var1);
      } else {
         this.bov.cW(var1);
      }
   }

   public void EG() {
      if (this.bor) {
         this.bov.bR(this.bov.a(-1, this.bov.GT(), false) - this.bov.GT());
         if (this.bot >= this.bou.size()) {
            this.bot = 0;
         }
      } else {
         int var1 = this.bov.a(-1, this.bov.GT(), false);
         this.bou.clear();
         this.bot = 0;
         String var2 = this.bov.getText().substring(var1).toLowerCase();
         String var3 = this.bov.getText().substring(0, this.bov.GT());
         this.J(var3, var2);
         if (this.bou.isEmpty()) {
            return;
         }

         this.bor = true;
         this.bov.bR(var1 - this.bov.GT());
      }

      if (this.bou.size() > 1) {
         StringBuilder var4 = new StringBuilder();

         for (String var6 : this.bou) {
            if (var4.length() > 0) {
               var4.append(", ");
            }

            var4.append(var6);
         }

         box.bky.Fk().a(new net.minecraft.util.s(var4.toString()), 1);
      }

      this.bov.cW(this.bou.get(this.bot++));
   }

   private void J(String var1, String var2) {
      if (!var1.startsWith(".") && var1.length() >= 1) {
         b var3 = null;
         if (box.bkA != null && box.bkA.dCK == net.minecraft.util.cf.dCO) {
            var3 = box.bkA.dh();
         }

         box.bki.bnB.u(new net.minecraft.network.play.client.x(var1, var3));
         this.bos = true;
      }
   }

   public void bz(int var1) {
      int var2 = this.boq + var1;
      int var3 = box.bky.Fk().FF().size();
      var2 = net.minecraft.util.bt.F(var2, 0, var3);
      if (var2 != this.boq) {
         if (var2 == var3) {
            this.boq = var3;
            this.bov.bX(this.bop);
         } else {
            if (this.boq == var3) {
               this.bop = this.bov.getText();
            }

            this.bov.bX(box.bky.Fk().FF().get(var2));
            this.boq = var2;
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
   }

   public void h(String[] var1) {
      if (this.bos) {
         this.bor = false;
         this.bou.clear();

         for (String var5 : var1) {
            if (var5.length() > 0) {
               this.bou.add(var5);
            }
         }

         String var6 = this.bov.getText().substring(this.bov.a(-1, this.bov.GT(), false));
         String var7 = StringUtils.getCommonPrefix(var1);
         if (var7.length() > 0 && !var6.equalsIgnoreCase(var7)) {
            this.bov.bR(this.bov.a(-1, this.bov.GT(), false) - this.bov.GT());
            this.bov.cW(var7);
         } else if (this.bou.size() > 0) {
            this.bor = true;
            this.EG();
         }
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }
}
