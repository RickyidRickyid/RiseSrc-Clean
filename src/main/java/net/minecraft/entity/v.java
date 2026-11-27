package net.minecraft.entity;

import com.google.common.collect.Maps;
import java.util.HashMap;
import net.minecraft.entity.monster.ao;
import net.minecraft.entity.monster.ap;
import net.minecraft.entity.monster.at;
import net.minecraft.entity.monster.au;
import net.minecraft.entity.monster.r;
import net.minecraft.entity.passive.c;

public class v {
   private static final HashMap<Class, q> cyJ = Maps.newHashMap();

   public static q j(Class var0) {
      return cyJ.get(var0);
   }

   static {
      cyJ.put(c.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.d.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.e.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.f.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.i.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.j.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.k.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.l.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.u.class, q.cxA);
      cyJ.put(ao.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.w.class, q.cxC);
      cyJ.put(net.minecraft.entity.monster.w.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.ai.class, q.cxA);
      cyJ.put(net.minecraft.entity.passive.z.class, q.cxA);
      cyJ.put(net.minecraft.entity.boss.b.class, q.cxA);
      cyJ.put(net.minecraft.entity.boss.d.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.a.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.c.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.d.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.e.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.j.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.k.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.p.class, q.cxA);
      cyJ.put(r.class, q.cxC);
      cyJ.put(net.minecraft.entity.monster.z.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.ab.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.ae.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.ah.class, q.cxA);
      cyJ.put(net.minecraft.entity.monster.ai.class, q.cxA);
      cyJ.put(ap.class, q.cxA);
      cyJ.put(at.class, q.cxA);
      cyJ.put(au.class, q.cxA);
   }
}
