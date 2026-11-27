package net.minecraft.client.renderer.vertex;

import com.google.common.collect.Lists;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class VertexFormat {
   private static final Logger cfu = LogManager.getLogger();
   private final List<VertexFormatElement> cfv = Lists.newArrayList();
   private final List<Integer> cfw = Lists.newArrayList();
   private int cfx = 0;
   private int cfy = -1;
   private final List<Integer> cfz = Lists.newArrayList();
   private int cfA = -1;

   public VertexFormat(VertexFormat var1) {
      this();

      for (int var2 = 0; var2 < var1.PG(); var2++) {
         this.a(var1.dS(var2));
      }

      this.cfx = var1.PF();
   }

   public VertexFormat() {
   }

   public void clear() {
      this.cfv.clear();
      this.cfw.clear();
      this.cfy = -1;
      this.cfz.clear();
      this.cfA = -1;
      this.cfx = 0;
   }

   public VertexFormat a(VertexFormatElement var1) {
      if (var1.PM() && this.PD()) {
         cfu.warn("VertexFormat error: Trying to add a position VertexFormatElement when one already exists, ignoring.");
         return this;
      } else {
         this.cfv.add(var1);
         this.cfw.add(this.cfx);
         switch (var1.PI()) {
            case cfT:
               this.cfA = this.cfx;
               break;
            case cfU:
               this.cfy = this.cfx;
               break;
            case cfV:
               this.cfz.add(var1.PK(), this.cfx);
         }

         this.cfx = this.cfx + var1.PL();
         return this;
      }
   }

   public boolean Pz() {
      return this.cfA >= 0;
   }

   public int PA() {
      return this.cfA;
   }

   public boolean PB() {
      return this.cfy >= 0;
   }

   public int PC() {
      return this.cfy;
   }

   public boolean dQ(int var1) {
      return this.cfz.size() - 1 >= var1;
   }

   public int dR(int var1) {
      return this.cfz.get(var1);
   }

   @Override
   public String toString() {
      String var1 = "format: " + this.cfv.size() + " elements: ";

      for (int var2 = 0; var2 < this.cfv.size(); var2++) {
         var1 = var1 + this.cfv.get(var2).toString();
         if (var2 != this.cfv.size() - 1) {
            var1 = var1 + " ";
         }
      }

      return var1;
   }

   private boolean PD() {
      int var1 = 0;

      for (int var2 = this.cfv.size(); var1 < var2; var1++) {
         VertexFormatElement var3 = this.cfv.get(var1);
         if (var3.PM()) {
            return true;
         }
      }

      return false;
   }

   public int PE() {
      return this.PF() / 4;
   }

   public int PF() {
      return this.cfx;
   }

   public List<VertexFormatElement> Nb() {
      return this.cfv;
   }

   public int PG() {
      return this.cfv.size();
   }

   public VertexFormatElement dS(int var1) {
      return this.cfv.get(var1);
   }

   public int dT(int var1) {
      return this.cfw.get(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         VertexFormat var2 = (VertexFormat)var1;
         return this.cfx == var2.cfx && this.cfv.equals(var2.cfv) && this.cfw.equals(var2.cfw);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.cfv.hashCode();
      var1 = 31 * var1 + this.cfw.hashCode();
      return 31 * var1 + this.cfx;
   }
}
