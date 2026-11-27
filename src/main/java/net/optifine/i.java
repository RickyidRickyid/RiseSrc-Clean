package net.optifine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Properties;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;

public class i {
   public String gK = null;
   public String cdg = null;
   public net.optifine.config.j[] dYY = null;
   public int[] dYZ = null;
   public String[] dZa = null;
   public int dZb = 0;
   public String[] dZc = null;
   public int dZd = 0;
   public int dZe = 63;
   public net.minecraft.world.biome.j[] dIl = null;
   public net.optifine.config.o dZf = null;
   public int dZg = 0;
   public boolean dZh = false;
   public int[] dZi = null;
   public int width = 0;
   public int height = 0;
   public int[] dZj = null;
   public int dZk = 0;
   public int dZl = 1;
   public boolean dZm = false;
   public net.optifine.config.l dZn = null;
   public int[] dZo = null;
   public int dZp = 1;
   public TextureAtlasSprite[] dZq = null;
   public TextureAtlasSprite[] dZr = null;
   public net.optifine.config.j[] dZs = null;
   public String[] dZt = null;
   public TextureAtlasSprite[] dZu = null;
   public int bTQ = -1;
   public IBlockState dZv = Blocks.cOs.yz();
   public net.minecraft.util.av dZw = null;
   public static final int dZx = 0;
   public static final int dZy = 1;
   public static final int dZz = 2;
   public static final int dZA = 3;
   public static final int dZB = 4;
   public static final int dZC = 5;
   public static final int dZD = 6;
   public static final int dZE = 7;
   public static final int dZF = 8;
   public static final int dZG = 9;
   public static final int dZH = 10;
   public static final int dZI = 11;
   public static final int dZJ = 12;
   public static final int dZK = 13;
   public static final int dZL = 14;
   public static final int dZM = 15;
   public static final int dZN = 0;
   public static final int dZO = 1;
   public static final int dZP = 2;
   public static final int dZQ = 3;
   public static final int dZR = 128;
   public static final int dZS = 1;
   public static final int dZT = 2;
   public static final int dZU = 4;
   public static final int dZV = 8;
   public static final int dZW = 16;
   public static final int dZX = 32;
   public static final int dZY = 60;
   public static final int dZZ = 63;
   public static final int eaa = 128;
   public static final int eab = 1;
   public static final int eac = 2;
   public static final int ead = 6;
   public static final int eae = 128;
   public static final String eaf = "<skip>.png";
   public static final String eag = "<default>.png";

   public i(Properties var1, String var2) {
      net.optifine.config.a var3 = new net.optifine.config.a("ConnectedTextures");
      this.gK = var3.gS(var2);
      this.cdg = var3.gT(var2);
      this.dYY = var3.hL(var1.getProperty("matchBlocks"));
      this.dYZ = var3.hQ(var1.getProperty("metadata"));
      this.dZa = this.gR(var1.getProperty("matchTiles"));
      this.dZb = gZ(var1.getProperty("method"));
      this.dZc = this.gU(var1.getProperty("tiles"));
      this.dZd = gY(var1.getProperty("connect"));
      this.dZe = gW(var1.getProperty("faces"));
      this.dIl = var3.hO(var1.getProperty("biomes"));
      this.dZf = var3.hz(var1.getProperty("heights"));
      if (this.dZf == null) {
         int var4 = var3.x(var1.getProperty("minHeight"), -1);
         int var5 = var3.x(var1.getProperty("maxHeight"), 1024);
         if (var4 != -1 || var5 != 1024) {
            this.dZf = new net.optifine.config.o(new net.optifine.config.n(var4, var5));
         }
      }

      this.dZg = var3.x(var1.getProperty("renderPass"), -1);
      this.dZh = var3.p(var1.getProperty("innerSeams"), false);
      this.dZi = this.a(var1);
      this.width = var3.x(var1.getProperty("width"), -1);
      this.height = var3.x(var1.getProperty("height"), -1);
      this.dZj = var3.hQ(var1.getProperty("weights"));
      this.dZk = var3.x(var1.getProperty("randomLoops"), 0);
      this.dZl = gV(var1.getProperty("symmetry"));
      this.dZm = var3.p(var1.getProperty("linked"), false);
      this.dZn = var3.ag("name", var1.getProperty("name"));
      this.dZs = var3.hL(var1.getProperty("connectBlocks"));
      this.dZt = this.gR(var1.getProperty("connectTiles"));
      this.bTQ = var3.x(var1.getProperty("tintIndex"), -1);
      this.dZv = var3.a(var1.getProperty("tintBlock"), Blocks.cOs.yz());
      this.dZw = var3.a(var1.getProperty("layer"), net.minecraft.util.av.dBm);
   }

