package hackclient.rise;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

public class ahj {
   public static final int aNu = 18;
   public static final int aNv = 0;
   public static final int aNw = 0;
   public static final int aNx = 1;
   public static final int aNy = 2;
   public static final int aNz = 3;
   public static final int aNA = 4;
   public static final int aNB = 5;
   public static final int aNC = 6;
   public static final int aND = 7;
   public static final int aNE = 8;
   public static final int aNF = 9;
   public static final int aNG = 10;
   public static final int aNH = 11;
   public static final int aNI = 12;
   public static final int aNJ = 13;
   public static final int aNK = 14;
   public static final int aNL = 15;
   public static final int aNM = 16;
   public static final int aNN = 17;
   public static final int aNO = 18;
   public static final int aNP = 19;
   public static final int aNQ = 20;
   public static final int aNR = 21;
   public static final int aNS = 22;
   public static final int aNT = 23;
   public static final int aNU = 24;
   public static final int aNV = 25;
   public static final int aNW = 26;
   public static final int aNX = 27;
   public static final int aNY = 28;
   public static final int aNZ = 29;
   public static final int aOa = 30;
   public static final int aOb = 31;
   public static final int aOc = 32;
   public static final int aOd = 33;
   public static final int aOe = 34;
   public static final int aOf = 35;
   public static final int aOg = 36;
   public static final int aOh = 37;
   public static final int aOi = 38;
   public static final int aOj = 39;
   public static final int aOk = 40;
   public static final int aOl = 41;
   public static final int aOm = 42;
   public static final int aOn = 43;
   public static final int aOo = 44;
   public static final int aOp = 45;
   public static final int aOq = 46;
   public static final int aOr = 47;
   public static final int aOs = 48;
   public static final int aOt = 49;
   public static final int aOu = 50;
   public static final int aOv = 51;
   public static final int aOw = 52;
   public static final int aOx = 53;
   public static final int aOy = 54;
   public static final int aOz = 55;
   public static final int aOA = 56;
   public static final int aOB = 57;
   public static final int aOC = 58;
   public static final int aOD = 59;
   public static final int aOE = 60;
   public static final int aOF = 61;
   public static final int aOG = 62;
   public static final int aOH = 63;
   public static final int aOI = 64;
   public static final int aOJ = 65;
   public static final int aOK = 66;
   public static final int aOL = 67;
   public static final int aOM = 68;
   public static final int aON = 69;
   public static final int aOO = 70;
   public static final int aOP = 71;
   public static final int aOQ = 72;
   public static final int aOR = 73;
   public static final int aOS = 74;
   public static final int aOT = 75;
   public static final int aOU = 76;
   public static final int aOV = 77;
   public static final int aOW = 78;
   public static final int aOX = 79;
   public static final int aOY = 80;
   public static final int aOZ = 81;
   public static final int aPa = 82;
   public static final int aPb = 83;
   public static final int aPc = 87;
   public static final int aPd = 88;
   public static final int aPe = 100;
   public static final int aPf = 101;
   public static final int aPg = 102;
   public static final int aPh = 103;
   public static final int aPi = 104;
   public static final int aPj = 105;
   public static final int aPk = 112;
   public static final int aPl = 113;
   public static final int aPm = 121;
   public static final int aPn = 123;
   public static final int aPo = 125;
   public static final int aPp = 141;
   public static final int aPq = 144;
   public static final int aPr = 145;
   public static final int aPs = 146;
   public static final int aPt = 147;
   public static final int aPu = 148;
   public static final int aPv = 149;
   public static final int aPw = 150;
   public static final int aPx = 151;
   public static final int aPy = 156;
   public static final int aPz = 157;
   public static final int aPA = 167;
   public static final int aPB = 179;
   public static final int aPC = 181;
   public static final int aPD = 183;
   public static final int aPE = 184;
   public static final int aPF = 196;
   public static final int aPG = 197;
   public static final int aPH = 199;
   public static final int aPI = 200;
   public static final int aPJ = 201;
   public static final int aPK = 203;
   public static final int aPL = 205;
   public static final int aPM = 207;
   public static final int aPN = 208;
   public static final int aPO = 209;
   public static final int aPP = 210;
   public static final int aPQ = 211;
   public static final int aPR = 218;
   public static final int aPS = 219;
   public static final int aPT = 220;
   public static final int aPU = 221;
   public static final int aPV = 222;
   public static final int aPW = 223;
   public static final int aPX = 224;
   public static final int aPY = 225;
   public static final int aPZ = 226;
   public static final int aQa = 227;
   public static final int aQb = 228;
   public static final int aQc = 229;
   private static final String[] aQd = new String[256];
   private static final Map<String, Integer> aQe = new HashMap<>(253);

   public static synchronized String au(int var0) {
      return aQd[var0];
   }

   public static synchronized int ce(String var0) {
      Integer var1 = aQe.get(var0);
      return var1 == null ? 0 : var1;
   }

   static {
      Field[] var0 = ahj.class.getFields();

      try {
         for (Field var4 : var0) {
            if (Modifier.isStatic(var4.getModifiers())
               && Modifier.isPublic(var4.getModifiers())
               && Modifier.isFinal(var4.getModifiers())
               && var4.getType().equals(int.class)
               && var4.getName().startsWith("INPUT_")
               && !var4.getName().endsWith("WIN")) {
               int var5 = var4.getInt(null);
               String var6 = var4.getName().substring(10);
               aQd[var5] = var6;
               aQe.put(var6, var5);
            }
         }
      } catch (Exception var7) {
      }
   }
}
