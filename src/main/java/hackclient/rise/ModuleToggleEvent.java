package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptModuleToggleEvent;
import lombok.Generated;

public final class ModuleToggleEvent implements Event {
   private gj cg;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptModuleToggleEvent(this);
   }

   @Generated
   public gj dm() {
      return this.cg;
   }

   @Generated
   public ModuleToggleEvent(gj var1) {
      this.cg = var1;
   }
}
