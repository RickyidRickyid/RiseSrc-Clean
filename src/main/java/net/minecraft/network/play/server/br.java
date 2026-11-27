package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.util.Collection;
import net.minecraft.network.Packet;

public class br implements Packet<net.minecraft.network.play.a> {
   private String dik = "";
   private String dil = "";
   private String dim = "";
   private String din = "";
   private String dio = net.minecraft.scoreboard.m.dnC.dnH;
   private int dip = -1;
   private final Collection<String> diq = Lists.newArrayList();
   private int dir;
   private int dis;

   public br() {
   }

   public br(net.minecraft.scoreboard.h var1, int var2) {
      this.dik = var1.alc();
      this.dir = var2;
      if (var2 == 0 || var2 == 2) {
         this.dil = var1.aiI();
         this.dim = var1.ale();
         this.din = var1.alf();
         this.dis = var1.alk();
         this.dio = var1.ali().dnH;
         this.dip = var1.all().ath();
      }

      if (var2 == 0) {
         this.diq.addAll(var1.ald());
      }
   }

   public br(net.minecraft.scoreboard.h var1, Collection<String> var2, int var3) {
      if (var3 != 3 && var3 != 4) {
         throw new IllegalArgumentException("Method must be join or leave for player constructor");
      } else if (var2 != null && !var2.isEmpty()) {
         this.dir = var3;
         this.dik = var1.alc();
         this.diq.addAll(var2);
      } else {
         throw new IllegalArgumentException("Players cannot be null/empty");
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dik = var1.gs(16);
      this.dir = var1.readByte();
      if (this.dir == 0 || this.dir == 2) {
         this.dil = var1.gs(32);
         this.dim = var1.gs(16);
         this.din = var1.gs(16);
         this.dis = var1.readByte();
         this.dio = var1.gs(32);
         this.dip = var1.readByte();
      }

      if (this.dir == 0 || this.dir == 3 || this.dir == 4) {
         int var2 = var1.agi();

         for (int var3 = 0; var3 < var2; var3++) {
            this.diq.add(var1.gs(40));
         }
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.eV(this.dik);
      var1.writeByte(this.dir);
      if (this.dir == 0 || this.dir == 2) {
         var1.eV(this.dil);
         var1.eV(this.dim);
         var1.eV(this.din);
         var1.writeByte(this.dis);
         var1.eV(this.dio);
         var1.writeByte(this.dip);
      }

      if (this.dir == 0 || this.dir == 3 || this.dir == 4) {
         var1.gr(this.diq.size());

         for (String var3 : this.diq) {
            var1.eV(var3);
         }
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public String aiI() {
      return this.aiP();
   }

   public String getDisplayName() {
      return this.aiQ();
   }

   public String aiJ() {
      return this.aiR();
   }

   public String aiK() {
      return this.aiS();
   }

   public Collection<String> aiL() {
      return this.aiT();
   }

   public int getAction() {
      return this.aiU();
   }

   public int aiM() {
      return this.aiV();
   }

   public int aiN() {
      return this.aiW();
   }

   public String aiO() {
      return this.aiX();
   }

   public String aiP() {
      return this.dik;
   }

   public String aiQ() {
      return this.dil;
   }

   public String aiR() {
      return this.dim;
   }

   public String aiS() {
      return this.din;
   }

   public Collection<String> aiT() {
      return this.diq;
   }

   public int aiU() {
      return this.dir;
   }

   public int aiV() {
      return this.dis;
   }

   public int aiW() {
      return this.dip;
   }

   public String aiX() {
      return this.dio;
   }
}
