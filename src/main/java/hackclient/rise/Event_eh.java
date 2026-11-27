package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptPostMotionEvent;

public final class Event_eh implements Event {
   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptPostMotionEvent(this);
   }
}
