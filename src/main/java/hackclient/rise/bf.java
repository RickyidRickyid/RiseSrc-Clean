package hackclient.rise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.s;
import org.json.JSONArray;
import org.json.JSONObject;

public class bf extends am implements aeh {
   public static HashMap<String, by> dc = new HashMap<>();
   public static List<String> dd = new ArrayList<>();
   public static List<String> de = new ArrayList<>();
   @EventLink
   public final dk<ChatInputEvent> df = var0 -> {
      dc = new HashMap<>();
      dd = new ArrayList<>();
   };
   @EventLink
   public final dk<Event_ff> dg = var0 -> {
      ce.ch();
      ce.cg();

      for (EntityPlayer var2 : aHu.bkd.dGo) {
         if (!dd.contains(var2.IQ().getName())) {
            dd.add(var2.IQ().getName());
            de.add(var2.IQ().getName());
         }
      }

      aZ();
   };
   @EventLink
   public final dk<es> dh = var0 -> {
      if (var0.de() instanceof rip.vantage.commons.packet.impl.server.community.c) {
         rip.vantage.commons.packet.impl.server.community.c var1 = (rip.vantage.commons.packet.impl.server.community.c)var0.de();
         String var2 = var1.getMessage();
         JSONObject var3 = new JSONObject(var2);

         for (String var5 : var3.keySet()) {
            JSONObject var6 = new JSONObject(var3.get(var5).toString());
            String var7 = var6.getString("f");
            by var8 = new by(var5);
            if (!var7.equals("") && !var7.equals(" ")) {
               var8.o(var7);
               var8.a(bz.gw);
               if (var6.getBoolean("h")) {
                  var8.a(bz.gy);
               }

               if (var6.getBoolean("g")) {
                  var8.a(bz.gx);
               }

               if (var6.getBoolean("i")) {
                  var8.a(bz.gz);
               }

               JSONArray var9 = var6.getJSONArray("j");
               String[] var10 = new String[var9.length()];

               for (int var11 = 0; var11 < var9.length(); var11++) {
                  var10[var11] = var9.getString(var11);
               }

               var8.b(var10);
               dc.put(var5, var8);
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fi> di = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.server.c var2) {
         for (net.minecraft.util.ba var4 : new ArrayList<>(var2.Ey().asa())) {
            if (var4 instanceof s) {
               String var5 = var4.getFormattedText();
               var2.Ey().asa().remove(var4);

               for (Entry var7 : dc.entrySet()) {
                  var5 = c(var5, (String)var7.getKey());
               }

               if (var5.equals(var4.getFormattedText())) {
                  var2.Ey().asa().add(var4);
               } else {
                  var2.Ey().asa().add(new s(var5));
               }
            }
         }

         var0.e(var2);
      }
   };

   public static String c(String var0, String var1) {
      by var2 = dc.get(var1);
      if (var2 != null) {
         String var3 = " §7(" + var1 + "§7)§r";
         String var4 = "§" + var2.bU() + var2.bW() + " §7(";
         if (!var0.contains(var4)) {
            int var5 = var0.indexOf(var1);
            if (var5 > 1 && var0.toCharArray()[var5 - 2] == 167) {
               char var6 = var0.toCharArray()[var5 - 1];
               var3 = " §7(§" + var6 + var1 + "§7)§r";
            }

            return var0.replaceAll(var1, "§" + var2.bU() + var2.bW() + var3);
         }
      } else if (!dd.contains(var1)) {
         dd.add(var1);
         if (!var1.isBlank()) {
            de.add(var1);
         }
      }

      return var0;
   }

   public static void aZ() {
      if (!de.isEmpty() && de.get(0) != "") {
         StringBuilder var0 = new StringBuilder();
         var0.append("[");

         for (String var2 : de) {
            var0.append("\"").append(var2).append("\"");
         }

         var0.append("]");
         String var3 = "[\"" + String.join("\", \"", de) + "\"]";
         rip.vantage.network.core.a.aLC().aLL().sendMessage(new rip.vantage.commons.packet.impl.client.community.g(var3).aKl());
         de = new ArrayList<>();
      }
   }

   public static String d(String var0, String var1) {
      String var2 = a.a.k().sj().sr().toString();
      return net.minecraft.util.an.dzt + var1 + var0 + net.minecraft.util.an.dzx + var2 + " » " + net.minecraft.util.an.dzx;
   }
}
