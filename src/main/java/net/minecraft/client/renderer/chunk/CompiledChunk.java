package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import java.util.BitSet;
import java.util.List;
import net.minecraft.client.renderer.WorldRenderer$State;
import net.minecraft.tileentity.d;
import net.minecraft.util.ao;
import net.minecraft.util.av;

public class CompiledChunk {
   public static final CompiledChunk bWC = new CompiledChunk$1();
   private final boolean[] bWD = new boolean[RenderChunk.bWY.length];
   private final boolean[] bWE = new boolean[RenderChunk.bWY.length];
   private boolean bWF = true;
   private final List<d> bWG = Lists.newArrayList();
   private SetVisibility bWH = new SetVisibility();
   private WorldRenderer$State bWI;
   private final BitSet[] bWJ = new BitSet[RenderChunk.bWY.length];

   public boolean isEmpty() {
      return this.bWF;
   }

   protected void e(av var1) {
      this.bWF = false;
      this.bWD[var1.ordinal()] = true;
   }

   public boolean f(av var1) {
      return !this.bWD[var1.ordinal()];
   }

   public void g(av var1) {
      this.bWE[var1.ordinal()] = true;
   }

   public boolean h(av var1) {
      return this.bWE[var1.ordinal()];
   }

   public List<d> ND() {
      return this.bWG;
   }

   public void a(d var1) {
      this.bWG.add(var1);
   }

   public boolean b(ao var1, ao var2) {
      return this.bWH.b(var1, var2);
   }

   public void a(SetVisibility var1) {
      this.bWH = var1;
   }

   public WorldRenderer$State NE() {
      return this.bWI;
   }

   public void b(WorldRenderer$State var1) {
      this.bWI = var1;
   }

   public BitSet i(av var1) {
      return this.bWJ[var1.ordinal()];
   }

   public void a(av var1, BitSet var2) {
      this.bWJ[var1.ordinal()] = var2;
   }
}
