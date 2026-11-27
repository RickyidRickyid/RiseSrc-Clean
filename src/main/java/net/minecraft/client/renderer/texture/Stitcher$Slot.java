package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.util.List;

public class Stitcher$Slot {
   private final int ccj;
   private final int cck;
   private final int ccl;
   private final int ccm;
   private List<Stitcher$Slot> ccn;
   private Stitcher$Holder bSQ;

   public Stitcher$Slot(int var1, int var2, int var3, int var4) {
      this.ccj = var1;
      this.cck = var2;
      this.ccl = var3;
      this.ccm = var4;
   }

   public Stitcher$Holder OF() {
      return this.bSQ;
   }

   public int OG() {
      return this.ccj;
   }

   public int OH() {
      return this.cck;
   }

   public boolean d(Stitcher$Holder var1) {
      if (this.bSQ != null) {
         return false;
      } else {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         if (var2 <= this.ccl && var3 <= this.ccm) {
            if (var2 == this.ccl && var3 == this.ccm) {
               this.bSQ = var1;
               return true;
            } else {
               if (this.ccn == null) {
                  this.ccn = Lists.newArrayListWithCapacity(1);
                  this.ccn.add(new Stitcher$Slot(this.ccj, this.cck, var2, var3));
                  int var4 = this.ccl - var2;
                  int var5 = this.ccm - var3;
                  if (var5 > 0 && var4 > 0) {
                     int var6 = Math.max(this.ccm, var4);
                     int var7 = Math.max(this.ccl, var5);
                     if (var6 >= var7) {
                        this.ccn.add(new Stitcher$Slot(this.ccj, this.cck + var3, var2, var5));
                        this.ccn.add(new Stitcher$Slot(this.ccj + var2, this.cck, var4, this.ccm));
                     } else {
                        this.ccn.add(new Stitcher$Slot(this.ccj + var2, this.cck, var4, var3));
                        this.ccn.add(new Stitcher$Slot(this.ccj, this.cck + var3, this.ccl, var5));
                     }
                  } else if (var4 == 0) {
                     this.ccn.add(new Stitcher$Slot(this.ccj, this.cck + var3, var2, var5));
                  } else if (var5 == 0) {
                     this.ccn.add(new Stitcher$Slot(this.ccj + var2, this.cck, var4, var3));
                  }
               }

               for (Stitcher$Slot var9 : this.ccn) {
                  if (var9.d(var1)) {
                     return true;
                  }
               }

               return false;
            }
         } else {
            return false;
         }
      }
   }

   public void t(List<Stitcher$Slot> var1) {
      if (this.bSQ != null) {
         var1.add(this);
      } else if (this.ccn != null) {
         for (Stitcher$Slot var3 : this.ccn) {
            var3.t(var1);
         }
      }
   }

   @Override
   public String toString() {
      return "Slot{originX="
         + this.ccj
         + ", originY="
         + this.cck
         + ", width="
         + this.ccl
         + ", height="
         + this.ccm
         + ", texture="
         + this.bSQ
         + ", subSlots="
         + this.ccn
         + "}";
   }
}
