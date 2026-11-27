package net.minecraft.client.renderer.culling;

import net.minecraft.util.AxisAlignedBB;

public interface ICamera {
   boolean k(AxisAlignedBB var1);

   void setPosition(double var1, double var3, double var5);
}
