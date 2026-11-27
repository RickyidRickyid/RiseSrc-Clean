package net.minecraft.nbt;

import com.google.common.collect.Maps;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.util.cl;

public class n extends g {
   final Map<String, g> dbG = Maps.newHashMap();

   @Override
   void a(DataOutput var1) {
      for (String var3 : this.dbG.keySet()) {
         g var4 = this.dbG.get(var3);
         a(var3, var4, var1);
      }

      var1.writeByte(0);
   }

   @Override
   void b(DataInput var1, int var2, j var3) {
      var3.v(384L);
      if (var2 > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         this.dbG.clear();

         byte var4;
         while ((var4 = b(var1, var3)) != 0) {
            String var5 = c(var1, var3);
            var3.v((long)(224 + 16 * var5.length()));
            g var6 = a(var4, var5, var1, var2 + 1, var3);
            if (this.dbG.put(var5, var6) != null) {
               var3.v(288L);
            }
         }
      }
   }

   public Set<String> afC() {
      return this.dbG.keySet();
   }

   @Override
   public byte afr() {
      return 10;
   }

   public void b(String var1, g var2) {
      this.dbG.put(var1, var2);
   }

   public void a(String var1, byte var2) {
      this.dbG.put(var1, new l(var2));
   }

   public void a(String var1, short var2) {
      this.dbG.put(var1, new y(var2));
   }

   public void B(String var1, int var2) {
      this.dbG.put(var1, new t(var2));
   }

   public void d(String var1, long var2) {
      this.dbG.put(var1, new w(var2));
   }

   public void a(String var1, float var2) {
      this.dbG.put(var1, new s(var2));
   }

   public void b(String var1, double var2) {
      this.dbG.put(var1, new q(var2));
   }

   public void R(String var1, String var2) {
      this.dbG.put(var1, new z(var2));
   }

   public void a(String var1, byte[] var2) {
      this.dbG.put(var1, new m(var2));
   }

   public void a(String var1, int[] var2) {
      this.dbG.put(var1, new u(var2));
   }

   public void o(String var1, boolean var2) {
      this.a(var1, (byte)(var2 ? 1 : 0));
   }

   public g eE(String var1) {
      return this.dbG.get(var1);
   }

   public byte eF(String var1) {
      g var2 = this.dbG.get(var1);
      return var2 != null ? var2.afr() : 0;
   }

   public boolean eG(String var1) {
      return this.dbG.containsKey(var1);
   }

   public boolean C(String var1, int var2) {
      byte var3 = this.eF(var1);
      if (var3 == var2) {
         return true;
      } else if (var2 != 99) {
         if (var3 > 0) {
         }

         return false;
      } else {
         return var3 == 1 || var3 == 2 || var3 == 3 || var3 == 4 || var3 == 5 || var3 == 6;
      }
   }

