package net.minecraft.network.play.server;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.network.Packet;

public class bc implements Packet<net.minecraft.network.play.a> {
   public int cWb;
   public short deR;
   public boolean deU;

   public bc() {
   }

   public bc(int var1, short var2, boolean var3) {
      this.cWb = var1;
      this.deR = var2;
      this.deU = var3;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)) {
         this.cWb = var1.readInt();
      } else {
         this.cWb = var1.readUnsignedByte();
         this.deR = var1.readShort();
         this.deU = var1.readBoolean();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.cWb);
      var1.writeShort(this.deR);
      var1.writeBoolean(this.deU);
   }

   public int getWindowId() {
      return this.cWb;
   }

   public short getActionNumber() {
      return this.deR;
   }

   public boolean aiv() {
      return this.deU;
   }
}
