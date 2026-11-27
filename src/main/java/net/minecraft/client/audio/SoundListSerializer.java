package net.minecraft.client.audio;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import net.minecraft.util.bn;
import org.apache.commons.lang3.Validate;

public class SoundListSerializer implements JsonDeserializer<SoundList> {
   public SoundList a(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = bn.e(var1, "entry");
      SoundList var5 = new SoundList();
      var5.T(bn.a(var4, "replace", false));
      SoundCategory var6 = SoundCategory.cE(bn.a(var4, "category", SoundCategory.bmf.Df()));
      var5.a(var6);
      Validate.notNull(var6, "Invalid category", new Object[0]);
      if (var4.has("sounds")) {
         JsonArray var7 = bn.r(var4, "sounds");

         for (int var8 = 0; var8 < var7.size(); var8++) {
            JsonElement var9 = var7.get(var8);
            SoundList$SoundEntry var10 = new SoundList$SoundEntry();
            if (bn.f(var9)) {
               var10.cF(bn.a(var9, "sound"));
            } else {
               JsonObject var11 = bn.e(var9, "sound");
               var10.cF(bn.m(var11, "name"));
               if (var11.has("type")) {
                  SoundList$SoundEntry$Type var12 = SoundList$SoundEntry$Type.cG(bn.m(var11, "type"));
                  Validate.notNull(var12, "Invalid type", new Object[0]);
                  var10.a(var12);
               }

               if (var11.has("volume")) {
                  float var13 = bn.o(var11, "volume");
                  Validate.isTrue(var13 > 0.0F, "Invalid volume", new Object[0]);
                  var10.M(var13);
               }

               if (var11.has("pitch")) {
                  float var14 = bn.o(var11, "pitch");
                  Validate.isTrue(var14 > 0.0F, "Invalid pitch", new Object[0]);
                  var10.N(var14);
               }

               if (var11.has("weight")) {
                  int var15 = bn.p(var11, "weight");
                  Validate.isTrue(var15 > 0, "Invalid weight", new Object[0]);
                  var10.by(var15);
               }

               if (var11.has("stream")) {
                  var10.U(bn.n(var11, "stream"));
               }
            }

            var5.Dp().add(var10);
         }
      }

      return var5;
   }
}
