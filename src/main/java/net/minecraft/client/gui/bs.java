package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.gson.JsonParseException;
import hackclient.rise.RiseFontRenderer;
import io.netty.buffer.Unpooled;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.b;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

public class bs extends bp {
   private static final Logger buI = LogManager.getLogger();
   static final ResourceLocation buJ = new ResourceLocation("textures/gui/book.png");
   private final EntityPlayer buK;
   private final ItemStack buL;
   private final boolean buM;
   private boolean buN;
   private boolean buO;
   private int buP;
   private final int buQ = 192;
   private final int buR = 192;
   private int buS = 1;
   private int buT;
   private net.minecraft.nbt.v buU;
   private String buV = "";
   private List<net.minecraft.util.ba> buW;
   private int buX = -1;
   private bt buY;
   private bt buZ;
   private GuiButton bva;
   private GuiButton bvb;
   private GuiButton bvc;
   private GuiButton bvd;

   public bs(EntityPlayer var1, ItemStack var2, boolean var3) {
      this.buK = var1;
      this.buL = var2;
      this.buM = var3;
      if (var2.aeV()) {
         net.minecraft.nbt.n var4 = var2.aeW();
         this.buU = var4.D("pages", 8);
         if (this.buU != null) {
            this.buU = (net.minecraft.nbt.v)this.buU.afs();
            this.buS = this.buU.afE();
            if (this.buS < 1) {
               this.buS = 1;
            }
         }
      }

      if (this.buU == null && var3) {
         this.buU = new net.minecraft.nbt.v();
         this.buU.a(new net.minecraft.nbt.z(""));
         this.buS = 1;
      }
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      this.buP++;
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      Keyboard.enableRepeatEvents(true);
      if (this.buM) {
         this.buttonList.add(this.bvb = new GuiButton(3, this.width / 2 - 100, 4 + 192, 98, 20, I18n.b("book.signButton")));
         this.buttonList.add(this.bva = new GuiButton(0, this.width / 2 + 2, 4 + 192, 98, 20, I18n.b("gui.done")));
         this.buttonList.add(this.bvc = new GuiButton(5, this.width / 2 - 100, 4 + 192, 98, 20, I18n.b("book.finalizeButton")));
         this.buttonList.add(this.bvd = new GuiButton(4, this.width / 2 + 2, 4 + 192, 98, 20, I18n.b("gui.cancel")));
      } else {
         this.buttonList.add(this.bva = new GuiButton(0, this.width / 2 - 100, 4 + 192, 200, 20, I18n.b("gui.done")));
      }

      int var1 = (this.width - 192) / 2;
      byte var2 = 2;
      this.buttonList.add(this.buY = new bt(1, var1 + 120, 156, true));
      this.buttonList.add(this.buZ = new bt(2, var1 + 38, 156, false));
      this.Go();
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   private void Go() {
      this.buY.visible = !this.buO && (this.buT < this.buS - 1 || this.buM);
      this.buZ.visible = !this.buO && this.buT > 0;
      this.bva.visible = !this.buM || !this.buO;
      if (this.buM) {
         this.bvb.visible = !this.buO;
         this.bvd.visible = this.buO;
         this.bvc.visible = this.buO;
         this.bvc.enabled = this.buV.trim().length() > 0;
      }
   }

   private void af(boolean var1) {
      if (this.buM && this.buN && this.buU != null) {
         while (this.buU.afE() > 1) {
            String var2 = this.buU.gm(this.buU.afE() - 1);
            if (var2.length() != 0) {
               break;
            }

            this.buU.gh(this.buU.afE() - 1);
         }

         if (this.buL.aeV()) {
            net.minecraft.nbt.n var6 = this.buL.aeW();
            var6.b("pages", this.buU);
         } else {
            this.buL.a("pages", this.buU);
         }

         String var7 = "MC|BEdit";
         if (var1) {
            var7 = "MC|BSign";
            this.buL.a("author", new net.minecraft.nbt.z(this.buK.yH()));
            this.buL.a("title", new net.minecraft.nbt.z(this.buV.trim()));

            for (int var3 = 0; var3 < this.buU.afE(); var3++) {
               String var4 = this.buU.gm(var3);
               net.minecraft.util.s var5 = new net.minecraft.util.s(var4);
               var4 = net.minecraft.util.bb.q(var5);
               this.buU.a(var3, new net.minecraft.nbt.z(var4));
            }

            this.buL.r(Items.cVh);
         }

         net.minecraft.network.ak var8 = new net.minecraft.network.ak(Unpooled.buffer());
         var8.aO(this.buL);
         aHu.BG().u(new net.minecraft.network.play.client.ab(var7, var8));
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 0) {
            aHu.a(null);
            this.af(false);
         } else if (var1.id == 3 && this.buM) {
            this.buO = true;
         } else if (var1.id == 1) {
            if (this.buT < this.buS - 1) {
               this.buT++;
            } else if (this.buM) {
               this.Gp();
               if (this.buT < this.buS - 1) {
                  this.buT++;
               }
            }
         } else if (var1.id == 2) {
            if (this.buT > 0) {
               this.buT--;
            }
         } else if (var1.id == 5 && this.buO) {
            this.af(true);
            aHu.a(null);
         } else if (var1.id == 4 && this.buO) {
            this.buO = false;
         }

         this.Go();
      }
   }

