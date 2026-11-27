package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptTickEvent;

public final class Event_ff extends Event_dh {
   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptTickEvent(this);
   }
}
