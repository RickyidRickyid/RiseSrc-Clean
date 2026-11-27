package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;

public class aw<T extends EntityLivingBase> extends ag {
   private final net.minecraft.entity.passive.y cCY;

   public aw(net.minecraft.entity.passive.y var1, Class<T> var2, boolean var3, Predicate<? super T> var4) {
      super(var1, var2, 10, var3, false, var4);
      this.cCY = var1;
   }

   @Override
   public boolean Xo() {
      return !this.cCY.abX() && super.Xo();
   }
}
