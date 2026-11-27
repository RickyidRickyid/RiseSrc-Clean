package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.ai.bi;
import net.minecraft.entity.item.r;
import net.minecraft.entity.monster.ao;
import net.minecraft.entity.monster.ap;
import net.minecraft.entity.monster.at;
import net.minecraft.entity.monster.au;
import net.minecraft.entity.monster.c;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class n {
   private static final Logger cwU = LogManager.getLogger();
   private static final Map<String, Class<? extends Entity>> cwV = Maps.newHashMap();
   private static final Map<Class<? extends Entity>, String> cwW = Maps.newHashMap();
   private static final Map<Integer, Class<? extends Entity>> cwX = Maps.newHashMap();
   private static final Map<Class<? extends Entity>, Integer> cwY = Maps.newHashMap();
   private static final Map<String, Integer> cwZ = Maps.newHashMap();
   public static final Map<Integer, o> cxa = Maps.newLinkedHashMap();

   private static void a(Class<? extends Entity> var0, String var1, int var2) {
      if (cwV.containsKey(var1)) {
         throw new IllegalArgumentException("ID is already registered: " + var1);
      } else if (cwX.containsKey(var2)) {
         throw new IllegalArgumentException("ID is already registered: " + var2);
      } else if (var2 == 0) {
         throw new IllegalArgumentException("Cannot register to reserved id: " + var2);
      } else if (var0 == null) {
         throw new IllegalArgumentException("Cannot register null clazz for id: " + var2);
      } else {
         cwV.put(var1, var0);
         cwW.put(var0, var1);
         cwX.put(var2, var0);
         cwY.put(var0, var2);
         cwZ.put(var1, var2);
      }
   }

   private static void a(Class<? extends Entity> var0, String var1, int var2, int var3, int var4) {
      a(var0, var1, var2);
      cxa.put(var2, new o(var2, var3, var4));
   }

   public static Entity a(String var0, World var1) {
      Entity var2 = null;

      try {
         Class var3 = cwV.get(var0);
         if (var3 != null) {
            var2 = (Entity)var3.getConstructor(World.class).newInstance(var1);
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      return var2;
   }

   public static Entity a(net.minecraft.nbt.n var0, World var1) {
      Entity var2 = null;
      if ("Minecart".equals(var0.eN("id"))) {
         var0.R("id", net.minecraft.entity.item.m.fh(var0.eJ("Type")).getName());
         var0.eS("Type");
      }

      try {
         Class var3 = cwV.get(var0.eN("id"));
         if (var3 != null) {
            var2 = (Entity)var3.getConstructor(World.class).newInstance(var1);
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      if (var2 != null) {
         var2.a(var0);
      } else {
         cwU.warn("Skipping Entity with id " + var0.eN("id"));
      }

      return var2;
   }

   public static Entity a(int var0, World var1) {
      Entity var2 = null;

      try {
         Class var3 = eE(var0);
         if (var3 != null) {
            var2 = (Entity)var3.getConstructor(World.class).newInstance(var1);
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      if (var2 == null) {
         cwU.warn("Skipping Entity with id " + var0);
      }

      return var2;
   }

   public static int ad(Entity var0) {
      Integer var1 = cwY.get(var0.getClass());
      return var1 == null ? 0 : var1;
   }

   public static Class<? extends Entity> eE(int var0) {
      return cwX.get(var0);
   }

   public static String ae(Entity var0) {
      return cwW.get(var0.getClass());
   }

   public static int eg(String var0) {
      Integer var1 = cwZ.get(var0);
      return var1 == null ? 90 : var1;
   }

   public static String eF(int var0) {
      return cwW.get(eE(var0));
   }

   public static void VA() {
   }

   public static List<String> VB() {
      Set var0 = cwV.keySet();
      ArrayList var1 = Lists.newArrayList();

      for (String var3 : var0) {
         Class var4 = cwV.get(var3);
         if ((var4.getModifiers() & 1024) != 1024) {
            var1.add(var3);
         }
      }

      var1.add("LightningBolt");
      return var1;
   }

   public static boolean a(Entity var0, String var1) {
      String var2 = ae(var0);
      if (var2 == null && var0 instanceof EntityPlayer) {
         var2 = "Player";
      } else if (var2 == null && var0 instanceof net.minecraft.entity.effect.a) {
         var2 = "LightningBolt";
      }

      return var1.equals(var2);
   }

   public static boolean eh(String var0) {
      return "Player".equals(var0) || VB().contains(var0);
   }

   static {
      a(net.minecraft.entity.item.i.class, "Item", 1);
      a(net.minecraft.entity.item.w.class, "XPOrb", 2);
      a(net.minecraft.entity.projectile.b.class, "ThrownEgg", 7);
      a(m.class, "LeashKnot", 8);
      a(net.minecraft.entity.item.t.class, "Painting", 9);
      a(net.minecraft.entity.projectile.a.class, "Arrow", 10);
      a(net.minecraft.entity.projectile.h.class, "Snowball", 11);
      a(net.minecraft.entity.projectile.e.class, "Fireball", 12);
      a(net.minecraft.entity.projectile.g.class, "SmallFireball", 13);
      a(net.minecraft.entity.item.e.class, "ThrownEnderpearl", 14);
      a(net.minecraft.entity.item.d.class, "EyeOfEnderSignal", 15);
      a(net.minecraft.entity.projectile.f.class, "ThrownPotion", 16);
      a(net.minecraft.entity.item.f.class, "ThrownExpBottle", 17);
      a(net.minecraft.entity.item.j.class, "ItemFrame", 18);
      a(net.minecraft.entity.projectile.j.class, "WitherSkull", 19);
      a(net.minecraft.entity.item.v.class, "PrimedTnt", 20);
      a(net.minecraft.entity.item.g.class, "FallingSand", 21);
      a(net.minecraft.entity.item.h.class, "FireworksRocketEntity", 22);
      a(net.minecraft.entity.item.a.class, "ArmorStand", 30);
      a(net.minecraft.entity.item.b.class, "Boat", 41);
      a(net.minecraft.entity.item.p.class, net.minecraft.entity.item.m.cFY.getName(), 42);
      a(net.minecraft.entity.item.n.class, net.minecraft.entity.item.m.cFZ.getName(), 43);
      a(net.minecraft.entity.item.q.class, net.minecraft.entity.item.m.cGa.getName(), 44);
      a(net.minecraft.entity.item.s.class, net.minecraft.entity.item.m.cGb.getName(), 45);
      a(r.class, net.minecraft.entity.item.m.cGd.getName(), 46);
      a(bi.class, net.minecraft.entity.item.m.cGc.getName(), 47);
      a(t.class, net.minecraft.entity.item.m.cGe.getName(), 40);
      a(p.class, "Mob", 48);
      a(net.minecraft.entity.monster.aa.class, "Monster", 49);
      a(net.minecraft.entity.monster.d.class, "Creeper", 50, 894731, 0);
      a(net.minecraft.entity.monster.ah.class, "Skeleton", 51, 12698049, 4802889);
      a(ap.class, "Spider", 52, 3419431, 11013646);
      a(net.minecraft.entity.monster.p.class, "Giant", 53);
      a(au.class, "Zombie", 54, 44975, 7969893);
      a(net.minecraft.entity.monster.ai.class, "Slime", 55, 5349438, 8306542);
      a(net.minecraft.entity.monster.k.class, "Ghast", 56, 16382457, 12369084);
      a(net.minecraft.entity.monster.ab.class, "PigZombie", 57, 15373203, 5009705);
      a(net.minecraft.entity.monster.e.class, "Enderman", 58, 1447446, 0);
      a(c.class, "CaveSpider", 59, 803406, 11013646);
      a(net.minecraft.entity.monster.ae.class, "Silverfish", 60, 7237230, 3158064);
      a(net.minecraft.entity.monster.a.class, "Blaze", 61, 16167425, 16775294);
      a(net.minecraft.entity.monster.z.class, "LavaSlime", 62, 3407872, 16579584);
      a(net.minecraft.entity.boss.b.class, "EnderDragon", 63);
      a(net.minecraft.entity.boss.d.class, "WitherBoss", 64);
      a(net.minecraft.entity.passive.c.class, "Bat", 65, 4996656, 986895);
      a(at.class, "Witch", 66, 3407872, 5349438);
      a(net.minecraft.entity.monster.j.class, "Endermite", 67, 1447446, 7237230);
      a(net.minecraft.entity.monster.r.class, "Guardian", 68, 5931634, 15826224);
      a(net.minecraft.entity.passive.k.class, "Pig", 90, 15771042, 14377823);
      a(net.minecraft.entity.passive.u.class, "Sheep", 91, 15198183, 16758197);
      a(net.minecraft.entity.passive.e.class, "Cow", 92, 4470310, 10592673);
      a(net.minecraft.entity.passive.d.class, "Chicken", 93, 10592673, 16711680);
      a(net.minecraft.entity.passive.w.class, "Squid", 94, 2243405, 7375001);
      a(net.minecraft.entity.passive.ai.class, "Wolf", 95, 14144467, 13545366);
      a(net.minecraft.entity.passive.i.class, "MushroomCow", 96, 10489616, 12040119);
      a(ao.class, "SnowMan", 97);
      a(net.minecraft.entity.passive.j.class, "Ozelot", 98, 15720061, 5653556);
      a(net.minecraft.entity.monster.w.class, "VillagerGolem", 99);
      a(net.minecraft.entity.passive.f.class, "EntityHorse", 100, 12623485, 15656192);
      a(net.minecraft.entity.passive.l.class, "Rabbit", 101, 10051392, 7555121);
      a(net.minecraft.entity.passive.z.class, "Villager", 120, 5651507, 12422002);
      a(net.minecraft.entity.item.c.class, "EnderCrystal", 200);
   }
}
