package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import com.alan.clients.script.api.wrapper.impl.ScriptEntityLiving;
import com.alan.clients.script.api.wrapper.impl.ScriptWorld;
import hackclient.rise.EventLink;
import hackclient.rise.Event_ff;
import hackclient.rise.a;
import hackclient.rise.bv;
import hackclient.rise.dk;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.b;

public class WorldAPI extends ScriptWorld {
   @EventLink
   public final dk<Event_ff> onTick = var1 -> {
      if (this.wrapped == null) {
         this.wrapped = MC.bkd;
      }
   };

   public WorldAPI() {
      super(MC.bkd);
      a.a.e().b(this);
   }

   public ScriptEntityLiving[] getEntities() {
      Object[] var1 = MC.bkd.dGi.stream().filter(var0 -> var0 instanceof EntityLivingBase).toArray();
      ScriptEntityLiving[] var2 = new ScriptEntityLiving[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new ScriptEntityLiving((EntityLivingBase)var1[var3]);
      }

      return var2;
   }

   public ScriptEntityLiving getTargetEntity(int var1) {
      EntityLivingBase var2 = bv.e((double)var1);
      return var2 != null ? new ScriptEntityLiving(var2) : null;
   }

   public void removeEntity(int var1) {
      MC.bkd.co(var1);
   }

   public void removeEntity(ScriptEntityLiving var1) {
      this.removeEntity(var1.getEntityId());
   }

   public ScriptBlockPos newBlockPos(int var1, int var2, int var3) {
      return new ScriptBlockPos(new b(var1, var2, var3));
   }

   public String getBlockName(ScriptBlockPos var1) {
      return var1.getBlock().getName();
   }
}
