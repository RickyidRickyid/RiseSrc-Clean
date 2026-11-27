package net.minecraft.client.resources;

public class Language implements Comparable<Language> {
   private final String cgs;
   private final String cgt;
   private final String cgu;
   private final boolean cgv;

   public Language(String var1, String var2, String var3, boolean var4) {
      this.cgs = var1;
      this.cgt = var2;
      this.cgu = var3;
      this.cgv = var4;
   }

   public String PZ() {
      return this.cgs;
   }

   public boolean Qa() {
      return this.cgv;
   }

   @Override
   public String toString() {
      return String.format("%s (%s)", this.cgu, this.cgt);
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 instanceof Language && this.cgs.equals(((Language)var1).cgs);
   }

   @Override
   public int hashCode() {
      return this.cgs.hashCode();
   }

   public int a(Language var1) {
      return this.cgs.compareTo(var1.cgs);
   }
}
