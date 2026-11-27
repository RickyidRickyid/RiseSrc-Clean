package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptRender2DEvent;
import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;

public final class ft implements Event {
   private final ScaledResolution ki;
   private final float kj;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptRender2DEvent(this);
   }

   @Generated
   public ScaledResolution dz() {
      return this.ki;
   }

   @Generated
   public float getPartialTicks() {
      return this.kj;
   }

   @Generated
   public ft(ScaledResolution var1, float var2) {
      this.ki = var1;
      this.kj = var2;
   }
}
