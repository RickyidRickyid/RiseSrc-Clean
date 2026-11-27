package hackclient.rise;

import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class Event_et extends Event_dh {
   private final World jH;
   private final Block jI;
   private final net.minecraft.util.b jJ;
   private AxisAlignedBB jK;
   private final AxisAlignedBB jL;

   @Generated
   public World df() {
      return this.jH;
   }

   @Generated
   public Block dg() {
      return this.jI;
   }

   @Generated
   public net.minecraft.util.b dh() {
      return this.jJ;
   }

   @Generated
   public AxisAlignedBB di() {
      return this.jK;
   }

   @Generated
   public AxisAlignedBB dj() {
      return this.jL;
   }

   @Generated
   public void a(AxisAlignedBB var1) {
      this.jK = var1;
   }

   @Generated
   public Event_et(World var1, Block var2, net.minecraft.util.b var3, AxisAlignedBB var4, AxisAlignedBB var5) {
      this.jH = var1;
      this.jI = var2;
      this.jJ = var3;
      this.jK = var4;
      this.jL = var5;
   }
}