   private int[] a(Properties var1) {
      if (this.dZc == null) {
         return null;
      } else {
         HashMap var2 = new HashMap();

         for (Object var4 : var1.keySet()) {
            if (var4 instanceof String) {
               String var5 = (String)var4;
               String var6 = "ctm.";
               if (var5.startsWith("ctm.")) {
                  String var7 = var5.substring("ctm.".length());
                  String var8 = var1.getProperty(var5);
                  if (var8 != null) {
                     var8 = var8.trim();
                     int var9 = net.minecraft.src.a.x(var7, -1);
                     if (var9 >= 0 && var9 <= 46) {
                        int var10 = net.minecraft.src.a.x(var8, -1);
                        if (var10 >= 0 && var10 < this.dZc.length) {
                           var2.put(var9, var10);
                        } else {
                           net.minecraft.src.a.warn("Invalid CTM tile index: " + var8);
                        }
                     } else {
                        net.minecraft.src.a.warn("Invalid CTM index: " + var7);
                     }
                  }
               }
            }
         }

         if (var2.isEmpty()) {
            return null;
         } else {
            int[] var11 = new int[47];

            for (int var12 = 0; var12 < var11.length; var12++) {
               var11[var12] = -1;
               if (var2.containsKey(var12)) {
                  var11[var12] = (Integer)var2.get(var12);
               }
            }

            return var11;
         }
      }
   }

   private String[] gR(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String[] var2 = net.minecraft.src.a.V(var1, " ");

         for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            if (var4.endsWith(".png")) {
               var4 = var4.substring(0, var4.length() - 4);
            }

            var4 = net.optifine.util.ak.M(var4, this.cdg);
            var2[var3] = var4;
         }

