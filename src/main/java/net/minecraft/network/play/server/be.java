package net.minecraft.network.play.server;

import java.util.Collection;
import net.minecraft.network.Packet;
import net.minecraft.util.dc;

public class be implements Packet<net.minecraft.network.play.a> {
   private int dhB;
   private byte dhC;
   private dc[] dhD;
   private int dhE;
   private int dhF;
   private int dhG;
   private int dhH;
   private byte[] dhI;

   public be() {
   }

   public be(int var1, byte var2, Collection<dc> var3, byte[] var4, int var5, int var6, int var7, int var8) {
      this.dhB = var1;
      this.dhC = var2;
      this.dhD = var3.toArray(new dc[0]);
      this.dhE = var5;
      this.dhF = var6;
      this.dhG = var7;
      this.dhH = var8;
      this.dhI = new byte[var7 * var8];

      for (int var9 = 0; var9 < var7; var9++) {
         for (int var10 = 0; var10 < var8; var10++) {
            this.dhI[var9 + var10 * var7] = var4[var5 + var9 + (var6 + var10) * 128];
         }
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dhB = var1.agi();
      this.dhC = var1.readByte();
      this.dhD = new dc[var1.agi()];

      for (int var2 = 0; var2 < this.dhD.length; var2++) {
         short var3 = (short)var1.readByte();
         this.dhD[var2] = new dc((byte)(var3 >> 4 & 15), var1.readByte(), var1.readByte(), (byte)(var3 & 15));
      }

      this.dhG = var1.readUnsignedByte();
      if (this.dhG > 0) {
         this.dhH = var1.readUnsignedByte();
         this.dhE = var1.readUnsignedByte();
         this.dhF = var1.readUnsignedByte();
         this.dhI = var1.agf();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.dhB);
      var1.writeByte(this.dhC);
      var1.gr(this.dhD.length);

      for (dc var5 : this.dhD) {
         var1.writeByte((var5.auF() & 15) << 4 | var5.auI() & 15);
         var1.writeByte(var5.auG());
         var1.writeByte(var5.auH());
      }

      var1.writeByte(this.dhG);
      if (this.dhG > 0) {
         var1.writeByte(this.dhH);
         var1.writeByte(this.dhE);
         var1.writeByte(this.dhF);
         var1.k(this.dhI);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public int getMapId() {
      return this.dhB;
   }

   public void c(net.minecraft.world.storage.f var1) {
      var1.dWA = this.dhC;
      var1.dWE.clear();

      for (int var2 = 0; var2 < this.dhD.length; var2++) {
         dc var3 = this.dhD[var2];
         var1.dWE.put("icon-" + var2, var3);
      }

      for (int var4 = 0; var4 < this.dhG; var4++) {
         for (int var5 = 0; var5 < this.dhH; var5++) {
            var1.dWB[this.dhE + var4 + (this.dhF + var5) * 128] = this.dhI[var4 + var5 * this.dhG];
         }
      }
   }
}
