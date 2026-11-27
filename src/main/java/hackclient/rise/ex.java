package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptGameEvent;
import lombok.Generated;

public final class ex extends Event_dh {
   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptGameEvent(this);
   }
}
