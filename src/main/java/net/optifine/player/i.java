package net.optifine.player;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.model.ag;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import net.optifine.util.r;

public class i {
   private static final JsonParser epH = new JsonParser();
   public static final String epI = "type";
   public static final String epJ = "textureSize";
   public static final String epK = "usePlayerTexture";
   public static final String epL = "models";
   public static final String epM = "id";
   public static final String epN = "baseId";
   public static final String epO = "type";
   public static final String epP = "texture";
   public static final String epQ = "textureSize";
   public static final String epR = "attachTo";
   public static final String epS = "invertAxis";
   public static final String epT = "mirrorTexture";
   public static final String epU = "translate";
   public static final String epV = "rotate";
   public static final String epW = "scale";
   public static final String epX = "boxes";
   public static final String epY = "sprites";
   public static final String epZ = "submodel";
   public static final String eqa = "submodels";
   public static final String eqb = "textureOffset";
   public static final String eqc = "coordinates";
   public static final String eqd = "sizeAdd";
   public static final String eqe = "uvDown";
   public static final String eqf = "uvUp";
   public static final String eqg = "uvNorth";
   public static final String eqh = "uvSouth";
   public static final String eqi = "uvWest";
   public static final String eqj = "uvEast";
   public static final String eqk = "uvFront";
   public static final String eql = "uvBack";
   public static final String eqm = "uvLeft";
   public static final String eqn = "uvRight";
   public static final String eqo = "PlayerItem";
   public static final String eqp = "ModelBox";

   public static h D(JsonObject var0) {
      String var1 = r.m(var0, "type");
      if (!net.minecraft.src.a.a(var1, "PlayerItem")) {
         throw new JsonParseException("Unknown model type: " + var1);
      } else {
         int[] var2 = r.b(var0.get("textureSize"), 2);
         a(var2, "Missing texture size");
         Dimension var3 = new Dimension(var2[0], var2[1]);
         boolean var4 = r.a(var0, "usePlayerTexture", false);
         JsonArray var5 = (JsonArray)var0.get("models");
         a(var5, "Missing elements");
         HashMap var6 = new HashMap();
         ArrayList var7 = new ArrayList();
         new ArrayList();

         for (int var8 = 0; var8 < var5.size(); var8++) {
            JsonObject var9 = (JsonObject)var5.get(var8);
            String var10 = r.m(var9, "baseId");
            if (var10 != null) {
               JsonObject var11 = (JsonObject)var6.get(var10);
               if (var11 == null) {
                  net.minecraft.src.a.warn("BaseID not found: " + var10);
                  continue;
               }

               for (Entry var13 : var11.entrySet()) {
                  if (!var9.has((String)var13.getKey())) {
                     var9.add((String)var13.getKey(), (JsonElement)var13.getValue());
                  }
               }
            }

            String var15 = r.m(var9, "id");
            if (var15 != null) {
               if (!var6.containsKey(var15)) {
                  var6.put(var15, var9);
               } else {
                  net.minecraft.src.a.warn("Duplicate model ID: " + var15);
               }
            }

            j var16 = a(var9, var3);
            if (var16 != null) {
               var7.add(var16);
            }
         }

         j[] var14 = var7.toArray(new j[var7.size()]);
         return new h(var3, var4, var14);
      }
   }

   private static void a(Object var0, String var1) {
      if (var0 == null) {
         throw new JsonParseException(var1);
      }
   }

   private static ResourceLocation iu(String var0) {
      int var1 = var0.indexOf(58);
      if (var1 < 0) {
         return new ResourceLocation(var0);
      } else {
         String var2 = var0.substring(0, var1);
         String var3 = var0.substring(var1 + 1);
         return new ResourceLocation(var2, var3);
      }
   }

   private static int iv(String var0) {
      if (var0 == null) {
         return 0;
      } else if (var0.equals("body")) {
         return 0;
      } else if (var0.equals("head")) {
         return 1;
      } else if (var0.equals("leftArm")) {
         return 2;
      } else if (var0.equals("rightArm")) {
         return 3;
      } else if (var0.equals("leftLeg")) {
         return 4;
      } else if (var0.equals("rightLeg")) {
         return 5;
      } else if (var0.equals("cape")) {
         return 6;
      } else {
         net.minecraft.src.a.warn("Unknown attachModel: " + var0);
         return 0;
      }
   }

   public static j a(JsonObject var0, Dimension var1) {
      String var2 = r.m(var0, "type");
      if (!net.minecraft.src.a.a(var2, "ModelBox")) {
         net.minecraft.src.a.warn("Unknown model type: " + var2);
         return null;
      } else {
         String var3 = r.m(var0, "attachTo");
         int var4 = iv(var3);
         c var5 = new c();
         var5.bBQ = var1.width;
         var5.bBR = var1.height;
         ag var6 = a(var0, var5, null, null);
         return new j(var4, var6);
      }
   }

