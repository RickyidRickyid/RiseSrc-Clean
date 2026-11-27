package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptPreUpdateEvent;

public class Event_ek implements Event {
   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptPreUpdateEvent(this);
   }
}
