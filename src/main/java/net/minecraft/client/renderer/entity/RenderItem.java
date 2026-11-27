package net.minecraft.client.renderer.entity;

import hackclient.rise.Event_fn;
import hackclient.rise.KillAuraModule;
import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.BlockHugeMushroom$EnumType;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockPrismarine$EnumType;
import net.minecraft.block.BlockQuartz$EnumType;
import net.minecraft.block.BlockRedSandstone$EnumType;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.BlockSandStone$EnumType;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.BlockStoneBrick$EnumType;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.block.BlockStoneSlabNew$EnumType;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.BlockWall$EnumType;
import net.minecraft.client.d;
import net.minecraft.client.entity.c;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.crash.i;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.b;
import net.minecraft.item.bd;
import net.minecraft.item.cp;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3i;
import net.minecraft.util.an;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.cl;
import net.optifine.ae;
import net.optifine.s;
import net.optifine.reflect.g;
import net.optifine.reflect.l;
import net.optifine.shaders.ah;
import net.optifine.shaders.aj;

public class RenderItem implements IResourceManagerReloadListener {
   public static final ResourceLocation bYF = new ResourceLocation("textures/misc/enchanted_item_glint.png");
   private boolean bYG = true;
   public float zLevel;
   private final ItemModelMesher bYH;
   public final TextureManager bYI;
   public boolean bYJ = false;
   public ModelManager bll = null;
   private boolean bYK = false;
   private boolean bYL = false;
   private EntityLivingBase bYM;

   public RenderItem(TextureManager var1, ModelManager var2) {
      this.bYI = var1;
      this.bll = var2;
      if (g.ets.aEm()) {
         this.bYH = (ItemModelMesher)g.b(g.ets, var2);
      } else {
         this.bYH = new ItemModelMesher(var2);
      }

      this.Og();
   }

   public void as(boolean var1) {
      this.bYG = var1;
   }

   public ItemModelMesher Oe() {
      return this.bYH;
   }

   protected void a(Item var1, int var2, String var3) {
      this.bYH.a(var1, var2, new ModelResourceLocation(var3, "inventory"));
   }

   protected void a(Block var1, int var2, String var3) {
      this.a(Item.I(var1), var2, var3);
   }

   private void a(Block var1, String var2) {
      this.a(var1, 0, var2);
   }

   private void a(Item var1, String var2) {
      this.a(var1, 0, var2);
   }

   private void a(IBakedModel var1, ItemStack var2) {
      this.a(var1, -1, var2);
   }

   public void a(IBakedModel var1, int var2) {
      this.a(var1, var2, null);
   }

   private void a(IBakedModel var1, int var2, ItemStack var3) {
      Tessellator var4 = Tessellator.LU();
      WorldRenderer var5 = var4.LV();
      boolean var6 = d.BL().Cg().Pl();
      boolean var7 = a.Mq() && var6;
      if (var7) {
         var5.d(av.dBl);
      }

      var5.a(7, DefaultVertexFormats.ceU);

      for (ao var11 : ao.dzT) {
         this.a(var5, var1.p(var11), var2, var3);
      }

      this.a(var5, var1.QW(), var2, var3);
      var4.qu();
      if (var7) {
         var5.d(null);
         GlStateManager.KN();
      }
   }

   public void a(ItemStack var1, IBakedModel var2) {
      this.a(var1, var2, -1);
   }

   public void a(ItemStack var1, IBakedModel var2, int var3) {
      if (var1 != null) {
         GlStateManager.KH();
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         if (var2.QX()) {
            GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.j(-0.5F, -0.5F, -0.5F);
            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.KE();
            TileEntityItemStackRenderer.cel.S(var1);
         } else {
            GlStateManager.j(-0.5F, -0.5F, -0.5F);
            if (a.apF()) {
               var2 = ae.a(var1, var2, null, false);
            }

            this.bYK = false;
            this.a(var2, var3, var1);
            if (this.bYK) {
               float var4 = OpenGlHelper.bQO;
               float var5 = OpenGlHelper.bQP;
               OpenGlHelper.a(OpenGlHelper.bQh, 240.0F, var5);
               this.bYL = true;
               this.a(var2, var1);
               this.bYL = false;
               OpenGlHelper.a(OpenGlHelper.bQh, var4, var5);
            }

            boolean var7 = !a.apF() || !ae.a(this, var1, var2);
            boolean var9 = var1.afa();
            Event_fn var6 = new Event_fn(var9, var7, var1, var2);
            hackclient.rise.a.a.e().d(var6);
            var9 = var6.dv();
            var7 = var6.dw();
            if (var9 && var7 && !var6.isCancelled()) {
               this.b(var2);
            }
         }

         GlStateManager.KI();
      }
   }

   public void b(IBakedModel var1) {
      if (!RendererLivingEntity.caA) {
         if ((!a.apF() || ae.aBB()) && (!a.aps() || !ah.eBu)) {
            GlStateManager.ao(false);
            GlStateManager.cJ(514);
            GlStateManager.Km();
            GlStateManager.R(768, 1);
            this.bYI.a(bYF);
            if (a.aps() && !this.bYJ) {
               aj.aHU();
            }

            GlStateManager.cR(5890);
            GlStateManager.KH();
            GlStateManager.i(8.0F, 8.0F, 8.0F);
            float var2 = (float)(d.BV() % 3000L) / 3000.0F / 8.0F;
            GlStateManager.j(var2, 0.0F, 0.0F);
            GlStateManager.d(-50.0F, 0.0F, 0.0F, 1.0F);
            this.a(var1, -8372020);
            GlStateManager.KI();
            GlStateManager.KH();
            GlStateManager.i(8.0F, 8.0F, 8.0F);
            float var3 = (float)(d.BV() % 4873L) / 4873.0F / 8.0F;
            GlStateManager.j(-var3, 0.0F, 0.0F);
            GlStateManager.d(10.0F, 0.0F, 0.0F, 1.0F);
            this.a(var1, -8372020);
            GlStateManager.KI();
            GlStateManager.cR(5888);
            GlStateManager.R(770, 771);
            GlStateManager.Kl();
            GlStateManager.cJ(515);
            GlStateManager.ao(true);
            this.bYI.a(TextureMap.cdc);
            if (a.aps() && !this.bYJ) {
               aj.aHV();
            }
         }
      }
   }

   private void a(WorldRenderer var1, BakedQuad var2) {
      Vec3i var3 = var2.ME().aty();
      var1.m((float)var3.xf(), (float)var3.xg(), (float)var3.xj());
   }

