package net.optifine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel$Builder;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class ad {
   public String gK = null;
   public String cdg = null;
   public int blD = 1;
   public int[] edD = null;
   public String bUh = null;
   public Map<String, String> edE = null;
   public String edF = null;
   public Map<String, String> edG = null;
   public net.optifine.config.o edH = null;
   public boolean edI = false;
   public int edJ = 0;
   public net.optifine.config.o edK = null;
   public net.optifine.config.o edL = null;
   public net.optifine.config.o edM = null;
   public net.optifine.config.l[] edN = null;
   public int edO = 0;
   public int edP = 1;
   public float cKe = 0.0F;
   public float edQ = 0.0F;
   public int edR = 0;
   public float edS = 1.0F;
   public int bmu = 0;
   public ResourceLocation bFy = null;
   public Map edT = null;
   public TextureAtlasSprite bTR = null;
   public Map edU = null;
   public IBakedModel edV = null;
   public Map<String, IBakedModel> edW = null;
   public IBakedModel edX = null;
   public Map<String, IBakedModel> edY = null;
   private int bBQ = 0;
   private int bBR = 0;
   public static final int edZ = 0;
   public static final int eea = 1;
   public static final int eeb = 2;
   public static final int eec = 3;
   public static final int eed = 0;
   public static final int eee = 1;
   public static final int eef = 2;
   public static final String eeg = "inventory";

   public ad(Properties var1, String var2) {
      this.gK = gS(var2);
      this.cdg = gT(var2);
      this.blD = this.dJ(var1.getProperty("type"));
      this.edD = this.ac(var1.getProperty("items"), var1.getProperty("matchItems"));
      this.edG = e(var1, this.cdg);
      this.edF = a(var1.getProperty("model"), var2, this.cdg, this.blD, this.edG);
      this.edE = d(var1, this.cdg);
      boolean var3 = this.edG == null && this.edF == null;
      this.bUh = a(var1.getProperty("texture"), var1.getProperty("tile"), var1.getProperty("source"), var2, this.cdg, this.blD, this.edE, var3);
      String var4 = var1.getProperty("damage");
      if (var4 != null) {
         this.edI = var4.contains("%");
         var4 = var4.replace("%", "");
         this.edH = this.hz(var4);
         this.edJ = this.x(var1.getProperty("damageMask"), 0);
      }

      this.edK = this.hz(var1.getProperty("stackSize"));
      this.edL = this.a(var1.getProperty("enchantmentIDs"), new net.optifine.config.m());
      this.edM = this.hz(var1.getProperty("enchantmentLevels"));
      this.edN = this.b(var1);
      this.edO = this.hB(var1.getProperty("hand"));
      this.edP = net.optifine.render.b.iA(var1.getProperty("blend"));
      this.cKe = this.b(var1.getProperty("speed"), 0.0F);
      this.edQ = this.b(var1.getProperty("rotation"), 0.0F);
      this.edR = this.x(var1.getProperty("layer"), 0);
      this.bmu = this.x(var1.getProperty("weight"), 0);
      this.edS = this.b(var1.getProperty("duration"), 1.0F);
   }

   private static String gS(String var0) {
      String var1 = var0;
      int var2 = var0.lastIndexOf(47);
      if (var2 >= 0) {
         var1 = var0.substring(var2 + 1);
      }

      int var3 = var1.lastIndexOf(46);
      if (var3 >= 0) {
         var1 = var1.substring(0, var3);
      }

      return var1;
   }

   private static String gT(String var0) {
      int var1 = var0.lastIndexOf(47);
      return var1 < 0 ? "" : var0.substring(0, var1);
   }

   private int dJ(String var1) {
      if (var1 == null) {
         return 1;
      } else if (var1.equals("item")) {
         return 1;
      } else if (var1.equals("enchantment")) {
         return 2;
      } else if (var1.equals("armor")) {
         return 3;
      } else {
         net.minecraft.src.a.warn("Unknown method: " + var1);
         return 0;
      }
   }

   private int[] ac(String var1, String var2) {
      if (var1 == null) {
         var1 = var2;
      }

      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         TreeSet var3 = new TreeSet();
         String[] var4 = net.minecraft.src.a.V(var1, " ");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            int var7 = net.minecraft.src.a.x(var6, -1);
            if (var7 >= 0) {
               var3.add(new Integer(var7));
            } else {
               if (var6.contains("-")) {
                  String[] var8 = net.minecraft.src.a.V(var6, "-");
                  if (var8.length == 2) {
                     int var9 = net.minecraft.src.a.x(var8[0], -1);
                     int var10 = net.minecraft.src.a.x(var8[1], -1);
                     if (var9 >= 0 && var10 >= 0) {
                        int var11 = Math.min(var9, var10);
                        int var12 = Math.max(var9, var10);

                        for (int var13 = var11; var13 <= var12; var13++) {
                           var3.add(new Integer(var13));
                        }
                        continue;
                     }
                  }
               }

               Item var18 = Item.ew(var6);
               if (var18 == null) {
                  net.minecraft.src.a.warn("Item not found: " + var6);
               } else {
                  int var19 = Item.p(var18);
                  if (var19 <= 0) {
                     net.minecraft.src.a.warn("Item not found: " + var6);
                  } else {
                     var3.add(new Integer(var19));
                  }
               }
            }
         }

         Integer[] var15 = var3.toArray(new Integer[var3.size()]);
         int[] var16 = new int[var15.length];

         for (int var17 = 0; var17 < var16.length; var17++) {
            var16[var17] = var15[var17];
         }

         return var16;
      }
   }

   private static String a(String var0, String var1, String var2, String var3, String var4, int var5, Map<String, String> var6, boolean var7) {
      if (var0 == null) {
         var0 = var1;
      }

      if (var0 == null) {
         var0 = var2;
      }

      if (var0 != null) {
         String var12 = ".png";
         if (var0.endsWith(".png")) {
            var0 = var0.substring(0, var0.length() - ".png".length());
         }

         return aa(var0, var4);
      } else if (var5 == 3) {
         return null;
      } else {
         if (var6 != null) {
            String var8 = (String)var6.get("texture.bow_standby");
            if (var8 != null) {
               return var8;
            }
         }

         if (!var7) {
            return null;
         } else {
            String var11 = var3;
            int var9 = var3.lastIndexOf(47);
            if (var9 >= 0) {
               var11 = var3.substring(var9 + 1);
            }

            int var10 = var11.lastIndexOf(46);
            if (var10 >= 0) {
               var11 = var11.substring(0, var10);
            }

            return aa(var11, var4);
         }
      }
   }

   private static Map d(Properties var0, String var1) {
      String var2 = "texture.";
      Map var3 = f(var0, "texture.");
      if (var3.size() <= 0) {
         return null;
      } else {
         Set var4 = var3.keySet();
         LinkedHashMap var5 = new LinkedHashMap();

         for (Object var7 : var4) {
            String var8 = (String)var7;
            String var9 = (String)var3.get(var8);
            var9 = aa(var9, var1);
            var5.put(var8, var9);
         }

         return var5;
      }
   }

   private static String aa(String var0, String var1) {
      var0 = net.optifine.util.ak.M(var0, var1);
      if (!var0.startsWith(var1) && !var0.startsWith("textures/") && !var0.startsWith("mcpatcher/")) {
         var0 = var1 + "/" + var0;
      }

      if (var0.endsWith(".png")) {
         var0 = var0.substring(0, var0.length() - 4);
      }

      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      return var0;
   }

   private static String a(String var0, String var1, String var2, int var3, Map<String, String> var4) {
      if (var0 != null) {
         String var6 = ".json";
         if (var0.endsWith(".json")) {
            var0 = var0.substring(0, var0.length() - ".json".length());
         }

         return ad(var0, var2);
      } else if (var3 == 3) {
         return null;
      } else {
         if (var4 != null) {
            String var5 = (String)var4.get("model.bow_standby");
            if (var5 != null) {
               return var5;
            }
         }

         return var0;
      }
   }

   private static Map e(Properties var0, String var1) {
      String var2 = "model.";
      Map var3 = f(var0, "model.");
      if (var3.size() <= 0) {
         return null;
      } else {
         Set var4 = var3.keySet();
         LinkedHashMap var5 = new LinkedHashMap();

         for (Object var7 : var4) {
            String var8 = (String)var7;
            String var9 = (String)var3.get(var8);
            var9 = ad(var9, var1);
            var5.put(var8, var9);
         }

         return var5;
      }
   }

   private static String ad(String var0, String var1) {
      var0 = net.optifine.util.ak.M(var0, var1);
      boolean var2 = var0.startsWith("block/") || var0.startsWith("item/");
      if (!var0.startsWith(var1) && !var2 && !var0.startsWith("mcpatcher/")) {
         var0 = var1 + "/" + var0;
      }

      String var3 = ".json";
      if (var0.endsWith(".json")) {
         var0 = var0.substring(0, var0.length() - ".json".length());
      }

      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      return var0;
   }

   private int x(String var1, int var2) {
      if (var1 == null) {
         return var2;
      } else {
         var1 = var1.trim();
         int var3 = net.minecraft.src.a.x(var1, Integer.MIN_VALUE);
         if (var3 == Integer.MIN_VALUE) {
            net.minecraft.src.a.warn("Invalid integer: " + var1);
            return var2;
         } else {
            return var3;
         }
      }
   }

   private float b(String var1, float var2) {
      if (var1 == null) {
         return var2;
      } else {
         var1 = var1.trim();
         float var3 = net.minecraft.src.a.b(var1, Float.MIN_VALUE);
         if (var3 == Float.MIN_VALUE) {
            net.minecraft.src.a.warn("Invalid float: " + var1);
            return var2;
         } else {
            return var3;
         }
      }
   }

   private net.optifine.config.o hz(String var1) {
      return this.a(var1, null);
   }

   private net.optifine.config.o a(String var1, net.optifine.config.h var2) {
      if (var1 == null) {
         return null;
      } else {
         String[] var3 = net.minecraft.src.a.V(var1, " ");
         net.optifine.config.o var4 = new net.optifine.config.o();

         for (int var5 = 0; var5 < var3.length; var5++) {
            String var6 = var3[var5];
            if (var2 != null) {
               int var7 = var2.P(var6, Integer.MIN_VALUE);
               if (var7 != Integer.MIN_VALUE) {
                  var4.a(new net.optifine.config.n(var7, var7));
                  continue;
               }
            }

            net.optifine.config.n var8 = this.hA(var6);
            if (var8 == null) {
               net.minecraft.src.a.warn("Invalid range list: " + var1);
               return null;
            }

            var4.a(var8);
         }

         return var4;
      }
   }

   private net.optifine.config.n hA(String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         int var2 = var1.length() - var1.replace("-", "").length();
         if (var2 > 1) {
            net.minecraft.src.a.warn("Invalid range: " + var1);
            return null;
         } else {
            String[] var3 = net.minecraft.src.a.V(var1, "- ");
            int[] var4 = new int[var3.length];

            for (int var5 = 0; var5 < var3.length; var5++) {
               String var6 = var3[var5];
               int var7 = net.minecraft.src.a.x(var6, -1);
               if (var7 < 0) {
                  net.minecraft.src.a.warn("Invalid range: " + var1);
                  return null;
               }

               var4[var5] = var7;
            }

            if (var4.length == 1) {
               int var10 = var4[0];
               if (var1.startsWith("-")) {
                  return new net.optifine.config.n(0, var10);
               } else {
                  return var1.endsWith("-") ? new net.optifine.config.n(var10, 65535) : new net.optifine.config.n(var10, var10);
               }
            } else if (var4.length == 2) {
               int var9 = Math.min(var4[0], var4[1]);
               int var11 = Math.max(var4[0], var4[1]);
               return new net.optifine.config.n(var9, var11);
            } else {
               net.minecraft.src.a.warn("Invalid range: " + var1);
               return null;
            }
         }
      }
   }

   private net.optifine.config.l[] b(Properties var1) {
      String var2 = "nbt.";
      Map var3 = f(var1, "nbt.");
      if (var3.size() <= 0) {
         return null;
      } else {
         ArrayList var4 = new ArrayList();

         for (Object var6 : var3.keySet()) {
            String var7 = (String)var6;
            String var8 = (String)var3.get(var7);
            String var9 = var7.substring("nbt.".length());
            net.optifine.config.l var10 = new net.optifine.config.l(var9, var8);
            var4.add(var10);
         }

         return var4.toArray(new net.optifine.config.l[var4.size()]);
      }
   }

   private static Map f(Properties var0, String var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (Object var4 : var0.keySet()) {
         String var5 = (String)var4;
         String var6 = var0.getProperty(var5);
         if (var5.startsWith(var1)) {
            var2.put(var5, var6);
         }
      }

      return var2;
   }

   private int hB(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         var1 = var1.toLowerCase();
         if (var1.equals("any")) {
            return 0;
         } else if (var1.equals("main")) {
            return 1;
         } else if (var1.equals("off")) {
            return 2;
         } else {
            net.minecraft.src.a.warn("Invalid hand: " + var1);
            return 0;
         }
      }
   }

   public boolean ha(String var1) {
      if (this.gK == null || this.gK.length() <= 0) {
         net.minecraft.src.a.warn("No name found: " + var1);
         return false;
      } else if (this.cdg == null) {
         net.minecraft.src.a.warn("No base path found: " + var1);
         return false;
      } else if (this.blD == 0) {
         net.minecraft.src.a.warn("No type defined: " + var1);
         return false;
      } else {
         if (this.blD == 1 || this.blD == 3) {
            if (this.edD == null) {
               this.edD = this.aBt();
            }

            if (this.edD == null) {
               net.minecraft.src.a.warn("No items defined: " + var1);
               return false;
            }
         }

         if (this.bUh == null && this.edE == null && this.edF == null && this.edG == null) {
            net.minecraft.src.a.warn("No texture or model specified: " + var1);
            return false;
         } else if (this.blD == 2 && this.edL == null) {
            net.minecraft.src.a.warn("No enchantmentIDs specified: " + var1);
            return false;
         } else {
            return true;
         }
      }
   }

   private int[] aBt() {
      Item var1 = Item.ew(this.gK);
      if (var1 == null) {
         return null;
      } else {
         int var2 = Item.p(var1);
         return var2 <= 0 ? null : new int[]{var2};
      }
   }

   public void b(TextureMap var1) {
      if (this.bUh != null) {
         this.bFy = this.hC(this.bUh);
         if (this.blD == 1) {
            ResourceLocation var2 = this.J(this.bFy);
            this.bTR = var1.n(var2);
         }
      }

      if (this.edE != null) {
         this.edT = new HashMap();
         this.edU = new HashMap();

         for (String var3 : this.edE.keySet()) {
            String var4 = this.edE.get(var3);
            ResourceLocation var5 = this.hC(var4);
            this.edT.put(var3, var5);
            if (this.blD == 1) {
               ResourceLocation var6 = this.J(var5);
               TextureAtlasSprite var7 = var1.n(var6);
               this.edU.put(var3, var7);
            }
         }
      }
   }

   private ResourceLocation hC(String var1) {
      if (var1 == null) {
         return null;
      } else {
         ResourceLocation var2 = new ResourceLocation(var1);
         String var3 = var2.aun();
         String var4 = var2.aum();
         if (!var4.contains("/")) {
            var4 = "textures/items/" + var4;
         }

         String var5 = var4 + ".png";
         ResourceLocation var6 = new ResourceLocation(var3, var5);
         boolean var7 = net.minecraft.src.a.F(var6);
         if (!var7) {
            net.minecraft.src.a.warn("File not found: " + var5);
         }

         return var6;
      }
   }

   private ResourceLocation J(ResourceLocation var1) {
      String var2 = var1.aum();
      var2 = net.optifine.util.aj.ax(var2, "textures/");
      var2 = net.optifine.util.aj.ay(var2, ".png");
      return new ResourceLocation(var1.aun(), var2);
   }

   public void a(TextureMap var1, ItemModelGenerator var2) {
      if (this.bUh != null || this.edE != null) {
         String[] var3 = this.aBv();
         boolean var4 = this.aBu();
         this.edV = a(var1, var2, var3, var4);
         if (this.blD == 1 && this.edE != null) {
            for (String var6 : this.edE.keySet()) {
               String var7 = this.edE.get(var6);
               String var8 = net.optifine.util.aj.ax(var6, "texture.");
               if (var8.startsWith("bow") || var8.startsWith("fishing_rod") || var8.startsWith("shield")) {
                  String[] var9 = new String[]{var7};
                  IBakedModel var10 = a(var1, var2, var9, var4);
                  if (this.edW == null) {
                     this.edW = new HashMap<>();
                  }

                  String var11 = "item/" + var8;
                  this.edW.put(var11, var10);
               }
            }
         }
      }
   }

   private boolean aBu() {
      return true;
   }

   private static IBakedModel a(TextureMap var0, ItemModelGenerator var1, String[] var2, boolean var3) {
      String[] var4 = new String[var2.length];

      for (int var5 = 0; var5 < var4.length; var5++) {
         String var6 = var2[var5];
         var4[var5] = net.optifine.util.aj.ax(var6, "textures/");
      }

      ModelBlock var8 = l(var4);
      ModelBlock var9 = var1.a(var0, var8);
      return a(var0, var9, var3);
   }

   private String[] aBv() {
      if (this.blD == 1 && this.edD.length == 1) {
         Item var1 = Item.fT(this.edD[0]);
         if (var1 == Items.cUT && this.edH != null && this.edH.aCM() > 0) {
            net.optifine.config.n var8 = this.edH.ju(0);
            int var9 = var8.aCK();
            boolean var10 = (var9 & 16384) != 0;
            String var11 = this.a(this.edE, "texture.potion_overlay", "items/potion_overlay");
            Object var12 = null;
            if (var10) {
               var12 = this.a(this.edE, "texture.potion_bottle_splash", "items/potion_bottle_splash");
            } else {
               var12 = this.a(this.edE, "texture.potion_bottle_drinkable", "items/potion_bottle_drinkable");
            }

            return new String[]{var11, (String)var12};
         }

         if (var1 instanceof net.minecraft.item.y var2 && var2.aez() == net.minecraft.item.aa.cZb) {
            String var3 = "leather";
            String var4 = "helmet";
            if (var2.cYX == 0) {
               var4 = "helmet";
            }

            if (var2.cYX == 1) {
               var4 = "chestplate";
            }

            if (var2.cYX == 2) {
               var4 = "leggings";
            }

            if (var2.cYX == 3) {
               var4 = "boots";
            }

            String var5 = "leather_" + var4;
            String var6 = this.a(this.edE, "texture." + var5, "items/" + var5);
            String var7 = this.a(this.edE, "texture." + var5 + "_overlay", "items/" + var5 + "_overlay");
            return new String[]{var6, var7};
         }
      }

      return new String[]{this.bUh};
   }

   private String a(Map<String, String> var1, String var2, String var3) {
      if (var1 == null) {
         return var3;
      } else {
         String var4 = (String)var1.get(var2);
         return var4 == null ? var3 : var4;
      }
   }

   private static ModelBlock l(String[] var0) {
      StringBuffer var1 = new StringBuffer();
      var1.append("{\"parent\": \"builtin/generated\",\"textures\": {");

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (var2 > 0) {
            var1.append(", ");
         }

         var1.append("\"layer").append(var2).append("\": \"").append(var3).append("\"");
      }

      var1.append("}}");
      String var4 = var1.toString();
      return ModelBlock.dk(var4);
   }

   private static IBakedModel a(TextureMap var0, ModelBlock var1, boolean var2) {
      ModelRotation var3 = ModelRotation.ciQ;
      boolean var4 = false;
      String var5 = var1.dm("particle");
      TextureAtlasSprite var6 = var0.dt(new ResourceLocation(var5).toString());
      SimpleBakedModel$Builder var7 = new SimpleBakedModel$Builder(var1).i(var6);

      for (BlockPart var9 : var1.Nb()) {
         for (net.minecraft.util.ao var11 : var9.bUa.keySet()) {
            BlockPartFace var12 = var9.bUa.get(var11);
            if (!var2) {
               var12 = new BlockPartFace(var12.bUf, -1, var12.bUh, var12.bUi);
            }

            String var13 = var1.dm(var12.bUh);
            TextureAtlasSprite var14 = var0.dt(new ResourceLocation(var13).toString());
            BakedQuad var15 = a(var9, var12, var14, var11, var3, false);
            if (var12.bUf == null) {
               var7.a(var15);
            } else {
               var7.a(var3.q(var12.bUf), var15);
            }
         }
      }

      return var7.Rr();
   }

   private static BakedQuad a(BlockPart var0, BlockPartFace var1, TextureAtlasSprite var2, net.minecraft.util.ao var3, ModelRotation var4, boolean var5) {
      FaceBakery var6 = new FaceBakery();
      return var6.a(var0.bTY, var0.bTZ, var1, var2, var3, var4, var0.bUb, var5, var0.bUc);
   }

   @Override
   public String toString() {
      return this.cdg + "/" + this.gK + ", type: " + this.blD + ", items: [" + net.minecraft.src.a.k(this.edD) + "], textture: " + this.bUh;
   }

   public float c(TextureManager var1) {
      if (this.bBQ <= 0) {
         if (this.bFy != null) {
            ITextureObject var2 = var1.k(this.bFy);
            int var3 = var2.LX();
            int var4 = GlStateManager.KO();
            GlStateManager.ap(var3);
            this.bBQ = GL11.glGetTexLevelParameteri(3553, 0, 4096);
            GlStateManager.ap(var4);
         }

         if (this.bBQ <= 0) {
            this.bBQ = 16;
         }
      }

      return (float)this.bBQ;
   }

   public float d(TextureManager var1) {
      if (this.bBR <= 0) {
         if (this.bFy != null) {
            ITextureObject var2 = var1.k(this.bFy);
            int var3 = var2.LX();
            int var4 = GlStateManager.KO();
            GlStateManager.ap(var3);
            this.bBR = GL11.glGetTexLevelParameteri(3553, 0, 4097);
            GlStateManager.ap(var4);
         }

         if (this.bBR <= 0) {
            this.bBR = 16;
         }
      }

      return (float)this.bBR;
   }

   public IBakedModel a(ResourceLocation var1, boolean var2) {
      IBakedModel var3;
      Map var4;
      if (var2) {
         var3 = this.edX;
         var4 = this.edY;
      } else {
         var3 = this.edV;
         var4 = this.edW;
      }

      if (var1 != null && var4 != null) {
         String var5 = var1.aum();
         IBakedModel var6 = (IBakedModel)var4.get(var5);
         if (var6 != null) {
            return var6;
         }
      }

      return var3;
   }

   public void a(ModelBakery var1) {
      if (this.edF != null) {
         a(var1, this.edF);
      }

      if (this.blD == 1 && this.edG != null) {
         for (String var3 : this.edG.keySet()) {
            String var4 = this.edG.get(var3);
            String var5 = net.optifine.util.aj.ax(var3, "model.");
            if (var5.startsWith("bow") || var5.startsWith("fishing_rod") || var5.startsWith("shield")) {
               a(var1, var4);
            }
         }
      }
   }

   public void aBw() {
      ModelManager var1 = net.minecraft.src.a.JH();
      IBakedModel var2 = var1.Rm();
      if (this.edF != null) {
         ResourceLocation var3 = hD(this.edF);
         ModelResourceLocation var4 = new ModelResourceLocation(var3, "inventory");
         this.edX = var1.a(var4);
         if (this.edX == var2) {
            net.minecraft.src.a.warn("Custom Items: Model not found " + var4.aum());
            this.edX = null;
         }
      }

      if (this.blD == 1 && this.edG != null) {
         for (String var12 : this.edG.keySet()) {
            String var5 = this.edG.get(var12);
            String var6 = net.optifine.util.aj.ax(var12, "model.");
            if (var6.startsWith("bow") || var6.startsWith("fishing_rod") || var6.startsWith("shield")) {
               ResourceLocation var7 = hD(var5);
               ModelResourceLocation var8 = new ModelResourceLocation(var7, "inventory");
               IBakedModel var9 = var1.a(var8);
               if (var9 == var2) {
                  net.minecraft.src.a.warn("Custom Items: Model not found " + var8.aum());
               } else {
                  if (this.edY == null) {
                     this.edY = new HashMap<>();
                  }

                  String var10 = "item/" + var6;
                  this.edY.put(var10, var9);
               }
            }
         }
      }
   }

   private static void a(ModelBakery var0, String var1) {
      ResourceLocation var2 = hD(var1);
      ModelResourceLocation var3 = new ModelResourceLocation(var2, "inventory");
      if (net.optifine.reflect.g.etK.aEm()) {
         try {
            Object var4 = net.optifine.reflect.g.etQ.xq();
            a(var4, "vanillaLoader is null");
            Object var5 = net.optifine.reflect.g.g(var4, net.optifine.reflect.g.etR, var3);
            a(var5, "iModel is null");
            Map var6 = (Map)net.optifine.reflect.g.a(var0, net.optifine.reflect.g.etL);
            a(var6, "stateModels is null");
            var6.put(var3, var5);
            Set var7 = (Set)net.optifine.reflect.g.a(var0, net.optifine.reflect.g.etO);
            a(var7, "registryTextures is null");
            Collection var8 = (Collection)net.optifine.reflect.g.g(var5, net.optifine.reflect.g.eto);
            a(var8, "modelTextures is null");
            var7.addAll(var8);
         } catch (Exception var9) {
            net.minecraft.src.a.warn("Error registering model with ModelLoader: " + var3 + ", " + var9.getClass().getName() + ": " + var9.getMessage());
         }
      } else {
         var0.a(var2.toString(), var3, var2);
      }
   }

   private static void a(Object var0, String var1) {
      if (var0 == null) {
         throw new NullPointerException(var1);
      }
   }

   private static ResourceLocation hD(String var0) {
      return net.optifine.reflect.g.etK.aEm() && !var0.startsWith("mcpatcher/") && !var0.startsWith("optifine/")
         ? new ResourceLocation("models/" + var0)
         : new ResourceLocation(var0);
   }
}
