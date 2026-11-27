package de.florianmichael.viamcp.gui;

import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.viamcp.protocolinfo.ProtocolInfo;
import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.bp;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.an;

public class GuiProtocolSelector extends bp {
   private final bp parent;
   public GuiProtocolSelector$SlotList list;

   public GuiProtocolSelector(bp var1) {
      this.parent = var1;
   }

   @Override
   public void initGui() {
      super.initGui();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height - 25, 200, 20, "Back"));
      this.list = new GuiProtocolSelector$SlotList(this, aHu, this.width, this.height, 32, this.height - 32);
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      this.list.actionPerformed(var1);
      if (var1.id == 1) {
         aHu.a(this.parent);
      }
   }

   @Override
   public void handleMouseInput() {
      this.list.handleMouseInput();
      super.handleMouseInput();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.list.drawScreen(var1, var2, var3);
      GlStateManager.KH();
      GlStateManager.D(2.0, 2.0, 2.0);
      String var4 = an.dzt + "ViaMCP";
      this.drawString(this.fontRendererObj, var4, (this.width - 4) / 4, 5, -1);
      GlStateManager.KI();
      this.drawString(this.fontRendererObj, "by EnZaXD/Flori2007", 1, 1, -1);
      this.drawString(this.fontRendererObj, "Discord: EnZaXD#6257", 1, 11, -1);
      ProtocolInfo var5 = ProtocolInfo.fromProtocolVersion(ViaLoadingBase.getInstance().getTargetVersion());
      String var6 = "Version: " + ViaLoadingBase.getInstance().getTargetVersion().getName() + (var5 != null ? " - " + var5.getName() : "");
      String var7 = var5 != null ? "Released: " + var5.getReleaseDate() : "";
      int var8 = (5 + RiseFontRenderer.aLi) * 2 + 2;
      this.drawString(this.fontRendererObj, "" + an.dzi + an.dzt + "Version Information", (this.width - 4) / 2, var8, -1);
      this.drawString(this.fontRendererObj, var6, 4, var8 + RiseFontRenderer.aLi, -1);
      this.drawString(this.fontRendererObj, var7, 4, var8 + RiseFontRenderer.aLi * 2, -1);
      super.drawScreen(var1, var2, var3);
   }
}
