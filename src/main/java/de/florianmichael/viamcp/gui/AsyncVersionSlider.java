package de.florianmichael.viamcp.gui;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.d;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.bt;

public class AsyncVersionSlider extends GuiButton {
   private float dragValue = (float)ViaLoadingBase.PROTOCOLS.indexOf(ViaLoadingBase.getInstance().getTargetVersion())
      / (float)(ViaLoadingBase.PROTOCOLS.size() - 1);
   private final List<ProtocolVersion> values = ViaLoadingBase.PROTOCOLS;
   private float sliderValue;
   public boolean dragging;

   public AsyncVersionSlider(int var1, int var2, int var3, int var4, int var5) {
      super(var1, var2, var3, Math.max(var4, 110), var5, "");
      Collections.reverse(this.values);
      this.sliderValue = this.dragValue;
      this.displayString = this.values.get((int)Math.ceil((double)(this.sliderValue * (float)(this.values.size() - 1)))).getName();
   }

   @Override
   public void drawButton(d var1, int var2, int var3) {
      super.drawButton(var1, var2, var3);
   }

   @Override
   protected int getHoverState(boolean var1) {
      return 0;
   }

   @Override
   protected void mouseDragged(d var1, int var2, int var3) {
      if (this.visible) {
         if (this.dragging) {
            this.sliderValue = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
            this.sliderValue = bt.I(this.sliderValue, 0.0F, 1.0F);
            this.dragValue = this.sliderValue;
            int var4 = (int)Math.ceil((double)(this.sliderValue * (float)(this.values.size() - 1)));
            this.displayString = this.values.get(var4).getName();
            ViaLoadingBase.getInstance().reload(this.values.get(var4));
         }

         var1.Cc().a(buttonTextures);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.sliderValue * (float)(this.width - 8))), this.yPosition, 0, 66, 4, 20);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.sliderValue * (float)(this.width - 8)) + 4), this.yPosition, 196, 66, 4, 20);
      }
   }

   @Override
   public boolean mousePressed(d var1, int var2, int var3) {
      if (super.mousePressed(var1, var2, var3)) {
         this.sliderValue = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
         this.sliderValue = bt.I(this.sliderValue, 0.0F, 1.0F);
         this.dragValue = this.sliderValue;
         int var4 = (int)Math.ceil((double)(this.sliderValue * (float)(this.values.size() - 1)));
         this.displayString = this.values.get(var4).getName();
         ViaLoadingBase.getInstance().reload(this.values.get(var4));
         this.dragging = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void mouseReleased(int var1, int var2) {
      this.dragging = false;
   }

   public void setVersion(int var1) {
      this.dragValue = (float)ViaLoadingBase.PROTOCOLS.indexOf(ProtocolVersion.getProtocol(var1)) / (float)(ViaLoadingBase.PROTOCOLS.size() - 1);
      this.sliderValue = this.dragValue;
      int var2 = (int)(this.sliderValue * (float)(this.values.size() - 1) + 0.5F);
      this.displayString = this.values.get(var2).getName();
   }
}
