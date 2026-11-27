package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class ListedRenderChunk extends RenderChunk {
   private final int bWK = GLAllocation.cC(av.values().length);

   public ListedRenderChunk(World var1, RenderGlobal var2, b var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public int a(av var1, CompiledChunk var2) {
      return !var2.f(var1) ? this.bWK + var1.ordinal() : -1;
   }

   @Override
   public void Me() {
      super.Me();
      GLAllocation.P(this.bWK, av.values().length);
   }
}
