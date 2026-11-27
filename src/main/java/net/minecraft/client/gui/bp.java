package net.minecraft.client.gui;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import hackclient.rise.Event_ds;
import hackclient.rise.Event_dt;
import hackclient.rise.Event_du;
import hackclient.rise.RiseFontRenderer;
import hackclient.rise.aeh;
import hackclient.rise.ahh;
import hackclient.rise.aho;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.event.c;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.b;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public abstract class bp extends Gui implements aeh, cv {
   private static final Logger LOGGER = LogManager.getLogger();
   private static final Set<String> PROTOCOLS = Sets.newHashSet(new String[]{"http", "https"});
   private static final Splitter NEWLINE_SPLITTER = Splitter.on('\n');
   protected RenderItem itemRender;
   public int width;
   public int height;
   protected List<GuiButton> buttonList = Lists.newArrayList();
   protected List<ae> labelList = Lists.newArrayList();
   public boolean allowUserInput;
   protected RiseFontRenderer fontRendererObj;
   private GuiButton selectedButton;
   private int eventButton;
   private long lastMouseEvent;
   private int touchValue;
   private URI clickedLinkURI;

   public void drawScreen(int var1, int var2, float var3) {
      for (int var4 = 0; var4 < this.buttonList.size(); var4++) {
         this.buttonList.get(var4).drawButton(aHu, var1, var2);
      }

      for (int var5 = 0; var5 < this.labelList.size(); var5++) {
         this.labelList.get(var5).a(aHu, var1, var2);
      }
   }

   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         aHu.a(null);
         if (aHu.bkp == null) {
            aHu.Bw();
         }
      }
   }

   public static String getClipboardString() {
      try {
         Transferable var0 = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
         if (var0 != null && var0.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            return (String)var0.getTransferData(DataFlavor.stringFlavor);
         }
      } catch (Exception var1) {
      }

      return "";
   }

   public static void setClipboardString(String var0) {
      if (!StringUtils.isEmpty(var0)) {
         try {
            StringSelection var1 = new StringSelection(var0);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(var1, null);
         } catch (Exception var2) {
         }
      }
   }

   protected void renderToolTip(ItemStack var1, int var2, int var3) {
      List var4 = var1.d(aHu.bki, aHu.aLB.ckj);

      for (int var5 = 0; var5 < var4.size(); var5++) {
         if (var5 == 0) {
            var4.set(var5, var1.afb().cYv + (String)var4.get(var5));
         } else {
            var4.set(var5, net.minecraft.util.an.dzi + (String)var4.get(var5));
         }
      }

      this.drawHoveringText(var4, var2, var3);
   }

   protected void drawCreativeTabHoveringText(String var1, int var2, int var3) {
      this.drawHoveringText(Collections.singletonList(var1), var2, var3);
   }

   protected void drawHoveringText(List<String> var1, int var2, int var3) {
      if (!var1.isEmpty()) {
         GlStateManager.KF();
         RenderHelper.LR();
         GlStateManager.Km();
         GlStateManager.Kp();
         int var4 = 0;

         for (String var6 : var1) {
            if (var6 != null) {
               int var7 = aHu.fontRendererObj.bQ(var6);
               if (var7 > var4) {
                  var4 = var7;
               }
            }
         }

         int var13 = var2 + 12;
         int var14 = var3 - 12;
         int var15 = 8;
         if (var1.size() > 1) {
            var15 += 2 + (var1.size() - 1) * 10;
         }

         if (var13 + var4 > this.width) {
            var13 -= 28 + var4;
         }

         if (var14 + var15 + 6 > this.height) {
            var14 = this.height - var15 - 6;
         }

         zLevel = 300.0F;
         this.itemRender.zLevel = 300.0F;
         int var8 = -267386864;
         this.drawGradientRect(var13 - 3, var14 - 4, var13 + var4 + 3, var14 - 3, -267386864, -267386864);
         this.drawGradientRect(var13 - 3, var14 + var15 + 3, var13 + var4 + 3, var14 + var15 + 4, -267386864, -267386864);
         this.drawGradientRect(var13 - 3, var14 - 3, var13 + var4 + 3, var14 + var15 + 3, -267386864, -267386864);
         this.drawGradientRect(var13 - 4, var14 - 3, var13 - 3, var14 + var15 + 3, -267386864, -267386864);
         this.drawGradientRect(var13 + var4 + 3, var14 - 3, var13 + var4 + 4, var14 + var15 + 3, -267386864, -267386864);
         int var9 = 1347420415;
         int var10 = 1344798847;
         this.drawGradientRect(var13 - 3, var14 - 3 + 1, var13 - 3 + 1, var14 + var15 + 3 - 1, 1347420415, 1344798847);
         this.drawGradientRect(var13 + var4 + 2, var14 - 3 + 1, var13 + var4 + 3, var14 + var15 + 3 - 1, 1347420415, 1344798847);
         this.drawGradientRect(var13 - 3, var14 - 3, var13 + var4 + 3, var14 - 3 + 1, 1347420415, 1347420415);
         this.drawGradientRect(var13 - 3, var14 + var15 + 2, var13 + var4 + 3, var14 + var15 + 3, 1344798847, 1344798847);

         for (int var11 = 0; var11 < var1.size(); var11++) {
            String var12 = (String)var1.get(var11);
            this.fontRendererObj.b(var12, (double)((float)var13), (double)((float)var14), -1);
            if (var11 == 0) {
               var14 += 2;
            }

            var14 += 10;
         }

         zLevel = 0.0F;
         this.itemRender.zLevel = 0.0F;
         GlStateManager.Kl();
         GlStateManager.Kq();
         RenderHelper.LS();
         GlStateManager.KE();
      }
   }

   public void handleComponentHover(net.minecraft.util.ba var1, int var2, int var3) {
      if (var1 != null && var1.asb().aso() != null) {
         c var4 = var1.asb().aso();
         if (var4.adI() == net.minecraft.event.d.cOm) {
            ItemStack var5 = null;

            try {
               net.minecraft.nbt.n var6 = b.eC(var4.adJ().asc());
               if (var6 != null) {
                  var5 = ItemStack.s(var6);
               }
            } catch (net.minecraft.nbt.i var11) {
            }

            if (var5 != null) {
               this.renderToolTip(var5, var2, var3);
            } else {
               this.drawCreativeTabHoveringText(net.minecraft.util.an.dzn + "Invalid Item!", var2, var3);
            }
         } else if (var4.adI() == net.minecraft.event.d.cOnn) {
            if (aHu.aLB.ckj) {
               try {
                  net.minecraft.nbt.n var12 = b.eC(var4.adJ().asc());
                  if (var12 != null) {
                     ArrayList var14 = Lists.newArrayList();
                     var14.add(var12.eN("name"));
                     if (var12.C("type", 8)) {
                        String var8 = var12.eN("type");
                        var14.add("Type: " + var8 + " (" + net.minecraft.entity.n.eg(var8) + ")");
                     }

                     var14.add(var12.eN("id"));
                     this.drawHoveringText(var14, var2, var3);
                  } else {
                     this.drawCreativeTabHoveringText(net.minecraft.util.an.dzn + "Invalid Entity!", var2, var3);
                  }
               } catch (net.minecraft.nbt.i var10) {
                  this.drawCreativeTabHoveringText(net.minecraft.util.an.dzn + "Invalid Entity!", var2, var3);
               }
            }
         } else if (var4.adI() == net.minecraft.event.d.cOk) {
            this.drawHoveringText(NEWLINE_SPLITTER.splitToList(var4.adJ().getFormattedText()), var2, var3);
         } else if (var4.adI() == net.minecraft.event.d.cOl) {
            net.minecraft.stats.f var13 = net.minecraft.stats.n.fW(var4.adJ().asc());
            if (var13 != null) {
               net.minecraft.util.ba var15 = var13.aqb();
               net.minecraft.util.t var7 = new net.minecraft.util.t("stats.tooltip.type." + (var13.aqa() ? "achievement" : "statistic"));
               var7.asb().g(true);
               String var16 = var13 instanceof net.minecraft.stats.a ? ((net.minecraft.stats.a)var13).getDescription() : null;
               ArrayList var9 = Lists.newArrayList(new String[]{var15.getFormattedText(), var7.getFormattedText()});
               if (var16 != null) {
                  var9.addAll(this.fontRendererObj.m(var16, 150));
               }

               this.drawHoveringText(var9, var2, var3);
            } else {
               this.drawCreativeTabHoveringText(net.minecraft.util.an.dzn + "Invalid statistic/achievement!", var2, var3);
            }
         }

         GlStateManager.Km();
      }
   }

   protected void setText(String var1, boolean var2) {
   }

   public boolean handleComponentClick(net.minecraft.util.ba var1) {
      if (var1 != null) {
         net.minecraft.event.a var2 = var1.asb().asn();
         if (isShiftKeyDown()) {
            if (var1.asb().asp() != null) {
               this.setText(var1.asb().asp(), false);
            }
         } else if (var2 != null) {
            if (var2.adE() == net.minecraft.event.b.cNY) {
               if (!aHu.aLB.cjZ) {
                  return false;
               }

               try {
                  URI var3 = new URI(var2.Tz());
                  String var4 = var3.getScheme();
                  if (var4 == null) {
                     throw new URISyntaxException(var2.Tz(), "Missing protocol");
                  }

                  if (!PROTOCOLS.contains(var4.toLowerCase())) {
                     throw new URISyntaxException(var2.Tz(), "Unsupported protocol: " + var4.toLowerCase());
                  }

                  if (aHu.aLB.cka) {
                     this.clickedLinkURI = var3;
                     aHu.a(new i(this, var2.Tz(), 31102009, false));
                  } else {
                     this.openWebLink(var3);
                  }
               } catch (URISyntaxException var5) {
                  LOGGER.error("Can't open url for " + var2, (Throwable)var5);
               }
            } else if (var2.adE() == net.minecraft.event.b.cNZ) {
               URI var6 = new File(var2.Tz()).toURI();
               this.openWebLink(var6);
            } else if (var2.adE() == net.minecraft.event.b.cOc) {
               this.setText(var2.Tz(), true);
            } else if (var2.adE() == net.minecraft.event.b.cOa) {
               this.sendChatMessage(var2.Tz(), false);
            } else {
               LOGGER.error("Don't know how to handle " + var2);
            }

            return true;
         }
      }

      return false;
   }

   public void sendChatMessage(String var1) {
      this.sendChatMessage(var1, true);
   }

   public void sendChatMessage(String var1, boolean var2) {
      if (var2) {
         aHu.bky.Fk().cR(var1);
      }

      aHu.bki.sendChatMessage(var1);
   }

   protected void mouseClicked(int var1, int var2, int var3) {
      Event_ds var4 = new Event_ds(var1, var2, var3);
      hackclient.rise.a.a.e().d(var4);
      if (var3 == 0) {
         for (int var5 = 0; var5 < this.buttonList.size(); var5++) {
            GuiButton var6 = this.buttonList.get(var5);
            if (var6.mousePressed(aHu, var1, var2)) {
               this.selectedButton = var6;
               var6.playPressSound(aHu.Cj());
               this.actionPerformed(var6);
            }
         }
      }
   }

   protected void mouseReleased(int var1, int var2, int var3) {
      Event_du var4 = new Event_du();
      hackclient.rise.a.a.e().d(var4);
      if (this.selectedButton != null && var3 == 0) {
         this.selectedButton.mouseReleased(var1, var2);
         this.selectedButton = null;
      }
   }

   protected void mouseClickMove(int var1, int var2, int var3, long var4) {
   }

   protected void actionPerformed(GuiButton var1) {
   }

   public void setWorldAndResolution(net.minecraft.client.d var1, int var2, int var3) {
      this.itemRender = var1.Cs();
      this.fontRendererObj = var1.fontRendererObj;
      this.width = var2;
      this.height = var3;
      this.buttonList.clear();
      this.initGui();
   }

   public void func_183500_a(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   public void initGui() {
   }

   public void handleInput() {
      if (Mouse.isCreated()) {
         while (Mouse.next()) {
            this.handleMouseInput();
         }
      }

      if (Keyboard.isCreated()) {
         while (Keyboard.next()) {
            this.handleKeyboardInput();
         }
      }
   }

   public void handleMouseInput() {
      int var1 = Mouse.getEventX() * this.width / aHu.bjX;
      int var2 = this.height - Mouse.getEventY() * this.height / aHu.bjY - 1;
      int var3 = Mouse.getEventButton();
      if (Mouse.getEventButtonState()) {
         if (aHu.aLB.ckm && this.touchValue++ > 0) {
            return;
         }

         this.eventButton = var3;
         this.lastMouseEvent = net.minecraft.client.d.BV();
         this.mouseClicked(var1, var2, this.eventButton);
      } else if (var3 != -1) {
         if (aHu.aLB.ckm && --this.touchValue > 0) {
            return;
         }

         this.eventButton = -1;
         this.mouseReleased(var1, var2, var3);
      } else if (this.eventButton != -1 && this.lastMouseEvent > 0L) {
         long var4 = net.minecraft.client.d.BV() - this.lastMouseEvent;
         this.mouseClickMove(var1, var2, this.eventButton, var4);
      }
   }

   public void handleKeyboardInput() {
      if (Keyboard.getEventKeyState()) {
         if (Keyboard.getEventKey() == 25 && isCtrlKeyDown() && isShiftKeyDown()) {
            if (!Keyboard.isRepeatEvent()) {
               boolean var1 = ahh.vk();
               if (aHu != null && aHu.bkd != null && aHu.bki != null) {
                  hackclient.rise.cg.a(
                     aho.cf("module.render.chat.pinyin_ime"), aho.cf(var1 ? "ui.chat.pinyin_ime.hint.on" : "ui.chat.pinyin_ime.hint.off"), 1500
                  );
               }
            }

            return;
         }

         this.keyTyped(Keyboard.getEventCharacter(), Keyboard.getEventKey());
         hackclient.rise.a.a.e().d(new Event_dt(Keyboard.getEventKey(), Keyboard.getEventCharacter(), this));
      }

      aHu.Cl();
   }

   public void updateScreen() {
   }

   public void onGuiClosed() {
   }

   public void drawDefaultBackground() {
      this.drawWorldBackground(0);
   }

   public void drawWorldBackground(int var1) {
      if (aHu.bkd != null) {
         this.drawGradientRect(0, 0, this.width, this.height, -1072689136, -804253680);
      } else {
         this.drawBackground(var1);
      }
   }

   public void drawBackground(int var1) {
      GlStateManager.Km();
      GlStateManager.Ks();
      Tessellator var2 = Tessellator.LU();
      WorldRenderer var3 = var2.LV();
      aHu.Cc().a(optionsBackground);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      var3.a(7, DefaultVertexFormats.cfg);
      var3.H(0.0, (double)this.height, 0.0).s(0.0, (double)((float)this.height / 32.0F + (float)var1)).s(64, 64, 64, 255).Mj();
      var3.H((double)this.width, (double)this.height, 0.0)
         .s((double)((float)this.width / 32.0F), (double)((float)this.height / 32.0F + (float)var1))
         .s(64, 64, 64, 255)
         .Mj();
      var3.H((double)this.width, 0.0, 0.0).s((double)((float)this.width / 32.0F), (double)var1).s(64, 64, 64, 255).Mj();
      var3.H(0.0, 0.0, 0.0).s(0.0, (double)var1).s(64, 64, 64, 255).Mj();
      var2.qu();
   }

   public boolean doesGuiPauseGame() {
      return true;
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (var2 == 31102009) {
         if (var1) {
            this.openWebLink(this.clickedLinkURI);
         }

         this.clickedLinkURI = null;
         aHu.a(this);
      }
   }

   private void openWebLink(URI var1) {
      try {
         Class var2 = Class.forName("java.awt.Desktop");
         Object var3 = var2.getMethod("getDesktop").invoke(null);
         var2.getMethod("browse", URI.class).invoke(var3, var1);
      } catch (Throwable var4) {
         LOGGER.error("Couldn't open link", var4);
      }
   }

   public static boolean isCtrlKeyDown() {
      return net.minecraft.client.d.bjJ ? Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220) : Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
   }

   public static boolean isShiftKeyDown() {
      return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
   }

   public static boolean isAltKeyDown() {
      return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
   }

   public static boolean isKeyComboCtrlX(int var0) {
      return var0 == 45 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
   }

   public static boolean isKeyComboCtrlV(int var0) {
      return var0 == 47 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
   }

   public static boolean isKeyComboCtrlC(int var0) {
      return var0 == 46 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
   }

   public static boolean isKeyComboCtrlA(int var0) {
      return var0 == 30 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
   }

   public void onResize(net.minecraft.client.d var1, int var2, int var3) {
      this.setWorldAndResolution(var1, var2, var3);
   }
}