   public byte eH(String var1) {
      try {
         return !this.C(var1, 99) ? 0 : ((h)this.dbG.get(var1)).afy();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public short eI(String var1) {
      try {
         return !this.C(var1, 99) ? 0 : ((h)this.dbG.get(var1)).afx();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public int eJ(String var1) {
      try {
         return !this.C(var1, 99) ? 0 : ((h)this.dbG.get(var1)).afw();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public long eK(String var1) {
      try {
         return !this.C(var1, 99) ? 0L : ((h)this.dbG.get(var1)).afv();
      } catch (ClassCastException var3) {
         return 0L;
      }
   }

   public float eL(String var1) {
      try {
         return !this.C(var1, 99) ? 0.0F : ((h)this.dbG.get(var1)).afA();
      } catch (ClassCastException var3) {
         return 0.0F;
      }
   }

   public double eM(String var1) {
      try {
         return !this.C(var1, 99) ? 0.0 : ((h)this.dbG.get(var1)).afz();
      } catch (ClassCastException var3) {
         return 0.0;
      }
   }

   public String eN(String var1) {
      try {
         return !this.C(var1, 8) ? "" : this.dbG.get(var1).afu();
      } catch (ClassCastException var3) {
         return "";
      }
   }

   public byte[] eO(String var1) {
      try {
         return !this.C(var1, 7) ? new byte[0] : ((m)this.dbG.get(var1)).afB();
      } catch (ClassCastException var3) {
         throw new cl(this.a(var1, 7, var3));
      }
   }

   public int[] eP(String var1) {
      try {
         return !this.C(var1, 11) ? new int[0] : ((u)this.dbG.get(var1)).afD();
      } catch (ClassCastException var3) {
         throw new cl(this.a(var1, 11, var3));
      }
   }

   public n eQ(String var1) {
      try {
         return !this.C(var1, 10) ? new n() : (n)this.dbG.get(var1);
      } catch (ClassCastException var3) {
         throw new cl(this.a(var1, 10, var3));
      }
   }

   public v D(String var1, int var2) {
      try {
         if (this.eF(var1) != 9) {
            return new v();
         } else {
            v var3 = (v)this.dbG.get(var1);
            return var3.afE() > 0 && var3.afF() != var2 ? new v() : var3;
         }
      } catch (ClassCastException var4) {
         throw new cl(this.a(var1, 9, var4));
      }
   }

   public boolean eR(String var1) {
      return this.eH(var1) != 0;
   }

   public void eS(String var1) {
      this.dbG.remove(var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("{");

      for (Entry var3 : this.dbG.entrySet()) {
         if (var1.length() != 1) {
            var1.append(',');
         }

         var1.append((String)var3.getKey()).append(':').append(var3.getValue());
      }

      return var1.append('}').toString();
   }

   @Override
   public boolean aft() {
      return this.dbG.isEmpty();
   }

   private net.minecraft.crash.a a(String var1, int var2, ClassCastException var3) {
      net.minecraft.crash.a var4 = net.minecraft.crash.a.a(var3, "Reading NBT data");
      net.minecraft.crash.i var5 = var4.y("Corrupt NBT tag", 1);
      var5.a("Tag type found", new o(this, var1));
      var5.a("Tag type expected", new p(this, var2));
      var5.b("Tag name", var1);
      return var4;
   }

   @Override
   public g afs() {
      n var1 = new n();

      for (String var3 : this.dbG.keySet()) {
         var1.b(var3, this.dbG.get(var3).afs());
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(var1)) {
         n var2 = (n)var1;
         return this.dbG.entrySet().equals(var2.dbG.entrySet());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.dbG.hashCode();
   }

   private static void a(String var0, g var1, DataOutput var2) {
      var2.writeByte(var1.afr());
      if (var1.afr() != 0) {
         var2.writeUTF(var0);
         var1.a(var2);
      }
   }

   private static byte b(DataInput var0, j var1) {
      return var0.readByte();
   }

   private static String c(DataInput var0, j var1) {
      return var0.readUTF();
   }

   static g a(byte var0, String var1, DataInput var2, int var3, j var4) {
      g var5 = g.b(var0);

      try {
         var5.b(var2, var3, var4);
         return var5;
      } catch (IOException var9) {
         net.minecraft.crash.a var7 = net.minecraft.crash.a.a(var9, "Loading NBT data");
         net.minecraft.crash.i var8 = var7.eb("NBT Tag");
         var8.b("Tag name", var1);
         var8.b("Tag type", var0);
         throw new cl(var7);
      }
   }

   public void w(n var1) {
      for (String var3 : var1.dbG.keySet()) {
         g var4 = var1.dbG.get(var3);
         if (var4.afr() == 10) {
            if (this.C(var3, 10)) {
               n var5 = this.eQ(var3);
               var5.w((n)var4);
            } else {
               this.b(var3, var4.afs());
            }
         } else {
            this.b(var3, var4.afs());
         }
      }
   }
}
