package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptKeyboardInputEvent;
import lombok.Generated;

public final class Event_dx extends Event_dh {
   private final int jl;
   private final char jm;
   private final net.minecraft.client.gui.bp jn;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptKeyboardInputEvent(this);
   }

   @Generated
   public int cO() {
      return this.jl;
   }

   @Generated
   public char cP() {
      return this.jm;
   }

   @Generated
   public net.minecraft.client.gui.bp cQ() {
      return this.jn;
   }

   @Generated
   public Event_dx(int var1, char var2, net.minecraft.client.gui.bp var3) {
      this.jl = var1;
      this.jm = var2;
      this.jn = var3;
   }
}