   public static ag a(JsonObject var0, net.minecraft.client.model.d var1, int[] var2, String var3) {
      ag var4 = new ag(var1);
      String var5 = r.m(var0, "id");
      var4.da(var5);
      float var6 = r.a(var0, "scale", 1.0F);
      var4.bFu = var6;
      var4.bFv = var6;
      var4.bFw = var6;
      String var7 = r.m(var0, "texture");
      if (var7 != null) {
         var4.g(net.optifine.entity.model.b.e(var3, var7, ".png"));
      }

      int[] var8 = r.b(var0.get("textureSize"), 2);
      if (var8 == null) {
         var8 = var2;
      }

      if (var8 != null) {
         var4.F(var8[0], var8[1]);
      }

      String var9 = r.a(var0, "invertAxis", "").toLowerCase();
      boolean var10 = var9.contains("x");
      boolean var11 = var9.contains("y");
      boolean var12 = var9.contains("z");
      float[] var13 = r.a(var0.get("translate"), 3, new float[3]);
      if (var10) {
         var13[0] = -var13[0];
      }

      if (var11) {
         var13[1] = -var13[1];
      }

      if (var12) {
         var13[2] = -var13[2];
      }

      float[] var14 = r.a(var0.get("rotate"), 3, new float[3]);

      for (int var15 = 0; var15 < var14.length; var15++) {
         var14[var15] = var14[var15] / 180.0F * bt.dCj;
      }

      if (var10) {
         var14[0] = -var14[0];
      }

      if (var11) {
         var14[1] = -var14[1];
      }

      if (var12) {
         var14[2] = -var14[2];
      }

      var4.g(var13[0], var13[1], var13[2]);
      var4.bFd = var14[0];
      var4.bFe = var14[1];
      var4.bFf = var14[2];
      String var26 = r.a(var0, "mirrorTexture", "").toLowerCase();
      boolean var16 = var26.contains("com.alan.clients.protection.external.u");
      boolean var17 = var26.contains("v");
      if (var16) {
         var4.bFi = true;
      }

      if (var17) {
         var4.bFt = true;
      }

      JsonArray var18 = var0.getAsJsonArray("boxes");
      if (var18 != null) {
         for (int var19 = 0; var19 < var18.size(); var19++) {
            JsonObject var20 = var18.get(var19).getAsJsonObject();
            int[] var21 = r.b(var20.get("textureOffset"), 2);
            int[][] var22 = E(var20);
            if (var21 == null && var22 == null) {
               throw new JsonParseException("Texture offset not specified");
            }

            float[] var23 = r.a(var20.get("coordinates"), 6);
            if (var23 == null) {
               throw new JsonParseException("Coordinates not specified");
            }

            if (var10) {
               var23[0] = -var23[0] - var23[3];
            }

            if (var11) {
               var23[1] = -var23[1] - var23[4];
            }

            if (var12) {
               var23[2] = -var23[2] - var23[5];
            }

            float var24 = r.a(var20, "sizeAdd", 0.0F);
            if (var22 != null) {
               var4.a(var22, var23[0], var23[1], var23[2], var23[3], var23[4], var23[5], var24);
            } else {
               var4.E(var21[0], var21[1]);
               var4.a(var23[0], var23[1], var23[2], (int)var23[3], (int)var23[4], (int)var23[5], var24);
            }
         }
      }

      JsonArray var27 = var0.getAsJsonArray("sprites");
      if (var27 != null) {
         for (int var28 = 0; var28 < var27.size(); var28++) {
            JsonObject var30 = var27.get(var28).getAsJsonObject();
            int[] var33 = r.b(var30.get("textureOffset"), 2);
            if (var33 == null) {
               throw new JsonParseException("Texture offset not specified");
            }

            float[] var35 = r.a(var30.get("coordinates"), 6);
            if (var35 == null) {
               throw new JsonParseException("Coordinates not specified");
            }

            if (var10) {
               var35[0] = -var35[0] - var35[3];
            }

            if (var11) {
               var35[1] = -var35[1] - var35[4];
            }

            if (var12) {
               var35[2] = -var35[2] - var35[5];
            }

            float var37 = r.a(var30, "sizeAdd", 0.0F);
            var4.E(var33[0], var33[1]);
            var4.b(var35[0], var35[1], var35[2], (int)var35[3], (int)var35[4], (int)var35[5], var37);
         }
      }

      JsonObject var29 = (JsonObject)var0.get("submodel");
      if (var29 != null) {
         ag var31 = a(var29, var1, var8, var3);
         var4.a(var31);
      }

      JsonArray var32 = (JsonArray)var0.get("submodels");
      if (var32 != null) {
         for (int var34 = 0; var34 < var32.size(); var34++) {
            JsonObject var36 = (JsonObject)var32.get(var34);
            ag var38 = a(var36, var1, var8, var3);
            if (var38.tH() != null) {
               ag var25 = var4.db(var38.tH());
               if (var25 != null) {
                  net.minecraft.src.a.warn("Duplicate model ID: " + var38.tH());
               }
            }

            var4.a(var38);
         }
      }

      return var4;
   }

   private static int[][] E(JsonObject var0) {
      int[][] var1 = new int[][]{
         r.b(var0.get("uvDown"), 4),
         r.b(var0.get("uvUp"), 4),
         r.b(var0.get("uvNorth"), 4),
         r.b(var0.get("uvSouth"), 4),
         r.b(var0.get("uvWest"), 4),
         r.b(var0.get("uvEast"), 4)
      };
      if (var1[2] == null) {
         var1[2] = r.b(var0.get("uvFront"), 4);
      }

      if (var1[3] == null) {
         var1[3] = r.b(var0.get("uvBack"), 4);
      }

      if (var1[4] == null) {
         var1[4] = r.b(var0.get("uvLeft"), 4);
      }

      if (var1[5] == null) {
         var1[5] = r.b(var0.get("uvRight"), 4);
      }

      boolean var2 = false;

      for (int[] var6 : var1) {
         if (var6 != null) {
            var2 = true;
            break;
         }
      }

      return !var2 ? null : var1;
   }
}
