package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.StitcherException;
import net.minecraft.util.bt;

public class Stitcher {
   private final int cbU;
   private final Set<Stitcher$Holder> cbV = Sets.newHashSetWithExpectedSize(256);
   private final List<Stitcher$Slot> cbW = Lists.newArrayListWithCapacity(256);
   private int cbX;
   private int cbY;
   private final int cbZ;
   private final int cca;
   private final boolean ccb;
   private final int ccc;

   public Stitcher(int var1, int var2, boolean var3, int var4, int var5) {
      this.cbU = var5;
      this.cbZ = var1;
      this.cca = var2;
      this.ccb = var3;
      this.ccc = var4;
   }

   public int Oz() {
      return this.cbX;
   }

   public int OA() {
      return this.cbY;
   }

   public void e(TextureAtlasSprite var1) {
      Stitcher$Holder var2 = new Stitcher$Holder(var1, this.cbU);
      if (this.ccc > 0) {
         var2.dC(this.ccc);
      }

      this.cbV.add(var2);
   }

   public void OB() {
      Stitcher$Holder[] var1 = this.cbV.toArray(new Stitcher$Holder[0]);
      Arrays.sort((Object[])var1);

      for (Stitcher$Holder var5 : var1) {
         if (!this.a(var5)) {
            String var6 = String.format(
               "Unable to fit: %s, size: %dx%d, atlas: %dx%d, atlasMax: %dx%d - Maybe try a lower resolution resourcepack?",
               var5.OD().OO(),
               var5.OD().OI(),
               var5.OD().OJ(),
               this.cbX,
               this.cbY,
               this.cbZ,
               this.cca
            );
            throw new StitcherException(var5, var6);
         }
      }

      if (this.ccb) {
         this.cbX = bt.hO(this.cbX);
         this.cbY = bt.hO(this.cbY);
      }
   }

   public List<TextureAtlasSprite> OC() {
      ArrayList var1 = Lists.newArrayList();

      for (Stitcher$Slot var3 : this.cbW) {
         var3.t(var1);
      }

      ArrayList var7 = Lists.newArrayList();

      for (Stitcher$Slot var4 : var1) {
         Stitcher$Holder var5 = var4.OF();
         TextureAtlasSprite var6 = var5.OD();
         var6.a(this.cbX, this.cbY, var4.OG(), var4.OH(), var5.OE());
         var7.add(var6);
      }

      return var7;
   }

   static int af(int var0, int var1) {
      return (var0 >> var1) + ((var0 & (1 << var1) - 1) == 0 ? 0 : 1) << var1;
   }

   private boolean a(Stitcher$Holder var1) {
      for (int var2 = 0; var2 < this.cbW.size(); var2++) {
         if (this.cbW.get(var2).d(var1)) {
            return true;
         }

         var1.jZ();
         if (this.cbW.get(var2).d(var1)) {
            return true;
         }

         var1.jZ();
      }

      return this.b(var1);
   }

   private boolean b(Stitcher$Holder var1) {
      int var2 = Math.min(var1.getWidth(), var1.getHeight());
      boolean var3 = this.cbX == 0 && this.cbY == 0;
      boolean var4;
      if (this.ccb) {
         int var5 = bt.hO(this.cbX);
         int var6 = bt.hO(this.cbY);
         int var7 = bt.hO(this.cbX + var2);
         int var8 = bt.hO(this.cbY + var2);
         boolean var9 = var7 <= this.cbZ;
         boolean var10 = var8 <= this.cca;
         if (!var9 && !var10) {
            return false;
         }

         boolean var11 = var5 != var7;
         boolean var12 = var6 != var8;
         if (var11 ^ var12) {
            var4 = !var11;
         } else {
            var4 = var9 && var5 <= var6;
         }
      } else {
         boolean var13 = this.cbX + var2 <= this.cbZ;
         boolean var15 = this.cbY + var2 <= this.cca;
         if (!var13 && !var15) {
            return false;
         }

         var4 = var13 && (var3 || this.cbX <= this.cbY);
      }

      int var14 = Math.max(var1.getWidth(), var1.getHeight());
      if (bt.hO((!var4 ? this.cbY : this.cbX) + var14) > (!var4 ? this.cca : this.cbZ)) {
         return false;
      } else {
         Stitcher$Slot var16;
         if (var4) {
            if (var1.getWidth() > var1.getHeight()) {
               var1.jZ();
            }

            if (this.cbY == 0) {
               this.cbY = var1.getHeight();
            }

            var16 = new Stitcher$Slot(this.cbX, 0, var1.getWidth(), this.cbY);
            this.cbX = this.cbX + var1.getWidth();
         } else {
            var16 = new Stitcher$Slot(0, this.cbY, this.cbX, var1.getHeight());
            this.cbY = this.cbY + var1.getHeight();
         }

         var16.d(var1);
         this.cbW.add(var16);
         return true;
      }
   }
}
