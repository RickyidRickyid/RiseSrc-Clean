package net.minecraft.client.gui;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import de.florianmichael.viamcp.ViaMCP;
import hackclient.rise.aec;
import java.util.List;
import net.minecraft.client.network.b;
import net.minecraft.client.network.c;
import net.minecraft.client.resources.I18n;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

public class aq extends bp implements cv {
   private static final Logger btb = LogManager.getLogger();
   private final net.minecraft.client.network.r btc = new net.minecraft.client.network.r();
   private final bp btd;
   private df bte;
   public static net.minecraft.client.multiplayer.h btf;
   private GuiButton btg;
   private GuiButton bth;
   private GuiButton bti;
   private GuiButton btj;
   private boolean btk;
   private boolean btl;
   private boolean btm;
   private boolean btn;
   private String bto;
   private net.minecraft.client.multiplayer.f btp;
   private c btq;
   private net.minecraft.client.network.d btr;
   private boolean OA;
   public static boolean bts;

   public aq(bp var1) {
      this.btd = var1;
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      if (!this.OA) {
         this.OA = true;
         btf = new net.minecraft.client.multiplayer.h(aHu);
         btf.Iv();
         this.btq = new c();

         try {
            this.btr = new net.minecraft.client.network.d(this.btq);
            this.btr.start();
         } catch (Exception var2) {
            btb.warn("Unable to start LAN server detection: " + var2.getMessage());
         }

         this.bte = new df(this, aHu, this.width, this.height, 32, this.height - 64, 36);
         this.bte.a(btf);
      } else {
         this.bte.setDimensions(this.width, this.height, 32, this.height - 64);
      }

      this.Fy();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.bte.handleMouseInput();
   }

