package net.optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ae {
   private static ad[][] eeh = null;
   private static ad[][] eei = null;
   private static Map eej = null;
   private static final ItemModelGenerator eek = new ItemModelGenerator();
   private static boolean eel = true;
   private static final boolean eem = false;
   public static final int een = 16384;
   public static final int eeo = 63;
   public static final int eep = 64;
   public static final String eeq = "texture.potion_overlay";
   public static final String eer = "texture.potion_bottle_splash";
   public static final String ees = "texture.potion_bottle_drinkable";
   public static final String eet = "items/potion_overlay";
   public static final String eeu = "items/potion_bottle_splash";
   public static final String eev = "items/potion_bottle_drinkable";
   private static final int[][] eew = new int[0][];
   private static final String eex = "normal";
   private static final String eey = "splash";
   private static final String eez = "linger";

   public static void jR() {
      eeh = null;
      eei = null;
      eel = true;
      if (net.minecraft.src.a.apF()) {
         hE("mcpatcher/cit.properties");
         IResourcePack[] var0 = net.minecraft.src.a.aoA();

         for (int var1 = var0.length - 1; var1 >= 0; var1--) {
            IResourcePack var2 = var0[var1];
            d(var2);
         }

         d(net.minecraft.src.a.aoC());
         if (eeh.length <= 0) {
            eeh = null;
         }

         if (eei.length <= 0) {
            eei = null;
         }
      }
   }

   private static void hE(String var0) {
      try {
         ResourceLocation var1 = new ResourceLocation(var0);
         InputStream var2 = net.minecraft.src.a.u(var1);
         if (var2 == null) {
            return;
         }

         net.minecraft.src.a.fQ("CustomItems: Loading " + var0);
         net.optifine.util.af var3 = new net.optifine.util.af();
         var3.load(var2);
         var2.close();
         eel = net.minecraft.src.a.p(var3.getProperty("useGlint"), true);
      } catch (FileNotFoundException var4) {
         return;
      } catch (IOException var5) {
         var5.printStackTrace();
      }
   }

   private static void d(IResourcePack var0) {
      String[] var1 = net.optifine.util.ah.a(var0, "mcpatcher/cit/", ".properties", null);
      Map var2 = e(var0);
      if (var2.size() > 0) {
         Set var3 = var2.keySet();
         String[] var4 = var3.toArray(new String[var3.size()]);
         var1 = (String[])net.minecraft.src.a.a((Object[])var1, (Object[])var4);
      }

      Arrays.sort((Object[])var1);
      List var13 = a(eeh);
      List var14 = a(eei);

      for (int var5 = 0; var5 < var1.length; var5++) {
         String var6 = var1[var5];
         net.minecraft.src.a.fQ("CustomItems: " + var6);

         try {
            ad var7 = null;
            if (var2.containsKey(var6)) {
               var7 = (ad)var2.get(var6);
            }

            if (var7 == null) {
               ResourceLocation var8 = new ResourceLocation(var6);
               InputStream var9 = var0.r(var8);
               if (var9 == null) {
                  net.minecraft.src.a.warn("CustomItems file not found: " + var6);
                  continue;
               }

               net.optifine.util.af var10 = new net.optifine.util.af();
               var10.load(var9);
               var7 = new ad(var10, var6);
            }

            if (var7.ha(var6)) {
               a(var7, var13);
               b(var7, var14);
            }
         } catch (FileNotFoundException var11) {
            net.minecraft.src.a.warn("CustomItems file not found: " + var6);
         } catch (Exception var12) {
            var12.printStackTrace();
         }
      }

      eeh = P(var13);
      eei = P(var14);
      Comparator var15 = aBx();

      for (int var16 = 0; var16 < eeh.length; var16++) {
         ad[] var18 = eeh[var16];
         if (var18 != null) {
            Arrays.sort(var18, var15);
         }
      }

      for (int var17 = 0; var17 < eei.length; var17++) {
         ad[] var19 = eei[var17];
         if (var19 != null) {
            Arrays.sort(var19, var15);
         }
      }
   }

   private static Comparator aBx() {
      return new af();
   }

   public static void b(TextureMap var0) {
      for (ad var2 : aBz()) {
         var2.b(var0);
      }
   }

   public static void a(ModelBakery var0) {
      for (ad var2 : aBz()) {
         var2.a(var0);
      }
   }

   public static void aBy() {
      for (ad var1 : aBz()) {
         if (var1.blD == 1) {
            TextureMap var2 = net.minecraft.client.d.BL().Cg();
            var1.a(var2, eek);
            var1.aBw();
         }
      }
   }

   private static List<ad> aBz() {
      ArrayList var0 = new ArrayList();
      a(eeh, var0);
      a(eei, var0);
      return var0;
   }

   private static void a(ad[][] var0, List<ad> var1) {
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            ad[] var3 = var0[var2];
            if (var3 != null) {
               for (int var4 = 0; var4 < var3.length; var4++) {
                  ad var5 = var3[var4];
                  if (var5 != null) {
                     var1.add(var5);
                  }
               }
            }
         }
      }
   }

   private static Map e(IResourcePack var0) {
      HashMap var1 = new HashMap();
      var1.putAll(a(var0, "normal", Item.p(Items.cUT)));
      var1.putAll(a(var0, "splash", Item.p(Items.cUT)));
      var1.putAll(a(var0, "linger", Item.p(Items.cUT)));
      return var1;
   }

   private static Map a(IResourcePack var0, String var1, int var2) {
      HashMap var3 = new HashMap();
      String var4 = var1 + "/";
      String[] var5 = new String[]{"mcpatcher/cit/potion/" + var4, "mcpatcher/cit/Potion/" + var4};
      String[] var6 = new String[]{".png"};
      String[] var7 = net.optifine.util.ah.a(var0, var5, var6);

      for (int var8 = 0; var8 < var7.length; var8++) {
         String var9 = var7[var8];
         String var10 = net.optifine.util.aj.a(var9, var5, var6);
         Properties var11 = a(var10, var1, var2, var9);
         if (var11 != null) {
            String var12 = net.optifine.util.aj.e(var9, var6) + ".properties";
            ad var13 = new ad(var11, var12);
            var3.put(var12, var13);
         }
      }

      return var3;
   }

   private static Properties a(String var0, String var1, int var2, String var3) {
      if (net.optifine.util.aj.d(var0, new String[]{"_n", "_s"})) {
         return null;
      } else if (var0.equals("empty") && var1.equals("normal")) {
         var2 = Item.p(Items.cUU);
         net.optifine.util.af var9 = new net.optifine.util.af();
         var9.put("type", "item");
         var9.put("items", var2 + "");
         return var9;
      } else {
         int[] var4 = (int[])aBA().get(var0);
         if (var4 == null) {
            net.minecraft.src.a.warn("Potion not found for image: " + var3);
            return null;
         } else {
            StringBuffer var5 = new StringBuffer();

            for (int var6 = 0; var6 < var4.length; var6++) {
               int var7 = var4[var6];
               if (var1.equals("splash")) {
                  var7 |= 16384;
               }

               if (var6 > 0) {
                  var5.append(" ");
               }

               var5.append(var7);
            }

            int var10 = 16447;
            if (var0.equals("water") || var0.equals("mundane")) {
               var10 |= 64;
            }

            net.optifine.util.af var11 = new net.optifine.util.af();
            var11.put("type", "item");
            var11.put("items", var2 + "");
            var11.put("damage", var5 + "");
            var11.put("damageMask", var10 + "");
            if (var1.equals("splash")) {
               var11.put("texture.potion_bottle_splash", var0);
            } else {
               var11.put("texture.potion_bottle_drinkable", var0);
            }

            return var11;
         }
      }
   }

   private static Map aBA() {
      if (eej == null) {
         eej = new LinkedHashMap();
         eej.put("water", bF(0, 0));
         eej.put("awkward", bF(0, 1));
         eej.put("thick", bF(0, 2));
         eej.put("potent", bF(0, 3));
         eej.put("regeneration", je(1));
         eej.put("movespeed", je(2));
         eej.put("fireresistance", je(3));
         eej.put("poison", je(4));
         eej.put("heal", je(5));
         eej.put("nightvision", je(6));
         eej.put("clear", bF(7, 0));
         eej.put("bungling", bF(7, 1));
         eej.put("charming", bF(7, 2));
         eej.put("rank", bF(7, 3));
         eej.put("weakness", je(8));
         eej.put("damageboost", je(9));
         eej.put("moveslowdown", je(10));
         eej.put("leaping", je(11));
         eej.put("harm", je(12));
         eej.put("waterbreathing", je(13));
         eej.put("invisibility", je(14));
         eej.put("thin", bF(15, 0));
         eej.put("debonair", bF(15, 1));
         eej.put("sparkling", bF(15, 2));
         eej.put("stinky", bF(15, 3));
         eej.put("mundane", bF(0, 4));
         eej.put("speed", eej.get("movespeed"));
         eej.put("fire_resistance", eej.get("fireresistance"));
         eej.put("instant_health", eej.get("heal"));
         eej.put("night_vision", eej.get("nightvision"));
         eej.put("strength", eej.get("damageboost"));
         eej.put("slowness", eej.get("moveslowdown"));
         eej.put("instant_damage", eej.get("harm"));
         eej.put("water_breathing", eej.get("waterbreathing"));
      }

      return eej;
   }

   private static int[] je(int var0) {
      return new int[]{var0, var0 + 16, var0 + 32, var0 + 48};
   }

   private static int[] bF(int var0, int var1) {
      return new int[]{var0 + var1 * 16};
   }

   private static int hF(String var0) {
      String var1 = "potion." + var0;
      net.minecraft.potion.a[] var2 = net.minecraft.potion.a.djJ;

      for (int var3 = 0; var3 < var2.length; var3++) {
         net.minecraft.potion.a var4 = var2[var3];
         if (var4 != null) {
            String var5 = var4.getName();
            if (var1.equals(var5)) {
               return var4.getId();
            }
         }
      }

      return -1;
   }

   private static List a(ad[][] var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            ad[] var3 = var0[var2];
            ArrayList var4 = null;
            if (var3 != null) {
               var4 = new ArrayList<>(Arrays.asList(var3));
            }

            var1.add(var4);
         }
      }

      return var1;
   }

   private static ad[][] P(List var0) {
      ad[][] var1 = new ad[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            ad[] var4 = var3.toArray(new ad[var3.size()]);
            Arrays.sort(var4, new ag());
            var1[var2] = var4;
         }
      }

      return var1;
   }

   private static void a(ad var0, List var1) {
      if (var0.edD != null) {
         for (int var2 = 0; var2 < var0.edD.length; var2++) {
            int var3 = var0.edD[var2];
            if (var3 <= 0) {
               net.minecraft.src.a.warn("Invalid item ID: " + var3);
            } else {
               a(var0, var1, var3);
            }
         }
      }
   }

   private static void b(ad var0, List var1) {
      if (var0.blD == 2 && var0.edL != null) {
         for (int var2 = 0; var2 < 256; var2++) {
            if (var0.edL.jt(var2)) {
               a(var0, var1, var2);
            }
         }
      }
   }

   private static void a(ad var0, List var1, int var2) {
      while (var2 >= var1.size()) {
         var1.add(null);
      }

      Object var3 = (List)var1.get(var2);
      if (var3 == null) {
         var3 = new ArrayList();
         var3.set(var2, var3);
      }

      var3.add(var0);
   }

   public static IBakedModel a(ItemStack var0, IBakedModel var1, ResourceLocation var2, boolean var3) {
      if (!var3 && var1.Ne()) {
         return var1;
      } else if (eeh == null) {
         return var1;
      } else {
         ad var4 = g(var0, 1);
         if (var4 == null) {
            return var1;
         } else {
            IBakedModel var5 = var4.a(var2, var3);
            return var5 != null ? var5 : var1;
         }
      }
   }

   public static boolean a(ItemStack var0, int var1, String var2) {
      if (eeh == null) {
         return false;
      } else {
         ResourceLocation var3 = b(var0, var1, var2);
         if (var3 == null) {
            return false;
         } else {
            net.minecraft.src.a.Cc().a(var3);
            return true;
         }
      }
   }

   private static ResourceLocation b(ItemStack var0, int var1, String var2) {
      ad var3 = g(var0, 3);
      if (var3 == null) {
         return null;
      } else if (var3.edT == null) {
         return var3.bFy;
      } else if (!(var0.bP() instanceof net.minecraft.item.y var5)) {
         return null;
      } else {
         String var6 = var5.aez().getName();
         StringBuffer var7 = new StringBuffer();
         var7.append("texture.");
         var7.append(var6);
         var7.append("_layer_");
         var7.append(var1);
         if (var2 != null) {
            var7.append("_");
            var7.append(var2);
         }

         String var8 = var7.toString();
         ResourceLocation var9 = (ResourceLocation)var3.edT.get(var8);
         return var9 == null ? var3.bFy : var9;
      }
   }

   private static ad g(ItemStack var0, int var1) {
      if (eeh == null) {
         return null;
      } else if (var0 == null) {
         return null;
      } else {
         Item var2 = var0.bP();
         int var3 = Item.p(var2);
         if (var3 >= 0 && var3 < eeh.length) {
            ad[] var4 = eeh[var3];
            if (var4 != null) {
               for (int var5 = 0; var5 < var4.length; var5++) {
                  ad var6 = var4[var5];
                  if (var6.blD == var1 && a(var6, var0, null)) {
                     return var6;
                  }
               }
            }
         }

         return null;
      }
   }

   private static boolean a(ad var0, ItemStack var1, int[][] var2) {
      Item var3 = var1.bP();
      if (var0.edH != null) {
         int var4 = var1.aeR();
         if (var0.edJ != 0) {
            var4 &= var0.edJ;
         }

         if (var0.edI) {
            int var5 = var3.aef();
            var4 = (int)((double)(var4 * 100) / (double)var5);
         }

         if (!var0.edH.jt(var4)) {
            return false;
         }
      }

      if (var0.edK != null && !var0.edK.jt(var1.dap)) {
         return false;
      } else {
         int[][] var8 = var2;
         if (var0.edL != null) {
            if (var2 == null) {
               var8 = ba(var1);
            }

            boolean var9 = false;

            for (int var6 = 0; var6 < var8.length; var6++) {
               int var7 = var8[var6][0];
               if (var0.edL.jt(var7)) {
                  var9 = true;
                  break;
               }
            }

            if (!var9) {
               return false;
            }
         }

         if (var0.edM != null) {
            if (var8 == null) {
               var8 = ba(var1);
            }

            boolean var10 = false;

            for (int var12 = 0; var12 < var8.length; var12++) {
               int var14 = var8[var12][1];
               if (var0.edM.jt(var14)) {
                  var10 = true;
                  break;
               }
            }

            if (!var10) {
               return false;
            }
         }

         if (var0.edN != null) {
            net.minecraft.nbt.n var11 = var1.aeW();

            for (int var13 = 0; var13 < var0.edN.length; var13++) {
               net.optifine.config.l var15 = var0.edN[var13];
               if (!var15.Q(var11)) {
                  return false;
               }
            }
         }

         if (var0.edO != 0) {
            if (var0.edO == 1) {
            }

            return var0.edO != 2;
         } else {
            return true;
         }
      }
   }

   private static int[][] ba(ItemStack var0) {
      Item var1 = var0.bP();
      net.minecraft.nbt.v var2 = var1 == Items.cVx ? Items.cVx.aD(var0) : var0.aeX();
      if (var2 != null && var2.afE() > 0) {
         int[][] var3 = new int[var2.afE()][2];

         for (int var4 = 0; var4 < var2.afE(); var4++) {
            net.minecraft.nbt.n var5 = var2.gi(var4);
            short var6 = var5.eI("id");
            short var7 = var5.eI("lvl");
            var3[var4][0] = var6;
            var3[var4][1] = var7;
         }

         return var3;
      } else {
         return eew;
      }
   }

   public static boolean a(RenderItem var0, ItemStack var1, IBakedModel var2) {
      if (eei == null) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         int[][] var3 = ba(var1);
         if (var3.length <= 0) {
            return false;
         } else {
            HashSet var4 = null;
            boolean var5 = false;
            TextureManager var6 = net.minecraft.src.a.Cc();

            for (int var7 = 0; var7 < var3.length; var7++) {
               int var8 = var3[var7][0];
               if (var8 >= 0 && var8 < eei.length) {
                  ad[] var9 = eei[var8];
                  if (var9 != null) {
                     for (int var10 = 0; var10 < var9.length; var10++) {
                        ad var11 = var9[var10];
                        if (var4 == null) {
                           var4 = new HashSet();
                        }

                        if (var4.add(var8) && a(var11, var1, var3) && var11.bFy != null) {
                           var6.a(var11.bFy);
                           float var12 = var11.c(var6);
                           if (!var5) {
                              var5 = true;
                              GlStateManager.ao(false);
                              GlStateManager.cJ(514);
                              GlStateManager.Km();
                              GlStateManager.cR(5890);
                           }

                           net.optifine.render.b.i(var11.edP, 1.0F);
                           GlStateManager.KH();
                           GlStateManager.i(var12 / 2.0F, var12 / 2.0F, var12 / 2.0F);
                           float var13 = var11.cKe * (float)(net.minecraft.client.d.BV() % 3000L) / 3000.0F / 8.0F;
                           GlStateManager.j(var13, 0.0F, 0.0F);
                           GlStateManager.d(var11.edQ, 0.0F, 0.0F, 1.0F);
                           var0.a(var2, -1);
                           GlStateManager.KI();
                        }
                     }
                  }
               }
            }

            if (var5) {
               GlStateManager.uf();
               GlStateManager.uk();
               GlStateManager.R(770, 771);
               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.cR(5888);
               GlStateManager.Kl();
               GlStateManager.cJ(515);
               GlStateManager.ao(true);
               var6.a(TextureMap.cdc);
            }

            return var5;
         }
      }
   }

   public static boolean a(
      EntityLivingBase var0,
      ItemStack var1,
      net.minecraft.client.model.d var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      if (eei == null) {
         return false;
      } else if (net.minecraft.src.a.aps() && net.optifine.shaders.ah.eBu) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         int[][] var10 = ba(var1);
         if (var10.length <= 0) {
            return false;
         } else {
            HashSet var11 = null;
            boolean var12 = false;
            TextureManager var13 = net.minecraft.src.a.Cc();

            for (int var14 = 0; var14 < var10.length; var14++) {
               int var15 = var10[var14][0];
               if (var15 >= 0 && var15 < eei.length) {
                  ad[] var16 = eei[var15];
                  if (var16 != null) {
                     for (int var17 = 0; var17 < var16.length; var17++) {
                        ad var18 = var16[var17];
                        if (var11 == null) {
                           var11 = new HashSet();
                        }

                        if (var11.add(var15) && a(var18, var1, var10) && var18.bFy != null) {
                           var13.a(var18.bFy);
                           float var19 = var18.c(var13);
                           if (!var12) {
                              var12 = true;
                              if (net.minecraft.src.a.aps()) {
                                 net.optifine.shaders.aj.aHU();
                              }

                              GlStateManager.uk();
                              GlStateManager.cJ(514);
                              GlStateManager.ao(false);
                           }

                           net.optifine.render.b.i(var18.edP, 1.0F);
                           GlStateManager.Km();
                           GlStateManager.cR(5890);
                           GlStateManager.KG();
                           GlStateManager.d(var18.edQ, 0.0F, 0.0F, 1.0F);
                           float var20 = var19 / 8.0F;
                           GlStateManager.i(var20, var20 / 2.0F, var20);
                           float var21 = var18.cKe * (float)(net.minecraft.client.d.BV() % 3000L) / 3000.0F / 8.0F;
                           GlStateManager.j(0.0F, var21, 0.0F);
                           GlStateManager.cR(5888);
                           var2.a(var0, var3, var4, var6, var7, var8, var9);
                        }
                     }
                  }
               }
            }

            if (var12) {
               GlStateManager.uf();
               GlStateManager.uk();
               GlStateManager.R(770, 771);
               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.cR(5890);
               GlStateManager.KG();
               GlStateManager.cR(5888);
               GlStateManager.Kl();
               GlStateManager.ao(true);
               GlStateManager.cJ(515);
               GlStateManager.ul();
               if (net.minecraft.src.a.aps()) {
                  net.optifine.shaders.aj.aHV();
               }
            }

            return var12;
         }
      }
   }

   public static boolean aBB() {
      return eel;
   }
}