         return var2;
      }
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

   private String[] gU(String var1) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();
         String[] var3 = net.minecraft.src.a.V(var1, " ,");

         for (String var7 : var3) {
            if (var7.contains("-")) {
               String[] var8 = net.minecraft.src.a.V(var7, "-");
               if (var8.length == 2) {
                  int var9 = net.minecraft.src.a.x(var8[0], -1);
                  int var10 = net.minecraft.src.a.x(var8[1], -1);
                  if (var9 >= 0 && var10 >= 0) {
                     if (var9 > var10) {
                        net.minecraft.src.a.warn("Invalid interval: " + var7 + ", when parsing: " + var1);
                        continue;
                     }

                     for (int var11 = var9; var11 <= var10; var11++) {
                        var2.add(String.valueOf(var11));
                     }
                     continue;
                  }
               }
            }

            var2.add(var7);
         }

         String[] var12 = var2.toArray(new String[var2.size()]);

         for (int var13 = 0; var13 < var12.length; var13++) {
            String var14 = var12[var13];
            var14 = net.optifine.util.ak.M(var14, this.cdg);
            if (!var14.startsWith(this.cdg) && !var14.startsWith("textures/") && !var14.startsWith("mcpatcher/")) {
               var14 = this.cdg + "/" + var14;
            }

            if (var14.endsWith(".png")) {
               var14 = var14.substring(0, var14.length() - 4);
            }

            if (var14.startsWith("/")) {
               var14 = var14.substring(1);
            }

            var12[var13] = var14;
         }

         return var12;
      }
   }

   private static int gV(String var0) {
      if (var0 == null) {
         return 1;
      } else {
         var0 = var0.trim();
         if (var0.equals("opposite")) {
            return 2;
         } else if (var0.equals("all")) {
            return 6;
         } else {
            net.minecraft.src.a.warn("Unknown symmetry: " + var0);
            return 1;
         }
      }
   }

   private static int gW(String var0) {
      if (var0 == null) {
         return 63;
      } else {
         String[] var1 = net.minecraft.src.a.V(var0, " ,");
         int var2 = 0;

         for (String var6 : var1) {
            int var7 = gX(var6);
            var2 |= var7;
         }

         return var2;
      }
   }

   private static int gX(String var0) {
      var0 = var0.toLowerCase();
      if (var0.equals("bottom") || var0.equals("down")) {
         return 1;
      } else if (!var0.equals("top") && !var0.equals("up")) {
         byte var2 = -1;
         label52:
         switch (var0.hashCode()) {
            case 96673:
               if (!var0.equals("all")) {
                  break;
               }

               var2 = 5;
            default:
               switch (var2) {
                  case 0:
                     return 4;
                  case 1:
                     return 8;
                  case 2:
                     return 32;
                  case 3:
                     return 16;
                  case 4:
                     return 60;
                  case 5:
                     return 63;
                  default:
                     break label52;
               }
            case 3105789:
               if (var0.equals("east")) {
                  var2 = 2;
                  return 32;
               }
               break;
            case 3645871:
               if (var0.equals("west")) {
                  var2 = 3;
                  return 16;
               }
               break;
            case 105007365:
               if (var0.equals("north")) {
                  boolean var6 = false;
                  return 4;
               }
               break;
            case 109432316:
               if (var0.equals("sides")) {
                  var2 = 4;
                  return 60;
               }
               break;
            case 109627853:
               if (var0.equals("south")) {
                  boolean var4 = true;
                  return 8;
               }
         }

         net.minecraft.src.a.warn("Unknown face: " + var0);
         return 128;
      } else {
         return 2;
      }
   }

   private static int gY(String var0) {
      if (var0 == null) {
         return 0;
      } else {
         var0 = var0.trim();
         byte var2 = -1;
         switch (var0.hashCode()) {
            case 3560110:
               if (var0.equals("tile")) {
                  boolean var5 = true;
                  return 2;
               }
               break;
            case 93832333:
               if (var0.equals("block")) {
                  boolean var4 = false;
                  return 1;
               }
               break;
            case 299066663:
               if (!var0.equals("material")) {
                  break;
               }

               var2 = 2;
            default:
               switch (var2) {
                  case 0:
                     return 1;
                  case 1:
                     return 2;
                  case 2:
                     return 3;
               }
         }

         net.minecraft.src.a.warn("Unknown connect: " + var0);
         return 128;
      }
   }

   public static IProperty b(String var0, Collection var1) {
      for (Object var3 : var1) {
         IProperty var4 = (IProperty)var3;
         if (var0.equals(var4.getName())) {
            return var4;
         }
      }

      return null;
   }

   private static int gZ(String var0) {
      if (var0 == null) {
         return 1;
      } else {
         var0 = var0.trim();
         if (var0.equals("ctm") || var0.equals("glass")) {
            return 1;
         } else if (var0.equals("ctm_compact")) {
            return 10;
         } else if (!var0.equals("horizontal") && !var0.equals("bookshelf")) {
            byte var2 = -1;
            switch (var0.hashCode()) {
               case -1984141450:
                  if (var0.equals("vertical")) {
                     boolean var9 = false;
                     return 6;
                  }
                  break;
               case -938285885:
                  if (var0.equals("random")) {
                     var2 = 2;
                     return 4;
                  }
                  break;
               case -934531685:
                  if (var0.equals("repeat")) {
                     var2 = 3;
                     return 5;
                  }
                  break;
               case 115029:
                  if (var0.equals("top")) {
                     boolean var6 = true;
                     return 3;
                  }
                  break;
               case 97445748:
                  if (!var0.equals("fixed")) {
                     break;
                  }

                  var2 = 4;
               default:
                  switch (var2) {
                     case 0:
                        return 6;
                     case 1:
                        return 3;
                     case 2:
                        return 4;
                     case 3:
                        return 5;
                     case 4:
                        return 7;
                  }
            }

            if (var0.equals("horizontal+vertical") || var0.equals("h+v")) {
               return 8;
            } else if (!var0.equals("vertical+horizontal") && !var0.equals("v+h")) {
               byte var4 = -1;
               label75:
               switch (var0.hashCode()) {
                  case -1091287984:
                     if (var0.equals("overlay")) {
                        boolean var13 = false;
                        return 11;
                     }
                     break;
                  case -406434387:
                     if (!var0.equals("overlay_ctm")) {
                        break;
                     }

                     var4 = 4;
                  default:
                     switch (var4) {
                        case 0:
                           return 11;
                        case 1:
                           return 12;
                        case 2:
                           return 13;
                        case 3:
                           return 14;
                        case 4:
                           return 15;
                        default:
                           break label75;
                     }
                  case -161995886:
                     if (var0.equals("overlay_random")) {
                        var4 = 2;
                        return 13;
                     }
                     break;
                  case -158241686:
                     if (var0.equals("overlay_repeat")) {
                        var4 = 3;
                        return 14;
                     }
                     break;
                  case 261034693:
                     if (var0.equals("overlay_fixed")) {
                        boolean var10 = true;
                        return 12;
                     }
               }

               net.minecraft.src.a.warn("Unknown method: " + var0);
               return 0;
            } else {
               return 9;
            }
         } else {
            return 2;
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
      } else {
         if (this.dYY == null) {
            this.dYY = this.aAX();
         }

         if (this.dZa == null && this.dYY == null) {
            this.dZa = this.aAZ();
         }

         if (this.dYY == null && this.dZa == null) {
            net.minecraft.src.a.warn("No matchBlocks or matchTiles specified: " + var1);
            return false;
         } else if (this.dZb == 0) {
            net.minecraft.src.a.warn("No method: " + var1);
            return false;
         } else if (this.dZc != null && this.dZc.length > 0) {
            if (this.dZd == 0) {
               this.dZd = this.aAW();
            }

            if (this.dZd == 128) {
               net.minecraft.src.a.warn("Invalid connect in: " + var1);
               return false;
            } else if (this.dZg > 0) {
               net.minecraft.src.a.warn("Render pass not supported: " + this.dZg);
               return false;
            } else if ((this.dZe & 128) != 0) {
               net.minecraft.src.a.warn("Invalid faces in: " + var1);
               return false;
            } else if ((this.dZl & 128) != 0) {
               net.minecraft.src.a.warn("Invalid symmetry in: " + var1);
               return false;
            } else {
               switch (this.dZb) {
                  case 1:
                     return this.hc(var1);
                  case 2:
                     return this.hj(var1);
                  case 3:
                     return this.hq(var1);
                  case 4:
                     return this.hn(var1);
                  case 5:
                     return this.ho(var1);
                  case 6:
                     return this.hk(var1);
                  case 7:
                     return this.hp(var1);
                  case 8:
                     return this.hl(var1);
                  case 9:
                     return this.hm(var1);
                  case 10:
                     return this.hd(var1);
                  case 11:
                     return this.he(var1);
                  case 12:
                     return this.hf(var1);
                  case 13:
                     return this.hg(var1);
                  case 14:
                     return this.hh(var1);
                  case 15:
                     return this.hi(var1);
                  default:
                     net.minecraft.src.a.warn("Unknown method: " + var1);
                     return false;
               }
            }
         } else {
            net.minecraft.src.a.warn("No tiles specified: " + var1);
            return false;
         }
      }
   }

   private int aAW() {
      return this.dYY != null ? 1 : (this.dZa != null ? 2 : 128);
   }

   private net.optifine.config.j[] aAX() {
      int[] var1 = this.aAY();
      if (var1 == null) {
         return null;
      } else {
         net.optifine.config.j[] var2 = new net.optifine.config.j[var1.length];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = new net.optifine.config.j(var1[var3]);
         }

         return var2;
      }
   }

   private int[] aAY() {
      if (!this.gK.startsWith("block")) {
         return null;
      } else {
         int var1 = "block".length();

         int var2;
         for (var2 = var1; var2 < this.gK.length(); var2++) {
            char var3 = this.gK.charAt(var2);
            if (var3 < '0' || var3 > '9') {
               break;
            }
         }

         if (var2 == var1) {
            return null;
         } else {
            String var5 = this.gK.substring(var1, var2);
            int var4 = net.minecraft.src.a.x(var5, -1);
            return var4 < 0 ? null : new int[]{var4};
         }
      }
   }

   private String[] aAZ() {
      TextureAtlasSprite var1 = hb(this.gK);
      return var1 == null ? null : new String[]{this.gK};
   }

   private static TextureAtlasSprite hb(String var0) {
      TextureMap var1 = net.minecraft.client.d.BL().Cg();
      TextureAtlasSprite var2 = var1.dw(var0);
      return var2 != null ? var2 : var1.dw("blocks/" + var0);
   }

   private boolean hc(String var1) {
      if (this.dZc == null) {
         this.dZc = this.gU("0-11 16-27 32-43 48-58");
      }

      if (this.dZc.length < 47) {
         net.minecraft.src.a.warn("Invalid tiles, must be at least 47: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean hd(String var1) {
      if (this.dZc == null) {
         this.dZc = this.gU("0-4");
      }

      if (this.dZc.length < 5) {
         net.minecraft.src.a.warn("Invalid tiles, must be at least 5: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean he(String var1) {
      if (this.dZc == null) {
         this.dZc = this.gU("0-16");
      }

      if (this.dZc.length < 17) {
         net.minecraft.src.a.warn("Invalid tiles, must be at least 17: " + var1);
         return false;
      } else if (this.dZw != null && this.dZw != net.minecraft.util.av.dBl) {
         return true;
      } else {
         net.minecraft.src.a.warn("Invalid overlay layer: " + this.dZw);
         return false;
      }
   }

   private boolean hf(String var1) {
      if (!this.hp(var1)) {
         return false;
      } else if (this.dZw != null && this.dZw != net.minecraft.util.av.dBl) {
         return true;
      } else {
         net.minecraft.src.a.warn("Invalid overlay layer: " + this.dZw);
         return false;
      }
   }

   private boolean hg(String var1) {
      if (!this.hn(var1)) {
         return false;
      } else if (this.dZw != null && this.dZw != net.minecraft.util.av.dBl) {
         return true;
      } else {
         net.minecraft.src.a.warn("Invalid overlay layer: " + this.dZw);
         return false;
      }
   }

   private boolean hh(String var1) {
      if (!this.ho(var1)) {
         return false;
      } else if (this.dZw != null && this.dZw != net.minecraft.util.av.dBl) {
         return true;
      } else {
         net.minecraft.src.a.warn("Invalid overlay layer: " + this.dZw);
         return false;
      }
   }

   private boolean hi(String var1) {
      if (!this.hc(var1)) {
         return false;
      } else if (this.dZw != null && this.dZw != net.minecraft.util.av.dBl) {
         return true;
      } else {
         net.minecraft.src.a.warn("Invalid overlay layer: " + this.dZw);
         return false;
      }
   }

   private boolean hj(String var1) {
      if (this.dZc == null) {
         this.dZc = this.gU("12-15");
      }

      if (this.dZc.length != 4) {
         net.minecraft.src.a.warn("Invalid tiles, must be exactly 4: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean hk(String var1) {
      if (this.dZc == null) {
         net.minecraft.src.a.warn("No tiles defined for vertical: " + var1);
         return false;
      } else if (this.dZc.length != 4) {
         net.minecraft.src.a.warn("Invalid tiles, must be exactly 4: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean hl(String var1) {
      if (this.dZc == null) {
         net.minecraft.src.a.warn("No tiles defined for horizontal+vertical: " + var1);
         return false;
      } else if (this.dZc.length != 7) {
         net.minecraft.src.a.warn("Invalid tiles, must be exactly 7: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean hm(String var1) {
      if (this.dZc == null) {
         net.minecraft.src.a.warn("No tiles defined for vertical+horizontal: " + var1);
         return false;
      } else if (this.dZc.length != 7) {
         net.minecraft.src.a.warn("Invalid tiles, must be exactly 7: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean hn(String var1) {
      if (this.dZc != null && this.dZc.length > 0) {
         if (this.dZj != null) {
            if (this.dZj.length > this.dZc.length) {
               net.minecraft.src.a.warn("More weights defined than tiles, trimming weights: " + var1);
               int[] var2 = new int[this.dZc.length];
               System.arraycopy(this.dZj, 0, var2, 0, var2.length);
               this.dZj = var2;
            }

            if (this.dZj.length < this.dZc.length) {
               net.minecraft.src.a.warn("Less weights defined than tiles, expanding weights: " + var1);
               int[] var5 = new int[this.dZc.length];
               System.arraycopy(this.dZj, 0, var5, 0, this.dZj.length);
               int var3 = net.optifine.util.z.u(this.dZj);

               for (int var4 = this.dZj.length; var4 < var5.length; var4++) {
                  var5[var4] = var3;
               }

               this.dZj = var5;
            }

            this.dZo = new int[this.dZj.length];
            int var6 = 0;

            for (int var7 = 0; var7 < this.dZj.length; var7++) {
               var6 += this.dZj[var7];
               this.dZo[var7] = var6;
            }

            this.dZp = var6;
            if (this.dZp <= 0) {
               net.minecraft.src.a.warn("Invalid sum of all weights: " + var6);
               this.dZp = 1;
            }
         }

         if (this.dZk >= 0 && this.dZk <= 9) {
            return true;
         } else {
            net.minecraft.src.a.warn("Invalid randomLoops: " + this.dZk);
            return false;
         }
      } else {
         net.minecraft.src.a.warn("Tiles not defined: " + var1);
         return false;
      }
   }

   private boolean ho(String var1) {
      if (this.dZc == null) {
         net.minecraft.src.a.warn("Tiles not defined: " + var1);
         return false;
      } else if (this.width <= 0) {
         net.minecraft.src.a.warn("Invalid width: " + var1);
         return false;
      } else if (this.height <= 0) {
         net.minecraft.src.a.warn("Invalid height: " + var1);
         return false;
      } else if (this.dZc.length != this.width * this.height) {
         net.minecraft.src.a.warn("Number of tiles does not equal width x height: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private boolean hp(String var1) {
      if (this.dZc == null) {
         net.minecraft.src.a.warn("Tiles not defined: " + var1);
         return false;
      } else if (this.dZc.length != 1) {
         net.minecraft.src.a.warn("Number of tiles should be 1 for method: fixed.");
         return false;
      } else {
         return true;
      }
   }

   private boolean hq(String var1) {
      if (this.dZc == null) {
         this.dZc = this.gU("66");
      }

      if (this.dZc.length != 1) {
         net.minecraft.src.a.warn("Invalid tiles, must be exactly 1: " + var1);
         return false;
      } else {
         return true;
      }
   }

   public void b(TextureMap var1) {
      if (this.dZa != null) {
         this.dZq = a(this.dZa, var1, false, false);
      }

      if (this.dZt != null) {
         this.dZu = a(this.dZt, var1, false, false);
      }

      if (this.dZc != null) {
         this.dZr = a(this.dZc, var1, true, !iW(this.dZb));
      }
   }

   private static boolean iW(int var0) {
      switch (var0) {
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
            return true;
         default:
            return false;
      }
   }

   private static TextureAtlasSprite[] a(String[] var0, TextureMap var1, boolean var2, boolean var3) {
      if (var0 == null) {
         return null;
      } else {
         ArrayList var4 = new ArrayList();

         for (String var8 : var0) {
            ResourceLocation var9 = new ResourceLocation(var8);
            String var10 = var9.aun();
            String var11 = var9.aum();
            if (!var11.contains("/")) {
               var11 = "textures/blocks/" + var11;
            }

            String var12 = var11 + ".png";
            if (var2 && var12.endsWith("<skip>.png")) {
               var4.add(null);
            } else if (var3 && var12.endsWith("<default>.png")) {
               var4.add(j.eaP);
            } else {
               ResourceLocation var13 = new ResourceLocation(var10, var12);
               boolean var14 = net.minecraft.src.a.F(var13);
               if (!var14) {
                  net.minecraft.src.a.warn("File not found: " + var12);
               }

               String var15 = "textures/";
               String var16 = var11;
               if (var11.startsWith("textures/")) {
                  var16 = var11.substring("textures/".length());
               }

               ResourceLocation var17 = new ResourceLocation(var10, var16);
               TextureAtlasSprite var18 = var1.n(var17);
               var4.add(var18);
            }
         }

         return var4.toArray(new TextureAtlasSprite[var4.size()]);
      }
   }

   public boolean iX(int var1) {
      return net.optifine.config.k.a(var1, this.dYY);
   }

   public boolean bv(int var1, int var2) {
      return net.optifine.config.k.a(var1, var2, this.dYY) && net.optifine.config.k.e(var2, this.dYZ);
   }

   public boolean j(TextureAtlasSprite var1) {
      return net.optifine.config.k.a(var1, this.dZq);
   }

   @Override
   public String toString() {
      return "CTM name: "
         + this.gK
         + ", basePath: "
         + this.cdg
         + ", matchBlocks: "
         + net.minecraft.src.a.c(this.dYY)
         + ", matchTiles: "
         + net.minecraft.src.a.c(this.dZa);
   }

   public boolean d(net.minecraft.world.biome.j var1) {
      return net.optifine.config.k.a(var1, this.dIl);
   }

   public int aBa() {
      int var1 = -1;
      var1 = this.c(this.dYZ, var1);
      if (this.dYY != null) {
         for (net.optifine.config.j var5 : this.dYY) {
            var1 = this.c(var5.aCJ(), var1);
         }
      }

      return var1;
   }

   private int c(int[] var1, int var2) {
      if (var1 != null) {
         for (int var6 : var1) {
            if (var6 > var2) {
               var2 = var6;
            }
         }
      }

      return var2;
   }
}
