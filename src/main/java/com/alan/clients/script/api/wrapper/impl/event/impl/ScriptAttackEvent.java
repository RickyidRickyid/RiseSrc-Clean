package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.ScriptEntityLiving;
import com.alan.clients.script.api.wrapper.impl.event.CancellableScriptEvent;
import hackclient.rise.Event_er;

public class ScriptAttackEvent extends CancellableScriptEvent<Event_er> {
   public ScriptAttackEvent(Event_er var1) {
      super(var1);
   }

   public ScriptEntityLiving getTarget() {
      return new ScriptEntityLiving(this.wrapped.dd());
   }

   @Override
   public String getHandlerName() {
      return "onAttack";
   }
}