   private void Gp() {
      if (this.buU != null && this.buU.afE() < 50) {
         this.buU.a(new net.minecraft.nbt.z(""));
         this.buS++;
         this.buN = true;
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      super.keyTyped(var1, var2);
      if (this.buM) {
         if (this.buO) {
            this.e(var1, var2);
         } else {
            this.d(var1, var2);
         }
      }
   }

   private void d(char var1, int var2) {
      if (bp.isKeyComboCtrlV(var2)) {
         this.cU(bp.getClipboardString());
      } else {
         switch (var2) {
            case 14:
               String var3 = this.Gq();
               if (var3.length() > 0) {
                  this.cT(var3.substring(0, var3.length() - 1));
               }

               return;
            case 28:
            case 156:
               this.cU("\n");
               return;
            default:
               if (net.minecraft.util.l.o(var1)) {
                  this.cU(Character.toString(var1));
               }
         }
      }
   }

   private void e(char var1, int var2) {
      switch (var2) {
         case 14:
            if (!this.buV.isEmpty()) {
               this.buV = this.buV.substring(0, this.buV.length() - 1);
               this.Go();
            }

            return;
         case 28:
         case 156:
            if (!this.buV.isEmpty()) {
               this.af(true);
               aHu.a(null);
            }

            return;
         default:
            if (this.buV.length() < 16 && net.minecraft.util.l.o(var1)) {
               this.buV = this.buV + var1;
               this.Go();
               this.buN = true;
            }
      }
   }

   private String Gq() {
      return this.buU != null && this.buT >= 0 && this.buT < this.buU.afE() ? this.buU.gm(this.buT) : "";
   }

   private void cT(String var1) {
      if (this.buU != null && this.buT >= 0 && this.buT < this.buU.afE()) {
         this.buU.a(this.buT, new net.minecraft.nbt.z(var1));
         this.buN = true;
      }
   }

   private void cU(String var1) {
      String var2 = this.Gq();
      Object var3 = var2 + var1;
      int var4 = this.fontRendererObj.l(var3 + net.minecraft.util.an.dzb + "_", 118);
      if (var4 <= 128 && var3.length() < 256) {
         this.cT((String)var3);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(buJ);
      int var4 = (this.width - 192) / 2;
      byte var5 = 2;
      this.drawTexturedModalRect((float)var4, 2, 0, 0, 192, 192);
      if (this.buO) {
         Object var6 = this.buV;
         if (this.buM) {
            if (this.buP / 6 % 2 == 0) {
               var6 = var6 + net.minecraft.util.an.dzb + "_";
            } else {
               var6 = var6 + net.minecraft.util.an.dzi + "_";
            }
         }

         String var7 = I18n.b("book.editTitle");
         int var8 = this.fontRendererObj.bQ(var7);
         this.fontRendererObj.a(var7, (double)(var4 + 36 + (116 - var8) / 2), 34.0, 0);
         int var9 = this.fontRendererObj.bQ((String)var6);
         this.fontRendererObj.a((String)var6, (double)(var4 + 36 + (116 - var9) / 2), 50.0, 0);
         Object var10 = I18n.b("book.byAuthor", this.buK.yH());
         int var11 = this.fontRendererObj.bQ((String)var10);
         this.fontRendererObj.a(net.minecraft.util.an.dzj + var10, (double)(var4 + 36 + (116 - var11) / 2), 60.0, 0);
         String var12 = I18n.b("book.finalizeWarning");
         this.fontRendererObj.a(var12, var4 + 36, 82, 116, 0);
      } else {
         String var14 = I18n.b("book.pageIndicator", this.buT + 1, this.buS);
         Object var15 = "";
         if (this.buU != null && this.buT >= 0 && this.buT < this.buU.afE()) {
            var15 = this.buU.gm(this.buT);
         }

         if (this.buM) {
            if (this.fontRendererObj.ue()) {
               var15 = var15 + "_";
            } else if (this.buP / 6 % 2 == 0) {
               var15 = var15 + net.minecraft.util.an.dzb + "_";
            } else {
               var15 = var15 + net.minecraft.util.an.dzi + "_";
            }
         } else if (this.buX != this.buT) {
            if (net.minecraft.item.as.r(this.buL.aeW())) {
               try {
                  net.minecraft.util.ba var16 = net.minecraft.util.bb.gk((String)var15);
                  this.buW = var16 != null ? cr.a(var16, 116, this.fontRendererObj, true, true) : null;
               } catch (JsonParseException var13) {
                  this.buW = null;
               }
            } else {
               net.minecraft.util.s var17 = new net.minecraft.util.s(net.minecraft.util.an.dzf + "* Invalid book tag *");
               this.buW = Lists.newArrayList(var17);
            }

            this.buX = this.buT;
         }

         int var18 = this.fontRendererObj.bQ(var14);
         this.fontRendererObj.a(var14, (double)(var4 - var18 + 192 - 44), 18.0, 0);
         if (this.buW == null) {
            this.fontRendererObj.a((String)var15, var4 + 36, 34, 116, 0);
         } else {
            int var19 = Math.min(128 / RiseFontRenderer.aLi, this.buW.size());

            for (int var20 = 0; var20 < var19; var20++) {
               net.minecraft.util.ba var22 = this.buW.get(var20);
               this.fontRendererObj.a(var22.asc(), (double)(var4 + 36), (double)(34 + var20 * RiseFontRenderer.aLi), 0);
            }

            net.minecraft.util.ba var21 = this.A(var1, var2);
            if (var21 != null) {
               this.handleComponentHover(var21, var1, var2);
            }
         }
      }

      super.drawScreen(var1, var2, var3);
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (var3 == 0) {
         net.minecraft.util.ba var4 = this.A(var1, var2);
         if (this.handleComponentClick(var4)) {
            return;
         }
      }

      super.mouseClicked(var1, var2, var3);
   }

   @Override
   public boolean handleComponentClick(net.minecraft.util.ba var1) {
      net.minecraft.event.a var2 = var1 == null ? null : var1.asb().asn();
      if (var2 == null) {
         return false;
      } else if (var2.adE() == b.cOd) {
         String var6 = var2.Tz();

         try {
            int var4 = Integer.parseInt(var6) - 1;
            if (var4 >= 0 && var4 < this.buS && var4 != this.buT) {
               this.buT = var4;
               this.Go();
               return true;
            }
         } catch (Throwable var5) {
         }

         return false;
      } else {
         boolean var3 = super.handleComponentClick(var1);
         if (var3 && var2.adE() == b.cOa) {
            aHu.a(null);
         }

         return var3;
      }
   }

   public net.minecraft.util.ba A(int var1, int var2) {
      if (this.buW == null) {
         return null;
      } else {
         int var3 = var1 - (this.width - 192) / 2 - 36;
         int var4 = var2 - 2 - 16 - 16;
         if (var3 >= 0 && var4 >= 0) {
            int var5 = Math.min(128 / RiseFontRenderer.aLi, this.buW.size());
            if (var3 <= 116 && var4 < RiseFontRenderer.aLi * var5 + var5) {
               int var6 = var4 / RiseFontRenderer.aLi;
               if (var6 >= 0 && var6 < this.buW.size()) {
                  net.minecraft.util.ba var7 = this.buW.get(var6);
                  int var8 = 0;

                  for (net.minecraft.util.ba var10 : var7) {
                     if (var10 instanceof net.minecraft.util.s) {
                        var8 += aHu.fontRendererObj.bQ(((net.minecraft.util.s)var10).asd());
                        if (var8 > var3) {
                           return var10;
                        }
                     }
                  }
               }

               return null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }
}
