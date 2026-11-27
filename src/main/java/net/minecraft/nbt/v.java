package net.minecraft.nbt;

import com.google.common.collect.Lists;
import java.io.DataInput;
import java.io.DataOutput;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class v extends g {
   private static final Logger dbO = LogManager.getLogger();
   private List<g> dbP = Lists.newArrayList();
   private byte dbQ = 0;

   @Override
   void a(DataOutput var1) {
      if (!this.dbP.isEmpty()) {
         this.dbQ = this.dbP.get(0).afr();
      } else {
         this.dbQ = 0;
      }

      var1.writeByte(this.dbQ);
      var1.writeInt(this.dbP.size());

      for (int var2 = 0; var2 < this.dbP.size(); var2++) {
         this.dbP.get(var2).a(var1);
      }
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(296L);
      if (var2 > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         this.dbQ = var1.readByte();
         int var4 = var1.readInt();
         if (this.dbQ == 0 && var4 > 0) {
            throw new RuntimeException("Missing type on ListTag");
         } else {
            var3.v(32L * (long)var4);
            this.dbP = Lists.newArrayListWithCapacity(var4);

            for (int var5 = 0; var5 < var4; var5++) {
               g var6 = g.b(this.dbQ);
               var6.b(var1, var2 + 1, var3);
               this.dbP.add(var6);
            }
         }
      }
   }

   @Override
   public byte afr() {
      return 9;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("[");

      for (int var2 = 0; var2 < this.dbP.size(); var2++) {
         if (var2 != 0) {
            var1.append(',');
         }

         var1.append(var2).append(':').append(this.dbP.get(var2));
      }

      return var1.append(']').toString();
   }

   public void a(g var1) {
      if (var1.afr() == 0) {
         dbO.warn("Invalid TagEnd added to ListTag");
      } else {
         if (this.dbQ == 0) {
            this.dbQ = var1.afr();
         } else if (this.dbQ != var1.afr()) {
            dbO.warn("Adding mismatching tag types to tag list");
            return;
         }

         this.dbP.add(var1);
      }
   }

   public void a(int var1, g var2) {
      if (var2.afr() == 0) {
         dbO.warn("Invalid TagEnd added to ListTag");
      } else if (var1 >= 0 && var1 < this.dbP.size()) {
         if (this.dbQ == 0) {
            this.dbQ = var2.afr();
         } else if (this.dbQ != var2.afr()) {
            dbO.warn("Adding mismatching tag types to tag list");
            return;
         }

         this.dbP.set(var1, var2);
      } else {
         dbO.warn("index out of bounds to set tag in tag list");
      }
   }

   public g gh(int var1) {
      return this.dbP.remove(var1);
   }

   @Override
   public boolean aft() {
      return this.dbP.isEmpty();
   }

   public n gi(int var1) {
      if (var1 >= 0 && var1 < this.dbP.size()) {
         g var2 = this.dbP.get(var1);
         return var2.afr() == 10 ? (n)var2 : new n();
      } else {
         return new n();
      }
   }

   public int[] gj(int var1) {
      if (var1 >= 0 && var1 < this.dbP.size()) {
         g var2 = this.dbP.get(var1);
         return var2.afr() == 11 ? ((u)var2).afD() : new int[0];
      } else {
         return new int[0];
      }
   }

   public double gk(int var1) {
      if (var1 >= 0 && var1 < this.dbP.size()) {
         g var2 = this.dbP.get(var1);
         return var2.afr() == 6 ? ((q)var2).afz() : 0.0;
      } else {
         return 0.0;
      }
   }

   public float gl(int var1) {
      if (var1 >= 0 && var1 < this.dbP.size()) {
         g var2 = this.dbP.get(var1);
         return var2.afr() == 5 ? ((s)var2).afA() : 0.0F;
      } else {
         return 0.0F;
      }
   }

   public String gm(int var1) {
      if (var1 >= 0 && var1 < this.dbP.size()) {
         g var2 = this.dbP.get(var1);
         return var2.afr() == 8 ? var2.afu() : var2.toString();
      } else {
         return "";
      }
   }

   public g gn(int var1) {
      return (g)(var1 >= 0 && var1 < this.dbP.size() ? this.dbP.get(var1) : new r());
   }

   public int afE() {
      return this.dbP.size();
   }

   @Override
   public g afs() {
      v var1 = new v();
      var1.dbQ = this.dbQ;

      for (g var3 : this.dbP) {
         g var4 = var3.afs();
         var1.dbP.add(var4);
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         v var2 = (v)var1;
         if (this.dbQ == var2.dbQ) {
            return this.dbP.equals(var2.dbP);
         }
      }

      return false;
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.dbP.hashCode();
   }

   public int afF() {
      return this.dbQ;
   }
}
