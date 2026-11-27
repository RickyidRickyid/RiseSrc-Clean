package net.minecraft.network;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.Maps;
import hackclient.rise.aia;
import java.util.Map;
import lombok.Generated;
import org.apache.logging.log4j.LogManager;

public enum a {
   dbV(-1),
   dbW(0),
   dbX(1),
   dbY(2);

   private static final int dbZ = -1;
   private static final int dca = 2;
   private static final a[] dcb = new a[4];
   private static final Map<Class<? extends Packet>, a> dcc = Maps.newHashMap();
   private final int dcd;
   private final Map<EnumConnectionState, BiMap<Integer, Class<? extends Packet>>> dce = Maps.newEnumMap(EnumConnectionState.class);

   a(int var3) {
      this.dcd = var3;
   }

   protected a a(EnumConnectionState var1, Class<? extends Packet> var2) {
      Object var3 = this.dce.get(var1);
      if (var3 == null) {
         var3 = HashBiMap.create();
         this.dce.put(var1, (BiMap<Integer, Class<? extends Packet>>)var3);
      }

      if (var3.containsValue(var2)) {
         String var4 = var1 + " packet " + var2 + " is already known to ID " + var3.inverse().get(var2);
         LogManager.getLogger().fatal(var4);
         throw new IllegalArgumentException(var4);
      } else {
         var3.put(var3.size(), var2);
         return this;
      }
   }

   public Integer a(EnumConnectionState var1, Packet var2) {
      return (Integer)this.dce.get(var1).inverse().get(var2.getClass());
   }

   public Packet a(EnumConnectionState var1, int var2) {
      Class var3 = (Class)this.dce.get(var1).get(var2);
      return var3 == null ? null : (Packet)var3.newInstance();
   }

   public int getId() {
      return this.dcd;
   }

   public static a go(int var0) {
      return var0 >= -1 && var0 <= 2 ? dcb[var0 - -1] : null;
   }

   public static a A(Packet var0) {
      return var0 instanceof aia ? ((aia)var0).vG() : dcc.get(var0.getClass());
   }

   @Generated
   public Map<EnumConnectionState, BiMap<Integer, Class<? extends Packet>>> afH() {
      return this.dce;
   }

   static {
      for (a var3 : values()) {
         int var4 = var3.getId();
         if (var4 < -1 || var4 > 2) {
            throw new Error("Invalid protocol ID " + var4);
         }

         dcb[var4 - -1] = var3;

         for (EnumConnectionState var6 : var3.dce.keySet()) {
            for (Class var8 : var3.dce.get(var6).values()) {
               if (dcc.containsKey(var8) && dcc.get(var8) != var3) {
                  throw new Error("Packet " + var8 + " is already assigned to protocol " + dcc.get(var8) + " - can't reassign to " + var3);
               }

               try {
                  var8.newInstance();
               } catch (Throwable var10) {
                  throw new Error("Packet " + var8 + " fails instantiation checks! " + var8);
               }

               dcc.put(var8, var3);
            }
         }
      }
   }
}
