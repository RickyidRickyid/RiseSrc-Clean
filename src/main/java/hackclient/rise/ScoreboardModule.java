package hackclient.rise;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.awt.Color;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@gm(
   aliases = {"module.render.scoreboard.name"},
   description = "module.render.scoreboard.description",
   category = Category.RENDER,
   autoEnabled = true
)
public final class ScoreboardModule extends gj {
   private final DragValue asH = new DragValue("Position", this, new Vector2d(200.0, 200.0));
   private final BooleanValue asI = new BooleanValue("Outline", this, false, () -> true);
   private final BooleanValue asJ = new BooleanValue("Blur color", this, false, () -> true);
   private final BooleanValue asK = new BooleanValue("Replace IP with Rise Website", this, true);
   private Collection<net.minecraft.scoreboard.d> asL;
   private net.minecraft.scoreboard.g asM;
   private int asN;
   private InterfaceModule aps;
   private final int asO = 3;
   private final int asP = RiseFontRenderer.aLi;
   @EventLink
   public final dk<ft> asQ = var1 -> {
      if (this.asM != null) {
         if (this.aps == null) {
            this.aps = this.e(InterfaceModule.class);
         }

         ako var2 = new ako((int)this.asH.atb.x, (int)this.asH.atb.y);
         boolean var3 = this.aps.my().xq().getName().equals("Rise");
         int var4 = this.aps != null ? (int)this.aps.mp() : (var3 ? 5 : 1);
         this.b(gh.kX)
            .c(
               () -> {
                  int var3x = this.asL.size();
                  int var4x = this.asP * var3x + 3;
                  if (this.asI.xq()) {
                     RenderUtil.a(
                        (double)(var2.aom - 1),
                        (double)(var2.aon - 1),
                        (double)(this.asN + 12 + 2),
                        (double)(var4x + this.asP + 3 + 2),
                        (double)var4,
                        1.0,
                        ajd.d(this.sj().sk(), 100),
                        ajd.d(this.sj().sl(), 100)
                     );
                  }
               }
            );
         this.b(gh.kW).c(() -> this.a(var2.aom, var2.aon, Color.WHITE, false, var4, false));
         this.b(gh.kV).c(() -> this.a(var2.aom, var2.aon, var3 ? this.sj().so() : Color.BLACK, false, var4 + 1, true));
         this.b(gh.kX, 1)
            .c(
               () -> this.a(
                     var2.aom,
                     var2.aon,
                     this.asJ.xq() ? new Color(this.sj().sl().getRed(), this.sj().sl().getGreen(), this.sj().sl().getBlue(), 60) : new Color(0, 0, 0, 100),
                     true,
                     var4,
                     false
                  )
            );
      }
   };
   @EventLink
   public final dk<Event_ff> asR = var1 -> {
      this.asM = this.mQ();
      if (this.asM != null) {
         var var2 = this.asM.Tp().b(this.asM);
         var var3 = var2.stream().filter(var0 -> var0.getPlayerName() != null && !var0.getPlayerName().startsWith("#")).collect(Collectors.toList());
         if (var3.size() > 15) {
            this.asL = Lists.newArrayList(Iterables.skip(var3, var3.size() - 15));
         } else {
            this.asL = var3;
         }

         this.asN = aHu.fontRendererObj.bQ(this.asM.getDisplayName());

         for (net.minecraft.scoreboard.d var5 : var2) {
            net.minecraft.scoreboard.h var6 = this.asM.Tp().fv(var5.getPlayerName());
            String var7 = net.minecraft.scoreboard.h.a(var6, var5.getPlayerName());
            String var8 = this.X(var7);
            this.asN = Math.max(this.asN, aHu.fontRendererObj.bQ(var8));
         }

         this.asN += 2;
      }
   };

   private boolean W(String var1) {
      if (!this.asK.xq()) {
         return false;
      } else {
         String var2 = net.minecraft.util.an.gg(var1);
         if (var2 == null) {
            return false;
         } else {
            String var3 = var2.toLowerCase();
            return var3.contains("www.hypixel");
         }
      }
   }

   private String X(String var1) {
      return this.W(var1) ? this.mR() : var1;
   }

   private net.minecraft.scoreboard.g mQ() {
      return ahm.wq();
   }

   private void a(int var1, int var2, Color var3, boolean var4, int var5, boolean var6) {
      RiseFontRenderer var7 = aHu.fontRendererObj;
      int var8 = this.asL.size();
      int var9 = this.asP * var8 + 3;
      Vector2d var10 = new Vector2d((double)(this.asN + 12), (double)(var9 + this.asP + 3));
      this.asH.o(var10);
      if (var6) {
         RenderUtil.c(
            (double)((float)var1 + 0.5F), (double)((float)var2 + 0.5F), (double)(this.asN + 12 - 1), (double)(var9 + this.asP + 3 - 1), (double)var5, var3
         );
      } else {
         RenderUtil.c((double)var1, (double)var2, (double)(this.asN + 12), (double)(var9 + this.asP + 3), (double)var5, var3);
      }

      if (var4) {
         int var11 = 553648127;
         var1 += 6;
         var2 = (int)((double)var2 + 4.5);
         String var12 = this.asM.getDisplayName();
         var7.b(var12, (double)((float)var1 + (float)this.asN / 2.0F - (float)var7.bQ(var12) / 2.0F), (double)var2, var11);

         for (net.minecraft.scoreboard.d var14 : this.asL) {
            var2 += this.asP;
            net.minecraft.scoreboard.h var15 = this.asM.Tp().fv(var14.getPlayerName());
            String var16 = net.minecraft.scoreboard.h.a(var15, var14.getPlayerName());
            String var17 = this.X(var16);
            if (this.asK.xq() && var17.equals(this.mR())) {
               this.a(var7, var17, var1, var2);
            } else {
               var7.b(var17, (double)var1, (double)var2, var11);
            }
         }
      }
   }

   private String mR() {
      return this.sj().sr() + "riseclient.com";
   }

   private void a(RiseFontRenderer var1, String var2, int var3, int var4) {
      String var5 = net.minecraft.util.an.gg(var2);
      Color var6 = this.sj().sk();
      Color var7 = this.sj().sl();
      long var8 = System.currentTimeMillis();
      double var10 = 0.005;
      int var12 = var3;
      int var13 = var5.length();

      for (int var14 = 0; var14 < var13; var14++) {
         char var15 = var5.charAt(var14);
         double var16 = (double)var14 / (double)var13 * Math.PI * 2.0;
         float var18 = (float)((Math.sin((double)var8 * var10 + var16) + 1.0) * 0.5);
         int var19 = (int)((float)var6.getRed() + (float)(var7.getRed() - var6.getRed()) * var18);
         int var20 = (int)((float)var6.getGreen() + (float)(var7.getGreen() - var6.getGreen()) * var18);
         int var21 = (int)((float)var6.getBlue() + (float)(var7.getBlue() - var6.getBlue()) * var18);
         int var22 = (int)((float)var6.getAlpha() + (float)(var7.getAlpha() - var6.getAlpha()) * var18);
         var1.b(String.valueOf(var15), (double)var12, (double)var4, new Color(var19, var20, var21, var22).getRGB());
         var12 += var1.bQ(String.valueOf(var15));
      }
   }
}
