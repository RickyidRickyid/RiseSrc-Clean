package net.minecraft.client.renderer.block.model;

import net.minecraft.client.renderer.GlStateManager;

public class ItemCameraTransforms {
   public static final ItemCameraTransforms bUt = new ItemCameraTransforms();
   public static float bUu = 0.0F;
   public static float bUv = 0.0F;
   public static float bUw = 0.0F;
   public static float bUx = 0.0F;
   public static float bUy = 0.0F;
   public static float bUz = 0.0F;
   public static float bUA = 0.0F;
   public static float bUB = 0.0F;
   public static float bUC = 0.0F;
   public final ItemTransformVec3f bUD;
   public final ItemTransformVec3f bUE;
   public final ItemTransformVec3f bUF;
   public final ItemTransformVec3f bUG;
   public final ItemTransformVec3f bUH;
   public final ItemTransformVec3f bUI;

   ItemCameraTransforms() {
      this(ItemTransformVec3f.bVe, ItemTransformVec3f.bVe, ItemTransformVec3f.bVe, ItemTransformVec3f.bVe, ItemTransformVec3f.bVe, ItemTransformVec3f.bVe);
   }

   public ItemCameraTransforms(ItemCameraTransforms var1) {
      this.bUD = var1.bUD;
      this.bUE = var1.bUE;
      this.bUF = var1.bUF;
      this.bUG = var1.bUG;
      this.bUH = var1.bUH;
      this.bUI = var1.bUI;
   }

   public ItemCameraTransforms(
      ItemTransformVec3f var1, ItemTransformVec3f var2, ItemTransformVec3f var3, ItemTransformVec3f var4, ItemTransformVec3f var5, ItemTransformVec3f var6
   ) {
      this.bUD = var1;
      this.bUE = var2;
      this.bUF = var3;
      this.bUG = var4;
      this.bUH = var5;
      this.bUI = var6;
   }

   public void a(ItemCameraTransforms$TransformType var1) {
      ItemTransformVec3f var2 = this.b(var1);
      if (var2 != ItemTransformVec3f.bVe) {
         GlStateManager.j(var2.bVg.x + bUu, var2.bVg.y + bUv, var2.bVg.z + bUw);
         GlStateManager.d(var2.bVf.y + bUy, 0.0F, 1.0F, 0.0F);
         GlStateManager.d(var2.bVf.x + bUx, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(var2.bVf.z + bUz, 0.0F, 0.0F, 1.0F);
         GlStateManager.i(var2.bVh.x + bUA, var2.bVh.y + bUB, var2.bVh.z + bUC);
      }
   }

   public ItemTransformVec3f b(ItemCameraTransforms$TransformType var1) {
      switch (var1) {
         case bUK:
            return this.bUD;
         case bUL:
            return this.bUE;
         case bUM:
            return this.bUF;
         case bUN:
            return this.bUG;
         case bUO:
            return this.bUH;
         case bUP:
            return this.bUI;
         default:
            return ItemTransformVec3f.bVe;
      }
   }

   public boolean c(ItemCameraTransforms$TransformType var1) {
      return !this.b(var1).equals(ItemTransformVec3f.bVe);
   }
}
