package hackclient.rise;

import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;

public class DragValue extends Value<Vector2d> implements aeh {
   public Vector2d atb = new Vector2d(100.0, 100.0);
   public Vector2d aws = new Vector2d(100.0, 100.0);
   public Vector2d aKs = new Vector2d(100.0, 100.0);
   public Vector2d aVi = new Vector2d(-1.0, -1.0);
   public afq aVj = new afq(afr.aJz, 600L);
   public afq aVk = new afq(afr.aJQ, 300L);
   public ScaledResolution aVl = new ScaledResolution(aHu);
   public boolean fX = true;
   public boolean aVm;

   public DragValue(String var1, gj var2, Vector2d var3) {
      super(var1, var2, var3);
   }

   public DragValue(String var1, gj var2, Vector2d var3, boolean var4) {
      super(var1, var2, var3);
      this.fX = var4;
   }

   public DragValue(String var1, gj var2, Vector2d var3, boolean var4, boolean var5) {
      super(var1, var2, var3);
      this.fX = var4 && !var5;
      this.aVm = var5;
   }

   public DragValue(String var1, aks<?> var2, Vector2d var3) {
      super(var1, var2, var3);
   }

   public DragValue(String var1, gj var2, Vector2d var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
   }

   public DragValue(String var1, aks<?> var2, Vector2d var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public List<Value<?>> xl() {
      return null;
   }

   public void o(Vector2d var1) {
      this.aKs = var1;
      if (this.aVi.x == -1.0 && this.aVi.y == -1.0) {
         this.aVi = this.aKs;
      }

      ScaledResolution var2 = aHu.ka;
      if (this.atb.x > (double)((float)var2.getScaledWidth() / 2.0F)) {
         this.aws.x = this.aws.x + (this.aVi.x - this.aKs.x);
         this.atb = this.aws;
      }

      if (this.atb.y > (double)((float)var2.getScaledHeight() / 2.0F)) {
         this.aws.y = this.aws.y + (this.aVi.y - this.aKs.y);
         this.atb = this.aws;
      }

      this.aVi = var1;
      this.aVl = var2;
   }

   @Generated
   public void i(Vector2d var1) {
      this.atb = var1;
   }

   @Generated
   public void j(Vector2d var1) {
      this.aws = var1;
   }

   @Generated
   public void p(Vector2d var1) {
      this.aVi = var1;
   }

   @Generated
   public void d(afq var1) {
      this.aVj = var1;
   }

   @Generated
   public void e(afq var1) {
      this.aVk = var1;
   }

   @Generated
   public void d(ScaledResolution var1) {
      this.aVl = var1;
   }

   @Generated
   public void n(boolean var1) {
      this.fX = var1;
   }

   @Generated
   public void O(boolean var1) {
      this.aVm = var1;
   }
}
