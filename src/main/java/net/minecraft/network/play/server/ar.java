package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.util.Vec3;

public class ar implements Packet<net.minecraft.network.play.a> {
   public double gW;
   public double gX;
   public double gY;
   private float dgV;
   private List<net.minecraft.util.b> dgW;
   private float dgX;
   private float dgY;
   private float dgZ;

   public ar() {
   }

   public ar(double var1, double var3, double var5, float var7, List<net.minecraft.util.b> var8, Vec3 var9) {
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
      this.dgV = var7;
      this.dgW = Lists.newArrayList(var8);
      if (var9 != null) {
         this.dgX = (float)var9.dDW;
         this.dgY = (float)var9.dDX;
         this.dgZ = (float)var9.dDY;
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.gW = (double)var1.readFloat();
      this.gX = (double)var1.readFloat();
      this.gY = (double)var1.readFloat();
      this.dgV = var1.readFloat();
      int var2 = var1.readInt();
      this.dgW = Lists.newArrayListWithCapacity(var2);
      int var3 = (int)this.gW;
      int var4 = (int)this.gX;
      int var5 = (int)this.gY;

      for (int var6 = 0; var6 < var2; var6++) {
         int var7 = var1.readByte() + var3;
         int var8 = var1.readByte() + var4;
         int var9 = var1.readByte() + var5;
         this.dgW.add(new net.minecraft.util.b(var7, var8, var9));
      }

      this.dgX = var1.readFloat();
      this.dgY = var1.readFloat();
      this.dgZ = var1.readFloat();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeFloat((float)this.gW);
      var1.writeFloat((float)this.gX);
      var1.writeFloat((float)this.gY);
      var1.writeFloat(this.dgV);
      var1.writeInt(this.dgW.size());
      int var2 = (int)this.gW;
      int var3 = (int)this.gX;
      int var4 = (int)this.gY;

      for (net.minecraft.util.b var6 : this.dgW) {
         int var7 = var6.xf() - var2;
         int var8 = var6.xg() - var3;
         int var9 = var6.xj() - var4;
         var1.writeByte(var7);
         var1.writeByte(var8);
         var1.writeByte(var9);
      }

      var1.writeFloat(this.dgX);
      var1.writeFloat(this.dgY);
      var1.writeFloat(this.dgZ);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public float ahY() {
      return this.dgX;
   }

   public float ahZ() {
      return this.dgY;
   }

   public float aia() {
      return this.dgZ;
   }

   public double getX() {
      return this.gW;
   }

   public double getY() {
      return this.gX;
   }

   public double getZ() {
      return this.gY;
   }

   public float getStrength() {
      return this.dgV;
   }

   public List<net.minecraft.util.b> aib() {
      return this.dgW;
   }
}
