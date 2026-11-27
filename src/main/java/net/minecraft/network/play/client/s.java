package net.minecraft.network.play.client;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class s implements Packet<net.minecraft.network.play.b> {
   private int cWb;
   private short deT;
   private boolean deU;

   public s() {
   }

   public s(int var1, short var2, boolean var3) {
      this.cWb = var1;
      this.deT = var2;
      this.deU = var3;
   }

   public s(int var1, boolean var2) {
      this.cWb = var1;
      this.deU = var2;
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   @Override
   public void a(ak var1) {
      this.cWb = var1.readByte();
      this.deT = var1.readShort();
      this.deU = var1.readByte() != 0;
   }

   @Override
   public void b(ak var1) {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)) {
         var1.writeInt(this.cWb);
      } else {
         var1.writeByte(this.cWb);
         var1.writeShort(this.deT);
         var1.writeByte(this.deU ? 1 : 0);
      }
   }

   public int getWindowId() {
      return this.cWb;
   }

   public short getUid() {
      return this.deT;
   }

   @Generated
   public void setWindowId(int var1) {
      this.cWb = var1;
   }

   @Generated
   public void setUid(short var1) {
      this.deT = var1;
   }

   @Generated
   public void setAccepted(boolean var1) {
      this.deU = var1;
   }
}
