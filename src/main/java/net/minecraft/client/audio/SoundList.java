package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import java.util.List;

public class SoundList {
   private final List<SoundList$SoundEntry> bmN = Lists.newArrayList();
   private boolean bmO;
   private SoundCategory bmy;

   public List<SoundList$SoundEntry> Dp() {
      return this.bmN;
   }

   public boolean Dq() {
      return this.bmO;
   }

   public void T(boolean var1) {
      this.bmO = var1;
   }

   public SoundCategory Dk() {
      return this.bmy;
   }

   public void a(SoundCategory var1) {
      this.bmy = var1;
   }
}
