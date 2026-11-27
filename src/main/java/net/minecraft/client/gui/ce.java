package net.minecraft.client.gui;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.world.storage.c;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ce extends bp implements cv {
   private static final Logger bvS = LogManager.getLogger();
   final DateFormat bvT = new SimpleDateFormat();
   protected bp boL;
   protected String bvU = "Select world";
   private boolean bvV;
   int bvW;
   List<net.minecraft.world.storage.j> bvX;
   private cf bvY;
   String bvZ;
   String bwa;
   final String[] bwb = new String[4];
   private boolean bwc;
   GuiButton bwd;
   GuiButton bwe;
   GuiButton bwf;
   GuiButton bwg;

   public ce(bp var1) {
      this.boL = var1;
   }

   @Override
   public void initGui() {
      this.bvU = I18n.b("selectWorld.title");

      try {
         this.GA();
      } catch (net.minecraft.client.a var2) {
         bvS.error("Couldn't load level list", (Throwable)var2);
         aHu.a(new t("Unable to load worlds", var2.getMessage()));
         return;
      }

      this.bvZ = I18n.b("selectWorld.world");
      this.bwa = I18n.b("selectWorld.conversion");
      this.bwb[net.minecraft.world.ao.dHN.axq()] = I18n.b("gameMode.survival");
      this.bwb[net.minecraft.world.ao.dHO.axq()] = I18n.b("gameMode.creative");
      this.bwb[net.minecraft.world.ao.dHP.axq()] = I18n.b("gameMode.adventure");
      this.bwb[net.minecraft.world.ao.dHQ.axq()] = I18n.b("gameMode.spectator");
      this.bvY = new cf(this, aHu);
      this.bvY.registerScrollButtons(4, 5);
      this.GB();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.bvY.handleMouseInput();
   }

   private void GA() {
      c var1 = aHu.Bn();
      this.bvX = var1.ayF();
      Collections.sort(this.bvX);
      this.bvW = -1;
   }

   protected String bL(int var1) {
      return this.bvX.get(var1).aAp();
   }

   protected String bM(int var1) {
      String var2 = this.bvX.get(var1).getDisplayName();
      if (StringUtils.isEmpty(var2)) {
         var2 = I18n.b("selectWorld.world") + " " + (var1 + 1);
      }

      return var2;
   }

   public void GB() {
      this.buttonList.add(this.bwe = new GuiButton(1, this.width / 2 - 154, this.height - 52, 150, 20, I18n.b("selectWorld.select")));
      this.buttonList.add(new GuiButton(3, this.width / 2 + 4, this.height - 52, 150, 20, I18n.b("selectWorld.create")));
      this.buttonList.add(this.bwf = new GuiButton(6, this.width / 2 - 154, this.height - 28, 72, 20, I18n.b("selectWorld.rename")));
      this.buttonList.add(this.bwd = new GuiButton(2, this.width / 2 - 76, this.height - 28, 72, 20, I18n.b("selectWorld.delete")));
      this.buttonList.add(this.bwg = new GuiButton(7, this.width / 2 + 4, this.height - 28, 72, 20, I18n.b("selectWorld.recreate")));
      this.buttonList.add(new GuiButton(0, this.width / 2 + 82, this.height - 28, 72, 20, I18n.b("gui.cancel")));
      this.bwe.enabled = false;
      this.bwd.enabled = false;
      this.bwf.enabled = false;
      this.bwg.enabled = false;
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 2) {
            String var2 = this.bM(this.bvW);
            if (var2 != null) {
               this.bwc = true;
               cu var3 = a(this, var2, this.bvW);
               aHu.a(var3);
            }
         } else if (var1.id == 1) {
            this.bN(this.bvW);
         } else if (var1.id == 3) {
            aHu.a(new m(this));
         } else if (var1.id == 6) {
            aHu.a(new bk(this, this.bL(this.bvW)));
         } else if (var1.id == 0) {
            aHu.a(this.boL);
         } else if (var1.id == 7) {
            m var5 = new m(this);
            net.minecraft.world.storage.d var6 = aHu.Bn().q(this.bL(this.bvW), false);
            net.minecraft.world.storage.o var4 = var6.aAj();
            var6.bf();
            var5.a(var4);
            aHu.a(var5);
         } else {
            this.bvY.actionPerformed(var1);
         }
      }
   }

   public void bN(int var1) {
      aHu.a(null);
      if (!this.bvV) {
         this.bvV = true;
         String var2 = this.bL(var1);
         if (var2 == null) {
            var2 = "World" + var1;
         }

         String var3 = this.bM(var1);
         if (var3 == null) {
            var3 = "World" + var1;
         }

         if (aHu.Bn().gP(var2)) {
            aHu.a(var2, var3, null);
         }
      }
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (this.bwc) {
         this.bwc = false;
         if (var1) {
            c var3 = aHu.Bn();
            var3.ayH();
            var3.gO(this.bL(var2));

            try {
               this.GA();
            } catch (net.minecraft.client.a var5) {
               bvS.error("Couldn't load level list", (Throwable)var5);
            }
         }

         aHu.a(this);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.bvY.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, this.bvU, this.width / 2, 20, 16777215);
      super.drawScreen(var1, var2, var3);
   }

   public static cu a(cv var0, String var1, int var2) {
      String var3 = I18n.b("selectWorld.deleteQuestion");
      String var4 = "'" + var1 + "' " + I18n.b("selectWorld.deleteWarning");
      String var5 = I18n.b("selectWorld.deleteButton");
      String var6 = I18n.b("gui.cancel");
      return new cu(var0, var3, var4, var5, var6, var2);
   }
}
