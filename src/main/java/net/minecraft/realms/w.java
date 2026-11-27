package net.minecraft.realms;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;

public class w {
   private VertexFormat dmA;

   public w(VertexFormat var1) {
      this.dmA = var1;
   }

   public w a(VertexFormat var1) {
      this.dmA = var1;
      return this;
   }

   public VertexFormat Mn() {
      return this.dmA;
   }

   public void clear() {
      this.dmA.clear();
   }

   public int gQ(int var1) {
      return this.dmA.dR(var1);
   }

   public int PG() {
      return this.dmA.PG();
   }

   public boolean PB() {
      return this.dmA.PB();
   }

   public boolean gR(int var1) {
      return this.dmA.dQ(var1);
   }

   public x gS(int var1) {
      return new x(this.dmA.dS(var1));
   }

   public w a(x var1) {
      return this.a(this.dmA.a(var1.akP()));
   }

   public int PC() {
      return this.dmA.PC();
   }

   public List<x> Nb() {
      ArrayList var1 = new ArrayList();

      for (VertexFormatElement var3 : this.dmA.Nb()) {
         var1.add(new x(var3));
      }

      return var1;
   }

   public boolean Pz() {
      return this.dmA.Pz();
   }

   public int akN() {
      return this.dmA.PF();
   }

   public int gT(int var1) {
      return this.dmA.dT(var1);
   }

   public int PA() {
      return this.dmA.PA();
   }

   public int akO() {
      return this.dmA.PE();
   }

   @Override
   public boolean equals(Object var1) {
      return this.dmA.equals(var1);
   }

   @Override
   public int hashCode() {
      return this.dmA.hashCode();
   }

   @Override
   public String toString() {
      return this.dmA.toString();
   }
}
