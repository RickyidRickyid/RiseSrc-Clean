package net.minecraft.client.renderer.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.BlockPistonExtension;
import net.minecraft.block.BlockPistonExtension$EnumPistonType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.ae;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class TileEntityPistonRenderer extends TileEntitySpecialRenderer<ae> {
   private final BlockRendererDispatcher cer = d.BL().Cq();

   public void a(ae var1, double var2, double var4, double var6, float var8, int var9) {
      b var10 = var1.AN();
      IBlockState var11 = var1.arw();
      Block var12 = var11.dg();
      if (var12.xO() != Material.bhM && var1.bF(var8) < 1.0F) {
         Tessellator var13 = Tessellator.LU();
         WorldRenderer var14 = var13.LV();
         this.a(TextureMap.cdc);
         RenderHelper.LR();
         GlStateManager.R(770, 771);
         GlStateManager.uk();
         GlStateManager.Ku();
         if (d.BJ()) {
            GlStateManager.cP(7425);
         } else {
            GlStateManager.cP(7424);
         }

         var14.a(7, DefaultVertexFormats.ceT);
         var14.I(
            (double)((float)var2 - (float)var10.xf() + var1.bG(var8)),
            (double)((float)var4 - (float)var10.xg() + var1.bH(var8)),
            (double)((float)var6 - (float)var10.xj() + var1.bI(var8))
         );
         World var15 = this.df();
         if (var12 == Blocks.cPc && var1.bF(var8) < 0.5F) {
            var11 = var11.a(BlockPistonExtension.baY, true);
            this.cer.JL().a(var15, this.cer.b(var11, var15, var10), var11, var10, var14, true);
         } else if (var1.ary() && !var1.arx()) {
            BlockPistonExtension$EnumPistonType var16 = var12 == Blocks.cOX ? BlockPistonExtension$EnumPistonType.bbb : BlockPistonExtension$EnumPistonType.bba;
            IBlockState var17 = Blocks.cPc.yz().a(BlockPistonExtension.baX, var16).a(BlockPistonExtension.baW, var11.b(BlockPistonBase.baS));
            var17 = var17.a(BlockPistonExtension.baY, var1.bF(var8) >= 0.5F);
            this.cer.JL().a(var15, this.cer.b(var17, var15, var10), var17, var10, var14, true);
            var14.I((double)((float)var2 - (float)var10.xf()), (double)((float)var4 - (float)var10.xg()), (double)((float)var6 - (float)var10.xj()));
            var11.a(BlockPistonBase.baT, true);
            this.cer.JL().a(var15, this.cer.b(var11, var15, var10), var11, var10, var14, true);
         } else {
            this.cer.JL().a(var15, this.cer.b(var11, var15, var10), var11, var10, var14, false);
         }

         var14.I(0.0, 0.0, 0.0);
         var13.qu();
         RenderHelper.LS();
      }
   }

   public void b(ae var1, double var2, double var4, double var6, float var8, int var9) {
   }
}
