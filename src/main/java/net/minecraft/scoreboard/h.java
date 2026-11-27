package net.minecraft.scoreboard;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Set;
import net.minecraft.util.an;

public class h extends l {
   private final i dnf;
   private final String dng;
   private final Set<String> dnh = Sets.newHashSet();
   private String dni;
   private String dnj = "";
   private String dnk = "";
   private boolean dnl = true;
   private boolean dnm = true;
   private m dnn = m.dnC;
   private m dno = m.dnC;
   private an dnp = an.dzx;

   public h(i var1, String var2) {
      this.dnf = var1;
      this.dng = var2;
      this.dni = var2;
   }

   @Override
   public String alc() {
      return this.dng;
   }

   public String aiI() {
      return this.dni;
   }

   public void fo(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Name cannot be null");
      } else {
         this.dni = var1;
         this.dnf.c(this);
      }
   }

   @Override
   public Collection<String> ald() {
      return this.dnh;
   }

   public String ale() {
      return this.dnj;
   }

   public void fp(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Prefix cannot be null");
      } else {
         this.dnj = var1;
         this.dnf.c(this);
      }
   }

   public String alf() {
      return this.dnk;
   }

   public void fq(String var1) {
      this.dnk = var1;
      this.dnf.c(this);
   }

   @Override
   public String formatString(String var1) {
      return this.ale() + var1 + this.alf();
   }

   public static String a(l var0, String var1) {
      return var0 == null ? var1 : var0.formatString(var1);
   }

   @Override
   public boolean alg() {
      return this.dnl;
   }

   public void cc(boolean var1) {
      this.dnl = var1;
      this.dnf.c(this);
   }

   @Override
   public boolean alh() {
      return this.dnm;
   }

   public void cd(boolean var1) {
      this.dnm = var1;
      this.dnf.c(this);
   }

   @Override
   public m ali() {
      return this.dnn;
   }

   @Override
   public m alj() {
      return this.dno;
   }

   public void a(m var1) {
      this.dnn = var1;
      this.dnf.c(this);
   }

   public void b(m var1) {
      this.dno = var1;
      this.dnf.c(this);
   }

   public int alk() {
      byte var1 = 0;
      if (this.alg()) {
         var1 |= 1;
      }

      if (this.alh()) {
         var1 |= 2;
      }

      return var1;
   }

   public void gX(int var1) {
      this.cc((var1 & 1) > 0);
      this.cd((var1 & 2) > 0);
   }

   public void a(an var1) {
      this.dnp = var1;
   }

   public an all() {
      return this.dnp;
   }
}
