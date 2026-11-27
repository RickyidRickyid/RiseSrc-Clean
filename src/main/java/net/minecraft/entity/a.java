package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.ak;
import net.minecraft.util.cl;
import net.minecraft.util.cn;
import org.apache.commons.lang3.ObjectUtils;

public class a {
   private final Entity cuG;
   private boolean cuH = true;
   private static final Map<Class<?>, Integer> cuI = Maps.newHashMap();
   private final Map<Integer, b> cuJ = Maps.newHashMap();
   private boolean cuK;
   private final ReadWriteLock cuL = new ReentrantReadWriteLock();
   public net.minecraft.world.biome.j cuM = net.minecraft.world.biome.j.dJw;
   public net.minecraft.util.b cuN = net.minecraft.util.b.dxd;

   public a(Entity var1) {
      this.cuG = var1;
   }

   public <T> void a(int var1, T var2) {
      Integer var3 = cuI.get(var2.getClass());
      if (var3 == null) {
         throw new IllegalArgumentException("Unknown data type: " + var2.getClass());
      } else if (var1 > 31) {
         throw new IllegalArgumentException("Data value id is too big with " + var1 + "! (Max is 31)");
      } else if (this.cuJ.containsKey(var1)) {
         throw new IllegalArgumentException("Duplicate id value for " + var1 + "!");
      } else {
         b var4 = new b(var3, var1, var2);
         this.cuL.writeLock().lock();
         this.cuJ.put(var1, var4);
         this.cuL.writeLock().unlock();
         this.cuH = false;
      }
   }

   public void ao(int var1, int var2) {
      b var3 = new b(var2, var1, null);
      this.cuL.writeLock().lock();
      this.cuJ.put(var1, var3);
      this.cuL.writeLock().unlock();
      this.cuH = false;
   }

   public byte el(int var1) {
      return (Byte)this.er(var1).TY();
   }

   public short em(int var1) {
      return (Short)this.er(var1).TY();
   }

   public int en(int var1) {
      return (Integer)this.er(var1).TY();
   }

   public float eo(int var1) {
      return (Float)this.er(var1).TY();
   }

   public String ep(int var1) {
      return (String)this.er(var1).TY();
   }

   public ItemStack eq(int var1) {
      return (ItemStack)this.er(var1).TY();
   }

   private b er(int var1) {
      this.cuL.readLock().lock();

      b var2;
      try {
         var2 = this.cuJ.get(var1);
      } catch (Throwable var6) {
         net.minecraft.crash.a var4 = net.minecraft.crash.a.a(var6, "Getting synched entity data");
         net.minecraft.crash.i var5 = var4.eb("Synched entity data");
         var5.b("Data ID", var1);
         throw new cl(var4);
      }

      this.cuL.readLock().unlock();
      return var2;
   }

   public cn es(int var1) {
      return (cn)this.er(var1).TY();
   }

   public <T> void b(int var1, T var2) {
      b var3 = this.er(var1);
      if (ObjectUtils.notEqual(var2, var3.TY())) {
         var3.q(var2);
         this.cuG.eA(var1);
         var3.aD(true);
         this.cuK = true;
      }
   }

   public void et(int var1) {
      this.er(var1).cuR = true;
      this.cuK = true;
   }

   public boolean TS() {
      return this.cuK;
   }

   public static void a(List<b> var0, ak var1) {
      if (var0 != null) {
         for (b var3 : var0) {
            a(var1, var3);
         }
      }

      var1.writeByte(127);
   }

   public List<b> TT() {
      ArrayList var1 = null;
      if (this.cuK) {
         this.cuL.readLock().lock();

         for (b var3 : this.cuJ.values()) {
            if (var3.TZ()) {
               var3.aD(false);
               if (var1 == null) {
                  var1 = Lists.newArrayList();
               }

               var1.add(var3);
            }
         }

         this.cuL.readLock().unlock();
      }

      this.cuK = false;
      return var1;
   }

