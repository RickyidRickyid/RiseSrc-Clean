package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.ComparisonChain;
import java.util.Comparator;
import net.minecraft.client.network.o;

class c implements Comparator<o> {
   public int a(o var1, o var2) {
      return ComparisonChain.start().compare(var1.IQ().getId(), var2.IQ().getId()).result();
   }
}
