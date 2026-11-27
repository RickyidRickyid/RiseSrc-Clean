package com.alan.clients.script.api.wrapper.impl;

import com.alan.clients.script.api.wrapper.ScriptWrapper;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector3d;
import hackclient.rise.a;
import hackclient.rise.aiv;
import hackclient.rise.aiy;
import hackclient.rise.bu;
import net.minecraft.client.entity.c;
import net.minecraft.client.multiplayer.j;
import net.minecraft.util.b;

public class ScriptBlockPos extends ScriptWrapper<b> {
   public ScriptBlockPos(b var1) {
      super(var1);
   }

   public ScriptVector3d getPosition() {
      return new ScriptVector3d((double)this.wrapped.xf(), (double)this.wrapped.xg(), (double)this.wrapped.xj());
   }

   public float getHardness() {
      c var10000 = MC.bki;
      j var10001 = MC.bkd;
      b var10002 = this.wrapped;
      bu var10003 = a.a.h().b(bu.class);
      return aiy.a(var10000, var10001, var10002, bu.bQ());
   }

   public float getHardness(int var1) {
      return aiy.a(MC.bki, MC.bkd, this.wrapped, var1);
   }

   public ScriptBlock getBlock() {
      return new ScriptBlock(aiv.u(this.wrapped));
   }
}
