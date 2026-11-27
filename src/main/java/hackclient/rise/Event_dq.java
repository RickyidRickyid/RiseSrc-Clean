package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptChatInputEvent;
import lombok.Generated;

public final class Event_dq extends Event_dh {
   private String jc;

   public static void p(String var0) {
      a.a.e().d(new Event_dq(var0));
   }

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptChatInputEvent(this);
   }

   @Generated
   public String getMessage() {
      return this.jc;
   }

   @Generated
   public Event_dq(String var1) {
      this.jc = var1;
   }
}
