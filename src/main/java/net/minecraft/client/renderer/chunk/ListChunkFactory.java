package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class ListChunkFactory implements IRenderChunkFactory {
   @Override
   public RenderChunk a(World var1, RenderGlobal var2, b var3, int var4) {
      return new ListedRenderChunk(var1, var2, var3, var4);
   }
}
