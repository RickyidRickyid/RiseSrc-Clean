package com.alan.clients.script.api.wrapper.impl.event.impl;

import com.alan.clients.script.api.wrapper.impl.ScriptEntity;
import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.AttackEvent;

public class ScriptKillEvent extends ScriptEvent<AttackEvent> {
   public ScriptEntity getEntity() {
      return new ScriptEntity(this.wrapped.dl());
   }

   public ScriptKillEvent(AttackEvent var1) {
      super(var1);
   }

   @Override
   public String getHandlerName() {
      return "onKill";
   }
}
