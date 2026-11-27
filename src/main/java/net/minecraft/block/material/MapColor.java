package net.minecraft.block.material;

public class MapColor {
   public static final MapColor[] bgZ = new MapColor[64];
   public static final MapColor bha = new MapColor(0, 0);
   public static final MapColor bhb = new MapColor(1, 8368696);
   public static final MapColor bhc = new MapColor(2, 16247203);
   public static final MapColor bhd = new MapColor(3, 13092807);
   public static final MapColor bhe = new MapColor(4, 16711680);
   public static final MapColor bhf = new MapColor(5, 10526975);
   public static final MapColor bhg = new MapColor(6, 10987431);
   public static final MapColor bhh = new MapColor(7, 31744);
   public static final MapColor bhi = new MapColor(8, 16777215);
   public static final MapColor bhj = new MapColor(9, 10791096);
   public static final MapColor bhk = new MapColor(10, 9923917);
   public static final MapColor bhl = new MapColor(11, 7368816);
   public static final MapColor bhm = new MapColor(12, 4210943);
   public static final MapColor bhn = new MapColor(13, 9402184);
   public static final MapColor bho = new MapColor(14, 16776437);
   public static final MapColor bhp = new MapColor(15, 14188339);
   public static final MapColor bhq = new MapColor(16, 11685080);
   public static final MapColor bhr = new MapColor(17, 6724056);
   public static final MapColor bhs = new MapColor(18, 15066419);
   public static final MapColor bht = new MapColor(19, 8375321);
   public static final MapColor bhu = new MapColor(20, 15892389);
   public static final MapColor bhv = new MapColor(21, 5000268);
   public static final MapColor bhw = new MapColor(22, 10066329);
   public static final MapColor bhx = new MapColor(23, 5013401);
   public static final MapColor bhy = new MapColor(24, 8339378);
   public static final MapColor bhz = new MapColor(25, 3361970);
   public static final MapColor bhA = new MapColor(26, 6704179);
   public static final MapColor bhB = new MapColor(27, 6717235);
   public static final MapColor bhC = new MapColor(28, 10040115);
   public static final MapColor bhD = new MapColor(29, 1644825);
   public static final MapColor bhE = new MapColor(30, 16445005);
   public static final MapColor bhF = new MapColor(31, 6085589);
   public static final MapColor bhG = new MapColor(32, 4882687);
   public static final MapColor bhH = new MapColor(33, 55610);
   public static final MapColor bhI = new MapColor(34, 8476209);
   public static final MapColor bhJ = new MapColor(35, 7340544);
   public int bhK;
   public final int bhL;

   private MapColor(int var1, int var2) {
      if (var1 >= 0 && var1 <= 63) {
         this.bhL = var1;
         this.bhK = var2;
         bgZ[var1] = this;
      } else {
         throw new IndexOutOfBoundsException("Map colour ID must be between 0 and 63 (inclusive)");
      }
   }

   public int bu(int var1) {
      short var2 = 220;
      if (var1 == 3) {
         var2 = 135;
      }

      if (var1 == 2) {
         var2 = 255;
      }

      if (var1 == 0) {
         var2 = 180;
      }

      int var3 = (this.bhK >> 16 & 0xFF) * var2 / 255;
      int var4 = (this.bhK >> 8 & 0xFF) * var2 / 255;
      int var5 = (this.bhK & 0xFF) * var2 / 255;
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }
}
