package net.minecraft.client.gui.spectator;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.play.client.ac;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ba;
import net.minecraft.util.s;

public class e implements b {
   private final GameProfile bAL;
   private final ResourceLocation bAM;

   public e(GameProfile var1) {
      this.bAL = var1;
      this.bAM = net.minecraft.client.entity.a.cH(var1.getName());
      net.minecraft.client.entity.a.a(this.bAM, var1.getName());
   }

   @Override
   public void b(f var1) {
      net.minecraft.client.d.BL().BG().u(new ac(this.bAL.getId()));
   }

   @Override
   public ba HB() {
      return new s(this.bAL.getName());
   }

   @Override
   public void a(float var1, int var2) {
      net.minecraft.client.d.BL().Cc().a(this.bAM);
      GlStateManager.e(1.0F, 1.0F, 1.0F, (float)var2 / 255.0F);
      Gui.drawScaledCustomSizeModalRect(2.0, 2.0, 8.0F, 8.0F, 8.0F, 8.0F, 12.0, 12.0, 64.0F, 64.0F);
      Gui.drawScaledCustomSizeModalRect(2.0, 2.0, 40.0F, 8.0F, 8.0F, 8.0F, 12.0, 12.0, 64.0F, 64.0F);
   }

   @Override
   public boolean HC() {
      return true;
   }
}
