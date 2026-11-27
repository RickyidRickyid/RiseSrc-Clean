package net.minecraft.client.util;

import com.google.common.collect.Lists;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

public class c {
   String crb = null;
   private final List<String> crc = Lists.newArrayList();

   c() {
   }

   void dO(String var1) {
      this.crc.add(0, var1);
   }

   public String SD() {
      return StringUtils.join(this.crc, "->");
   }

   @Override
   public String toString() {
      return this.crb != null
         ? (!this.crc.isEmpty() ? this.crb + " " + this.SD() : this.crb)
         : (!this.crc.isEmpty() ? "(Unknown file) " + this.SD() : "(Unknown file)");
   }
}
