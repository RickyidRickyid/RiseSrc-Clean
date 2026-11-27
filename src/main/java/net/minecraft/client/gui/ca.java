package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

public class ca extends bp {
   private final net.minecraft.realms.n bvD;

   public ca(net.minecraft.realms.n var1) {
      this.bvD = var1;
      super.buttonList = Collections.synchronizedList(Lists.newArrayList());
   }

   public net.minecraft.realms.n Gt() {
      return this.bvD;
   }

   @Override
   public void initGui() {
      this.bvD.init();
      super.initGui();
   }

   public void a(String var1, int var2, int var3, int var4) {
      super.drawCenteredString(this.fontRendererObj, var1, var2, var3, var4);
   }

   public void b(String var1, int var2, int var3, int var4, boolean var5) {
      if (var5) {
         super.drawString(this.fontRendererObj, var1, var2, var3, var4);
      } else {
         this.fontRendererObj.a(var1, (double)var2, (double)var3, var4);
      }
   }

   @Override
   public void drawTexturedModalRect(float var1, int var2, int var3, int var4, int var5, int var6) {
      this.bvD.blit(var1, var2, var3, var4, var5, var6);
      super.drawTexturedModalRect(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void drawGradientRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      super.drawGradientRect(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void drawDefaultBackground() {
      super.drawDefaultBackground();
   }

   @Override
   public boolean doesGuiPauseGame() {
      return super.doesGuiPauseGame();
   }

   @Override
   public void drawWorldBackground(int var1) {
      super.drawWorldBackground(var1);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.bvD.render(var1, var2, var3);
   }

   @Override
   public void renderToolTip(ItemStack var1, int var2, int var3) {
      super.renderToolTip(var1, var2, var3);
   }

   @Override
   public void drawCreativeTabHoveringText(String var1, int var2, int var3) {
      super.drawCreativeTabHoveringText(var1, var2, var3);
   }

   @Override
   public void drawHoveringText(List<String> var1, int var2, int var3) {
      super.drawHoveringText(var1, var2, var3);
   }

   @Override
   public void updateScreen() {
      this.bvD.tick();
      super.updateScreen();
   }

   public int Gu() {
      return RiseFontRenderer.aLi;
   }

   public int cV(String var1) {
      return this.fontRendererObj.bQ(var1);
   }

   public void b(String var1, int var2, int var3, int var4) {
      this.fontRendererObj.b(var1, (double)((float)var2), (double)((float)var3), var4);
   }

   public List<String> u(String var1, int var2) {
      return this.fontRendererObj.m(var1, var2);
   }

   @Override
   public final void actionPerformed(GuiButton var1) {
      this.bvD.buttonClicked(((e)var1).EE());
   }

   public void Gv() {
      super.buttonList.clear();
   }

   public void a(net.minecraft.realms.f var1) {
      super.buttonList.add(var1.getProxy());
   }

   public List<net.minecraft.realms.f> Gw() {
      ArrayList var1 = Lists.newArrayListWithExpectedSize(super.buttonList.size());

      for (GuiButton var3 : super.buttonList) {
         var1.add(((e)var3).EE());
      }

      return var1;
   }

   public void b(net.minecraft.realms.f var1) {
      super.buttonList.remove(var1.getProxy());
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.bvD.mouseClicked(var1, var2, var3);
      super.mouseClicked(var1, var2, var3);
   }

   @Override
   public void handleMouseInput() {
      this.bvD.mouseEvent();
      super.handleMouseInput();
   }

   @Override
   public void handleKeyboardInput() {
      this.bvD.keyboardEvent();
      super.handleKeyboardInput();
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.bvD.mouseReleased(var1, var2, var3);
   }

   @Override
   public void mouseClickMove(int var1, int var2, int var3, long var4) {
      this.bvD.mouseDragged(var1, var2, var3, var4);
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.bvD.keyPressed(var1, var2);
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      this.bvD.confirmResult(var1, var2);
   }

   @Override
   public void onGuiClosed() {
      this.bvD.removed();
      super.onGuiClosed();
   }
}
