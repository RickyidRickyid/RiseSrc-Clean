package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.tileentity.TileEntityMobSpawnerRenderer;
import net.minecraft.entity.ai.bi;
import net.minecraft.init.Blocks;

public class RenderMinecartMobSpawner extends RenderMinecart<bi> {
   public RenderMinecartMobSpawner(RenderManager var1) {
      super(var1);
   }

   protected void a(bi var1, float var2, IBlockState var3) {
      super.a(var1, var2, var3);
      if (var3.dg() == Blocks.cPu) {
         TileEntityMobSpawnerRenderer.a(var1.XU(), var1.gW, var1.gX, var1.gY, var2);
      }
   }
}
