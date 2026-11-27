package net.minecraft.client.shader;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.renderer.OpenGlHelper;

public enum g {
   cqi("vertex", ".vsh", OpenGlHelper.bQd),
   cqj("fragment", ".fsh", OpenGlHelper.bQe);

   private final String cqk;
   private final String cql;
   private final int cqm;
   private final Map<String, f> cqn = Maps.newHashMap();

   private g(String var3, String var4, int var5) {
      this.cqk = var3;
      this.cql = var4;
      this.cqm = var5;
   }

   public String Sm() {
      return this.cqk;
   }

   protected String Sn() {
      return this.cql;
   }

   protected int So() {
      return this.cqm;
   }

   protected Map<String, f> Sp() {
      return this.cqn;
   }
}
