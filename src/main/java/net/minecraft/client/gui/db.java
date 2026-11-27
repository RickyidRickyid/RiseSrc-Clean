package net.minecraft.client.gui;

import net.minecraft.client.network.b;
import net.minecraft.client.resources.I18n;

public class db implements aj {
   private final aq bxM;
   protected final net.minecraft.client.d bxN;
   protected final b bxO;
   private long bxP = 0L;

   protected db(aq var1, b var2) {
      this.bxM = var1;
      this.bxO = var2;
      this.bxN = net.minecraft.client.d.BL();
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      this.bxN.fontRendererObj.a(I18n.b("lanServer.title"), (double)(var2 + 32 + 3), (double)(var3 + 1), 16777215);
      this.bxN.fontRendererObj.a(this.bxO.II(), (double)(var2 + 32 + 3), (double)(var3 + 12), 8421504);
      if (this.bxN.aLB.cki) {
         this.bxN.fontRendererObj.a(I18n.b("selectServer.hiddenAddress"), (double)(var2 + 32 + 3), (double)(var3 + 12 + 11), 3158064);
      } else {
         this.bxN.fontRendererObj.a(this.bxO.IJ(), (double)(var2 + 32 + 3), (double)(var3 + 12 + 11), 3158064);
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.bxM.bC(var1);
      if (net.minecraft.client.d.BV() - this.bxP < 250L) {
         this.bxM.FA();
      }

      this.bxP = net.minecraft.client.d.BV();
      return false;
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   public b He() {
      return this.bxO;
   }
}
