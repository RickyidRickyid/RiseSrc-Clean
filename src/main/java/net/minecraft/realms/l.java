package net.minecraft.realms;

public class l implements Comparable<l> {
   private final net.minecraft.world.storage.j dml;

   public l(net.minecraft.world.storage.j var1) {
      this.dml = var1;
   }

   public int akD() {
      return this.dml.aAr().axq();
   }

   public String akE() {
      return this.dml.aAp();
   }

   public boolean akF() {
      return this.dml.aAs();
   }

   public boolean akG() {
      return this.dml.aAh();
   }

   public boolean akH() {
      return this.dml.aAq();
   }

   public String akI() {
      return this.dml.getDisplayName();
   }

   public long akJ() {
      return this.dml.aAe();
   }

   public int a(net.minecraft.world.storage.j var1) {
      return this.dml.a(var1);
   }

   public long akK() {
      return this.dml.akK();
   }

   public int a(l var1) {
      return this.dml.aAe() < var1.akJ() ? 1 : (this.dml.aAe() > var1.akJ() ? -1 : this.dml.aAp().compareTo(var1.akE()));
   }
}