   private void a(WorldRenderer var1, BakedQuad var2, int var3) {
      if (this.bYL) {
         if (var2.MO() == null) {
            return;
         }

         var2 = var2.MO();
      } else if (var2.MO() != null) {
         this.bYK = true;
      }

      if (var1.Mq()) {
         var1.c(var2.MF());
      } else {
         var1.c(var2.MB());
      }

      var1.b(var2.MA());
      if (g.etk.aEm() && g.etk.F(var2)) {
         b(var1, var2, var3);
      } else {
         var1.dm(var3);
      }

      this.a(var1, var2);
   }

   private void a(WorldRenderer var1, List<BakedQuad> var2, int var3, ItemStack var4) {
      boolean var5 = var3 == -1 && var4 != null;
      int var6 = 0;

      for (int var7 = var2.size(); var6 < var7; var6++) {
         BakedQuad var8 = (BakedQuad)var2.get(var6);
         int var9 = var3;
         if (var5 && var8.MC()) {
            var9 = var4.bP().e(var4, var8.MD());
            if (a.api()) {
               var9 = s.b(var4, var8.MD(), var9);
            }

            if (EntityRenderer.bMp) {
               var9 = TextureUtil.dM(var9);
            }

            var9 |= -16777216;
         }

         this.a(var1, var8, var9);
      }
   }

   public boolean Q(ItemStack var1) {
      IBakedModel var2 = this.bYH.M(var1);
      return var2 != null && var2.Ne();
   }

