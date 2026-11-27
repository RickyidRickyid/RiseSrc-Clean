package net.optifine.entity.model;

import java.util.ArrayList;

public abstract class h {
   private final Class ejC;
   private final String ejD;
   private final float ejE;
   private String[] aliases;

   public h(Class var1, String var2, float var3) {
      this.ejC = var1;
      this.ejD = var2;
      this.ejE = var3;
   }

   public h(Class var1, String var2, float var3, String[] var4) {
      this.ejC = var1;
      this.ejD = var2;
      this.ejE = var3;
      this.aliases = var4;
   }

   public Class Ob() {
      return this.ejC;
   }

   public String getName() {
      return this.ejD;
   }

   public String[] getAliases() {
      return this.aliases;
   }

   public float aCS() {
      return this.ejE;
   }

   public abstract net.minecraft.client.model.d aCZ();

   public abstract net.minecraft.client.model.ag a(net.minecraft.client.model.d var1, String var2);

   public abstract String[] aDa();

   public abstract g a(net.minecraft.client.model.d var1, float var2);

   public net.minecraft.client.model.ag[] b(net.minecraft.client.model.d var1) {
      String[] var2 = this.aDa();
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         net.minecraft.client.model.ag var6 = this.a(var1, var5);
         if (var6 != null) {
            var3.add(var6);
         }
      }

      return var3.toArray(new net.minecraft.client.model.ag[var3.size()]);
   }
}
