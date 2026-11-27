package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptRender3DEvent;
import lombok.Generated;

public final class Event_fu implements Event {
   private final float kk;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptRender3DEvent(this);
   }

   @Generated
   public float getPartialTicks() {
      return this.kk;
   }

   @Generated
   public Event_fu(float var1) {
      this.kk = var1;
   }
}
