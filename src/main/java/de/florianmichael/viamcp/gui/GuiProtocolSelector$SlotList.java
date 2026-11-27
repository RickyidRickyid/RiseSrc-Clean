package de.florianmichael.viamcp.gui;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.client.d;
import net.minecraft.client.gui.cl;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.an;

class GuiProtocolSelector$SlotList extends cl {
   de.florianmichael.viamcp.gui.GuiProtocolSelector this$0;
   public GuiProtocolSelector$SlotList(GuiProtocolSelector var1, d var2, int var3, int var4, int var5, int var6) {
      super(var2, var3, var4, var5 + 30, var6, 18);
      this.this$0 = var1;
   }

   @Override
   protected int getSize() {
      return ViaLoadingBase.getProtocols().size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      ProtocolVersion var5 = ViaLoadingBase.getProtocols().get(var1);
      ViaLoadingBase.getInstance().reload(var5);
   }

   @Override
   protected boolean isSelected(int var1) {
      return false;
   }

   @Override
   protected void drawBackground() {
      this.this$0.drawDefaultBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.this$0
         .drawCenteredString(
            this.mc.fontRendererObj,
            (ViaLoadingBase.PROTOCOLS.indexOf(ViaLoadingBase.getInstance().getTargetVersion()) == var1 ? an.dzl.toString() + an.dzt : an.dzi.toString())
               + ViaLoadingBase.getProtocols().get(var1).getName(),
            this.width / 2,
            var3 + 2,
            -1
         );
      GlStateManager.KH();
      GlStateManager.D(0.5, 0.5, 0.5);
      this.this$0
         .drawCenteredString(this.mc.fontRendererObj, "PVN: " + ViaLoadingBase.getProtocols().get(var1).getVersion(), this.width, (var3 + 2) * 2 + 20, -1);
      GlStateManager.KI();
   }
}
