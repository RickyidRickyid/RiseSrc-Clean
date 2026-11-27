package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.b;
import net.minecraft.world.World;

public interface IRenderChunkFactory {
   RenderChunk a(World var1, RenderGlobal var2, b var3, int var4);
}
