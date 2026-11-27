package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;

class x<T extends EntityLivingBase> extends net.minecraft.entity.ai.ag<T> {
   public x(net.minecraft.entity.j var1, Class<T> var2, int var3, boolean var4, boolean var5, Predicate<? super T> var6) {
      super(var1, var2, var3, var4, var5, var6);
      this.cCo = new y(this, var6, var1);
   }
}
