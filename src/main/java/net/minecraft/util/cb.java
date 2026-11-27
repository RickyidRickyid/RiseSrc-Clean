package net.minecraft.util;

import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import rip.vantage.commons.util.time.a;
import rise.local.input.RawMouseInput;

public class cb {
   public int dCF;
   public int dCG;
   public final a dCH = new a();

   public void aue() {
      Mouse.setGrabbed(true);
      this.dCF = 0;
      this.dCG = 0;
      RawMouseInput.capture(true);
   }

   public void auf() {
      RawMouseInput.capture(false);
      Mouse.setCursorPosition(Display.getWidth() / 2, Display.getHeight() / 2);
      Mouse.setGrabbed(false);
   }

   public void aug() {
      RawMouseInput.update(this);
   }
}
