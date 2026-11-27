package net.minecraft.client.renderer.tileentity;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.tileentity.d;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.optifine.entity.model.g;

public abstract class TileEntitySpecialRenderer<T extends d> implements g {
   protected static final ResourceLocation[] ceQ = new ResourceLocation[]{
      new ResourceLocation("textures/blocks/destroy_stage_0.png"),
      new ResourceLocation("textures/blocks/destroy_stage_1.png"),
      new ResourceLocation("textures/blocks/destroy_stage_2.png"),
      new ResourceLocation("textures/blocks/destroy_stage_3.png"),
      new ResourceLocation("textures/blocks/destroy_stage_4.png"),
      new ResourceLocation("textures/blocks/destroy_stage_5.png"),
      new ResourceLocation("textures/blocks/destroy_stage_6.png"),
      new ResourceLocation("textures/blocks/destroy_stage_7.png"),
      new ResourceLocation("textures/blocks/destroy_stage_8.png"),
      new ResourceLocation("textures/blocks/destroy_stage_9.png")
   };
   protected TileEntityRendererDispatcher ceR;
   private Class ceS = null;
   private ResourceLocation bXN = null;

   public abstract void b(T var1, double var2, double var4, double var6, float var8, int var9);

   public abstract void a(T var1, double var2, double var4, double var6, float var8, int var9);

   protected void a(ResourceLocation var1) {
      TextureManager var2 = this.ceR.aLn;
      if (var2 != null) {
         var2.a(var1);
      }
   }

   protected World df() {
      return this.ceR.bes;
   }

   public void a(TileEntityRendererDispatcher var1) {
      this.ceR = var1;
   }

   public RiseFontRenderer Fm() {
      return this.ceR.Fm();
   }

   public boolean Pq() {
      return false;
   }

   public void a(T var1, double var2, double var4, double var6, float var8, int var9, WorldRenderer var10) {
   }

   @Override
   public Class Ob() {
      return this.ceS;
   }

   @Override
   public void f(Class var1) {
      this.ceS = var1;
   }

   @Override
   public ResourceLocation Oc() {
      return this.bXN;
   }

   @Override
   public void i(ResourceLocation var1) {
      this.bXN = var1;
   }
}
