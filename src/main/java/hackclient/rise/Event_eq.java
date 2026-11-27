package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptWaterEvent;
import lombok.Generated;

public class Event_eq implements Event {
   private boolean jE;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptWaterEvent(this);
   }

   @Generated
   public boolean isWater() {
      return this.jE;
   }

   @Generated
   public void setWater(boolean var1) {
      this.jE = var1;
   }

   @Generated
   public Event_eq(boolean var1) {
      this.jE = var1;
   }
}
