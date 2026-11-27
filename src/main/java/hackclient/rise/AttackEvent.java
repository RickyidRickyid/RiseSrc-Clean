package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptKillEvent;
import lombok.Generated;
import net.minecraft.entity.Entity;

public final class AttackEvent implements Event {
   Entity jN;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptKillEvent(this);
   }

   @Generated
   public Entity dl() {
      return this.jN;
   }

   @Generated
   public AttackEvent(Entity var1) {
      this.jN = var1;
   }
}
