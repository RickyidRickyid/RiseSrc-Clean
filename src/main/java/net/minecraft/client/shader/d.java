package net.minecraft.client.shader;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bn;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class d {
   private final a cpS;
   private final IResourceManager cpT;
   private final String cpU;
   private final List<b> cpV = Lists.newArrayList();
   private final Map<String, a> cpW = Maps.newHashMap();
   private final List<a> cpX = Lists.newArrayList();
   private Matrix4f cpP;
   private int cpY;
   private int cpZ;
   private float cqa;
   private float cqb;

   public d(TextureManager var1, IResourceManager var2, a var3, ResourceLocation var4) {
      this.cpT = var2;
      this.cpS = var3;
      this.cqa = 0.0F;
      this.cqb = 0.0F;
      this.cpY = var3.cpA;
      this.cpZ = var3.cpB;
      this.cpU = var4.toString();
      this.Sg();
      this.a(var1, var4);
   }

   public void a(TextureManager var1, ResourceLocation var2) {
      JsonParser var3 = new JsonParser();
      InputStream var4 = null;

      try {
         IResource var5 = this.cpT.v(var2);
         var4 = var5.getInputStream();
         JsonObject var22 = var3.parse(IOUtils.toString(var4, Charsets.UTF_8)).getAsJsonObject();
         if (bn.j(var22, "targets")) {
            JsonArray var7 = var22.getAsJsonArray("targets");
            int var8 = 0;

            for (JsonElement var10 : var7) {
               try {
                  this.a(var10);
               } catch (Exception var19) {
                  net.minecraft.client.util.b var12 = net.minecraft.client.util.b.a(var19);
                  var12.dM("targets[" + var8 + "]");
                  throw var12;
               }

               var8++;
            }
         }

         if (bn.j(var22, "passes")) {
            JsonArray var23 = var22.getAsJsonArray("passes");
            int var24 = 0;

            for (JsonElement var26 : var23) {
               try {
                  this.a(var1, var26);
               } catch (Exception var18) {
                  net.minecraft.client.util.b var27 = net.minecraft.client.util.b.a(var18);
                  var27.dM("passes[" + var24 + "]");
                  throw var27;
               }

               var24++;
            }
         }
      } catch (Exception var20) {
         net.minecraft.client.util.b var6 = net.minecraft.client.util.b.a(var20);
         var6.dN(var2.aum());
         throw var6;
      } finally {
         IOUtils.closeQuietly(var4);
      }
   }

   private void a(JsonElement var1) {
      if (bn.f(var1)) {
         this.g(var1.getAsString(), this.cpY, this.cpZ);
      } else {
         JsonObject var2 = bn.e(var1, "target");
         String var3 = bn.m(var2, "name");
         int var4 = bn.a(var2, "width", this.cpY);
         int var5 = bn.a(var2, "height", this.cpZ);
         if (this.cpW.containsKey(var3)) {
            throw new net.minecraft.client.util.b(var3 + " is already defined");
         }

         this.g(var3, var4, var5);
      }
   }

   private void a(TextureManager var1, JsonElement var2) {
      JsonObject var3 = bn.e(var2, "pass");
      String var4 = bn.m(var3, "name");
      String var5 = bn.m(var3, "intarget");
      String var6 = bn.m(var3, "outtarget");
      a var7 = this.dG(var5);
      a var8 = this.dG(var6);
      if (var7 == null) {
         throw new net.minecraft.client.util.b("Input target '" + var5 + "' does not exist");
      } else if (var8 == null) {
         throw new net.minecraft.client.util.b("Output target '" + var6 + "' does not exist");
      } else {
         b var9 = this.a(var4, var7, var8);
         JsonArray var10 = bn.a(var3, "auxtargets", null);
         if (var10 != null) {
            int var11 = 0;

            for (JsonElement var13 : var10) {
               try {
                  JsonObject var14 = bn.e(var13, "auxtarget");
                  String var30 = bn.m(var14, "name");
                  String var16 = bn.m(var14, "id");
                  a var17 = this.dG(var16);
                  if (var17 == null) {
                     ResourceLocation var18 = new ResourceLocation("textures/effect/" + var16 + ".png");

                     try {
                        this.cpT.v(var18);
                     } catch (FileNotFoundException var24) {
                        throw new net.minecraft.client.util.b("Render target or texture '" + var16 + "' does not exist");
                     }

                     var1.a(var18);
                     ITextureObject var19 = var1.k(var18);
                     int var20 = bn.p(var14, "width");
                     int var21 = bn.p(var14, "height");
                     boolean var22 = bn.n(var14, "bilinear");
                     if (var22) {
                        GL11.glTexParameteri(3553, 10241, 9729);
                        GL11.glTexParameteri(3553, 10240, 9729);
                     } else {
                        GL11.glTexParameteri(3553, 10241, 9728);
                        GL11.glTexParameteri(3553, 10240, 9728);
                     }

                     var9.a(var30, var19.LX(), var20, var21);
                  } else {
                     var9.a(var30, var17, var17.cpy, var17.cpz);
                  }
               } catch (Exception var25) {
                  net.minecraft.client.util.b var15 = net.minecraft.client.util.b.a(var25);
                  var15.dM("auxtargets[" + var11 + "]");
                  throw var15;
               }

               var11++;
            }
         }

         JsonArray var26 = bn.a(var3, "uniforms", null);
         if (var26 != null) {
            int var27 = 0;

            for (JsonElement var29 : var26) {
               try {
                  this.b(var29);
               } catch (Exception var23) {
                  net.minecraft.client.util.b var31 = net.minecraft.client.util.b.a(var23);
                  var31.dM("uniforms[" + var27 + "]");
                  throw var31;
               }

               var27++;
            }
         }
      }
   }

   private void b(JsonElement var1) {
      JsonObject var2 = bn.e(var1, "uniform");
      String var3 = bn.m(var2, "name");
      i var4 = this.cpV.get(this.cpV.size() - 1).Se().dH(var3);
      if (var4 == null) {
         throw new net.minecraft.client.util.b("Uniform '" + var3 + "' does not exist");
      } else {
         float[] var5 = new float[4];
         int var6 = 0;

         for (JsonElement var8 : bn.r(var2, "values")) {
            try {
               var5[var6] = bn.c(var8, "value");
            } catch (Exception var11) {
               net.minecraft.client.util.b var10 = net.minecraft.client.util.b.a(var11);
               var10.dM("values[" + var6 + "]");
               throw var10;
            }

            var6++;
         }

         switch (var6) {
            case 0:
            default:
               break;
            case 1:
               var4.aN(var5[0]);
               break;
            case 2:
               var4.o(var5[0], var5[1]);
               break;
            case 3:
               var4.r(var5[0], var5[1], var5[2]);
               break;
            case 4:
               var4.j(var5[0], var5[1], var5[2], var5[3]);
         }
      }
   }

   public a dF(String var1) {
      return this.cpW.get(var1);
   }

   public void g(String var1, int var2, int var3) {
      a var4 = new a(var2, var3, true);
      var4.i(0.0F, 0.0F, 0.0F, 0.0F);
      this.cpW.put(var1, var4);
      if (var2 == this.cpY && var3 == this.cpZ) {
         this.cpX.add(var4);
      }
   }

   public void Sf() {
      for (a var2 : this.cpW.values()) {
         var2.RW();
      }

      for (b var4 : this.cpV) {
         var4.Sc();
      }

      this.cpV.clear();
   }

   public b a(String var1, a var2, a var3) {
      b var4 = new b(this.cpT, var1, var2, var3);
      this.cpV.add(this.cpV.size(), var4);
      return var4;
   }

   private void Sg() {
      this.cpP = new Matrix4f();
      this.cpP.setIdentity();
      this.cpP.m00 = 2.0F / (float)this.cpS.cpy;
      this.cpP.m11 = 2.0F / (float)(-this.cpS.cpz);
      this.cpP.m22 = -0.0020001999F;
      this.cpP.m33 = 1.0F;
      this.cpP.m03 = -1.0F;
      this.cpP.m13 = 1.0F;
      this.cpP.m23 = -1.0001999F;
   }

   public void an(int var1, int var2) {
      this.cpY = this.cpS.cpy;
      this.cpZ = this.cpS.cpz;
      this.Sg();

      for (b var4 : this.cpV) {
         var4.a(this.cpP);
      }

      for (a var6 : this.cpX) {
         var6.ak(var1, var2);
      }
   }

   public void aO(float var1) {
      if (var1 < this.cqb) {
         this.cqa = this.cqa + (1.0F - this.cqb);
         this.cqa += var1;
      } else {
         this.cqa = this.cqa + (var1 - this.cqb);
      }

      this.cqb = var1;

      while (this.cqa > 20.0F) {
         this.cqa -= 20.0F;
      }

      for (b var3 : this.cpV) {
         var3.aM(this.cqa / 20.0F);
      }
   }

   public final String Sh() {
      return this.cpU;
   }

   private a dG(String var1) {
      return var1 == null ? null : (var1.equals("minecraft:main") ? this.cpS : this.cpW.get(var1));
   }
}
