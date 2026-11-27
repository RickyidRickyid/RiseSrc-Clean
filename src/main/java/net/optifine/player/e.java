package net.optifine.player;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.imageio.ImageIO;
import net.minecraft.util.ResourceLocation;
import net.optifine.http.l;
import net.optifine.util.r;

public class e {
   private String epn = null;
   public static final String epo = "items";
   public static final String epp = "type";
   public static final String epq = "active";

   public e(String var1) {
      this.epn = var1;
   }

   public d h(JsonElement var1) {
      if (var1 == null) {
         throw new JsonParseException("JSON object is null, player: " + this.epn);
      } else {
         JsonObject var2 = (JsonObject)var1;
         d var3 = new d();
         JsonArray var4 = (JsonArray)var2.get("items");
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.size(); var5++) {
               JsonObject var6 = (JsonObject)var4.get(var5);
               boolean var7 = r.a(var6, "active", true);
               if (var7) {
                  String var8 = r.m(var6, "type");
                  if (var8 == null) {
                     net.minecraft.src.a.warn("Item type is null, player: " + this.epn);
                  } else {
                     String var9 = r.m(var6, "model");
                     if (var9 == null) {
                        var9 = "items/" + var8 + "/model.cfg";
                     }

                     h var10 = this.it(var9);
                     if (var10 != null) {
                        if (!var10.aEi()) {
                           String var11 = r.m(var6, "texture");
                           if (var11 == null) {
                              var11 = "items/" + var8 + "/users/" + this.epn + ".png";
                           }

                           BufferedImage var12 = this.is(var11);
                           if (var12 == null) {
                              continue;
                           }

                           var10.g(var12);
                           ResourceLocation var13 = new ResourceLocation("optifine.net", var11);
                           var10.g(var13);
                        }

                        var3.a(var10);
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   private BufferedImage is(String var1) {
      String var2 = l.aDS() + "/" + var1;

      try {
         byte[] var3 = net.optifine.http.d.b(var2, net.minecraft.client.d.BL().Cb());
         return ImageIO.read(new ByteArrayInputStream(var3));
      } catch (IOException var5) {
         net.minecraft.src.a.warn("Error loading item texture " + var1 + ": " + var5.getClass().getName() + ": " + var5.getMessage());
         return null;
      }
   }

   private h it(String var1) {
      String var2 = l.aDS() + "/" + var1;

      try {
         byte[] var3 = net.optifine.http.d.b(var2, net.minecraft.client.d.BL().Cb());
         String var4 = new String(var3, StandardCharsets.US_ASCII);
         JsonParser var5 = new JsonParser();
         JsonObject var6 = (JsonObject)var5.parse(var4);
         return i.D(var6);
      } catch (Exception var8) {
         net.minecraft.src.a.warn("Error loading item model " + var1 + ": " + var8.getClass().getName() + ": " + var8.getMessage());
         return null;
      }
   }
}
