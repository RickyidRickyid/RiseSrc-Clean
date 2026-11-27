package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import net.minecraft.nbt.y;
import net.minecraft.world.ah;

public class h {
   private final d dWK;
   protected Map<String, ah> dWL = Maps.newHashMap();
   private final List<ah> dWM = Lists.newArrayList();
   private final Map<String, Short> dWN = Maps.newHashMap();

   public h(d var1) {
      this.dWK = var1;
      this.aAo();
   }

   public ah e(Class<? extends ah> var1, String var2) {
      ah var3 = this.dWL.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         if (this.dWK != null) {
            try {
               File var4 = this.dWK.gQ(var2);
               if (var4 != null && var4.exists()) {
                  try {
                     var3 = (ah)var1.getConstructor(String.class).newInstance(var2);
                  } catch (Exception var7) {
                     throw new RuntimeException("Failed to instantiate " + var1.toString(), var7);
                  }

                  FileInputStream var5 = new FileInputStream(var4);
                  net.minecraft.nbt.n var6 = net.minecraft.nbt.a.f(var5);
                  var5.close();
                  var3.a(var6.eQ("data"));
               }
            } catch (Exception var8) {
               var8.printStackTrace();
            }
         }

         if (var3 != null) {
            this.dWL.put(var2, var3);
            this.dWM.add(var3);
         }

         return var3;
      }
   }

   public void b(String var1, ah var2) {
      if (this.dWL.containsKey(var1)) {
         this.dWM.remove(this.dWL.remove(var1));
      }

      this.dWL.put(var1, var2);
      this.dWM.add(var2);
   }

   public void aAn() {
      for (int var1 = 0; var1 < this.dWM.size(); var1++) {
         ah var2 = this.dWM.get(var1);
         if (var2.awT()) {
            this.a(var2);
            var2.cv(false);
         }
      }
   }

   private void a(ah var1) {
      if (this.dWK != null) {
         try {
            File var2 = this.dWK.gQ(var1.dHj);
            if (var2 != null) {
               net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
               var1.b(var3);
               net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
               var4.b("data", var3);
               FileOutputStream var5 = new FileOutputStream(var2);
               net.minecraft.nbt.a.a(var4, var5);
               var5.close();
            }
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }
   }

   private void aAo() {
      try {
         this.dWN.clear();
         if (this.dWK == null) {
            return;
         }

         File var1 = this.dWK.gQ("idcounts");
         if (var1 != null && var1.exists()) {
            DataInputStream var2 = new DataInputStream(new FileInputStream(var1));
            net.minecraft.nbt.n var3 = net.minecraft.nbt.a.a(var2);
            var2.close();

            for (String var5 : var3.afC()) {
               if (var3.eE(var5) instanceof y var7) {
                  short var8 = var7.afx();
                  this.dWN.put(var5, var8);
               }
            }
         }
      } catch (Exception var9) {
         var9.printStackTrace();
      }
   }

   public int gC(String var1) {
      Short var2 = this.dWN.get(var1);
      if (var2 == null) {
         var2 = (short)0;
      } else {
         var2 = (short)(var2 + 1);
      }

      this.dWN.put(var1, var2);
      if (this.dWK == null) {
         return var2;
      } else {
         try {
            File var3 = this.dWK.gQ("idcounts");
            if (var3 != null) {
               net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();

               for (String var6 : this.dWN.keySet()) {
                  short var7 = this.dWN.get(var6);
                  var4.a(var6, var7);
               }

               DataOutputStream var10 = new DataOutputStream(new FileOutputStream(var3));
               net.minecraft.nbt.a.a(var4, (DataOutput)var10);
               var10.close();
            }
         } catch (Exception var8) {
            var8.printStackTrace();
         }

         return var2;
      }
   }
}