   public void Fy() {
      this.buttonList.add(this.btg = new GuiButton(7, this.width / 2 - 154, this.height - 28, 70, 20, I18n.b("selectServer.edit")));
      this.buttonList.add(this.bti = new GuiButton(2, this.width / 2 - 74, this.height - 28, 70, 20, I18n.b("selectServer.delete")));
      this.buttonList.add(this.bth = new GuiButton(1, this.width / 2 - 154, this.height - 52, 100, 20, I18n.b("selectServer.select")));
      this.buttonList.add(new GuiButton(4, this.width / 2 - 50, this.height - 52, 100, 20, I18n.b("selectServer.direct")));
      this.buttonList.add(new GuiButton(3, this.width / 2 + 4 + 50, this.height - 52, 100, 20, I18n.b("selectServer.add")));
      this.buttonList.add(new GuiButton(8, this.width / 2 + 4, this.height - 28, 70, 20, I18n.b("selectServer.refresh")));
      this.buttonList.add(new GuiButton(0, this.width / 2 + 4 + 76, this.height - 28, 75, 20, I18n.b("gui.cancel")));
      this.bC(this.bte.Hi());
      this.buttonList.add(ViaMCP.INSTANCE.getAsyncVersionSlider());
      byte var1 = 100;
      this.buttonList.add(new GuiButton(9, this.width - var1 - 5, 5, var1, 20, "Server Finder"));
      var1 = 50;
      this.buttonList.add(new GuiButton(10, this.width - var1 - 5, this.height - 28, var1, 20, "Change"));
      this.buttonList.add(this.btj = new GuiButton(11, this.width - var1 - 5, this.height - 52, var1, 20, "Clear"));
      this.btj.enabled = bts;
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      if (this.btq.IL()) {
         List var1 = this.btq.IN();
         this.btq.IM();
         this.bte.q(var1);
      }

      this.btc.Jb();
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      if (this.btr != null) {
         this.btr.interrupt();
         this.btr = null;
      }

      this.btc.Jc();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         aj var2 = this.bte.Hi() < 0 ? null : this.bte.bB(this.bte.Hi());
         if (var1.id == 2 && var2 instanceof dd) {
            String var9 = ((dd)var2).Hh().fc;
            if (var9 != null) {
               this.btk = true;
               String var4 = I18n.b("selectServer.deleteQuestion");
               String var5 = "'" + var9 + "' " + I18n.b("selectServer.deleteWarning");
               String var6 = I18n.b("selectServer.deleteButton");
               String var7 = I18n.b("gui.cancel");
               cu var8 = new cu(this, var4, var5, var6, var7, this.bte.Hi());
               aHu.a(var8);
            }
         } else if (var1.id == 1) {
            this.FA();
         } else if (var1.id == 4) {
            this.btn = true;
            aHu.a(new cc(this, this.btp = new net.minecraft.client.multiplayer.f(I18n.b("selectServer.defaultName"), "", false)));
         } else if (var1.id == 3) {
            this.btl = true;
            aHu.a(new bq(this, this.btp = new net.minecraft.client.multiplayer.f(I18n.b("selectServer.defaultName"), "", false)));
         } else if (var1.id == 7 && var2 instanceof dd) {
            this.btm = true;
            net.minecraft.client.multiplayer.f var3 = ((dd)var2).Hh();
            this.btp = new net.minecraft.client.multiplayer.f(var3.fc, var3.bHf, false);
            this.btp.d(var3);
            aHu.a(new bq(this, this.btp));
         } else if (var1.id == 0) {
            aHu.a(this.btd);
         } else if (var1.id == 8) {
            this.Fz();
         } else if (var1.id == 9) {
            aHu.a(new aec());
         } else if (var1.id == 10) {
            bts = !bts;
            this.btj.enabled = bts;
            btf.Iv();
            this.bte.a(btf);
         } else if (var1.id == 11) {
            btf.Ix();
            btf.Iw();
            this.bte.a(btf);
         }
      }
   }

   private void Fz() {
      aHu.a(new aq(this.btd));
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      aj var3 = this.bte.Hi() < 0 ? null : this.bte.bB(this.bte.Hi());
      if (this.btk) {
         this.btk = false;
         if (var1 && var3 instanceof dd) {
            btf.cm(this.bte.Hi());
            btf.Iw();
            this.bte.ca(-1);
            this.bte.a(btf);
         }

         aHu.a(this);
      } else if (this.btn) {
         this.btn = false;
         if (var1) {
            this.c(this.btp);
         } else {
            aHu.a(this);
         }
      } else if (this.btl) {
         this.btl = false;
         if (var1) {
            btf.e(this.btp);
            btf.Iw();
            this.bte.ca(-1);
            this.bte.a(btf);
         }

         aHu.a(this);
      } else if (this.btm) {
         this.btm = false;
         if (var1 && var3 instanceof dd) {
            net.minecraft.client.multiplayer.f var4 = ((dd)var3).Hh();
            var4.fc = this.btp.fc;
            var4.bHf = this.btp.bHf;
            var4.d(this.btp);
            btf.Iw();
            this.bte.a(btf);
         }

         aHu.a(this);
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      int var3 = this.bte.Hi();
      aj var4 = var3 < 0 ? null : this.bte.bB(var3);
      if (var2 == 63) {
         this.Fz();
      } else if (var3 >= 0) {
         if (var2 == 200) {
            if (isShiftKeyDown()) {
               if (var3 > 0 && var4 instanceof dd) {
                  btf.L(var3, var3 - 1);
                  this.bC(this.bte.Hi() - 1);
                  this.bte.scrollBy(-this.bte.getSlotHeight());
                  this.bte.a(btf);
               }
            } else if (var3 > 0) {
               this.bC(this.bte.Hi() - 1);
               this.bte.scrollBy(-this.bte.getSlotHeight());
               if (this.bte.bB(this.bte.Hi()) instanceof dc) {
                  if (this.bte.Hi() > 0) {
                     this.bC(this.bte.getSize() - 1);
                     this.bte.scrollBy(-this.bte.getSlotHeight());
                  } else {
                     this.bC(-1);
                  }
               }
            } else {
               this.bC(-1);
            }
         } else if (var2 == 208) {
            if (isShiftKeyDown()) {
               if (var3 < btf.Iy() - 1) {
                  btf.L(var3, var3 + 1);
                  this.bC(var3 + 1);
                  this.bte.scrollBy(this.bte.getSlotHeight());
                  this.bte.a(btf);
               }
            } else if (var3 < this.bte.getSize()) {
               this.bC(this.bte.Hi() + 1);
               this.bte.scrollBy(this.bte.getSlotHeight());
               if (this.bte.bB(this.bte.Hi()) instanceof dc) {
                  if (this.bte.Hi() < this.bte.getSize() - 1) {
                     this.bC(this.bte.getSize() + 1);
                     this.bte.scrollBy(this.bte.getSlotHeight());
                  } else {
                     this.bC(-1);
                  }
               }
            } else {
               this.bC(-1);
            }
         } else if (var2 != 28 && var2 != 156) {
            super.keyTyped(var1, var2);
         } else {
            this.actionPerformed(this.buttonList.get(2));
         }
      } else {
         super.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.bto = null;
      this.drawDefaultBackground();
      this.bte.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, I18n.b("multiplayer.title") + (!bts ? " (Normal)" : " (Finder)"), this.width / 2, 20, 16777215);
      super.drawScreen(var1, var2, var3);
      if (this.bto != null) {
         this.drawHoveringText(Lists.newArrayList(Splitter.on("\n").split(this.bto)), var1, var2);
      }
   }

   public void FA() {
      aj var1 = this.bte.Hi() < 0 ? null : this.bte.bB(this.bte.Hi());
      if (var1 instanceof dd) {
         this.c(((dd)var1).Hh());
      } else if (var1 instanceof db) {
         b var2 = ((db)var1).He();
         this.c(new net.minecraft.client.multiplayer.f(var2.II(), var2.IJ(), true));
      }
   }

   private void c(net.minecraft.client.multiplayer.f var1) {
      aHu.a(new net.minecraft.client.multiplayer.b(this, aHu, var1));
   }

   public void bC(int var1) {
      this.bte.ca(var1);
      aj var2 = var1 < 0 ? null : this.bte.bB(var1);
      this.bth.enabled = false;
      this.btg.enabled = false;
      this.bti.enabled = false;
      if (var2 != null && !(var2 instanceof dc)) {
         this.bth.enabled = true;
         if (var2 instanceof dd) {
            this.btg.enabled = true;
            this.bti.enabled = true;
         }
      }
   }

   public net.minecraft.client.network.r FB() {
      return this.btc;
   }

   public void cQ(String var1) {
      this.bto = var1;
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.bte.mouseClicked(var1, var2, var3);
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      super.mouseReleased(var1, var2, var3);
      this.bte.p(var1, var2, var3);
   }

   public net.minecraft.client.multiplayer.h FC() {
      return btf;
   }

   public boolean a(dd var1, int var2) {
      return var2 > 0;
   }

   public boolean b(dd var1, int var2) {
      return var2 < btf.Iy() - 1;
   }

   public void a(dd var1, int var2, boolean var3) {
      int var4 = var3 ? 0 : var2 - 1;
      btf.L(var2, var4);
      if (this.bte.Hi() == var2) {
         this.bC(var4);
      }

      this.bte.a(btf);
   }

   public void b(dd var1, int var2, boolean var3) {
      int var4 = var3 ? btf.Iy() - 1 : var2 + 1;
      btf.L(var2, var4);
      if (this.bte.Hi() == var2) {
         this.bC(var4);
      }

      this.bte.a(btf);
   }
}
