package net.minecraft.entity.item;

import com.google.common.collect.Maps;
import java.util.Map;

public enum m {
   cFY(0, "MinecartRideable"),
   cFZ(1, "MinecartChest"),
   cGa(2, "MinecartFurnace"),
   cGb(3, "MinecartTNT"),
   cGc(4, "MinecartSpawner"),
   cGd(5, "MinecartHopper"),
   cGe(6, "MinecartCommandBlock");

   private static final Map<Integer, m> cGf = Maps.newHashMap();
   private final int cGg;
   private final String cGh;

   private m(int var3, String var4) {
      this.cGg = var3;
      this.cGh = var4;
   }

   public int Zs() {
      return this.cGg;
   }

   public String getName() {
      return this.cGh;
   }

   public static m fh(int var0) {
      m var1 = cGf.get(var0);
      return var1 == null ? cFY : var1;
   }

   static {
      for (m var3 : values()) {
         cGf.put(var3.Zs(), var3);
      }
   }
}
