package hackclient.rise;

import java.util.Collections;
import java.util.List;

public class yv extends net.minecraft.client.gui.ar {
   private ChatModule avr;

   public yv(net.minecraft.client.d var1) {
      super(var1);
   }

   @Override
   public void a(net.minecraft.util.ba var1, int var2, int var3, boolean var4) {
      if (this.avr == null) {
         this.avr = a.a.g().c(ChatModule.class);
      }

      System.out.println("[ChatImage] RiseGuiNewChat#setChatLine text=" + var1.asc());
      if (var2 != 0) {
         this.bF(var2);
      }

      int var5 = (int)(this.avr.nm().aKs.x - 19.0);
      List var6 = net.minecraft.client.gui.cr.a(var1, var5, this.btu.fontRendererObj, false, false);
      boolean var7 = this.FH();
      List var8 = Collections.emptyList();
      if (this.avr.nk().xq()) {
         String var9 = var1.asc();
         yp var10 = this.avr.nl();
         var8 = var10.Y(var9);
         System.out.println("[ChatImage] detected urls=" + var8);

         for (String var12 : (Iterable<String>)(Object)(var8)) {
            var10.b(new yo(var12, var3, var2));
         }
      }

      for (int var13 = 0; var13 < var6.size(); var13++) {
         net.minecraft.util.ba var15 = (net.minecraft.util.ba)var6.get(var13);
         if (var7 && this.bty > 0) {
            this.btz = true;
            this.scroll(1);
         }

         boolean var17 = !var8.isEmpty() && var13 == var6.size() - 1;
         this.btx.addFirst(new net.minecraft.client.gui.a(var3, var15, var2, var1, var17));
      }

      gj var14 = a.a.g().c(UnlimitedChatModule.class);
      int var16 = var14 != null && var14.isEnabled() ? 10000 : 200;

      while (this.btx.size() > var16) {
         this.btx.removeLast();
      }

      if (!var4) {
         this.btw.addFirst(new net.minecraft.client.gui.a(var3, var1, var2));

         while (this.btw.size() > var16) {
            this.btw.removeLast();
         }
      }
   }
}
