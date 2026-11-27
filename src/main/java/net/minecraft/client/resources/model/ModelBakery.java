package net.minecraft.client.resources.model;

import com.google.common.base.Charsets;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variant;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variants;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ao;
import net.minecraft.util.bf;
import net.minecraft.util.ck;
import net.minecraftforge.client.model.d;
import net.minecraftforge.client.model.e;
import net.minecraftforge.fml.common.registry.a;
import net.optifine.ae;
import net.optifine.reflect.g;
import net.optifine.util.aj;
import net.optifine.util.ak;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModelBakery {
   private static final Set<ResourceLocation> cin = Sets.newHashSet(
      new ResourceLocation[]{
         new ResourceLocation("blocks/water_flow"),
         new ResourceLocation("blocks/water_still"),
         new ResourceLocation("blocks/lava_flow"),
         new ResourceLocation("blocks/lava_still"),
         new ResourceLocation("blocks/destroy_stage_0"),
         new ResourceLocation("blocks/destroy_stage_1"),
         new ResourceLocation("blocks/destroy_stage_2"),
         new ResourceLocation("blocks/destroy_stage_3"),
         new ResourceLocation("blocks/destroy_stage_4"),
         new ResourceLocation("blocks/destroy_stage_5"),
         new ResourceLocation("blocks/destroy_stage_6"),
         new ResourceLocation("blocks/destroy_stage_7"),
         new ResourceLocation("blocks/destroy_stage_8"),
         new ResourceLocation("blocks/destroy_stage_9"),
         new ResourceLocation("items/empty_armor_slot_helmet"),
         new ResourceLocation("items/empty_armor_slot_chestplate"),
         new ResourceLocation("items/empty_armor_slot_leggings"),
         new ResourceLocation("items/empty_armor_slot_boots")
      }
   );
   private static final Logger cio = LogManager.getLogger();
   protected static final ModelResourceLocation cip = new ModelResourceLocation("builtin/missing", "missing");
   private static final Map<String, String> ciq = Maps.newHashMap();
   private static final Joiner cir = Joiner.on(" -> ");
   private final IResourceManager cis;
   final Map<ResourceLocation, TextureAtlasSprite> cit = Maps.newHashMap();
   private final Map<ResourceLocation, ModelBlock> ciu = Maps.newLinkedHashMap();
   private final Map<ModelResourceLocation, ModelBlockDefinition$Variants> civ = Maps.newLinkedHashMap();
   private final TextureMap ciw;
   private final BlockModelShapes cix;
   private final FaceBakery ciy = new FaceBakery();
   private final ItemModelGenerator ciz = new ItemModelGenerator();
   private final ck<ModelResourceLocation, IBakedModel> ciA = new ck<>();
   private static final ModelBlock ciB = ModelBlock.dk(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private static final ModelBlock ciC = ModelBlock.dk(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private static final ModelBlock ciD = ModelBlock.dk(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private static final ModelBlock ciE = ModelBlock.dk(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   private final Map<String, ResourceLocation> ciF = Maps.newLinkedHashMap();
   private final Map<ResourceLocation, ModelBlockDefinition> ciG = Maps.newHashMap();
   private final Map<Item, List<String>> ciH = Maps.newIdentityHashMap();
   private static final Map<a<Item>, Set<String>> ciI = Maps.newHashMap();

   public ModelBakery(IResourceManager var1, TextureMap var2, BlockModelShapes var3) {
      this.cis = var1;
      this.ciw = var2;
      this.cix = var3;
   }

   public bf<ModelResourceLocation, IBakedModel> Ra() {
      this.Rb();
      this.Rh();
      this.Rj();
      this.Rl();
      this.Rf();
      return this.ciA;
   }

   private void Rb() {
      this.b(this.cix.JG().Nn().values());
      this.civ
         .put(
            cip,
            new ModelBlockDefinition$Variants(
               cip.tM(),
               Lists.newArrayList(
                  new ModelBlockDefinition$Variant[]{new ModelBlockDefinition$Variant(new ResourceLocation(cip.aum()), ModelRotation.ciQ, false, 1)}
               )
            )
         );
      ResourceLocation var1 = new ResourceLocation("item_frame");
      ModelBlockDefinition var2 = this.y(var1);
      this.a(var2, new ModelResourceLocation(var1, "normal"));
      this.a(var2, new ModelResourceLocation(var1, "map"));
      this.Rc();
      this.Rd();
   }

   private void b(Collection<ModelResourceLocation> var1) {
      for (ModelResourceLocation var3 : var1) {
         try {
            ModelBlockDefinition var4 = this.y(var3);

            try {
               this.a(var4, var3);
            } catch (Exception var6) {
               cio.warn("Unable to load variant: " + var3.tM() + " from " + var3, (Throwable)var6);
            }
         } catch (Exception var7) {
            cio.warn("Unable to load definition " + var3, (Throwable)var7);
         }
      }
   }

   private void a(ModelBlockDefinition var1, ModelResourceLocation var2) {
      this.civ.put(var2, var1.kw_do(var2.tM()));
   }

   private ModelBlockDefinition y(ResourceLocation var1) {
      ResourceLocation var2 = this.z(var1);
      ModelBlockDefinition var3 = this.ciG.get(var2);
      if (var3 == null) {
         ArrayList var4 = Lists.newArrayList();

         try {
            for (IResource var6 : this.cis.w(var2)) {
               InputStream var7 = null;

               try {
                  var7 = var6.getInputStream();
                  ModelBlockDefinition var8 = ModelBlockDefinition.b(new InputStreamReader(var7, Charsets.UTF_8));
                  var4.add(var8);
               } catch (Exception var13) {
                  throw new RuntimeException(
                     "Encountered an exception when loading model definition of '" + var1 + "' from: '" + var6.PW() + "' in resourcepack: '" + var6.PY() + "'",
                     var13
                  );
               } finally {
                  IOUtils.closeQuietly(var7);
               }
            }
         } catch (IOException var15) {
            throw new RuntimeException("Encountered an exception when loading model definition of model " + var2, var15);
         }

         var3 = new ModelBlockDefinition(var4);
         this.ciG.put(var2, var3);
      }

      return var3;
   }

   private ResourceLocation z(ResourceLocation var1) {
      return new ResourceLocation(var1.aun(), "blockstates/" + var1.aum() + ".json");
   }

   private void Rc() {
      for (ModelResourceLocation var2 : this.civ.keySet()) {
         for (ModelBlockDefinition$Variant var4 : this.civ.get(var2).Nm()) {
            ResourceLocation var5 = var4.Nj();
            if (this.ciu.get(var5) == null) {
               try {
                  ModelBlock var6 = this.A(var5);
                  this.ciu.put(var5, var6);
               } catch (Exception var7) {
                  cio.warn("Unable to load block model: '" + var5 + "' for variant: '" + var2 + "'", (Throwable)var7);
               }
            }
         }
      }
   }

   private ModelBlock A(ResourceLocation var1) {
      String var2 = var1.aum();
      if ("builtin/generated".equals(var2)) {
         return ciB;
      } else if ("builtin/compass".equals(var2)) {
         return ciC;
      } else if ("builtin/clock".equals(var2)) {
         return ciD;
      } else if ("builtin/entity".equals(var2)) {
         return ciE;
      } else {
         Object var3;
         if (var2.startsWith("builtin/")) {
            String var4 = var2.substring("builtin/".length());
            String var5 = ciq.get(var4);
            if (var5 == null) {
               throw new FileNotFoundException(var1.toString());
            }

            var3 = new StringReader(var5);
         } else {
            var1 = this.B(var1);
            IResource var10 = this.cis.v(var1);
            var3 = new InputStreamReader(var10.getInputStream(), Charsets.UTF_8);
         }

         ModelBlock var11;
         try {
            ModelBlock var12 = ModelBlock.a((Reader)var3);
            var12.gK = var1.toString();
            var11 = var12;
            String var6 = ak.kh(var1.aum());
            a(var12, var6);
         } finally {
            var3.close();
         }

         return var11;
      }
   }

   private ResourceLocation B(ResourceLocation var1) {
      ResourceLocation var2 = var1;
      String var3 = var1.aum();
      if (!var3.startsWith("mcpatcher") && !var3.startsWith("optifine")) {
         return new ResourceLocation(var1.aun(), "models/" + var1.aum() + ".json");
      } else {
         if (!var3.endsWith(".json")) {
            var2 = new ResourceLocation(var1.aun(), var3 + ".json");
         }

         return var2;
      }
   }

   private void Rd() {
      this.Re();

      for (Item var2 : Item.cYy) {
         for (String var4 : this.h(var2)) {
            ResourceLocation var5 = this.dC(var4);
            this.ciF.put(var4, var5);
            if (this.ciu.get(var5) == null) {
               try {
                  ModelBlock var6 = this.A(var5);
                  this.ciu.put(var5, var6);
               } catch (Exception var7) {
                  cio.warn("Unable to load item model: '" + var5 + "' for item: '" + Item.cYy.y(var2) + "'", (Throwable)var7);
               }
            }
         }
      }
   }

   public void a(String var1, ResourceLocation var2, ResourceLocation var3) {
      this.ciF.put(var1, var2);
      if (this.ciu.get(var2) == null) {
         try {
            ModelBlock var4 = this.A(var2);
            this.ciu.put(var2, var4);
         } catch (Exception var5) {
            cio.warn("Unable to load item model: '{}' for item: '{}'", var2, var3);
            cio.warn(var5.getClass().getName() + ": " + var5.getMessage());
         }
      }
   }

   private void Re() {
      this.ciH.clear();
      this.ciH
         .put(
            Item.I(Blocks.cOt),
            Lists.newArrayList(new String[]{"stone", "granite", "granite_smooth", "diorite", "diorite_smooth", "andesite", "andesite_smooth"})
         );
      this.ciH.put(Item.I(Blocks.cOv), Lists.newArrayList(new String[]{"dirt", "coarse_dirt", "podzol"}));
      this.ciH
         .put(
            Item.I(Blocks.cOx),
            Lists.newArrayList(new String[]{"oak_planks", "spruce_planks", "birch_planks", "jungle_planks", "acacia_planks", "dark_oak_planks"})
         );
      this.ciH
         .put(
            Item.I(Blocks.cOy),
            Lists.newArrayList(new String[]{"oak_sapling", "spruce_sapling", "birch_sapling", "jungle_sapling", "acacia_sapling", "dark_oak_sapling"})
         );
      this.ciH.put(Item.I(Blocks.cOE), Lists.newArrayList(new String[]{"sand", "red_sand"}));
      this.ciH.put(Item.I(Blocks.cOJ), Lists.newArrayList(new String[]{"oak_log", "spruce_log", "birch_log", "jungle_log"}));
      this.ciH.put(Item.I(Blocks.cOL), Lists.newArrayList(new String[]{"oak_leaves", "spruce_leaves", "birch_leaves", "jungle_leaves"}));
      this.ciH.put(Item.I(Blocks.cONN), Lists.newArrayList(new String[]{"sponge", "sponge_wet"}));
      this.ciH.put(Item.I(Blocks.cOS), Lists.newArrayList(new String[]{"sandstone", "chiseled_sandstone", "smooth_sandstone"}));
      this.ciH.put(Item.I(Blocks.cSe), Lists.newArrayList(new String[]{"red_sandstone", "chiseled_red_sandstone", "smooth_red_sandstone"}));
      this.ciH.put(Item.I(Blocks.cOZ), Lists.newArrayList(new String[]{"dead_bush", "tall_grass", "fern"}));
      this.ciH.put(Item.I(Blocks.cPa), Lists.newArrayList(new String[]{"dead_bush"}));
      this.ciH
         .put(
            Item.I(Blocks.cPd),
            Lists.newArrayList(
               new String[]{
                  "black_wool",
                  "red_wool",
                  "green_wool",
                  "brown_wool",
                  "blue_wool",
                  "purple_wool",
                  "cyan_wool",
                  "silver_wool",
                  "gray_wool",
                  "pink_wool",
                  "lime_wool",
                  "yellow_wool",
                  "light_blue_wool",
                  "magenta_wool",
                  "orange_wool",
                  "white_wool"
               }
            )
         );
      this.ciH.put(Item.I(Blocks.cPf), Lists.newArrayList(new String[]{"dandelion"}));
      this.ciH
         .put(
            Item.I(Blocks.cPg),
            Lists.newArrayList(
               new String[]{"poppy", "blue_orchid", "allium", "houstonia", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy"}
            )
         );
      this.ciH
         .put(
            Item.I(Blocks.cPm),
            Lists.newArrayList(
               new String[]{"stone_slab", "sandstone_slab", "cobblestone_slab", "brick_slab", "stone_brick_slab", "nether_brick_slab", "quartz_slab"}
            )
         );
      this.ciH.put(Item.I(Blocks.cSh), Lists.newArrayList(new String[]{"red_sandstone_slab"}));
      this.ciH
         .put(
            Item.I(Blocks.cRY),
            Lists.newArrayList(
               new String[]{
                  "black_stained_glass",
                  "red_stained_glass",
                  "green_stained_glass",
                  "brown_stained_glass",
                  "blue_stained_glass",
                  "purple_stained_glass",
                  "cyan_stained_glass",
                  "silver_stained_glass",
                  "gray_stained_glass",
                  "pink_stained_glass",
                  "lime_stained_glass",
                  "yellow_stained_glass",
                  "light_blue_stained_glass",
                  "magenta_stained_glass",
                  "orange_stained_glass",
                  "white_stained_glass"
               }
            )
         );
      this.ciH
         .put(
            Item.I(Blocks.cQw),
            Lists.newArrayList(
               new String[]{
                  "stone_monster_egg",
                  "cobblestone_monster_egg",
                  "stone_brick_monster_egg",
                  "mossy_brick_monster_egg",
                  "cracked_brick_monster_egg",
                  "chiseled_brick_monster_egg"
               }
            )
         );
      this.ciH.put(Item.I(Blocks.cQx), Lists.newArrayList(new String[]{"stonebrick", "mossy_stonebrick", "cracked_stonebrick", "chiseled_stonebrick"}));
      this.ciH
         .put(Item.I(Blocks.cRe), Lists.newArrayList(new String[]{"oak_slab", "spruce_slab", "birch_slab", "jungle_slab", "acacia_slab", "dark_oak_slab"}));
      this.ciH.put(Item.I(Blocks.cRr), Lists.newArrayList(new String[]{"cobblestone_wall", "mossy_cobblestone_wall"}));
      this.ciH.put(Item.I(Blocks.cRx), Lists.newArrayList(new String[]{"anvil_intact", "anvil_slightly_damaged", "anvil_very_damaged"}));
      this.ciH.put(Item.I(Blocks.cRI), Lists.newArrayList(new String[]{"quartz_block", "chiseled_quartz_block", "quartz_column"}));
      this.ciH
         .put(
            Item.I(Blocks.cRM),
            Lists.newArrayList(
               new String[]{
                  "black_stained_hardened_clay",
                  "red_stained_hardened_clay",
                  "green_stained_hardened_clay",
                  "brown_stained_hardened_clay",
                  "blue_stained_hardened_clay",
                  "purple_stained_hardened_clay",
                  "cyan_stained_hardened_clay",
                  "silver_stained_hardened_clay",
                  "gray_stained_hardened_clay",
                  "pink_stained_hardened_clay",
                  "lime_stained_hardened_clay",
                  "yellow_stained_hardened_clay",
                  "light_blue_stained_hardened_clay",
                  "magenta_stained_hardened_clay",
                  "orange_stained_hardened_clay",
                  "white_stained_hardened_clay"
               }
            )
         );
      this.ciH
         .put(
            Item.I(Blocks.cRZ),
            Lists.newArrayList(
               new String[]{
                  "black_stained_glass_pane",
                  "red_stained_glass_pane",
                  "green_stained_glass_pane",
                  "brown_stained_glass_pane",
                  "blue_stained_glass_pane",
                  "purple_stained_glass_pane",
                  "cyan_stained_glass_pane",
                  "silver_stained_glass_pane",
                  "gray_stained_glass_pane",
                  "pink_stained_glass_pane",
                  "lime_stained_glass_pane",
                  "yellow_stained_glass_pane",
                  "light_blue_stained_glass_pane",
                  "magenta_stained_glass_pane",
                  "orange_stained_glass_pane",
                  "white_stained_glass_pane"
               }
            )
         );
      this.ciH.put(Item.I(Blocks.cOM), Lists.newArrayList(new String[]{"acacia_leaves", "dark_oak_leaves"}));
      this.ciH.put(Item.I(Blocks.cOK), Lists.newArrayList(new String[]{"acacia_log", "dark_oak_log"}));
      this.ciH.put(Item.I(Blocks.cSa), Lists.newArrayList(new String[]{"prismarine", "prismarine_bricks", "dark_prismarine"}));
      this.ciH
         .put(
            Item.I(Blocks.cRQ),
            Lists.newArrayList(
               new String[]{
                  "black_carpet",
                  "red_carpet",
                  "green_carpet",
                  "brown_carpet",
                  "blue_carpet",
                  "purple_carpet",
                  "cyan_carpet",
                  "silver_carpet",
                  "gray_carpet",
                  "pink_carpet",
                  "lime_carpet",
                  "yellow_carpet",
                  "light_blue_carpet",
                  "magenta_carpet",
                  "orange_carpet",
                  "white_carpet"
               }
            )
         );
      this.ciH.put(Item.I(Blocks.cRX), Lists.newArrayList(new String[]{"sunflower", "syringa", "double_grass", "double_fern", "double_rose", "paeonia"}));
      this.ciH.put(Items.cSz, Lists.newArrayList(new String[]{"bow", "bow_pulling_0", "bow_pulling_1", "bow_pulling_2"}));
      this.ciH.put(Items.cSB, Lists.newArrayList(new String[]{"coal", "charcoal"}));
      this.ciH.put(Items.cUl, Lists.newArrayList(new String[]{"fishing_rod", "fishing_rod_cast"}));
      this.ciH.put(Items.cUo, Lists.newArrayList(new String[]{"cod", "salmon", "clownfish", "pufferfish"}));
      this.ciH.put(Items.cUp, Lists.newArrayList(new String[]{"cooked_cod", "cooked_salmon"}));
      this.ciH
         .put(
            Items.cUq,
            Lists.newArrayList(
               new String[]{
                  "dye_black",
                  "dye_red",
                  "dye_green",
                  "dye_brown",
                  "dye_blue",
                  "dye_purple",
                  "dye_cyan",
                  "dye_silver",
                  "dye_gray",
                  "dye_pink",
                  "dye_lime",
                  "dye_yellow",
                  "dye_light_blue",
                  "dye_magenta",
                  "dye_orange",
                  "dye_white"
               }
            )
         );
      this.ciH.put(Items.cUT, Lists.newArrayList(new String[]{"bottle_drinkable", "bottle_splash"}));
      this.ciH.put(Items.cVr, Lists.newArrayList(new String[]{"skull_skeleton", "skull_wither", "skull_zombie", "skull_char", "skull_creeper"}));
      this.ciH.put(Item.I(Blocks.cQG), Lists.newArrayList(new String[]{"oak_fence_gate"}));
      this.ciH.put(Item.I(Blocks.cQg), Lists.newArrayList(new String[]{"oak_fence"}));
      this.ciH.put(Items.cTK, Lists.newArrayList(new String[]{"oak_door"}));

      for (Entry var2 : ciI.entrySet()) {
         this.ciH.put((Item)((a)var2.getKey()).jN(), Lists.newArrayList(((Set)var2.getValue()).iterator()));
      }

      ae.jR();
      ae.a(this);
   }

   private List<String> h(Item var1) {
      List var2 = this.ciH.get(var1);
      if (var2 == null) {
         var2 = Collections.singletonList(Item.cYy.y(var1).toString());
      }

      return var2;
   }

   private ResourceLocation dC(String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      if (g.esj.aEm()) {
         var2 = new ResourceLocation(var1.replaceAll("#.*", ""));
      }

      return new ResourceLocation(var2.aun(), "item/" + var2.aum());
   }

   private void Rf() {
      for (ModelResourceLocation var2 : this.civ.keySet()) {
         WeightedBakedModel$Builder var3 = new WeightedBakedModel$Builder();
         int var4 = 0;

         for (ModelBlockDefinition$Variant var6 : this.civ.get(var2).Nm()) {
            ModelBlock var7 = this.ciu.get(var6.Nj());
            if (var7 != null && var7.Nf()) {
               var4++;
               var3.b(this.a(var7, var6.Nk(), var6.Nl()), var6.CX());
            } else {
               cio.warn("Missing model for: " + var2);
            }
         }

         if (var4 == 0) {
            cio.warn("No weighted models for: " + var2);
         } else if (var4 == 1) {
            this.ciA.b(var2, var3.Rt());
         } else {
            this.ciA.b(var2, var3.Rs());
         }
      }

      for (Entry var9 : this.ciF.entrySet()) {
         ResourceLocation var10 = (ResourceLocation)var9.getValue();
         ModelResourceLocation var11 = new ModelResourceLocation((String)var9.getKey(), "inventory");
         if (g.etN.aEm()) {
            var11 = (ModelResourceLocation)g.g(g.etN, var9.getKey());
         }

         ModelBlock var12 = this.ciu.get(var10);
         if (var12 == null || !var12.Nf()) {
            cio.warn("Missing model for: " + var10);
         } else if (this.c(var12)) {
            this.ciA.b(var11, new BuiltInModel(var12.Ni()));
         } else {
            this.ciA.b(var11, this.a(var12, ModelRotation.ciQ, false));
         }
      }
   }

   private Set<ResourceLocation> Rg() {
      HashSet var1 = Sets.newHashSet();
      ArrayList var2 = Lists.newArrayList(this.civ.keySet());
      Collections.sort(var2, new ModelBakery$1(this));

      for (ModelResourceLocation var4 : var2) {
         ModelBlockDefinition$Variants var5 = this.civ.get(var4);

         for (ModelBlockDefinition$Variant var7 : var5.Nm()) {
            ModelBlock var8 = this.ciu.get(var7.Nj());
            if (var8 == null) {
               cio.warn("Missing model for: " + var4);
            } else {
               var1.addAll(this.a(var8));
            }
         }
      }

      var1.addAll(cin);
      return var1;
   }

   public IBakedModel a(ModelBlock var1, ModelRotation var2, boolean var3) {
      return this.a(var1, (d)var2, var3);
   }

   protected IBakedModel a(ModelBlock var1, d var2, boolean var3) {
      TextureAtlasSprite var4 = this.cit.get(new ResourceLocation(var1.dm("particle")));
      SimpleBakedModel$Builder var5 = new SimpleBakedModel$Builder(var1).i(var4);

      for (BlockPart var7 : var1.Nb()) {
         for (ao var9 : var7.bUa.keySet()) {
            BlockPartFace var10 = var7.bUa.get(var9);
            TextureAtlasSprite var11 = this.cit.get(new ResourceLocation(var1.dm(var10.bUh)));
            boolean var12 = true;
            if (g.esj.aEm()) {
               var12 = e.a(var2.Rp());
            }

            if (var10.bUf != null && var12) {
               var5.a(var2.r(var10.bUf), this.a(var7, var10, var11, var9, var2, var3));
            } else {
               var5.a(this.a(var7, var10, var11, var9, var2, var3));
            }
         }
      }

      return var5.Rr();
   }

   private BakedQuad a(BlockPart var1, BlockPartFace var2, TextureAtlasSprite var3, ao var4, ModelRotation var5, boolean var6) {
      return g.esj.aEm() ? this.a(var1, var2, var3, var4, var5, var6) : this.ciy.a(var1.bTY, var1.bTZ, var2, var3, var4, var5, var1.bUb, var6, var1.bUc);
   }

   protected BakedQuad a(BlockPart var1, BlockPartFace var2, TextureAtlasSprite var3, ao var4, d var5, boolean var6) {
      return this.ciy.a(var1.bTY, var1.bTZ, var2, var3, var4, var5, var1.bUb, var6, var1.bUc);
   }

   private void Rh() {
      this.Ri();

      for (ModelBlock var2 : this.ciu.values()) {
         var2.e(this.ciu);
      }

      ModelBlock.f(this.ciu);
   }

   private void Ri() {
      ArrayDeque var1 = Queues.newArrayDeque();
      HashSet var2 = Sets.newHashSet();

      for (ResourceLocation var4 : this.ciu.keySet()) {
         var2.add(var4);
         ResourceLocation var5 = this.ciu.get(var4).Ng();
         if (var5 != null) {
            var1.add(var5);
         }
      }

      while (!var1.isEmpty()) {
         ResourceLocation var7 = (ResourceLocation)var1.pop();

         try {
            if (this.ciu.get(var7) != null) {
               continue;
            }

            ModelBlock var8 = this.A(var7);
            this.ciu.put(var7, var8);
            ResourceLocation var9 = var8.Ng();
            if (var9 != null && !var2.contains(var9)) {
               var1.add(var9);
            }
         } catch (Exception var6) {
            cio.warn("In parent chain: " + cir.join(this.C(var7)) + "; unable to load model: '" + var7 + "'");
         }

         var2.add(var7);
      }
   }

   private List<ResourceLocation> C(ResourceLocation var1) {
      ArrayList var2 = Lists.newArrayList(new ResourceLocation[]{var1});
      ResourceLocation var3 = var1;

      while ((var3 = this.D(var3)) != null) {
         var2.add(0, var3);
      }

      return var2;
   }

   private ResourceLocation D(ResourceLocation var1) {
      for (Entry var3 : this.ciu.entrySet()) {
         ModelBlock var4 = (ModelBlock)var3.getValue();
         if (var4 != null && var1.equals(var4.Ng())) {
            return (ResourceLocation)var3.getKey();
         }
      }

      return null;
   }

   private Set<ResourceLocation> a(ModelBlock var1) {
      HashSet var2 = Sets.newHashSet();

      for (BlockPart var4 : var1.Nb()) {
         for (BlockPartFace var6 : var4.bUa.values()) {
            ResourceLocation var7 = new ResourceLocation(var1.dm(var6.bUh));
            var2.add(var7);
         }
      }

      var2.add(new ResourceLocation(var1.dm("particle")));
      return var2;
   }

   private void Rj() {
      Set var1 = this.Rg();
      var1.addAll(this.Rk());
      var1.remove(TextureMap.cdb);
      ModelBakery$2 var2 = new ModelBakery$2(this, var1);
      this.ciw.a(this.cis, var2);
      this.cit.put(new ResourceLocation("missingno"), this.ciw.Pg());
   }

   private Set<ResourceLocation> Rk() {
      HashSet var1 = Sets.newHashSet();

      for (ResourceLocation var3 : this.ciF.values()) {
         ModelBlock var4 = this.ciu.get(var3);
         if (var4 != null) {
            var1.add(new ResourceLocation(var4.dm("particle")));
            if (this.b(var4)) {
               for (String var11 : ItemModelGenerator.bUR) {
                  ResourceLocation var12 = new ResourceLocation(var4.dm(var11));
                  if (var4.Nh() == ciC && !TextureMap.cdb.equals(var12)) {
                     TextureAtlasSprite.ds(var12.toString());
                  } else if (var4.Nh() == ciD && !TextureMap.cdb.equals(var12)) {
                     TextureAtlasSprite.dr(var12.toString());
                  }

                  var1.add(var12);
               }
            } else if (!this.c(var4)) {
               for (BlockPart var6 : var4.Nb()) {
                  for (BlockPartFace var8 : var6.bUa.values()) {
                     ResourceLocation var9 = new ResourceLocation(var4.dm(var8.bUh));
                     var1.add(var9);
                  }
               }
            }
         }
      }

      return var1;
   }

   private boolean b(ModelBlock var1) {
      if (var1 == null) {
         return false;
      } else {
         ModelBlock var2 = var1.Nh();
         return var2 == ciB || var2 == ciC || var2 == ciD;
      }
   }

   private boolean c(ModelBlock var1) {
      if (var1 == null) {
         return false;
      } else {
         ModelBlock var2 = var1.Nh();
         return var2 == ciE;
      }
   }

   private void Rl() {
      for (ResourceLocation var2 : this.ciF.values()) {
         ModelBlock var3 = this.ciu.get(var2);
         if (this.b(var3)) {
            ModelBlock var4 = this.d(var3);
            if (var4 != null) {
               var4.gK = var2.toString();
            }

            this.ciu.put(var2, var4);
         } else if (this.c(var3)) {
            this.ciu.put(var2, var3);
         }
      }

      for (TextureAtlasSprite var6 : this.cit.values()) {
         if (!var6.OT()) {
            var6.OS();
         }
      }
   }

   private ModelBlock d(ModelBlock var1) {
      return this.ciz.a(this.ciw, var1);
   }

   public ModelBlock E(ResourceLocation var1) {
      return this.ciu.get(var1);
   }

   public static void a(ModelBlock var0, String var1) {
      ResourceLocation var2 = b(var0.Ng(), var1);
      if (var2 != var0.Ng()) {
         g.a(var0, g.euN, var2);
      }

      Map var3 = (Map)g.a(var0, g.euO);
      if (var3 != null) {
         for (Entry var5 : var3.entrySet()) {
            String var6 = (String)var5.getValue();
            String var7 = M(var6, var1);
            if (var7 != var6) {
               var5.setValue(var7);
            }
         }
      }
   }

   public static ResourceLocation b(ResourceLocation var0, String var1) {
      if (var0 != null && var1 != null) {
         if (!var0.aun().equals("minecraft")) {
            return var0;
         } else {
            String var2 = var0.aum();
            String var3 = M(var2, var1);
            if (var3 != var2) {
               var0 = new ResourceLocation(var0.aun(), var3);
            }

            return var0;
         }
      } else {
         return var0;
      }
   }

   private static String M(String var0, String var1) {
      var0 = ak.M(var0, var1);
      var0 = aj.ay(var0, ".json");
      return aj.ay(var0, ".png");
   }

   @Deprecated
   public static void a(Item var0, String... var1) {
      a var2 = (a)g.a(var0, g.esI);
      if (ciI.containsKey(var2)) {
         ciI.get(var2).addAll(Lists.newArrayList(var1));
      } else {
         ciI.put(var2, Sets.newHashSet(var1));
      }
   }

   public static <T extends ResourceLocation> void a(Item var0, T... var1) {
      a var2 = (a)g.a(var0, g.esI);
      if (!ciI.containsKey(var2)) {
         ciI.put(var2, Sets.newHashSet());
      }

      for (ResourceLocation var6 : var1) {
         ciI.get(var2).add(var6.toString());
      }
   }

   static {
      ciq.put(
         "missing",
         "{ \"textures\": {   \"particle\": \"missingno\",   \"missingno\": \"missingno\"}, \"elements\": [ {     \"from\": [ 0, 0, 0 ],     \"to\": [ 16, 16, 16 ],     \"faces\": {         \"down\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"down\", \"texture\": \"#missingno\" },         \"up\":    { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"up\", \"texture\": \"#missingno\" },         \"north\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"north\", \"texture\": \"#missingno\" },         \"south\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"south\", \"texture\": \"#missingno\" },         \"west\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"west\", \"texture\": \"#missingno\" },         \"east\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"east\", \"texture\": \"#missingno\" }    }}]}"
      );
      ciB.gK = "generation marker";
      ciC.gK = "compass generation marker";
      ciD.gK = "class generation marker";
      ciE.gK = "block entity marker";
   }
}
