package hackclient.rise;

import java.awt.image.BufferedImage;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import nl.Loader;
import nl.hidden.Hidden0;

public class bq extends am {
   public static String o0Oo000O0oO;
   public static int fD;
   public BufferedImage fP;
   public List<Integer> fM;
   @EventLink
   public dk<fh> fT;
   public int[] fO;
   public static Object[] Oo0o00000O00;
   public int fJ;
   public long fI;
   public static int fC;
   public String eZ;
   @EventLink
   public dk<ft> fS;
   public int fb;
   public volatile boolean eF;
   public String fc;
   public List<byte[]> fL;
   @EventLink
   public dk<es> fR;
   public static int fF;
   public static String[] O0OoOO0OOOOO;
   public int fK;
   private static int[] ooo00oo0Ooo0;
   public static Object oO00O0OO0ooO;
   public BufferedImage fQ;
   public String fH;
   public static float fE;
   public static int fG;
   public IntBuffer fN;
   public static int fB;
   public long fa;
   public static String[] 0oOOoOo0O00O;
   public static Object[] 0OOOoo00o0;
   private static int o0o000o0O0o0;
   private static boolean oOo00Oo0OOo0;

   public native void b(fh var1);

   public synchronized native void a(String var1, int var2, String var3);

   public native byte[] a(BufferedImage var1);

   public native void a(List var1, List var2, String var3, String var4, String var5, int var6);

   public native byte[] a(List<byte[]> var1, List<Integer> var2);

   public synchronized native void bv();

   static {
      Loader.registerNativesForClass(3, bq.class);
      Hidden0.special_clinit_3_60(bq.class);
   }

   public native void a(ft var1);

   private static native void _OOOoo00o0/* $VF was: 0OOOoo00o0*/();

   public native void a(String var1, byte[] var2, String var3, String var4, int var5);

   public bq() {
      int var2 = -966535480;
      super();
      this.fL = new ArrayList<>();
      this.fM = new ArrayList<>();
      this.fR = this::b;
      this.fS = this::a;
      this.fT = this::b;
   }

   public static native String h(String var0);

   public static native String o0Oo000O0oO(int var0, String var1);

   public native void bL();

   public native void b(es var1);
}
