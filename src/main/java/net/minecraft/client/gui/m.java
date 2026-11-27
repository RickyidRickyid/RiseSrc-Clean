package net.minecraft.client.gui;

import java.util.Random;
import net.minecraft.client.resources.I18n;
import net.minecraft.world.storage.c;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.input.Keyboard;

public class m extends bp {
   private final bp bpc;
   private cq bpd;
   private cq bpe;
   private String bpf;
   private String bpg = "survival";
   private String bph;
   private boolean bpi = true;
   private boolean bpj;
   private boolean bpk;
   private boolean bpl;
   private boolean bpm;
   private boolean bpn;
   private boolean bpo;
   private GuiButton bpp;
   private GuiButton bpq;
   private GuiButton bpr;
   private GuiButton bps;
   private GuiButton bpt;
   private GuiButton bpu;
   private GuiButton bpv;
   private String bpw;
   private String bpx;
   private String bpy;
   private String bpz;
   private int aEd;
   public String bpA = "";
   private static final String[] bpB = new String[]{
      "CON",
      "COM",
      "PRN",
      "AUX",
      "CLOCK$",
      "NUL",
      "COM1",
      "COM2",
      "COM3",
      "COM4",
      "COM5",
      "COM6",
      "COM7",
      "COM8",
      "COM9",
      "LPT1",
      "LPT2",
      "LPT3",
      "LPT4",
      "LPT5",
      "LPT6",
      "LPT7",
      "LPT8",
      "LPT9"
   };

   public m(bp var1) {
      this.bpc = var1;
      this.bpy = "";
      this.bpz = I18n.b("selectWorld.newWorld");
   }

