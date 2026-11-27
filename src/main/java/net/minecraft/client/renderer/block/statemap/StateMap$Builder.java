package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.properties.IProperty;

public class StateMap$Builder {
   private IProperty<?> bVH;
   private String bVI;
   private final List<IProperty<?>> bVK = Lists.newArrayList();

   public StateMap$Builder d(IProperty<?> var1) {
      this.bVH = var1;
      return this;
   }

   public StateMap$Builder dq(String var1) {
      this.bVI = var1;
      return this;
   }

   public StateMap$Builder a(IProperty<?>... var1) {
      Collections.addAll(this.bVK, var1);
      return this;
   }

   public StateMap No() {
      return new StateMap(this.bVH, this.bVI, this.bVK);
   }
}
