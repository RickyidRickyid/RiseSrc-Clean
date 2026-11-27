package net.optifine.entity.model;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.ResourceLocation;

public class c {
   private static boolean dj = false;
   private static Map<Class, Render> eju = null;
   private static Map<Class, TileEntitySpecialRenderer> ejv = null;

   public static void jR() {
      Map var0 = Oj();
      Map var1 = aCP();
      if (var0 == null) {
         net.minecraft.src.a.warn("Entity render map not found, custom entity models are DISABLED.");
      } else if (var1 == null) {
         net.minecraft.src.a.warn("Tile entity render map not found, custom entity models are DISABLED.");
      } else {
         dj = false;
         var0.clear();
         var1.clear();
         var0.putAll(eju);
         var1.putAll(ejv);
         if (net.minecraft.src.a.apP()) {
            ResourceLocation[] var2 = aCQ();

            for (int var3 = 0; var3 < var2.length; var3++) {
               ResourceLocation var4 = var2[var3];
               net.minecraft.src.a.fQ("CustomEntityModel: " + var4.aum());
               g var5 = N(var4);
               if (var5 != null) {
                  Class var6 = var5.Ob();
                  if (var6 != null) {
                     if (var5 instanceof Render) {
                        var0.put(var6, (Render)var5);
                     } else if (var5 instanceof TileEntitySpecialRenderer) {
                        var1.put(var6, (TileEntitySpecialRenderer)var5);
                     } else {
                        net.minecraft.src.a.warn("Unknown renderer type: " + var5.getClass().getName());
                     }

                     dj = true;
                  }
               }
            }
         }
      }
   }

   private static Map<Class, Render> Oj() {
      RenderManager var0 = net.minecraft.client.d.BL().Cr();
      Map var1 = var0.Oj();
      if (var1 == null) {
         return null;
      } else {
         if (eju == null) {
            eju = new HashMap<>(var1);
         }

         return var1;
      }
   }

   private static Map<Class, TileEntitySpecialRenderer> aCP() {
      Map var0 = TileEntityRendererDispatcher.cet.ces;
      if (ejv == null) {
         ejv = new HashMap<>(var0);
      }

      return var0;
   }

   private static ResourceLocation[] aCQ() {
      String var0 = "optifine/cem/";
      String var1 = ".jem";
      ArrayList var2 = new ArrayList();
      String[] var3 = e.aCU();

      for (int var4 = 0; var4 < var3.length; var4++) {
         String var5 = var3[var4];
         String var6 = "optifine/cem/" + var5 + ".jem";
         ResourceLocation var7 = new ResourceLocation(var6);
         if (net.minecraft.src.a.F(var7)) {
            var2.add(var7);
         }
      }

      return var2.toArray(new ResourceLocation[var2.size()]);
   }

   private static g N(ResourceLocation var0) {
      try {
         JsonObject var1 = b.M(var0);
         return t(var1, var0.aum());
      } catch (IOException var3) {
         net.minecraft.src.a.error(var3.getClass().getName() + ": " + var3.getMessage());
         return null;
      } catch (JsonParseException var4) {
         net.minecraft.src.a.error(var4.getClass().getName() + ": " + var4.getMessage());
         return null;
      } catch (Exception var5) {
         var5.printStackTrace();
         return null;
      }
   }

   private static g t(JsonObject var0, String var1) {
      d var2 = b.s(var0, var1);
      String var3 = var2.getName();
      h var4 = e.hZ(var3);
      a(var4, "Entity not found: " + var3);
      Class var5 = var4.Ob();
      a(var5, "Entity class not found: " + var3);
      g var6 = a(var4, var2);
      if (var6 == null) {
         return null;
      } else {
         var6.f(var5);
         return var6;
      }
   }

   private static g a(h var0, d var1) {
      ResourceLocation var2 = var1.HS();
      f[] var3 = var1.aCR();
      float var4 = var1.aCS();
      if (var4 < 0.0F) {
         var4 = var0.aCS();
      }

      net.minecraft.client.model.d var5 = var0.aCZ();
      if (var5 == null) {
         return null;
      } else {
         net.optifine.entity.model.anim.c var6 = new net.optifine.entity.model.anim.c(var0, var5, var3);
         if (!a(var0, var5, var3, var6)) {
            return null;
         } else {
            g var7 = var0.a(var5, var4);
            if (var7 == null) {
               throw new JsonParseException("Entity renderer is null, model: " + var0.getName() + ", adapter: " + var0.getClass().getName());
            } else {
               if (var2 != null) {
                  var7.i(var2);
               }

               return var7;
            }
         }
      }
   }

   private static boolean a(h var0, net.minecraft.client.model.d var1, f[] var2, net.optifine.entity.model.anim.c var3) {
      for (int var4 = 0; var4 < var2.length; var4++) {
         f var5 = var2[var4];
         if (!a(var0, var1, var5, var3)) {
            return false;
         }
      }

      return true;
   }

   private static boolean a(h var0, net.minecraft.client.model.d var1, f var2, net.optifine.entity.model.anim.c var3) {
      String var4 = var2.aCW();
      net.minecraft.client.model.ag var5 = var0.a(var1, var4);
      if (var5 == null) {
         net.minecraft.src.a.warn("Model part not found: " + var4 + ", model: " + var1);
         return false;
      } else {
         if (!var2.aCX()) {
            if (var5.bFl != null) {
               var5.bFl.clear();
            }

            if (var5.bFs != null) {
               var5.bFs.clear();
            }

            if (var5.bFm != null) {
               net.minecraft.client.model.ag[] var6 = var0.b(var1);
               Set var7 = Collections.newSetFromMap(new IdentityHashMap());
               var7.addAll(Arrays.asList(var6));
               List var8 = var5.bFm;
               Iterator var9 = var8.iterator();

               while (var9.hasNext()) {
                  net.minecraft.client.model.ag var10 = (net.minecraft.client.model.ag)var9.next();
                  if (!var7.contains(var10)) {
                     var9.remove();
                  }
               }
            }
         }

         var5.a(var2.aCV());
         net.optifine.entity.model.anim.d var11 = var2.aCY();
         if (var11 != null) {
            var3.c(var2.aCV());
            var3.b(var5);
            if (!var11.a(var3)) {
               return false;
            }

            var2.aCV().a(var11);
         }

         return true;
      }
   }

   private static void a(Object var0, String var1) {
      if (var0 == null) {
         throw new JsonParseException(var1);
      }
   }

   public static boolean bd() {
      return dj;
   }
}