   @Override
   public void updateScreen() {
      this.bpd.GN();
      this.bpe.GN();
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 155, this.height - 28, 150, 20, I18n.b("selectWorld.create")));
      this.buttonList.add(new GuiButton(1, this.width / 2 + 5, this.height - 28, 150, 20, I18n.b("gui.cancel")));
      this.buttonList.add(this.bpp = new GuiButton(2, this.width / 2 - 75, 115, 150, 20, I18n.b("selectWorld.gameMode")));
      this.buttonList.add(this.bpq = new GuiButton(3, this.width / 2 - 75, 187, 150, 20, I18n.b("selectWorld.moreWorldOptions")));
      this.buttonList.add(this.bpr = new GuiButton(4, this.width / 2 - 155, 100, 150, 20, I18n.b("selectWorld.mapFeatures")));
      this.bpr.visible = false;
      this.buttonList.add(this.bps = new GuiButton(7, this.width / 2 + 5, 151, 150, 20, I18n.b("selectWorld.bonusItems")));
      this.bps.visible = false;
      this.buttonList.add(this.bpt = new GuiButton(5, this.width / 2 + 5, 100, 150, 20, I18n.b("selectWorld.mapType")));
      this.bpt.visible = false;
      this.buttonList.add(this.bpu = new GuiButton(6, this.width / 2 - 155, 151, 150, 20, I18n.b("selectWorld.allowCommands")));
      this.bpu.visible = false;
      this.buttonList.add(this.bpv = new GuiButton(8, this.width / 2 + 5, 120, 150, 20, I18n.b("selectWorld.customizeType")));
      this.bpv.visible = false;
      this.bpd = new cq(9, this.fontRendererObj, this.width / 2 - 100, 60, 200, 20);
      this.bpd.ah(true);
      this.bpd.bX(this.bpz);
      this.bpe = new cq(10, this.fontRendererObj, this.width / 2 - 100, 60, 200, 20);
      this.bpe.bX(this.bpy);
      this.Y(this.bpo);
      this.EQ();
      this.ER();
   }

   private void EQ() {
      this.bpf = this.bpd.getText().trim();

      for (char var4 : net.minecraft.util.l.dxz) {
         this.bpf = this.bpf.replace(var4, '_');
      }

      if (StringUtils.isEmpty(this.bpf)) {
         this.bpf = "World";
      }

      this.bpf = a(aHu.Bn(), this.bpf);
   }

   private void ER() {
      this.bpp.displayString = I18n.b("selectWorld.gameMode") + ": " + I18n.b("selectWorld.gameMode." + this.bpg);
      this.bpw = I18n.b("selectWorld.gameMode." + this.bpg + ".line1");
      this.bpx = I18n.b("selectWorld.gameMode." + this.bpg + ".line2");
      this.bpr.displayString = I18n.b("selectWorld.mapFeatures") + " ";
      if (this.bpi) {
         this.bpr.displayString = this.bpr.displayString + I18n.b("options.on");
      } else {
         this.bpr.displayString = this.bpr.displayString + I18n.b("options.off");
      }

      this.bps.displayString = I18n.b("selectWorld.bonusItems") + " ";
      if (this.bpl && !this.bpm) {
         this.bps.displayString = this.bps.displayString + I18n.b("options.on");
      } else {
         this.bps.displayString = this.bps.displayString + I18n.b("options.off");
      }

      this.bpt.displayString = I18n.b("selectWorld.mapType") + " " + I18n.b(net.minecraft.world.ap.dHS[this.aEd].axv());
      this.bpu.displayString = I18n.b("selectWorld.allowCommands") + " ";
      if (this.bpj && !this.bpm) {
         this.bpu.displayString = this.bpu.displayString + I18n.b("options.on");
      } else {
         this.bpu.displayString = this.bpu.displayString + I18n.b("options.off");
      }
   }

   public static String a(c var0, String var1) {
      var1 = var1.replaceAll("[\\./\"]", "_");

      for (String var5 : bpB) {
         if (var1.equalsIgnoreCase(var5)) {
            var1 = "_" + var1 + "_";
         }
      }

      while (var0.gM(var1) != null) {
         var1 = var1 + "-";
      }

      return var1;
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 1) {
            aHu.a(this.bpc);
         } else if (var1.id == 0) {
            aHu.a(null);
            if (this.bpn) {
               return;
            }

            this.bpn = true;
            long var2 = new Random().nextLong();
            String var4 = this.bpe.getText();
            if (!StringUtils.isEmpty(var4)) {
               try {
                  long var5 = Long.parseLong(var4);
                  if (var5 != 0L) {
                     var2 = var5;
                  }
               } catch (NumberFormatException var7) {
                  var2 = (long)var4.hashCode();
               }
            }

            net.minecraft.world.ao var8 = net.minecraft.world.ao.gE(this.bpg);
            net.minecraft.world.an var6 = new net.minecraft.world.an(var2, var8, this.bpi, this.bpm, net.minecraft.world.ap.dHS[this.aEd]);
            var6.gD(this.bpA);
            if (this.bpl && !this.bpm) {
               var6.axj();
            }

            if (this.bpj && !this.bpm) {
               var6.axk();
            }

            aHu.a(this.bpf, this.bpd.getText().trim(), var6);
         } else if (var1.id == 3) {
            this.ET();
         } else if (var1.id == 2) {
            if (this.bpg.equals("survival")) {
               if (!this.bpk) {
                  this.bpj = false;
               }

               this.bpm = false;
               this.bpg = "hardcore";
               this.bpm = true;
               this.bpu.enabled = false;
               this.bps.enabled = false;
               this.ER();
            } else if (this.bpg.equals("hardcore")) {
               if (!this.bpk) {
                  this.bpj = true;
               }

               this.bpm = false;
               this.bpg = "creative";
               this.ER();
               this.bpm = false;
               this.bpu.enabled = true;
               this.bps.enabled = true;
            } else {
               if (!this.bpk) {
                  this.bpj = false;
               }

               this.bpg = "survival";
               this.ER();
               this.bpu.enabled = true;
               this.bps.enabled = true;
               this.bpm = false;
            }

            this.ER();
         } else if (var1.id == 4) {
            this.bpi = !this.bpi;
            this.ER();
         } else if (var1.id == 7) {
            this.bpl = !this.bpl;
            this.ER();
         } else if (var1.id == 5) {
            this.aEd++;
            if (this.aEd >= net.minecraft.world.ap.dHS.length) {
               this.aEd = 0;
            }

            while (!this.ES()) {
               this.aEd++;
               if (this.aEd >= net.minecraft.world.ap.dHS.length) {
                  this.aEd = 0;
               }
            }

            this.bpA = "";
            this.ER();
            this.Y(this.bpo);
         } else if (var1.id == 6) {
            this.bpk = true;
            this.bpj = !this.bpj;
            this.ER();
         } else if (var1.id == 8) {
            if (net.minecraft.world.ap.dHS[this.aEd] == net.minecraft.world.ap.dHU) {
               aHu.a(new k(this, this.bpA));
            } else {
               aHu.a(new p(this, this.bpA));
            }
         }
      }
   }

   private boolean ES() {
      net.minecraft.world.ap var1 = net.minecraft.world.ap.dHS[this.aEd];
      return var1 != null && var1.axy() && (var1 != net.minecraft.world.ap.dHY || isShiftKeyDown());
   }

   private void ET() {
      this.Y(!this.bpo);
   }

   private void Y(boolean var1) {
      this.bpo = var1;
      if (net.minecraft.world.ap.dHS[this.aEd] == net.minecraft.world.ap.dHY) {
         this.bpp.visible = !this.bpo;
         this.bpp.enabled = false;
         if (this.bph == null) {
            this.bph = this.bpg;
         }

         this.bpg = "spectator";
         this.bpr.visible = false;
         this.bps.visible = false;
         this.bpt.visible = this.bpo;
         this.bpu.visible = false;
         this.bpv.visible = false;
      } else {
         this.bpp.visible = !this.bpo;
         this.bpp.enabled = true;
         if (this.bph != null) {
            this.bpg = this.bph;
            this.bph = null;
         }

         this.bpr.visible = this.bpo && net.minecraft.world.ap.dHS[this.aEd] != net.minecraft.world.ap.dHX;
         this.bps.visible = this.bpo;
         this.bpt.visible = this.bpo;
         this.bpu.visible = this.bpo;
         this.bpv.visible = this.bpo
            && (net.minecraft.world.ap.dHS[this.aEd] == net.minecraft.world.ap.dHU || net.minecraft.world.ap.dHS[this.aEd] == net.minecraft.world.ap.dHX);
      }

      this.ER();
      if (this.bpo) {
         this.bpq.displayString = I18n.b("gui.done");
      } else {
         this.bpq.displayString = I18n.b("selectWorld.moreWorldOptions");
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (this.bpd.GV() && !this.bpo) {
         this.bpd.f(var1, var2);
         this.bpz = this.bpd.getText();
      } else if (this.bpe.GV() && this.bpo) {
         this.bpe.f(var1, var2);
         this.bpy = this.bpe.getText();
      }

      if (var2 == 28 || var2 == 156) {
         this.actionPerformed(this.buttonList.get(0));
      }

      this.buttonList.get(0).enabled = this.bpd.getText().length() > 0;
      this.EQ();
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      if (this.bpo) {
         this.bpe.mouseClicked(var1, var2, var3);
      } else {
         this.bpd.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("selectWorld.create"), this.width / 2, 20, -1);
      if (this.bpo) {
         this.drawString(this.fontRendererObj, I18n.b("selectWorld.enterSeed"), this.width / 2 - 100, 47, -6250336);
         this.drawString(this.fontRendererObj, I18n.b("selectWorld.seedInfo"), this.width / 2 - 100, 85, -6250336);
         if (this.bpr.visible) {
            this.drawString(this.fontRendererObj, I18n.b("selectWorld.mapFeatures.info"), this.width / 2 - 150, 122, -6250336);
         }

         if (this.bpu.visible) {
            this.drawString(this.fontRendererObj, I18n.b("selectWorld.allowCommands.info"), this.width / 2 - 150, 172, -6250336);
         }

         this.bpe.GR();
         if (net.minecraft.world.ap.dHS[this.aEd].axC()) {
            this.fontRendererObj
               .a(I18n.b(net.minecraft.world.ap.dHS[this.aEd].axw()), this.bpt.xPosition + 2, this.bpt.yPosition + 22, this.bpt.getButtonWidth(), 10526880);
         }
      } else {
         this.drawString(this.fontRendererObj, I18n.b("selectWorld.enterName"), this.width / 2 - 100, 47, -6250336);
         this.drawString(this.fontRendererObj, I18n.b("selectWorld.resultFolder") + " " + this.bpf, this.width / 2 - 100, 85, -6250336);
         this.bpd.GR();
         this.drawString(this.fontRendererObj, this.bpw, this.width / 2 - 100, 137, -6250336);
         this.drawString(this.fontRendererObj, this.bpx, this.width / 2 - 100, 149, -6250336);
      }

      super.drawScreen(var1, var2, var3);
   }

   public void a(net.minecraft.world.storage.o var1) {
      this.bpz = I18n.b("selectWorld.newWorld.copyOf", var1.alZ());
      this.bpy = var1.awp() + "";
      this.aEd = var1.axo().axB();
      this.bpA = var1.aAy();
      this.bpi = var1.axn();
      this.bpj = var1.axp();
      if (var1.aAh()) {
         this.bpg = "hardcore";
      } else if (var1.IR().axs()) {
         this.bpg = "survival";
      } else if (var1.IR().amT()) {
         this.bpg = "creative";
      }
   }
}
