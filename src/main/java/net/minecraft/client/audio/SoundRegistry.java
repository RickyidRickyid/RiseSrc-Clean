package net.minecraft.client.audio;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ck;

public class SoundRegistry extends ck<ResourceLocation, SoundEventAccessorComposite> {
   private Map<ResourceLocation, SoundEventAccessorComposite> bnn;

   @Override
   protected Map<ResourceLocation, SoundEventAccessorComposite> DJ() {
      this.bnn = Maps.newHashMap();
      return this.bnn;
   }

   public void a(SoundEventAccessorComposite var1) {
      this.b(var1.Dj(), var1);
   }

   public void DK() {
      this.bnn.clear();
   }
}
