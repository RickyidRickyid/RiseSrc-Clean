package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.c;

public class j extends bp {
   private static final c[] boK = new c[]{c.cnh, c.cni, c.cnF};
   private final bp boL;
   protected String boM = "Controls";
   private final net.minecraft.client.settings.a boN;
   public net.minecraft.client.settings.d boO = null;
   public long sm;
   private ab boP;
   private GuiButton boQ;

   public j(bp var1, net.minecraft.client.settings.a var2) {
      this.boL = var1;
      this.boN = var2;
   }

   @Override
   public void initGui() {
      this.boP = new ab(this, aHu);
      this.buttonList.add(new GuiButton(200, this.width / 2 - 155, this.height - 29, 150, 20, I18n.b("gui.done")));
      this.buttonList.add(this.boQ = new GuiButton(201, this.width / 2 - 155 + 160, this.height - 29, 150, 20, I18n.b("controls.resetAll")));
      this.boM = I18n.b("controls.title");
      int var1 = 0;

      for (c var5 : boK) {
         if (var5.RH()) {
            this.buttonList.add(new at(var5.RJ(), this.width / 2 - 155 + var1 % 2 * 160, 18 + 24 * (var1 >> 1), var5));
         } else {
            this.buttonList.add(new as(var5.RJ(), this.width / 2 - 155 + var1 % 2 * 160, 18 + 24 * (var1 >> 1), var5, this.boN.c(var5)));
         }

         var1++;
      }
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.boP.handleMouseInput();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 200) {
         aHu.a(this.boL);
      } else if (var1.id == 201) {
         for (net.minecraft.client.settings.d var5 : aHu.aLB.clj) {
            var5.eb(var5.RV());
         }

         net.minecraft.client.settings.d.RO();
      } else if (var1.id < 100 && var1 instanceof as) {
         this.boN.a(((as)var1).FM(), 1);
         var1.displayString = this.boN.c(c.dZ(var1.id));
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (this.boO != null) {
         this.boN.a(this.boO, -100 + var3);
         this.boO = null;
         net.minecraft.client.settings.d.RO();
      } else if (var3 != 0 || !this.boP.mouseClicked(var1, var2, var3)) {
         super.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      if (var3 != 0 || !this.boP.p(var1, var2, var3)) {
         super.mouseReleased(var1, var2, var3);
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (this.boO != null) {
         if (var2 == 1) {
            this.boN.a(this.boO, 0);
         } else if (var2 != 0) {
            this.boN.a(this.boO, var2);
         } else if (var1 > 0) {
            this.boN.a(this.boO, var1 + 256);
         }

         this.boO = null;
         this.sm = net.minecraft.client.d.BV();
         net.minecraft.client.settings.d.RO();
      } else {
         super.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.boP.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, this.boM, this.width / 2, 8, 16777215);
      boolean var4 = true;

      for (net.minecraft.client.settings.d var8 : this.boN.clj) {
         if (var8.cO() != var8.RV()) {
            var4 = false;
            break;
         }
      }

      this.boQ.enabled = !var4;
      super.drawScreen(var1, var2, var3);
   }
}
