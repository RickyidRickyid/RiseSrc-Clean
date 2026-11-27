package net.minecraft.client.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public abstract class d {
   public float ko;
   public boolean bBM;
   public boolean bBN = true;
   public List<ag> bBO = Lists.newArrayList();
   private final Map<String, ay> bBP = Maps.newHashMap();
   public int bBQ = 64;
   public int bBR = 32;

   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
   }

   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
   }

   public ag b(Random var1) {
      return this.bBO.get(var1.nextInt(this.bBO.size()));
   }

   protected void f(String var1, int var2, int var3) {
      this.bBP.put(var1, new ay(var2, var3));
   }

   public ay cY(String var1) {
      return this.bBP.get(var1);
   }

   public static void a(ag var0, ag var1) {
      var1.bFd = var0.bFd;
      var1.bFe = var0.bFe;
      var1.bFf = var0.bFf;
      var1.bFa = var0.bFa;
      var1.bFb = var0.bFb;
      var1.bFc = var0.bFc;
   }

   public void a(d var1) {
      this.ko = var1.ko;
      this.bBM = var1.bBM;
      this.bBN = var1.bBN;
   }
}