   private void R(ItemStack var1) {
      IBakedModel var2 = this.bYH.M(var1);
      Item var3 = var1.bP();
      if (var3 != null) {
         boolean var4 = var2.Ne();
         if (!var4) {
            GlStateManager.i(2.0F, 2.0F, 2.0F);
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   public void a(ItemStack var1, ItemCameraTransforms$TransformType var2) {
      if (var1 != null) {
         IBakedModel var3 = this.bYH.M(var1);
         this.a(var1, var3, var2);
      }
   }

   public void a(ItemStack var1, EntityLivingBase var2, ItemCameraTransforms$TransformType var3) {
      if (var1 != null && var2 != null) {
         IBakedModel var4 = this.bYH.M(var1);
         this.bYM = var2;
         if (var2 instanceof EntityPlayer var5) {
            Item var6 = var1.bP();
            ModelResourceLocation var7 = null;
            if (var6 == Items.cUl && var5.cLU != null) {
               var7 = new ModelResourceLocation("fishing_rod_cast", "inventory");
            } else if (var6 == Items.cSz && var5.acr() != null) {
               int var8 = var1.aeT() - var5.acs();
               if (var8 >= 18) {
                  var7 = new ModelResourceLocation("bow_pulling_2", "inventory");
               } else if (var8 > 13) {
                  var7 = new ModelResourceLocation("bow_pulling_1", "inventory");
               } else if (var8 > 0) {
                  var7 = new ModelResourceLocation("bow_pulling_0", "inventory");
               }
            } else if (g.esK.aEm()) {
               var7 = (ModelResourceLocation)g.g(var6, g.esK, var1, var5, var5.acs());
            }

            if (var7 != null) {
               var4 = this.bYH.JH().a(var7);
               if (a.apF()) {
                  var4 = ae.a(var1, var4, var7, true);
               }
            }
         }

         this.a(var1, var4, var3);
      }
   }

   protected void a(ItemStack var1, IBakedModel var2, ItemCameraTransforms$TransformType var3) {
      this.bYI.a(TextureMap.cdc);
      this.bYI.k(TextureMap.cdc).f(false, false);
      this.R(var1);
      GlStateManager.KE();
      GlStateManager.e(516, 0.1F);
      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.KH();
      if (g.eso.aEm()) {
         var2 = (IBakedModel)g.g(g.eso, var2, var3);
      } else {
         ItemCameraTransforms var4 = var2.QZ();
         var4.a(var3);
         if (this.a(var4.b(var3))) {
            GlStateManager.cL(1028);
         }

         if (var3 == ItemCameraTransforms$TransformType.bUK && this.bYM instanceof EntityPlayer var5) {
            ItemStack var6 = var5.VW();
            if (var6 != null) {
               c var7 = d.BL().bki;
               if (this.bYM == var7) {
                  if (var6.bP() instanceof cp
                     && (
                        var5.acs() > 0
                           || hackclient.rise.a.a.g().c(KillAuraModule.class).isEnabled()
                              && !hackclient.rise.a.a.g().c(KillAuraModule.class).lX.xq().getName().equals("None")
                              && hackclient.rise.a.a.g().c(KillAuraModule.class).jF != null
                              && hackclient.rise.a.a.g().c(KillAuraModule.class).eZ()
                           || var7.acw()
                     )) {
                     this.Of();
                  }
               } else if (var5.acs() > 0 && var6.aeU() == net.minecraft.item.a.cXP) {
                  this.Of();
               }
            }
         }
      }

      this.a(var1, var2);
      GlStateManager.cL(1029);
      GlStateManager.KI();
      GlStateManager.KF();
      GlStateManager.ul();
      this.bYI.a(TextureMap.cdc);
      this.bYI.k(TextureMap.cdc).Ou();
   }

   private void Of() {
      GlStateManager.j(-0.15F, -0.2F, 0.0F);
      GlStateManager.d(70.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.j(0.119F, 0.2F, -0.024F);
   }

   private boolean a(ItemTransformVec3f var1) {
      return var1.bVh.x < 0.0F ^ var1.bVh.y < 0.0F ^ var1.bVh.z < 0.0F;
   }

   public void a(ItemStack var1, double var2, double var4) {
      this.a(var1, -1, var2, var4);
   }

   public void a(ItemStack var1, int var2, double var3, double var5) {
      this.bYJ = true;
      IBakedModel var7 = this.bYH.M(var1);
      GlStateManager.KH();
      this.bYI.a(TextureMap.cdc);
      this.bYI.k(TextureMap.cdc).f(false, false);
      GlStateManager.KE();
      GlStateManager.uf();
      GlStateManager.e(516, 0.0F);
      GlStateManager.uk();
      GlStateManager.R(770, 771);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      this.a(var3, var5, var7.Ne());
      if (g.eso.aEm()) {
         var7 = (IBakedModel)g.g(g.eso, var7, ItemCameraTransforms$TransformType.bUN);
      } else {
         var7.QZ().a(ItemCameraTransforms$TransformType.bUN);
      }

      this.a(var1, var7, var2);
      GlStateManager.Kk();
      GlStateManager.KF();
      GlStateManager.Km();
      GlStateManager.KI();
      this.bYI.a(TextureMap.cdc);
      this.bYI.k(TextureMap.cdc).Ou();
      this.bYJ = false;
   }

   private void a(double var1, double var3, boolean var5) {
      GlStateManager.j((float)var1, (float)var3, 100.0F + this.zLevel);
      GlStateManager.j(8.0F, 8.0F, 0.0F);
      GlStateManager.i(1.0F, 1.0F, -1.0F);
      GlStateManager.i(0.5F, 0.5F, 0.5F);
      if (var5) {
         GlStateManager.i(40.0F, 40.0F, 40.0F);
         GlStateManager.d(210.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(-135.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.Kl();
      } else {
         GlStateManager.i(64.0F, 64.0F, 64.0F);
         GlStateManager.d(180.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.Km();
      }
   }

   public void b(ItemStack var1, double var2, double var4) {
      this.b(var1, -1, var2, var4);
   }

   public void b(ItemStack var1, int var2, double var3, double var5) {
      if (var1 != null && var1.bP() != null) {
         this.zLevel += 50.0F;

         try {
            this.a(var1, var2, var3, var5);
         } catch (Throwable var10) {
            net.minecraft.crash.a var8 = net.minecraft.crash.a.a(var10, "Rendering item");
            i var9 = var8.eb("Item being rendered");
            var9.a("Item Type", new RenderItem$1(this, var1));
            var9.a("Item Aux", new RenderItem$2(this, var1));
            var9.a("Item NBT", new RenderItem$3(this, var1));
            var9.a("Item Foil", new RenderItem$4(this, var1));
            throw new cl(var8);
         }

         this.zLevel -= 50.0F;
      }
   }

   public void a(RiseFontRenderer var1, ItemStack var2, int var3, int var4) {
      this.a(var1, var2, var3, var4, null);
   }

   public void a(RiseFontRenderer var1, ItemStack var2, int var3, int var4, String var5) {
      if (var2 != null) {
         if (var2.dap != 1 || var5 != null) {
            String var6 = var5 == null ? String.valueOf(var2.dap) : var5;
            if (var5 == null && var2.dap < 1) {
               var6 = "" + an.dzn + var2.dap;
            }

            GlStateManager.Km();
            GlStateManager.Kp();
            GlStateManager.ul();
            var1.b(var6, (double)((float)(var3 + 19 - 2 - var1.bQ(var6))), (double)((float)(var4 + 6 + 3)), 16777215);
            GlStateManager.Kl();
            GlStateManager.Kq();
            GlStateManager.uk();
         }

         if (l.bc(var2)) {
            int var14 = (int)Math.round(13.0 - (double)var2.aeR() * 13.0 / (double)var2.aef());
            int var7 = (int)Math.round(255.0 - (double)var2.aeR() * 255.0 / (double)var2.aef());
            if (g.esJ.aEm()) {
               double var8 = g.e(var2.bP(), g.esJ, var2);
               var14 = (int)Math.round(13.0 - var8 * 13.0);
               var7 = (int)Math.round(255.0 - var8 * 255.0);
            }

            GlStateManager.Km();
            GlStateManager.Kp();
            GlStateManager.KA();
            GlStateManager.Kk();
            GlStateManager.ul();
            Tessellator var15 = Tessellator.LU();
            WorldRenderer var9 = var15.LV();
            this.a(var9, var3 + 2, var4 + 13, 13, 2, 0, 0, 0, 255);
            this.a(var9, var3 + 2, var4 + 13, 12, 1, (255 - var7) / 4, 64, 0, 255);
            int var10 = 255 - var7;
            int var11 = var7;
            int var12 = 0;
            if (a.api()) {
               int var13 = s.ja(var7);
               if (var13 >= 0) {
                  var10 = var13 >> 16 & 0xFF;
                  var11 = var13 >> 8 & 0xFF;
                  var12 = var13 & 0xFF;
               }
            }

            this.a(var9, var3 + 2, var4 + 13, var14, 1, var10, var11, var12, 255);
            GlStateManager.uk();
            GlStateManager.uf();
            GlStateManager.Kz();
            GlStateManager.Kl();
            GlStateManager.Kq();
         }
      }
   }

   private void a(WorldRenderer var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      var1.a(7, DefaultVertexFormats.cfd);
      var1.H((double)(var2 + 0), (double)(var3 + 0), 0.0).s(var6, var7, var8, var9).Mj();
      var1.H((double)(var2 + 0), (double)(var3 + var5), 0.0).s(var6, var7, var8, var9).Mj();
      var1.H((double)(var2 + var4), (double)(var3 + var5), 0.0).s(var6, var7, var8, var9).Mj();
      var1.H((double)(var2 + var4), (double)(var3 + 0), 0.0).s(var6, var7, var8, var9).Mj();
      Tessellator.LU().qu();
   }

   private void Og() {
      this.a(Blocks.cRx, "anvil_intact");
      this.a(Blocks.cRx, 1, "anvil_slightly_damaged");
      this.a(Blocks.cRx, 2, "anvil_very_damaged");
      this.a(Blocks.cRQ, b.cYh.yP(), "black_carpet");
      this.a(Blocks.cRQ, b.cYd.yP(), "blue_carpet");
      this.a(Blocks.cRQ, b.cYe.yP(), "brown_carpet");
      this.a(Blocks.cRQ, b.cYb.yP(), "cyan_carpet");
      this.a(Blocks.cRQ, b.cXZ.yP(), "gray_carpet");
      this.a(Blocks.cRQ, b.cYf.yP(), "green_carpet");
      this.a(Blocks.cRQ, b.cXV.yP(), "light_blue_carpet");
      this.a(Blocks.cRQ, b.cXX.yP(), "lime_carpet");
      this.a(Blocks.cRQ, b.cXU.yP(), "magenta_carpet");
      this.a(Blocks.cRQ, b.cXT.yP(), "orange_carpet");
      this.a(Blocks.cRQ, b.cXY.yP(), "pink_carpet");
      this.a(Blocks.cRQ, b.cYc.yP(), "purple_carpet");
      this.a(Blocks.cRQ, b.cYg.yP(), "red_carpet");
      this.a(Blocks.cRQ, b.cYa.yP(), "silver_carpet");
      this.a(Blocks.cRQ, b.cXS.yP(), "white_carpet");
      this.a(Blocks.cRQ, b.cXW.yP(), "yellow_carpet");
      this.a(Blocks.cRr, BlockWall$EnumType.bgO.yP(), "mossy_cobblestone_wall");
      this.a(Blocks.cRr, BlockWall$EnumType.bgN.yP(), "cobblestone_wall");
      this.a(Blocks.cOv, BlockDirt$DirtType.aXd.yP(), "coarse_dirt");
      this.a(Blocks.cOv, BlockDirt$DirtType.aXc.yP(), "dirt");
      this.a(Blocks.cOv, BlockDirt$DirtType.aXe.yP(), "podzol");
      this.a(Blocks.cRX, BlockDoublePlant$EnumPlantType.aXI.yV(), "double_fern");
      this.a(Blocks.cRX, BlockDoublePlant$EnumPlantType.aXH.yV(), "double_grass");
      this.a(Blocks.cRX, BlockDoublePlant$EnumPlantType.aXK.yV(), "paeonia");
      this.a(Blocks.cRX, BlockDoublePlant$EnumPlantType.aXJ.yV(), "double_rose");
      this.a(Blocks.cRX, BlockDoublePlant$EnumPlantType.aXF.yV(), "sunflower");
      this.a(Blocks.cRX, BlockDoublePlant$EnumPlantType.aXG.yV(), "syringa");
      this.a(Blocks.cOL, BlockPlanks$EnumType.bbj.yP(), "birch_leaves");
      this.a(Blocks.cOL, BlockPlanks$EnumType.bbk.yP(), "jungle_leaves");
      this.a(Blocks.cOL, BlockPlanks$EnumType.bbh.yP(), "oak_leaves");
      this.a(Blocks.cOL, BlockPlanks$EnumType.bbi.yP(), "spruce_leaves");
      this.a(Blocks.cOM, BlockPlanks$EnumType.bbl.yP() - 4, "acacia_leaves");
      this.a(Blocks.cOM, BlockPlanks$EnumType.bbm.yP() - 4, "dark_oak_leaves");
      this.a(Blocks.cOJ, BlockPlanks$EnumType.bbj.yP(), "birch_log");
      this.a(Blocks.cOJ, BlockPlanks$EnumType.bbk.yP(), "jungle_log");
      this.a(Blocks.cOJ, BlockPlanks$EnumType.bbh.yP(), "oak_log");
      this.a(Blocks.cOJ, BlockPlanks$EnumType.bbi.yP(), "spruce_log");
      this.a(Blocks.cOK, BlockPlanks$EnumType.bbl.yP() - 4, "acacia_log");
      this.a(Blocks.cOK, BlockPlanks$EnumType.bbm.yP() - 4, "dark_oak_log");
      this.a(Blocks.cQw, BlockSilverfish$EnumType.bea.yP(), "chiseled_brick_monster_egg");
      this.a(Blocks.cQw, BlockSilverfish$EnumType.bdW.yP(), "cobblestone_monster_egg");
      this.a(Blocks.cQw, BlockSilverfish$EnumType.bdZ.yP(), "cracked_brick_monster_egg");
      this.a(Blocks.cQw, BlockSilverfish$EnumType.bdY.yP(), "mossy_brick_monster_egg");
      this.a(Blocks.cQw, BlockSilverfish$EnumType.bdV.yP(), "stone_monster_egg");
      this.a(Blocks.cQw, BlockSilverfish$EnumType.bdX.yP(), "stone_brick_monster_egg");
      this.a(Blocks.cOx, BlockPlanks$EnumType.bbl.yP(), "acacia_planks");
      this.a(Blocks.cOx, BlockPlanks$EnumType.bbj.yP(), "birch_planks");
      this.a(Blocks.cOx, BlockPlanks$EnumType.bbm.yP(), "dark_oak_planks");
      this.a(Blocks.cOx, BlockPlanks$EnumType.bbk.yP(), "jungle_planks");
      this.a(Blocks.cOx, BlockPlanks$EnumType.bbh.yP(), "oak_planks");
      this.a(Blocks.cOx, BlockPlanks$EnumType.bbi.yP(), "spruce_planks");
      this.a(Blocks.cSa, BlockPrismarine$EnumType.bbO.yP(), "prismarine_bricks");
      this.a(Blocks.cSa, BlockPrismarine$EnumType.bbP.yP(), "dark_prismarine");
      this.a(Blocks.cSa, BlockPrismarine$EnumType.bbN.yP(), "prismarine");
      this.a(Blocks.cRI, BlockQuartz$EnumType.bcd.yP(), "chiseled_quartz_block");
      this.a(Blocks.cRI, BlockQuartz$EnumType.bcc.yP(), "quartz_block");
      this.a(Blocks.cRI, BlockQuartz$EnumType.bce.yP(), "quartz_column");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYB.yV(), "allium");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYA.yV(), "blue_orchid");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYC.yV(), "houstonia");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYE.yV(), "orange_tulip");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYH.yV(), "oxeye_daisy");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYG.yV(), "pink_tulip");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYz.yV(), "poppy");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYD.yV(), "red_tulip");
      this.a(Blocks.cPg, BlockFlower$EnumFlowerType.aYF.yV(), "white_tulip");
      this.a(Blocks.cOE, BlockSand$EnumType.bdB.yP(), "red_sand");
      this.a(Blocks.cOE, BlockSand$EnumType.bdA.yP(), "sand");
      this.a(Blocks.cOS, BlockSandStone$EnumType.bdK.yP(), "chiseled_sandstone");
      this.a(Blocks.cOS, BlockSandStone$EnumType.bdJ.yP(), "sandstone");
      this.a(Blocks.cOS, BlockSandStone$EnumType.bdL.yP(), "smooth_sandstone");
      this.a(Blocks.cSe, BlockRedSandstone$EnumType.bcQ.yP(), "chiseled_red_sandstone");
      this.a(Blocks.cSe, BlockRedSandstone$EnumType.bcP.yP(), "red_sandstone");
      this.a(Blocks.cSe, BlockRedSandstone$EnumType.bcR.yP(), "smooth_red_sandstone");
      this.a(Blocks.cOy, BlockPlanks$EnumType.bbl.yP(), "acacia_sapling");
      this.a(Blocks.cOy, BlockPlanks$EnumType.bbj.yP(), "birch_sapling");
      this.a(Blocks.cOy, BlockPlanks$EnumType.bbm.yP(), "dark_oak_sapling");
      this.a(Blocks.cOy, BlockPlanks$EnumType.bbk.yP(), "jungle_sapling");
      this.a(Blocks.cOy, BlockPlanks$EnumType.bbh.yP(), "oak_sapling");
      this.a(Blocks.cOy, BlockPlanks$EnumType.bbi.yP(), "spruce_sapling");
      this.a(Blocks.cONN, 0, "sponge");
      this.a(Blocks.cONN, 1, "sponge_wet");
      this.a(Blocks.cRY, b.cYh.yP(), "black_stained_glass");
      this.a(Blocks.cRY, b.cYd.yP(), "blue_stained_glass");
      this.a(Blocks.cRY, b.cYe.yP(), "brown_stained_glass");
      this.a(Blocks.cRY, b.cYb.yP(), "cyan_stained_glass");
      this.a(Blocks.cRY, b.cXZ.yP(), "gray_stained_glass");
      this.a(Blocks.cRY, b.cYf.yP(), "green_stained_glass");
      this.a(Blocks.cRY, b.cXV.yP(), "light_blue_stained_glass");
      this.a(Blocks.cRY, b.cXX.yP(), "lime_stained_glass");
      this.a(Blocks.cRY, b.cXU.yP(), "magenta_stained_glass");
      this.a(Blocks.cRY, b.cXT.yP(), "orange_stained_glass");
      this.a(Blocks.cRY, b.cXY.yP(), "pink_stained_glass");
      this.a(Blocks.cRY, b.cYc.yP(), "purple_stained_glass");
      this.a(Blocks.cRY, b.cYg.yP(), "red_stained_glass");
      this.a(Blocks.cRY, b.cYa.yP(), "silver_stained_glass");
      this.a(Blocks.cRY, b.cXS.yP(), "white_stained_glass");
      this.a(Blocks.cRY, b.cXW.yP(), "yellow_stained_glass");
      this.a(Blocks.cRZ, b.cYh.yP(), "black_stained_glass_pane");
      this.a(Blocks.cRZ, b.cYd.yP(), "blue_stained_glass_pane");
      this.a(Blocks.cRZ, b.cYe.yP(), "brown_stained_glass_pane");
      this.a(Blocks.cRZ, b.cYb.yP(), "cyan_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXZ.yP(), "gray_stained_glass_pane");
      this.a(Blocks.cRZ, b.cYf.yP(), "green_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXV.yP(), "light_blue_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXX.yP(), "lime_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXU.yP(), "magenta_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXT.yP(), "orange_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXY.yP(), "pink_stained_glass_pane");
      this.a(Blocks.cRZ, b.cYc.yP(), "purple_stained_glass_pane");
      this.a(Blocks.cRZ, b.cYg.yP(), "red_stained_glass_pane");
      this.a(Blocks.cRZ, b.cYa.yP(), "silver_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXS.yP(), "white_stained_glass_pane");
      this.a(Blocks.cRZ, b.cXW.yP(), "yellow_stained_glass_pane");
      this.a(Blocks.cRM, b.cYh.yP(), "black_stained_hardened_clay");
      this.a(Blocks.cRM, b.cYd.yP(), "blue_stained_hardened_clay");
      this.a(Blocks.cRM, b.cYe.yP(), "brown_stained_hardened_clay");
      this.a(Blocks.cRM, b.cYb.yP(), "cyan_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXZ.yP(), "gray_stained_hardened_clay");
      this.a(Blocks.cRM, b.cYf.yP(), "green_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXV.yP(), "light_blue_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXX.yP(), "lime_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXU.yP(), "magenta_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXT.yP(), "orange_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXY.yP(), "pink_stained_hardened_clay");
      this.a(Blocks.cRM, b.cYc.yP(), "purple_stained_hardened_clay");
      this.a(Blocks.cRM, b.cYg.yP(), "red_stained_hardened_clay");
      this.a(Blocks.cRM, b.cYa.yP(), "silver_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXS.yP(), "white_stained_hardened_clay");
      this.a(Blocks.cRM, b.cXW.yP(), "yellow_stained_hardened_clay");
      this.a(Blocks.cOt, BlockStone$EnumType.bfa.yP(), "andesite");
      this.a(Blocks.cOt, BlockStone$EnumType.bfb.yP(), "andesite_smooth");
      this.a(Blocks.cOt, BlockStone$EnumType.beY.yP(), "diorite");
      this.a(Blocks.cOt, BlockStone$EnumType.beZ.yP(), "diorite_smooth");
      this.a(Blocks.cOt, BlockStone$EnumType.beW.yP(), "granite");
      this.a(Blocks.cOt, BlockStone$EnumType.beX.yP(), "granite_smooth");
      this.a(Blocks.cOt, BlockStone$EnumType.beV.yP(), "stone");
      this.a(Blocks.cQx, BlockStoneBrick$EnumType.bfp.yP(), "cracked_stonebrick");
      this.a(Blocks.cQx, BlockStoneBrick$EnumType.bfn.yP(), "stonebrick");
      this.a(Blocks.cQx, BlockStoneBrick$EnumType.bfq.yP(), "chiseled_stonebrick");
      this.a(Blocks.cQx, BlockStoneBrick$EnumType.bfo.yP(), "mossy_stonebrick");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfC.yP(), "brick_slab");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfB.yP(), "cobblestone_slab");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfA.yP(), "old_wood_slab");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfE.yP(), "nether_brick_slab");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfF.yP(), "quartz_slab");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfz.yP(), "sandstone_slab");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfD.yP(), "stone_brick_slab");
      this.a(Blocks.cPm, BlockStoneSlab$EnumType.bfy.yP(), "stone_slab");
      this.a(Blocks.cSh, BlockStoneSlabNew$EnumType.bfO.yP(), "red_sandstone_slab");
      this.a(Blocks.cOZ, BlockTallGrass$EnumType.bfW.yV(), "dead_bush");
      this.a(Blocks.cOZ, BlockTallGrass$EnumType.bfY.yV(), "fern");
      this.a(Blocks.cOZ, BlockTallGrass$EnumType.bfX.yV(), "tall_grass");
      this.a(Blocks.cRe, BlockPlanks$EnumType.bbl.yP(), "acacia_slab");
      this.a(Blocks.cRe, BlockPlanks$EnumType.bbj.yP(), "birch_slab");
      this.a(Blocks.cRe, BlockPlanks$EnumType.bbm.yP(), "dark_oak_slab");
      this.a(Blocks.cRe, BlockPlanks$EnumType.bbk.yP(), "jungle_slab");
      this.a(Blocks.cRe, BlockPlanks$EnumType.bbh.yP(), "oak_slab");
      this.a(Blocks.cRe, BlockPlanks$EnumType.bbi.yP(), "spruce_slab");
      this.a(Blocks.cPd, b.cYh.yP(), "black_wool");
      this.a(Blocks.cPd, b.cYd.yP(), "blue_wool");
      this.a(Blocks.cPd, b.cYe.yP(), "brown_wool");
      this.a(Blocks.cPd, b.cYb.yP(), "cyan_wool");
      this.a(Blocks.cPd, b.cXZ.yP(), "gray_wool");
      this.a(Blocks.cPd, b.cYf.yP(), "green_wool");
      this.a(Blocks.cPd, b.cXV.yP(), "light_blue_wool");
      this.a(Blocks.cPd, b.cXX.yP(), "lime_wool");
      this.a(Blocks.cPd, b.cXU.yP(), "magenta_wool");
      this.a(Blocks.cPd, b.cXT.yP(), "orange_wool");
      this.a(Blocks.cPd, b.cXY.yP(), "pink_wool");
      this.a(Blocks.cPd, b.cYc.yP(), "purple_wool");
      this.a(Blocks.cPd, b.cYg.yP(), "red_wool");
      this.a(Blocks.cPd, b.cYa.yP(), "silver_wool");
      this.a(Blocks.cPd, b.cXS.yP(), "white_wool");
      this.a(Blocks.cPd, b.cXW.yP(), "yellow_wool");
      this.a(Blocks.cRU, "acacia_stairs");
      this.a(Blocks.cRK, "activator_rail");
      this.a(Blocks.cRq, "beacon");
      this.a(Blocks.cOz, "bedrock");
      this.a(Blocks.cRn, "birch_stairs");
      this.a(Blocks.cPp, "bookshelf");
      this.a(Blocks.cPn, "brick_block");
      this.a(Blocks.cPn, "brick_block");
      this.a(Blocks.cQM, "brick_stairs");
      this.a(Blocks.cPh, "brown_mushroom");
      this.a(Blocks.cQc, "cactus");
      this.a(Blocks.cQd, "clay");
      this.a(Blocks.cRS, "coal_block");
      this.a(Blocks.cOI, "coal_ore");
      this.a(Blocks.cOw, "cobblestone");
      this.a(Blocks.cPA, "crafting_table");
      this.a(Blocks.cRV, "dark_oak_stairs");
      this.a(Blocks.cRD, "daylight_detector");
      this.a(Blocks.cPa, "dead_bush");
      this.a(Blocks.cOW, "detector_rail");
      this.a(Blocks.cPz, "diamond_block");
      this.a(Blocks.cPy, "diamond_ore");
      this.a(Blocks.cOR, "dispenser");
      this.a(Blocks.cRL, "dropper");
      this.a(Blocks.cRl, "emerald_block");
      this.a(Blocks.cRh, "emerald_ore");
      this.a(Blocks.cQU, "enchanting_table");
      this.a(Blocks.cQY, "end_portal_frame");
      this.a(Blocks.cQZ, "end_stone");
      this.a(Blocks.cQg, "oak_fence");
      this.a(Blocks.cQh, "spruce_fence");
      this.a(Blocks.cQi, "birch_fence");
      this.a(Blocks.cQj, "jungle_fence");
      this.a(Blocks.cQk, "dark_oak_fence");
      this.a(Blocks.cQl, "acacia_fence");
      this.a(Blocks.cQG, "oak_fence_gate");
      this.a(Blocks.cQH, "spruce_fence_gate");
      this.a(Blocks.cQI, "birch_fence_gate");
      this.a(Blocks.cQJ, "jungle_fence_gate");
      this.a(Blocks.cQK, "dark_oak_fence_gate");
      this.a(Blocks.cQL, "acacia_fence_gate");
      this.a(Blocks.cPD, "furnace");
      this.a(Blocks.cOO, "glass");
      this.a(Blocks.cQB, "glass_pane");
      this.a(Blocks.cQp, "glowstone");
      this.a(Blocks.cOV, "golden_rail");
      this.a(Blocks.cPj, "gold_block");
      this.a(Blocks.cOG, "gold_ore");
      this.a(Blocks.cOu, "grass");
      this.a(Blocks.cOF, "gravel");
      this.a(Blocks.cRR, "hardened_clay");
      this.a(Blocks.cRP, "hay_block");
      this.a(Blocks.cRA, "heavy_weighted_pressure_plate");
      this.a(Blocks.cRH, "hopper");
      this.a(Blocks.cQa, "ice");
      this.a(Blocks.cQA, "iron_bars");
      this.a(Blocks.cPk, "iron_block");
      this.a(Blocks.cOH, "iron_ore");
      this.a(Blocks.cRO, "iron_trapdoor");
      this.a(Blocks.cQf, "jukebox");
      this.a(Blocks.cRo, "jungle_stairs");
      this.a(Blocks.cPM, "ladder");
      this.a(Blocks.cOQ, "lapis_block");
      this.a(Blocks.cOP, "lapis_ore");
      this.a(Blocks.cPQ, "lever");
      this.a(Blocks.cRz, "light_weighted_pressure_plate");
      this.a(Blocks.cQr, "lit_pumpkin");
      this.a(Blocks.cQC, "melon_block");
      this.a(Blocks.cPq, "mossy_cobblestone");
      this.a(Blocks.cQO, "mycelium");
      this.a(Blocks.cQn, "netherrack");
      this.a(Blocks.cQQ, "nether_brick");
      this.a(Blocks.cQR, "nether_brick_fence");
      this.a(Blocks.cQS, "nether_brick_stairs");
      this.a(Blocks.cOT, "noteblock");
      this.a(Blocks.cPv, "oak_stairs");
      this.a(Blocks.cPr, "obsidian");
      this.a(Blocks.cRT, "packed_ice");
      this.a(Blocks.cPb, "piston");
      this.a(Blocks.cQm, "pumpkin");
      this.a(Blocks.cRG, "quartz_ore");
      this.a(Blocks.cRJ, "quartz_stairs");
      this.a(Blocks.cPN, "rail");
      this.a(Blocks.cRF, "redstone_block");
      this.a(Blocks.cRb, "redstone_lamp");
      this.a(Blocks.cPU, "redstone_ore");
      this.a(Blocks.cPX, "redstone_torch");
      this.a(Blocks.cPi, "red_mushroom");
      this.a(Blocks.cRg, "sandstone_stairs");
      this.a(Blocks.cSf, "red_sandstone_stairs");
      this.a(Blocks.cSb, "sea_lantern");
      this.a(Blocks.cRW, "slime");
      this.a(Blocks.cQb, "snow");
      this.a(Blocks.cPZ, "snow_layer");
      this.a(Blocks.cQo, "soul_sand");
      this.a(Blocks.cRm, "spruce_stairs");
      this.a(Blocks.cOX, "sticky_piston");
      this.a(Blocks.cQN, "stone_brick_stairs");
      this.a(Blocks.cPY, "stone_button");
      this.a(Blocks.cPR, "stone_pressure_plate");
      this.a(Blocks.cPO, "stone_stairs");
      this.a(Blocks.cPo, "tnt");
      this.a(Blocks.cPs, "torch");
      this.a(Blocks.cQv, "trapdoor");
      this.a(Blocks.cRj, "tripwire_hook");
      this.a(Blocks.cQF, "vine");
      this.a(Blocks.cQP, "waterlily");
      this.a(Blocks.cOY, "web");
      this.a(Blocks.cRv, "wooden_button");
      this.a(Blocks.cPT, "wooden_pressure_plate");
      this.a(Blocks.cPf, BlockFlower$EnumFlowerType.aYy.yV(), "dandelion");
      this.a(Blocks.cPw, "chest");
      this.a(Blocks.cRy, "trapped_chest");
      this.a(Blocks.cRi, "ender_chest");
      this.a(Items.cSu, "iron_shovel");
      this.a(Items.cSv, "iron_pickaxe");
      this.a(Items.cSw, "iron_axe");
      this.a(Items.cSx, "flint_and_steel");
      this.a(Items.cSy, "apple");
      this.a(Items.cSz, 0, "bow");
      this.a(Items.cSz, 1, "bow_pulling_0");
      this.a(Items.cSz, 2, "bow_pulling_1");
      this.a(Items.cSz, 3, "bow_pulling_2");
      this.a(Items.cSA, "arrow");
      this.a(Items.cSB, 0, "coal");
      this.a(Items.cSB, 1, "charcoal");
      this.a(Items.cSC, "diamond");
      this.a(Items.cSD, "iron_ingot");
      this.a(Items.cSE, "gold_ingot");
      this.a(Items.cSF, "iron_sword");
      this.a(Items.cSG, "wooden_sword");
      this.a(Items.cSH, "wooden_shovel");
      this.a(Items.cSI, "wooden_pickaxe");
      this.a(Items.cSJ, "wooden_axe");
      this.a(Items.cSK, "stone_sword");
      this.a(Items.cSL, "stone_shovel");
      this.a(Items.cSM, "stone_pickaxe");
      this.a(Items.cSN, "stone_axe");
      this.a(Items.cSO, "diamond_sword");
      this.a(Items.cSP, "diamond_shovel");
      this.a(Items.cSQ, "diamond_pickaxe");
      this.a(Items.cSR, "diamond_axe");
      this.a(Items.cSS, "stick");
      this.a(Items.cST, "bowl");
      this.a(Items.cSU, "mushroom_stew");
      this.a(Items.cSV, "golden_sword");
      this.a(Items.cSW, "golden_shovel");
      this.a(Items.cSX, "golden_pickaxe");
      this.a(Items.cSY, "golden_axe");
      this.a(Items.cSZ, "string");
      this.a(Items.cTa, "feather");
      this.a(Items.cTb, "gunpowder");
      this.a(Items.cTc, "wooden_hoe");
      this.a(Items.cTd, "stone_hoe");
      this.a(Items.cTe, "iron_hoe");
      this.a(Items.cTf, "diamond_hoe");
      this.a(Items.cTg, "golden_hoe");
      this.a(Items.cTh, "wheat_seeds");
      this.a(Items.cTi, "wheat");
      this.a(Items.cTj, "bread");
      this.a(Items.cTk, "leather_helmet");
      this.a(Items.cTl, "leather_chestplate");
      this.a(Items.cTm, "leather_leggings");
      this.a(Items.cTn, "leather_boots");
      this.a(Items.cTo, "chainmail_helmet");
      this.a(Items.cTp, "chainmail_chestplate");
      this.a(Items.cTq, "chainmail_leggings");
      this.a(Items.cTr, "chainmail_boots");
      this.a(Items.cTs, "iron_helmet");
      this.a(Items.cTt, "iron_chestplate");
      this.a(Items.cTu, "iron_leggings");
      this.a(Items.cTv, "iron_boots");
      this.a(Items.cTw, "diamond_helmet");
      this.a(Items.cTx, "diamond_chestplate");
      this.a(Items.cTy, "diamond_leggings");
      this.a(Items.cTz, "diamond_boots");
      this.a(Items.cTA, "golden_helmet");
      this.a(Items.cTB, "golden_chestplate");
      this.a(Items.cTC, "golden_leggings");
      this.a(Items.cTD, "golden_boots");
      this.a(Items.cTE, "flint");
      this.a(Items.cTF, "porkchop");
      this.a(Items.cTG, "cooked_porkchop");
      this.a(Items.cTH, "painting");
      this.a(Items.cTI, "golden_apple");
      this.a(Items.cTI, 1, "golden_apple");
      this.a(Items.cTJ, "sign");
      this.a(Items.cTK, "oak_door");
      this.a(Items.cTL, "spruce_door");
      this.a(Items.cTM, "birch_door");
      this.a(Items.cTN, "jungle_door");
      this.a(Items.cTO, "acacia_door");
      this.a(Items.cTP, "dark_oak_door");
      this.a(Items.cTQ, "bucket");
      this.a(Items.cTR, "water_bucket");
      this.a(Items.cTS, "lava_bucket");
      this.a(Items.cTT, "minecart");
      this.a(Items.cTU, "saddle");
      this.a(Items.cTV, "iron_door");
      this.a(Items.cTW, "redstone");
      this.a(Items.cTX, "snowball");
      this.a(Items.cTY, "boat");
      this.a(Items.cTZ, "leather");
      this.a(Items.cUa, "milk_bucket");
      this.a(Items.cUb, "brick");
      this.a(Items.cUc, "clay_ball");
      this.a(Items.cUd, "reeds");
      this.a(Items.cUe, "paper");
      this.a(Items.cUf, "book");
      this.a(Items.cUg, "slime_ball");
      this.a(Items.cUh, "chest_minecart");
      this.a(Items.cUi, "furnace_minecart");
      this.a(Items.cUj, "egg");
      this.a(Items.cUk, "compass");
      this.a(Items.cUl, "fishing_rod");
      this.a(Items.cUl, 1, "fishing_rod_cast");
      this.a(Items.cUm, "clock");
      this.a(Items.cUn, "glowstone_dust");
      this.a(Items.cUo, bd.cZu.yP(), "cod");
      this.a(Items.cUo, bd.cZv.yP(), "salmon");
      this.a(Items.cUo, bd.cZw.yP(), "clownfish");
      this.a(Items.cUo, bd.cZx.yP(), "pufferfish");
      this.a(Items.cUp, bd.cZu.yP(), "cooked_cod");
      this.a(Items.cUp, bd.cZv.yP(), "cooked_salmon");
      this.a(Items.cUq, b.cYh.aea(), "dye_black");
      this.a(Items.cUq, b.cYg.aea(), "dye_red");
      this.a(Items.cUq, b.cYf.aea(), "dye_green");
      this.a(Items.cUq, b.cYe.aea(), "dye_brown");
      this.a(Items.cUq, b.cYd.aea(), "dye_blue");
      this.a(Items.cUq, b.cYc.aea(), "dye_purple");
      this.a(Items.cUq, b.cYb.aea(), "dye_cyan");
      this.a(Items.cUq, b.cYa.aea(), "dye_silver");
      this.a(Items.cUq, b.cXZ.aea(), "dye_gray");
      this.a(Items.cUq, b.cXY.aea(), "dye_pink");
      this.a(Items.cUq, b.cXX.aea(), "dye_lime");
      this.a(Items.cUq, b.cXW.aea(), "dye_yellow");
      this.a(Items.cUq, b.cXV.aea(), "dye_light_blue");
      this.a(Items.cUq, b.cXU.aea(), "dye_magenta");
      this.a(Items.cUq, b.cXT.aea(), "dye_orange");
      this.a(Items.cUq, b.cXS.aea(), "dye_white");
      this.a(Items.cUr, "bone");
      this.a(Items.cUs, "sugar");
      this.a(Items.cUt, "cake");
      this.a(Items.cUu, "bed");
      this.a(Items.cUv, "repeater");
      this.a(Items.cUw, "cookie");
      this.a(Items.cUy, "shears");
      this.a(Items.cUz, "melon");
      this.a(Items.cUA, "pumpkin_seeds");
      this.a(Items.cUB, "melon_seeds");
      this.a(Items.cUC, "beef");
      this.a(Items.cUD, "cooked_beef");
      this.a(Items.cUE, "chicken");
      this.a(Items.cUF, "cooked_chicken");
      this.a(Items.cUI, "rabbit");
      this.a(Items.cUJ, "cooked_rabbit");
      this.a(Items.cUG, "mutton");
      this.a(Items.cUH, "cooked_mutton");
      this.a(Items.cUL, "rabbit_foot");
      this.a(Items.cUM, "rabbit_hide");
      this.a(Items.cUK, "rabbit_stew");
      this.a(Items.cUN, "rotten_flesh");
      this.a(Items.cUO, "ender_pearl");
      this.a(Items.cUP, "blaze_rod");
      this.a(Items.cUQ, "ghast_tear");
      this.a(Items.cUR, "gold_nugget");
      this.a(Items.cUS, "nether_wart");
      this.bYH.a(Items.cUT, new RenderItem$5(this));
      this.a(Items.cUU, "glass_bottle");
      this.a(Items.cUV, "spider_eye");
      this.a(Items.cUW, "fermented_spider_eye");
      this.a(Items.cUX, "blaze_powder");
      this.a(Items.cUY, "magma_cream");
      this.a(Items.cUZ, "brewing_stand");
      this.a(Items.cVa, "cauldron");
      this.a(Items.cVb, "ender_eye");
      this.a(Items.cVc, "speckled_melon");
      this.bYH.a(Items.cVd, new RenderItem$6(this));
      this.a(Items.cVe, "experience_bottle");
      this.a(Items.cVf, "fire_charge");
      this.a(Items.cVg, "writable_book");
      this.a(Items.cVi, "emerald");
      this.a(Items.cVj, "item_frame");
      this.a(Items.cVk, "flower_pot");
      this.a(Items.cVl, "carrot");
      this.a(Items.cVm, "potato");
      this.a(Items.cVn, "baked_potato");
      this.a(Items.cVo, "poisonous_potato");
      this.a(Items.cVp, "map");
      this.a(Items.cVq, "golden_carrot");
      this.a(Items.cVr, 0, "skull_skeleton");
      this.a(Items.cVr, 1, "skull_wither");
      this.a(Items.cVr, 2, "skull_zombie");
      this.a(Items.cVr, 3, "skull_char");
      this.a(Items.cVr, 4, "skull_creeper");
      this.a(Items.cVs, "carrot_on_a_stick");
      this.a(Items.cVt, "nether_star");
      this.a(Items.cVu, "pumpkin_pie");
      this.a(Items.cVw, "firework_charge");
      this.a(Items.cVy, "comparator");
      this.a(Items.cVz, "netherbrick");
      this.a(Items.cVA, "quartz");
      this.a(Items.cVB, "tnt_minecart");
      this.a(Items.cVC, "hopper_minecart");
      this.a(Items.cVD, "armor_stand");
      this.a(Items.cVE, "iron_horse_armor");
      this.a(Items.cVF, "golden_horse_armor");
      this.a(Items.cVG, "diamond_horse_armor");
      this.a(Items.cVH, "lead");
      this.a(Items.cVI, "name_tag");
      this.bYH.a(Items.cVY, new RenderItem$7(this));
      this.a(Items.cVK, "record_13");
      this.a(Items.cVL, "record_cat");
      this.a(Items.cVM, "record_blocks");
      this.a(Items.cVN, "record_chirp");
      this.a(Items.cVO, "record_far");
      this.a(Items.cVP, "record_mall");
      this.a(Items.cVQ, "record_mellohi");
      this.a(Items.cVR, "record_stal");
      this.a(Items.cVS, "record_strad");
      this.a(Items.cVT, "record_ward");
      this.a(Items.cVU, "record_11");
      this.a(Items.cVV, "record_wait");
      this.a(Items.cVW, "prismarine_shard");
      this.a(Items.cVX, "prismarine_crystals");
      this.bYH.a(Items.cVx, new RenderItem$8(this));
      this.bYH.a(Items.cUx, new RenderItem$9(this));
      this.a(Blocks.cRp, "command_block");
      this.a(Items.cVv, "fireworks");
      this.a(Items.cVJ, "command_block_minecart");
      this.a(Blocks.cRN, "barrier");
      this.a(Blocks.cPu, "mob_spawner");
      this.a(Items.cVh, "written_book");
      this.a(Blocks.cQy, BlockHugeMushroom$EnumType.aZK.yP(), "brown_mushroom_block");
      this.a(Blocks.cQz, BlockHugeMushroom$EnumType.aZK.yP(), "red_mushroom_block");
      this.a(Blocks.cRa, "dragon_egg");
      if (g.etM.aEm()) {
         g.g(g.etM, this.bYH);
      }
   }

   @Override
   public void a(IResourceManager var1) {
      this.bYH.KW();
   }

   public static void b(WorldRenderer var0, BakedQuad var1, int var2) {
      float var3 = (float)(var2 & 0xFF);
      float var4 = (float)(var2 >>> 8 & 0xFF);
      float var5 = (float)(var2 >>> 16 & 0xFF);
      float var6 = (float)(var2 >>> 24 & 0xFF);
      int[] var7 = var1.MB();
      int var8 = var7.length / 4;

      for (int var9 = 0; var9 < 4; var9++) {
         int var10 = var7[3 + var8 * var9];
         float var11 = (float)(var10 & 0xFF);
         float var12 = (float)(var10 >>> 8 & 0xFF);
         float var13 = (float)(var10 >>> 16 & 0xFF);
         float var14 = (float)(var10 >>> 24 & 0xFF);
         int var15 = Math.min(255, (int)(var3 * var11 / 255.0F));
         int var16 = Math.min(255, (int)(var4 * var12 / 255.0F));
         int var17 = Math.min(255, (int)(var5 * var13 / 255.0F));
         int var18 = Math.min(255, (int)(var6 * var14 / 255.0F));
         var0.b(var0.dl(4 - var9), var15, var16, var17, var18);
      }
   }
}
