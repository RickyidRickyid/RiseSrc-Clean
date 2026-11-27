package net.minecraft.util;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

public enum an {
   dzb("BLACK", '0', 0),
   dzc("DARK_BLUE", '1', 1),
   dzd("DARK_GREEN", '2', 2),
   dze("DARK_AQUA", '3', 3),
   dzf("DARK_RED", '4', 4),
   dzg("DARK_PURPLE", '5', 5),
   dzh("GOLD", '6', 6),
   dzi("GRAY", '7', 7),
   dzj("DARK_GRAY", '8', 8),
   dzk("BLUE", '9', 9),
   dzl("GREEN", 'a', 10),
   dzm("AQUA", 'b', 11),
   dzn("RED", 'c', 12),
   dzo("LIGHT_PURPLE", 'd', 13),
   dzp("YELLOW", 'e', 14),
   dzq("WHITE", 'f', 15),
   dzr("NONE", 'r', -1),
   dzs("OBFUSCATED", 'k', true),
   dzt("BOLD", 'l', true),
   dzu("STRIKETHROUGH", 'm', true),
   dzv("UNDERLINE", 'n', true),
   dzw("ITALIC", 'o', true),
   dzx("RESET", 'r', -1);

   private static final Map<String, an> dzy = Maps.newHashMap();
   private static final Pattern dzz = Pattern.compile("(?i)§[0-9A-FK-OR]");
   private final String dzA;
   private final char dzB;
   private final boolean dzC;
   private final String dzD;
   private final int dzE;

   private static String gf(String var0) {
      return var0.toLowerCase().replaceAll("[^a-z]", "");
   }

   private an(String var3, char var4, int var5) {
      this(var3, var4, false, var5);
   }

   private an(String var3, char var4, boolean var5) {
      this(var3, var4, var5, -1);
   }

   private an(String var3, char var4, boolean var5, int var6) {
      this.dzA = var3;
      this.dzB = var4;
      this.dzC = var5;
      this.dzE = var6;
      this.dzD = "§" + var4;
   }

   public int ath() {
      return this.dzE;
   }

   public boolean ati() {
      return this.dzC;
   }

   public boolean atj() {
      return !this.dzC && this != dzx;
   }

   public String atk() {
      return this.name().toLowerCase();
   }

   @Override
   public String toString() {
      return this.dzD;
   }

   public static String gg(String var0) {
      return var0 == null ? null : dzz.matcher(var0).replaceAll("");
   }

   public static an gh(String var0) {
      return var0 == null ? null : dzy.get(gf(var0));
   }

   public static an hx(int var0) {
      if (var0 < 0) {
         return dzx;
      } else {
         for (an var4 : values()) {
            if (var4.ath() == var0) {
               return var4;
            }
         }

         return null;
      }
   }

   public static Collection<String> i(boolean var0, boolean var1) {
      ArrayList var2 = Lists.newArrayList();

      for (an var6 : values()) {
         if ((!var6.atj() || var0) && (!var6.ati() || var1)) {
            var2.add(var6.atk());
         }
      }

      return var2;
   }

   static {
      for (an var3 : values()) {
         dzy.put(gf(var3.dzA), var3);
      }
   }
}
