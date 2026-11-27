package net.optifine.shaders;

import java.nio.IntBuffer;
import java.util.Arrays;

public class s {
   private final int eyO;
   private final String eyP;
   private final u eyQ;
   private final s eyR;
   private net.optifine.render.e eyS;
   private net.optifine.render.f eyT;
   private net.optifine.shaders.config.i eyU;
   private final Boolean[] eyV = new Boolean[8];
   private int id;
   private int eyW;
   private String eyX;
   private IntBuffer eyY;
   private IntBuffer eyZ;
   private int eza;
   private int ezb;
   private final boolean[] ezc = new boolean[8];

   public s(int var1, String var2, u var3, s var4) {
      this.eyO = var1;
      this.eyP = var2;
      this.eyQ = var3;
      this.eyR = var4;
   }

   public s(int var1, String var2, u var3, boolean var4) {
      this.eyO = var1;
      this.eyP = var2;
      this.eyQ = var3;
      this.eyR = var4 ? this : null;
   }

   public void aFj() {
      this.eyS = null;
      this.eyT = null;
      this.eyU = null;
      Arrays.fill(this.eyV, null);
   }

   public void aFk() {
      this.id = 0;
      this.eyW = 0;
   }

   public void aFl() {
      this.eyX = null;
      this.eza = 0;
      this.ezb = 0;
      if (this.eyZ == null) {
         this.eyZ = ah.jS(8);
      }
   }

   public void a(s var1) {
      this.id = var1.getId();
      this.eyS = var1.aFu();
      this.eyT = var1.aFv();
      this.eyU = var1.aFw();
      System.arraycopy(var1.aFx(), 0, this.eyV, 0, this.eyV.length);
      this.eyX = var1.aFp();
      this.eyY = var1.aFq();
      this.eza = var1.aFs();
      this.ezb = var1.aFt();
      System.arraycopy(var1.aFy(), 0, this.ezc, 0, this.ezc.length);
   }

   public int PK() {
      return this.eyO;
   }

   public String getName() {
      return this.eyP;
   }

   public u aFm() {
      return this.eyQ;
   }

   public s aFn() {
      return this.eyR;
   }

   public int getId() {
      return this.id;
   }

   public int aFo() {
      return this.eyW;
   }

   public String aFp() {
      return this.eyX;
   }

   public IntBuffer aFq() {
      return this.eyY;
   }

   public IntBuffer aFr() {
      return this.eyZ;
   }

   public int aFs() {
      return this.eza;
   }

   public int aFt() {
      return this.ezb;
   }

   public net.optifine.render.e aFu() {
      return this.eyS;
   }

   public net.optifine.render.f aFv() {
      return this.eyT;
   }

   public net.optifine.shaders.config.i aFw() {
      return this.eyU;
   }

   public Boolean[] aFx() {
      return this.eyV;
   }

   public boolean[] aFy() {
      return this.ezc;
   }

   public void k(int var1) {
      this.id = var1;
   }

   public void jO(int var1) {
      this.eyW = var1;
   }

   public void iD(String var1) {
      this.eyX = var1;
   }

   public void c(IntBuffer var1) {
      this.eyY = var1;
   }

   public void jP(int var1) {
      this.eza = var1;
   }

   public void jQ(int var1) {
      this.ezb = var1;
   }

   public void c(net.optifine.render.e var1) {
      this.eyS = var1;
   }

   public void c(net.optifine.render.f var1) {
      this.eyT = var1;
   }

   public void a(net.optifine.shaders.config.i var1) {
      this.eyU = var1;
   }

   public String aFz() {
      if (this.id == 0) {
         return "none";
      } else {
         s var1;
         for (var1 = this; var1.aFo() != this.id; var1 = var1.aFn()) {
            if (var1.aFn() == null || var1.aFn() == var1) {
               return "unknown";
            }
         }

         return var1.getName();
      }
   }

   @Override
   public String toString() {
      return "name: " + this.eyP + ", id: " + this.id + ", ref: " + this.eyW + ", real: " + this.aFz();
   }
}
