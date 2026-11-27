package net.minecraft.stats;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.server.bh;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.bc;
import net.minecraft.util.cx;
import net.minecraft.util.t;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class o extends m {
   private static final Logger dtW = LogManager.getLogger();
   private final MinecraftServer dtX;
   private final File dtY;
   private final Set<f> dtZ = Sets.newHashSet();
   private int dua = -300;
   private boolean dub = false;

   public o(MinecraftServer var1, File var2) {
      this.dtX = var1;
      this.dtY = var2;
   }

   public void aqn() {
      if (this.dtY.isFile()) {
         try {
            this.dsQ.clear();
            this.dsQ.putAll(this.fX(FileUtils.readFileToString(this.dtY)));
         } catch (IOException var2) {
            dtW.error("Couldn't read statistics file " + this.dtY, (Throwable)var2);
         } catch (JsonParseException var3) {
            dtW.error("Couldn't parse statistics file " + this.dtY, (Throwable)var3);
         }
      }
   }

   public void aqo() {
      try {
         FileUtils.writeStringToFile(this.dtY, q(this.dsQ));
      } catch (IOException var2) {
         dtW.error("Couldn't save stats", (Throwable)var2);
      }
   }

   @Override
   public void b(EntityPlayer var1, f var2, int var3) {
      int var4 = var2.aqa() ? this.c(var2) : 0;
      super.b(var1, var2, var3);
      this.dtZ.add(var2);
      if (var2.aqa() && var4 == 0 && var3 > 0) {
         this.dub = true;
         if (this.dtX.amB()) {
            this.dtX.amq().m(new t("chat.type.achievement", var1.yJ(), var2.aqf()));
         }
      }

      if (var2.aqa() && var4 > 0 && var3 == 0) {
         this.dub = true;
         if (this.dtX.amB()) {
            this.dtX.amq().m(new t("chat.type.achievement.taken", var1.yJ(), var2.aqf()));
         }
      }
   }

   public Set<f> aqp() {
      HashSet var1 = Sets.newHashSet(this.dtZ);
      this.dtZ.clear();
      this.dub = false;
      return var1;
   }

   public Map<f, cx> fX(String var1) {
      JsonElement var2 = new JsonParser().parse(var1);
      if (!var2.isJsonObject()) {
         return Maps.newHashMap();
      } else {
         JsonObject var3 = var2.getAsJsonObject();
         HashMap var4 = Maps.newHashMap();

         for (Entry var6 : var3.entrySet()) {
            f var7 = n.fW((String)var6.getKey());
            if (var7 != null) {
               cx var8 = new cx();
               if (((JsonElement)var6.getValue()).isJsonPrimitive() && ((JsonElement)var6.getValue()).getAsJsonPrimitive().isNumber()) {
                  var8.hV(((JsonElement)var6.getValue()).getAsInt());
               } else if (((JsonElement)var6.getValue()).isJsonObject()) {
                  JsonObject var9 = ((JsonElement)var6.getValue()).getAsJsonObject();
                  if (var9.has("value") && var9.get("value").isJsonPrimitive() && var9.get("value").getAsJsonPrimitive().isNumber()) {
                     var8.hV(var9.getAsJsonPrimitive("value").getAsInt());
                  }

                  if (var9.has("progress") && var7.aqh() != null) {
                     try {
                        Constructor var10 = var7.aqh().getConstructor();
                        bc var11 = (bc)var10.newInstance();
                        var11.e(var9.get("progress"));
                        var8.a(var11);
                     } catch (Throwable var12) {
                        dtW.warn("Invalid statistic progress in " + this.dtY, var12);
                     }
                  }
               }

               var4.put(var7, var8);
            } else {
               dtW.warn("Invalid statistic in " + this.dtY + ": Don't know what " + (String)var6.getKey() + " is");
            }
         }

         return var4;
      }
   }

   public static String q(Map<f, cx> var0) {
      JsonObject var1 = new JsonObject();

      for (Entry var3 : var0.entrySet()) {
         if (((cx)var3.getValue()).auA() != null) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("value", ((cx)var3.getValue()).auz());

            try {
               var4.add("progress", ((cx)var3.getValue()).<bc>auA().atW());
            } catch (Throwable var6) {
               dtW.warn("Couldn't save statistic " + ((f)var3.getKey()).aqb() + ": error serializing progress", var6);
            }

            var1.add(((f)var3.getKey()).dsD, var4);
         } else {
            var1.addProperty(((f)var3.getKey()).dsD, ((cx)var3.getValue()).auz());
         }
      }

      return var1.toString();
   }

   public void aqq() {
      this.dtZ.addAll(this.dsQ.keySet());
   }

   public void u(net.minecraft.entity.player.e var1) {
      int var2 = this.dtX.amu();
      HashMap var3 = Maps.newHashMap();
      if (this.dub || var2 - this.dua > 300) {
         this.dua = var2;

         for (f var5 : this.aqp()) {
            var3.put(var5, this.c(var5));
         }
      }

      var1.cMn.B(new bh(var3));
   }

   public void v(net.minecraft.entity.player.e var1) {
      HashMap var2 = Maps.newHashMap();

      for (a var4 : b.drT) {
         if (this.d(var4)) {
            var2.put(var4, this.c(var4));
            this.dtZ.remove(var4);
         }
      }

      var1.cMn.B(new bh(var2));
   }

   public boolean aqr() {
      return this.dub;
   }
}
