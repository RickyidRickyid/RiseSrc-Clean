package net.minecraft.client.renderer.block.model;

import org.lwjgl.util.vector.Vector3f;

public class ItemTransformVec3f {
   public static final ItemTransformVec3f bVe = new ItemTransformVec3f(new Vector3f(), new Vector3f(), new Vector3f(1.0F, 1.0F, 1.0F));
   public final Vector3f bVf;
   public final Vector3f bVg;
   public final Vector3f bVh;

   public ItemTransformVec3f(Vector3f var1, Vector3f var2, Vector3f var3) {
      this.bVf = new Vector3f(var1);
      this.bVg = new Vector3f(var2);
      this.bVh = new Vector3f(var3);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         ItemTransformVec3f var2 = (ItemTransformVec3f)var1;
         return this.bVf.equals(var2.bVf) && this.bVh.equals(var2.bVh) && this.bVg.equals(var2.bVg);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.bVf.hashCode();
      var1 = 31 * var1 + this.bVg.hashCode();
      return 31 * var1 + this.bVh.hashCode();
   }
}
