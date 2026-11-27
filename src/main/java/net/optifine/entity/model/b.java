package net.optifine.entity.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.ResourceLocation;

public class b {
   public static final String eiS = "entity";
   public static final String eiT = "texture";
   public static final String eiU = "shadowSize";
   public static final String eiV = "type";
   public static final String eiW = "textureSize";
   public static final String eiX = "usePlayerTexture";
   public static final String eiY = "models";
   public static final String eiZ = "animations";
   public static final String eja = "id";
   public static final String ejb = "baseId";
   public static final String ejc = "model";
   public static final String ejd = "type";
   public static final String eje = "part";
   public static final String ejf = "attach";
   public static final String ejg = "invertAxis";
   public static final String ejh = "mirrorTexture";
   public static final String eji = "translate";
   public static final String ejj = "rotate";
   public static final String ejk = "scale";
   public static final String ejl = "boxes";
   public static final String ejm = "sprites";
   public static final String ejn = "submodel";
   public static final String ejo = "submodels";
   public static final String ejp = "textureOffset";
   public static final String ejq = "coordinates";
   public static final String ejr = "sizeAdd";
   public static final String ejs = "EntityModel";
   public static final String ejt = "EntityModelPart";

   public static d s(JsonObject var0, String var1) {
      net.optifine.config.a var2 = new net.optifine.config.a("CustomEntityModels");
      String var3 = var2.gS(var1);
      String var4 = var2.gT(var1);
      String var5 = net.optifine.util.r.m(var0, "texture");
      int[] var6 = net.optifine.util.r.b(var0.get("textureSize"), 2);
      float var7 = net.optifine.util.r.a(var0, "shadowSize", -1.0F);
      JsonArray var8 = (JsonArray)var0.get("models");
      a(var8, "Missing models");
      HashMap var9 = new HashMap();
      ArrayList var10 = new ArrayList();

      for (int var11 = 0; var11 < var8.size(); var11++) {
         JsonObject var12 = (JsonObject)var8.get(var11);
         a(var12, var9);
         a(var12, var9, var4);
         b(var12, var9);
         f var13 = a(var12, var6, var4);
         if (var13 != null) {
            var10.add(var13);
         }
      }

      f[] var14 = var10.toArray(new f[var10.size()]);
      ResourceLocation var15 = null;
      if (var5 != null) {
         var15 = e(var4, var5, ".png");
      }

      return new d(var3, var4, var15, var14, var7);
   }

   private static void a(JsonObject var0, Map var1) {
      String var2 = net.optifine.util.r.m(var0, "baseId");
      if (var2 != null) {
         JsonObject var3 = (JsonObject)var1.get(var2);
         if (var3 == null) {
            net.minecraft.src.a.warn("BaseID not found: " + var2);
         } else {
            a(var3, var0);
         }
      }
   }

   private static void a(JsonObject var0, Map var1, String var2) {
      String var3 = net.optifine.util.r.m(var0, "model");
      if (var3 != null) {
         ResourceLocation var4 = e(var2, var3, ".jpm");

         try {
            JsonObject var5 = M(var4);
            if (var5 == null) {
               net.minecraft.src.a.warn("Model not found: " + var4);
               return;
            }

            a(var5, var0);
         } catch (IOException var6) {
            net.minecraft.src.a.error(var6.getClass().getName() + ": " + var6.getMessage());
         } catch (JsonParseException var7) {
            net.minecraft.src.a.error(var7.getClass().getName() + ": " + var7.getMessage());
         } catch (Exception var8) {
            var8.printStackTrace();
         }
      }
   }

   private static void a(JsonObject var0, JsonObject var1) {
      for (Entry var3 : var0.entrySet()) {
         if (!((String)var3.getKey()).equals("id") && !var1.has((String)var3.getKey())) {
            var1.add((String)var3.getKey(), (JsonElement)var3.getValue());
         }
      }
   }

   public static ResourceLocation e(String var0, String var1, String var2) {
      if (!var1.endsWith(var2)) {
         var1 = var1 + var2;
      }

      if (!var1.contains("/")) {
         var1 = var0 + "/" + var1;
      } else if (var1.startsWith("./")) {
         var1 = var0 + "/" + var1.substring(2);
      } else if (var1.startsWith("~/")) {
         var1 = "optifine/" + var1.substring(2);
      }

      return new ResourceLocation(var1);
   }

   private static void b(JsonObject var0, Map var1) {
      String var2 = net.optifine.util.r.m(var0, "id");
      if (var2 != null) {
         if (var2.length() < 1) {
            net.minecraft.src.a.warn("Empty model ID: " + var2);
         } else if (var1.containsKey(var2)) {
            net.minecraft.src.a.warn("Duplicate model ID: " + var2);
         } else {
            var1.put(var2, var0);
         }
      }
   }

   public static f a(JsonObject var0, int[] var1, String var2) {
      String var3 = net.optifine.util.r.m(var0, "part");
      a(var3, "Model part not specified, missing \"replace\" or \"attachTo\".");
      boolean var4 = net.optifine.util.r.a(var0, "attach", false);
      a var5 = new a();
      if (var1 != null) {
         var5.bBQ = var1[0];
         var5.bBR = var1[1];
      }

      net.optifine.entity.model.anim.d var6 = null;
      JsonArray var7 = (JsonArray)var0.get("animations");
      if (var7 != null) {
         ArrayList var8 = new ArrayList();

         for (int var9 = 0; var9 < var7.size(); var9++) {
            JsonObject var10 = (JsonObject)var7.get(var9);

            for (Entry var12 : var10.entrySet()) {
               String var13 = (String)var12.getKey();
               String var14 = ((JsonElement)var12.getValue()).getAsString();
               net.optifine.entity.model.anim.g var15 = new net.optifine.entity.model.anim.g(var13, var14);
               var8.add(var15);
            }
         }

         if (var8.size() > 0) {
            net.optifine.entity.model.anim.g[] var17 = var8.toArray(new net.optifine.entity.model.anim.g[var8.size()]);
            var6 = new net.optifine.entity.model.anim.d(var17);
         }
      }

      net.minecraft.client.model.ag var16 = net.optifine.player.i.a(var0, var5, var1, var2);
      return new f(var3, var4, var16, var6);
   }

   private static void a(Object var0, String var1) {
      if (var0 == null) {
         throw new JsonParseException(var1);
      }
   }

   public static JsonObject M(ResourceLocation var0) {
      InputStream var1 = net.minecraft.src.a.u(var0);
      if (var1 == null) {
         return null;
      } else {
         String var2 = net.minecraft.src.a.a(var1, "ASCII");
         var1.close();
         JsonParser var3 = new JsonParser();
         return (JsonObject)var3.parse(var2);
      }
   }
}
