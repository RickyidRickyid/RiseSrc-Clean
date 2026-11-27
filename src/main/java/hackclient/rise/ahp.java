package hackclient.rise;

public class ahp {
   public static final float aQr = (float) Math.PI;
   public static final float aQs = (float) (Math.PI / 180.0);
   public static final float aQt = 180.0F / (float)Math.PI;
   public static final float[] aQu = new float[361];
   public static final float[] aQv = new float[361];

   public static int C(float var0) {
      return (int)(var0 % 360.0F + 360.0F) % 360;
   }

   static {
      for (int var0 = 0; var0 <= 360; var0++) {
         aQu[var0] = net.minecraft.util.bt.bB((float)var0 * (float) (Math.PI / 180.0));
         aQv[var0] = net.minecraft.util.bt.bx((float)var0 * (float) (Math.PI / 180.0));
      }
   }
}
