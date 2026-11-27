package net.minecraft.client.shader;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bn;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h {
   private static final Logger cqp = LogManager.getLogger();
   private static final c cqq = new c();
   private static h cqr = null;
   private static int cqs = -1;
   private static boolean cqt = true;
   private final Map<String, Object> cqu = Maps.newHashMap();
   private final List<String> cqv = Lists.newArrayList();
   private final List<Integer> cqw = Lists.newArrayList();
   private final List<i> cqx = Lists.newArrayList();
   private final List<Integer> cqy = Lists.newArrayList();
   private final Map<String, i> cqz = Maps.newHashMap();
   private final int cqA;
   private final String cqB;
   private final boolean cqC;
   private boolean cqD;
   private final net.minecraft.client.util.a cqE;
   private final List<Integer> cqF;
   private final List<String> cqG;
   private final f cqH;
   private final f cqI;

   public h(IResourceManager var1, String var2) {
      JsonParser var3 = new JsonParser();
      ResourceLocation var4 = new ResourceLocation("shaders/program/" + var2 + ".json");
      this.cqB = var2;
      InputStream var5 = null;

      try {
         var5 = var1.v(var4).getInputStream();
         JsonObject var6 = var3.parse(IOUtils.toString(var5, Charsets.UTF_8)).getAsJsonObject();
         String var28 = bn.m(var6, "vertex");
         String var8 = bn.m(var6, "fragment");
         JsonArray var9 = bn.a(var6, "samplers", null);
         if (var9 != null) {
            int var10 = 0;

            for (JsonElement var12 : var9) {
               try {
                  this.c(var12);
               } catch (Exception var25) {
                  net.minecraft.client.util.b var14 = net.minecraft.client.util.b.a(var25);
                  var14.dM("samplers[" + var10 + "]");
                  throw var14;
               }

               var10++;
            }
         }

         JsonArray var29 = bn.a(var6, "attributes", null);
         if (var29 != null) {
            int var30 = 0;
            this.cqF = Lists.newArrayListWithCapacity(var29.size());
            this.cqG = Lists.newArrayListWithCapacity(var29.size());

            for (JsonElement var13 : var29) {
               try {
                  this.cqG.add(bn.a(var13, "attribute"));
               } catch (Exception var24) {
                  net.minecraft.client.util.b var15 = net.minecraft.client.util.b.a(var24);
                  var15.dM("attributes[" + var30 + "]");
                  throw var15;
               }

               var30++;
            }
         } else {
            this.cqF = null;
            this.cqG = null;
         }

         JsonArray var31 = bn.a(var6, "uniforms", null);
         if (var31 != null) {
            int var33 = 0;

            for (JsonElement var37 : var31) {
               try {
                  this.d(var37);
               } catch (Exception var23) {
                  net.minecraft.client.util.b var16 = net.minecraft.client.util.b.a(var23);
                  var16.dM("uniforms[" + var33 + "]");
                  throw var16;
               }

               var33++;
            }
         }

         this.cqE = net.minecraft.client.util.a.w(bn.a(var6, "blend", null));
         this.cqC = bn.a(var6, "cull", true);
         this.cqH = f.a(var1, g.cqi, var28);
         this.cqI = f.a(var1, g.cqj, var8);
         this.cqA = e.Sj().Sk();
         e.Sj().b(this);
         this.St();
         if (this.cqG != null) {
            for (String var36 : this.cqG) {
               int var38 = OpenGlHelper.b(this.cqA, var36);
               this.cqF.add(var38);
            }
         }
      } catch (Exception var26) {
         net.minecraft.client.util.b var7 = net.minecraft.client.util.b.a(var26);
         var7.dN(var4.aum());
         throw var7;
      } finally {
         IOUtils.closeQuietly(var5);
      }

      this.Mi();
   }

   public void Sc() {
      e.Sj().a(this);
   }

   public void Sr() {
      OpenGlHelper.cY(0);
      cqs = -1;
      cqr = null;
      cqt = true;

      for (int var1 = 0; var1 < this.cqw.size(); var1++) {
         if (this.cqu.get(this.cqv.get(var1)) != null) {
            GlStateManager.cN(OpenGlHelper.bQg + var1);
            GlStateManager.ap(0);
         }
      }
   }

   public void Ss() {
      this.cqD = false;
      cqr = this;
      this.cqE.SB();
      if (this.cqA != cqs) {
         OpenGlHelper.cY(this.cqA);
         cqs = this.cqA;
      }

      if (this.cqC) {
         GlStateManager.Kt();
      } else {
         GlStateManager.Ku();
      }

      for (int var1 = 0; var1 < this.cqw.size(); var1++) {
         if (this.cqu.get(this.cqv.get(var1)) != null) {
            GlStateManager.cN(OpenGlHelper.bQg + var1);
            GlStateManager.Kz();
            Object var2 = this.cqu.get(this.cqv.get(var1));
            int var3 = -1;
            if (var2 instanceof a) {
               var3 = ((a)var2).cpE;
            } else if (var2 instanceof ITextureObject) {
               var3 = ((ITextureObject)var2).LX();
            } else if (var2 instanceof Integer) {
               var3 = (Integer)var2;
            }

            if (var3 != -1) {
               GlStateManager.ap(var3);
               OpenGlHelper.X(OpenGlHelper.a(this.cqA, this.cqv.get(var1)), var1);
            }
         }
      }

      for (i var5 : this.cqx) {
         var5.Sx();
      }
   }

   public void Mi() {
      this.cqD = true;
   }

   public i dH(String var1) {
      return this.cqz.containsKey(var1) ? this.cqz.get(var1) : null;
   }

   public i dI(String var1) {
      return (i)(this.cqz.containsKey(var1) ? this.cqz.get(var1) : cqq);
   }

   private void St() {
      int var1 = 0;

      for (int var2 = 0; var1 < this.cqv.size(); var2++) {
         String var3 = this.cqv.get(var1);
         int var4 = OpenGlHelper.a(this.cqA, var3);
         if (var4 == -1) {
            cqp.warn("Shader " + this.cqB + "could not find sampler named " + var3 + " in the specified shader program.");
            this.cqu.remove(var3);
            this.cqv.remove(var2);
            var2--;
         } else {
            this.cqw.add(var4);
         }

         var1++;
      }

      for (i var7 : this.cqx) {
         String var8 = var7.Sm();
         int var5 = OpenGlHelper.a(this.cqA, var8);
         if (var5 == -1) {
            cqp.warn("Could not find uniform named " + var8 + " in the specified shader program.");
         } else {
            this.cqy.add(var5);
            var7.ed(var5);
            this.cqz.put(var8, var7);
         }
      }
   }

   private void c(JsonElement var1) {
      JsonObject var2 = bn.e(var1, "sampler");
      String var3 = bn.m(var2, "name");
      if (!bn.h(var2, "file")) {
         this.cqu.put(var3, null);
         this.cqv.add(var3);
      } else {
         this.cqv.add(var3);
      }
   }

   public void a(String var1, Object var2) {
      this.cqu.remove(var1);
      this.cqu.put(var1, var2);
      this.Mi();
   }

   private void d(JsonElement var1) {
      JsonObject var2 = bn.e(var1, "uniform");
      String var3 = bn.m(var2, "name");
      int var4 = i.dJ(bn.m(var2, "type"));
      int var5 = bn.p(var2, "count");
      float[] var6 = new float[Math.max(var5, 16)];
      JsonArray var7 = bn.r(var2, "values");
      if (var7.size() != var5 && var7.size() > 1) {
         throw new net.minecraft.client.util.b("Invalid amount of values specified (expected " + var5 + ", found " + var7.size() + ")");
      } else {
         int var8 = 0;

         for (JsonElement var10 : var7) {
            try {
               var6[var8] = bn.c(var10, "value");
            } catch (Exception var13) {
               net.minecraft.client.util.b var12 = net.minecraft.client.util.b.a(var13);
               var12.dM("values[" + var8 + "]");
               throw var12;
            }

            var8++;
         }

         if (var5 > 1 && var7.size() == 1) {
            while (var8 < var5) {
               var6[var8] = var6[0];
               var8++;
            }
         }

         int var14 = var5 > 1 && var5 <= 4 && var4 < 8 ? var5 - 1 : 0;
         i var15 = new i(var3, var4 + var14, var5, this);
         if (var4 <= 3) {
            var15.u((int)var6[0], (int)var6[1], (int)var6[2], (int)var6[3]);
         } else if (var4 <= 7) {
            var15.k(var6[0], var6[1], var6[2], var6[3]);
         } else {
            var15.d(var6);
         }

         this.cqx.add(var15);
      }
   }

   public f Su() {
      return this.cqH;
   }

   public f Sv() {
      return this.cqI;
   }

   public int Sw() {
      return this.cqA;
   }
}