   public void c(ak var1) {
      this.cuL.readLock().lock();

      for (b var3 : this.cuJ.values()) {
         a(var1, var3);
      }

      this.cuL.readLock().unlock();
      var1.writeByte(127);
   }

   public List<b> TU() {
      ArrayList var1 = null;
      this.cuL.readLock().lock();

      for (b var3 : this.cuJ.values()) {
         if (var1 == null) {
            var1 = Lists.newArrayList();
         }

         var1.add(var3);
      }

      this.cuL.readLock().unlock();
      return var1;
   }

   private static void a(ak var0, b var1) {
      int var2 = (var1.getObjectType() << 5 | var1.TX() & 31) & 0xFF;
      var0.writeByte(var2);
      switch (var1.getObjectType()) {
         case 0:
            var0.writeByte((Byte)var1.TY());
            break;
         case 1:
            var0.writeShort((Short)var1.TY());
            break;
         case 2:
            var0.writeInt((Integer)var1.TY());
            break;
         case 3:
            var0.writeFloat((Float)var1.TY());
            break;
         case 4:
            var0.eV((String)var1.TY());
            break;
         case 5:
            ItemStack var3 = (ItemStack)var1.TY();
            var0.aO(var3);
            break;
         case 6:
            net.minecraft.util.b var4 = (net.minecraft.util.b)var1.TY();
            var0.writeInt(var4.xf());
            var0.writeInt(var4.xg());
            var0.writeInt(var4.xj());
            break;
         case 7:
            cn var5 = (cn)var1.TY();
            var0.writeFloat(var5.getX());
            var0.writeFloat(var5.getY());
            var0.writeFloat(var5.getZ());
      }
   }

   public static List<b> d(ak var0) {
      ArrayList var1 = null;

      for (byte var2 = var0.readByte(); var2 != 127; var2 = var0.readByte()) {
         if (var1 == null) {
            var1 = Lists.newArrayList();
         }

         int var3 = (var2 & 224) >> 5;
         int var4 = var2 & 31;
         b var5 = null;
         switch (var3) {
            case 0:
               var5 = new b(var3, var4, var0.readByte());
               break;
            case 1:
               var5 = new b(var3, var4, var0.readShort());
               break;
            case 2:
               var5 = new b(var3, var4, var0.readInt());
               break;
            case 3:
               var5 = new b(var3, var4, var0.readFloat());
               break;
            case 4:
               var5 = new b(var3, var4, var0.gs(32767));
               break;
            case 5:
               var5 = new b(var3, var4, var0.agm());
               break;
            case 6:
               int var6 = var0.readInt();
               int var7 = var0.readInt();
               int var8 = var0.readInt();
               var5 = new b(var3, var4, new net.minecraft.util.b(var6, var7, var8));
               break;
            case 7:
               float var9 = var0.readFloat();
               float var10 = var0.readFloat();
               float var11 = var0.readFloat();
               var5 = new b(var3, var4, new cn(var9, var10, var11));
         }

         var1.add(var5);
      }

      return var1;
   }

   public void B(List<b> var1) {
      this.cuL.writeLock().lock();

      for (b var3 : var1) {
         b var4 = this.cuJ.get(var3.TX());
         if (var4 != null) {
            var4.q(var3.TY());
            this.cuG.eA(var3.TX());
         }
      }

      this.cuL.writeLock().unlock();
      this.cuK = true;
   }

   public boolean TV() {
      return this.cuH;
   }

   public void TW() {
      this.cuK = false;
   }

   static {
      cuI.put(Byte.class, 0);
      cuI.put(Short.class, 1);
      cuI.put(Integer.class, 2);
      cuI.put(Float.class, 3);
      cuI.put(String.class, 4);
      cuI.put(ItemStack.class, 5);
      cuI.put(net.minecraft.util.b.class, 6);
      cuI.put(cn.class, 7);
   }
}
