package hackclient.rise;

import net.minecraft.util.Vec3i;

public class aig extends Vec3i {
   public aig(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public aig(double var1, double var3, double var5) {
      super(var1, var3, var5);
   }

   public aig(Vec3i var1) {
      super(var1.xf(), var1.xg(), var1.xj());
   }
}
