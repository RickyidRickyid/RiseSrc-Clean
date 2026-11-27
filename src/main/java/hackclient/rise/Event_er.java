package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptAttackEvent;
import lombok.Generated;
import net.minecraft.entity.EntityLivingBase;

public final class Event_er extends Event_dh {
   private EntityLivingBase jF;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptAttackEvent(this);
   }

   @Generated
   public EntityLivingBase dd() {
      return this.jF;
   }

   @Generated
   public void b(EntityLivingBase var1) {
      this.jF = var1;
   }

   @Generated
   public Event_er(EntityLivingBase var1) {
      this.jF = var1;
   }
}
