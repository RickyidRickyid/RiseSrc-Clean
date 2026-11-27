package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;

public interface Event {
   default ScriptEvent<? extends Event> cG() {
      return null;
   }
}
