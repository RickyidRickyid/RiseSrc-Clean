package net.minecraft.util;

import net.minecraft.event.a;

public class v {
   private v dxK;
   an dxL;
   Boolean dxM;
   Boolean dxN;
   Boolean dxO;
   Boolean dxP;
   Boolean dxQ;
   a dxR;
   net.minecraft.event.c dxS;
   String dxT;
   private static final v dxU = new w();

   public an ash() {
      return this.dxL == null ? this.asr().ash() : this.dxL;
   }

   public boolean asi() {
      return this.dxM == null ? this.asr().asi() : this.dxM;
   }

   public boolean asj() {
      return this.dxN == null ? this.asr().asj() : this.dxN;
   }

   public boolean ask() {
      return this.dxP == null ? this.asr().ask() : this.dxP;
   }

   public boolean asl() {
      return this.dxO == null ? this.asr().asl() : this.dxO;
   }

   public boolean asm() {
      return this.dxQ == null ? this.asr().asm() : this.dxQ;
   }

   public boolean isEmpty() {
      return this.dxM == null
         && this.dxN == null
         && this.dxP == null
         && this.dxO == null
         && this.dxQ == null
         && this.dxL == null
         && this.dxR == null
         && this.dxS == null;
   }

   public a asn() {
      return this.dxR == null ? this.asr().asn() : this.dxR;
   }

   public net.minecraft.event.c aso() {
      return this.dxS == null ? this.asr().aso() : this.dxS;
   }

   public String asp() {
      return this.dxT == null ? this.asr().asp() : this.dxT;
   }

   public v b(an var1) {
      this.dxL = var1;
      return this;
   }

   public v f(Boolean var1) {
      this.dxM = var1;
      return this;
   }

   public v g(Boolean var1) {
      this.dxN = var1;
      return this;
   }

   public v h(Boolean var1) {
      this.dxP = var1;
      return this;
   }

   public v i(Boolean var1) {
      this.dxO = var1;
      return this;
   }

   public v j(Boolean var1) {
      this.dxQ = var1;
      return this;
   }

   public v a(a var1) {
      this.dxR = var1;
      return this;
   }

   public v a(net.minecraft.event.c var1) {
      this.dxS = var1;
      return this;
   }

   public v ge(String var1) {
      this.dxT = var1;
      return this;
   }

   public v b(v var1) {
      this.dxK = var1;
      return this;
   }

   public String asq() {
      if (this.isEmpty()) {
         return this.dxK != null ? this.dxK.asq() : "";
      } else {
         StringBuilder var1 = new StringBuilder();
         if (this.ash() != null) {
            var1.append(this.ash());
         }

         if (this.asi()) {
            var1.append(an.dzt);
         }

         if (this.asj()) {
            var1.append(an.dzw);
         }

         if (this.asl()) {
            var1.append(an.dzv);
         }

         if (this.asm()) {
            var1.append(an.dzs);
         }

         if (this.ask()) {
            var1.append(an.dzu);
         }

         return var1.toString();
      }
   }

   private v asr() {
      return this.dxK == null ? dxU : this.dxK;
   }

   @Override
   public String toString() {
      return "Style{hasParent="
         + (this.dxK != null)
         + ", color="
         + this.dxL
         + ", bold="
         + this.dxM
         + ", italic="
         + this.dxN
         + ", underlined="
         + this.dxO
         + ", obfuscated="
         + this.dxQ
         + ", clickEvent="
         + this.asn()
         + ", hoverEvent="
         + this.aso()
         + ", insertion="
         + this.asp()
         + "}";
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof v var3)
            ? false
            : this.asi() == var3.asi()
               && this.ash() == var3.ash()
               && this.asj() == var3.asj()
               && this.asm() == var3.asm()
               && this.ask() == var3.ask()
               && this.asl() == var3.asl()
               && (this.asn() != null ? this.asn().equals(var3.asn()) : var3.asn() == null)
               && (this.aso() != null ? this.aso().equals(var3.aso()) : var3.aso() == null)
               && (this.asp() != null ? this.asp().equals(var3.asp()) : var3.asp() == null);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.dxL.hashCode();
      var1 = 31 * var1 + this.dxM.hashCode();
      var1 = 31 * var1 + this.dxN.hashCode();
      var1 = 31 * var1 + this.dxO.hashCode();
      var1 = 31 * var1 + this.dxP.hashCode();
      var1 = 31 * var1 + this.dxQ.hashCode();
      var1 = 31 * var1 + this.dxR.hashCode();
      var1 = 31 * var1 + this.dxS.hashCode();
      return 31 * var1 + this.dxT.hashCode();
   }

   public v ass() {
      v var1 = new v();
      var1.dxM = this.dxM;
      var1.dxN = this.dxN;
      var1.dxP = this.dxP;
      var1.dxO = this.dxO;
      var1.dxQ = this.dxQ;
      var1.dxL = this.dxL;
      var1.dxR = this.dxR;
      var1.dxS = this.dxS;
      var1.dxK = this.dxK;
      var1.dxT = this.dxT;
      return var1;
   }

   public v ast() {
      v var1 = new v();
      var1.f(this.asi());
      var1.g(this.asj());
      var1.h(this.ask());
      var1.i(this.asl());
      var1.j(this.asm());
      var1.b(this.ash());
      var1.a(this.asn());
      var1.a(this.aso());
      var1.ge(this.asp());
      return var1;
   }
}
