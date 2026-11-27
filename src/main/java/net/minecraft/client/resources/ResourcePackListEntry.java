package net.minecraft.client.resources;

import java.util.List;
import net.minecraft.client.d;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.aj;
import net.minecraft.client.gui.cb;
import net.minecraft.client.gui.cu;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ba;
import net.minecraft.util.t;

public abstract class ResourcePackListEntry implements aj {
   private static final ResourceLocation cgH = new ResourceLocation("textures/gui/resource_packs.png");
   private static final ba cgI = new t("resourcePack.incompatible");
   private static final ba cgJ = new t("resourcePack.incompatible.old");
   private static final ba cgK = new t("resourcePack.incompatible.new");
   protected final d cgL;
   protected final cb cgM;

   public ResourcePackListEntry(cb var1) {
      this.cgM = var1;
      this.cgL = d.BL();
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      int var9 = this.Qh();
      if (var9 != 1) {
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         Gui.drawRect(var2 - 1, var3 - 1, var2 + var4 - 9, var3 + var5 + 1, -8978432);
      }

      this.Qk();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 0.0F, 0.0F, 32.0F, 32.0F, 32.0F, 32.0F);
      String var10 = this.Qj();
      String var11 = this.Qi();
      if ((this.cgL.aLB.ckm || var8) && this.Ql()) {
         this.cgL.Cc().a(cgH);
         Gui.drawRect(var2, var3, var2 + 32, var3 + 32, -1601138544);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         int var12 = var6 - var2;
         int var13 = var7 - var3;
         if (var9 < 1) {
            var10 = cgI.getFormattedText();
            var11 = cgJ.getFormattedText();
         } else if (var9 > 1) {
            var10 = cgI.getFormattedText();
            var11 = cgK.getFormattedText();
         }

         if (this.Qm()) {
            if (var12 < 32) {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 0.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            } else {
               Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 0.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            }
         } else {
            if (this.Qn()) {
               if (var12 < 16) {
                  Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 32.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
               } else {
                  Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 32.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
               }
            }

            if (this.Qo()) {
               if (var12 < 32 && var12 > 16 && var13 < 16) {
                  Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 96.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
               } else {
                  Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 96.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
               }
            }

            if (this.Qp()) {
               if (var12 < 32 && var12 > 16 && var13 > 16) {
                  Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 64.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
               } else {
                  Gui.drawModalRectWithCustomSizedTexture((float)var2, (float)var3, 64.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
               }
            }
         }
      }

      int var15 = this.cgL.fontRendererObj.bQ(var10);
      if (var15 > 157) {
         var10 = this.cgL.fontRendererObj.k(var10, 157 - this.cgL.fontRendererObj.bQ("...")) + "...";
      }

      this.cgL.fontRendererObj.b(var10, (double)((float)(var2 + 32 + 2)), (double)((float)(var3 + 1)), 16777215);
      List var16 = this.cgL.fontRendererObj.m(var11, 157);

      for (int var14 = 0; var14 < 2 && var14 < var16.size(); var14++) {
         this.cgL.fontRendererObj.b((String)var16.get(var14), (double)((float)(var2 + 32 + 2)), (double)((float)(var3 + 12 + 10 * var14)), 8421504);
      }
   }

   protected abstract int Qh();

   protected abstract String Qi();

   protected abstract String Qj();

   protected abstract void Qk();

   protected boolean Ql() {
      return true;
   }

   protected boolean Qm() {
      return !this.cgM.a(this);
   }

   protected boolean Qn() {
      return this.cgM.a(this);
   }

   protected boolean Qo() {
      List var1 = this.cgM.b(this);
      int var2 = var1.indexOf(this);
      return var2 > 0 && ((ResourcePackListEntry)var1.get(var2 - 1)).Ql();
   }

   protected boolean Qp() {
      List var1 = this.cgM.b(this);
      int var2 = var1.indexOf(this);
      return var2 >= 0 && var2 < var1.size() - 1 && ((ResourcePackListEntry)var1.get(var2 + 1)).Ql();
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.Ql() && var5 <= 32) {
         if (this.Qm()) {
            this.cgM.Gz();
            int var11 = this.Qh();
            if (var11 != 1) {
               String var13 = I18n.b("resourcePack.incompatible.confirm.title");
               String var9 = I18n.b("resourcePack.incompatible.confirm." + (var11 > 1 ? "new" : "old"));
               this.cgL.a(new cu(new ResourcePackListEntry$1(this), var13, var9, 0));
            } else {
               this.cgM.b(this).remove(this);
               this.cgM.Gy().add(0, this);
            }

            return true;
         }

         if (var5 < 16 && this.Qn()) {
            this.cgM.b(this).remove(this);
            this.cgM.Gx().add(0, this);
            this.cgM.Gz();
            return true;
         }

         if (var5 > 16 && var6 < 16 && this.Qo()) {
            List var10 = this.cgM.b(this);
            int var12 = var10.indexOf(this);
            var10.remove(this);
            var10.add(var12 - 1, this);
            this.cgM.Gz();
            return true;
         }

         if (var5 > 16 && var6 > 16 && this.Qp()) {
            List var7 = this.cgM.b(this);
            int var8 = var7.indexOf(this);
            var7.remove(this);
            var7.add(var8 + 1, this);
            this.cgM.Gz();
            return true;
         }
      }

      return false;
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }
}
