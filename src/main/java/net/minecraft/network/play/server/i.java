package net.minecraft.network.play.server;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.Set;
import net.minecraft.network.Packet;

public class i implements Packet<net.minecraft.network.play.a> {
   public double x;
   public double y;
   public double z;
   public float gZ;
   public float ha;
   public Set<j> dfB;
   public int dfC;

   public i() {
   }

   public i(double var1, double var3, double var5, float var7, float var8, Set<j> var9) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.gZ = var7;
      this.ha = var8;
      this.dfB = var9;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.x = var1.readDouble();
      this.y = var1.readDouble();
      this.z = var1.readDouble();
      this.gZ = var1.readFloat();
      this.ha = var1.readFloat();
      this.dfB = j.gv(var1.readUnsignedByte());
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
         this.dfC = var1.agi();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeDouble(this.x);
      var1.writeDouble(this.y);
      var1.writeDouble(this.z);
      var1.writeFloat(this.gZ);
      var1.writeFloat(this.ha);
      var1.writeByte(j.b(this.dfB));
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double getZ() {
      return this.z;
   }

   public float getYaw() {
      return this.gZ;
   }

   public float getPitch() {
      return this.ha;
   }

   public Set<j> ahd() {
      return this.dfB;
   }
}
