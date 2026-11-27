package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptClickEvent;
import lombok.Generated;

public final class Event_dr extends Event_dh {
   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptClickEvent(this);
   }
}
