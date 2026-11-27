package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.spectator.f;
import net.minecraft.client.network.o;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.scoreboard.h;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.util.s;

class e implements net.minecraft.client.gui.spectator.b {
   private final h bBf;
   private final ResourceLocation bBg;
   private final List<o> bBh;

   public e(d var1, h var2) {
      this.bBf = var2;
      this.bBh = Lists.newArrayList();

      for (String var4 : var2.ald()) {
         o var5 = net.minecraft.client.d.BL().BG().di(var4);
         if (var5 != null) {
            this.bBh.add(var5);
         }
      }

      if (!this.bBh.isEmpty()) {
         String var6 = this.bBh.get(new Random().nextInt(this.bBh.size())).IQ().getName();
         this.bBg = net.minecraft.client.entity.a.cH(var6);
         net.minecraft.client.entity.a.a(this.bBg, var6);
      } else {
         this.bBg = DefaultPlayerSkin.PS();
      }
   }

   @Override
   public void b(f var1) {
      var1.a(new b(this.bBh));
   }

   @Override
   public ba HB() {
      return new s(this.bBf.aiI());
   }

   @Override
   public void a(float var1, int var2) {
      int var3 = -1;
      String var4 = RiseFontRenderer.bT(this.bBf.ale());
      if (var4.length() >= 2) {
         var3 = net.minecraft.client.d.BL().fontRendererObj.f(var4.charAt(1));
      }

      if (var3 >= 0) {
         float var5 = (float)(var3 >> 16 & 0xFF) / 255.0F;
         float var6 = (float)(var3 >> 8 & 0xFF) / 255.0F;
         float var7 = (float)(var3 & 0xFF) / 255.0F;
         Gui.drawRect(1, 1, 15, 15, bt.J(var5 * var1, var6 * var1, var7 * var1) | var2 << 24);
      }

      net.minecraft.client.d.BL().Cc().a(this.bBg);
      GlStateManager.e(var1, var1, var1, (float)var2 / 255.0F);
      Gui.drawScaledCustomSizeModalRect(2.0, 2.0, 8.0F, 8.0F, 8.0F, 8.0F, 12.0, 12.0, 64.0F, 64.0F);
      Gui.drawScaledCustomSizeModalRect(2.0, 2.0, 40.0F, 8.0F, 8.0F, 8.0F, 12.0, 12.0, 64.0F, 64.0F);
   }

   @Override
   public boolean HC() {
      return !this.bBh.isEmpty();
   }
}
