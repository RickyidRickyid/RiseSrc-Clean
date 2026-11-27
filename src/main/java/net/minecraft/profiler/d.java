package net.minecraft.profiler;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.optifine.au;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class d {
   private static final Logger dlh = LogManager.getLogger();
   private final List<String> dli = Lists.newArrayList();
   private final List<Long> dlj = Lists.newArrayList();
   public boolean dlk;
   private String dll = "";
   private final Map<String, Long> dlm = Maps.newHashMap();
   public boolean dln = true;
   private boolean dlo = this.dln;
   private static final String dlp = "scheduledExecutables";
   private static final String dlq = "tick";
   private static final String dlr = "preRenderErrors";
   private static final String dls = "render";
   private static final String dlt = "display";
   private static final int dlu = "scheduledExecutables".hashCode();
   private static final int dlv = "tick".hashCode();
   private static final int dlw = "preRenderErrors".hashCode();
   private static final int dlx = "render".hashCode();
   private static final int dly = "display".hashCode();

   public void akg() {
      this.dlm.clear();
      this.dll = "";
      this.dli.clear();
      this.dlo = this.dln;
   }

   public void fb(String var1) {
      if (net.minecraft.client.d.BL().aLB.bNq) {
         if (au.bd()) {
            int var2 = var1.hashCode();
            if (var2 == dlu && var1.equals("scheduledExecutables")) {
               au.egc.kw_if();
            } else if (var2 == dlv && var1.equals("tick") && net.minecraft.src.a.anN()) {
               au.egc.wJ();
            } else if (var2 == dlw && var1.equals("preRenderErrors")) {
            }
         }

         if (net.minecraft.src.a.apq()) {
            int var3 = var1.hashCode();
            if (var3 == dlx && var1.equals("render")) {
               GlStateManager.bOp = false;
            } else if (var3 == dly && var1.equals("display")) {
               GlStateManager.bOp = true;
            }
         }

         if (this.dlo && this.dll != null && this.dlk) {
            if (this.dll.length() > 0) {
               this.dll = this.dll + ".";
            }

            this.dll = this.dll + var1;
            this.dli.add(this.dll);
            this.dlj.add(System.nanoTime());
         }
      }
   }

   public void akh() {
      if (net.minecraft.client.d.BL().aLB.bNq) {
         try {
            if (this.dlo && this.dlk) {
               long var1 = System.nanoTime();
               long var3 = this.dlj.remove(this.dlj.size() - 1);
               if (this.dli.size() - 1 < 0) {
                  return;
               }

               this.dli.remove(this.dli.size() - 1);
               long var5 = var1 - var3;

               try {
                  if (this.dlm.containsKey(this.dll)) {
                     this.dlm.put(this.dll, this.dlm.get(this.dll) + var5);
                  } else {
                     this.dlm.put(this.dll, var5);
                  }

                  if (var5 > 100000000L) {
                     dlh.warn("Something's taking too long! '" + this.dll + "' took aprox " + (double)var5 / 1000000.0 + " ms");
                  }

                  this.dll = !this.dli.isEmpty() ? this.dli.get(this.dli.size() - 1) : "";
               } catch (IndexOutOfBoundsException var8) {
                  var8.printStackTrace();
               }
            }
         } catch (Exception var9) {
         }
      }
   }

   public List<e> fc(String var1) {
      if (!this.dlk) {
         return null;
      } else {
         try {
            long var2 = this.dlm.containsKey("root") ? this.dlm.get("root") : 0L;
            long var4 = this.dlm.containsKey(var1) ? this.dlm.get(var1) : -1L;
            ArrayList var6 = Lists.newArrayList();
            if (var1.length() > 0) {
               var1 = var1 + ".";
            }

            long var7 = 0L;

            for (String var10 : this.dlm.keySet()) {
               if (var10 != null && var10.length() > var1.length() && var10.startsWith(var1) && var10.indexOf(".", var1.length() + 1) < 0) {
                  var7 += this.dlm.get(var10);
               }
            }

            float var20 = (float)var7;
            if (var7 < var4) {
               var7 = var4;
            }

            if (var2 < var7) {
               var2 = var7;
            }

            for (String var11 : this.dlm.keySet()) {
               if (var11 != null && var11.length() > var1.length() && var11.startsWith(var1) && var11.indexOf(".", var1.length() + 1) < 0) {
                  long var12 = this.dlm.get(var11);
                  double var14 = (double)var12 * 100.0 / (double)var7;
                  double var16 = (double)var12 * 100.0 / (double)var2;
                  String var18 = var11.substring(var1.length());
                  var6.add(new e(var18, var14, var16));
               }
            }

            for (String var23 : this.dlm.keySet()) {
               this.dlm.put(var23, this.dlm.get(var23) * 950L / 1000L);
            }

            if ((float)var7 > var20) {
               var6.add(new e("unspecified", (double)((float)var7 - var20) * 100.0 / (double)var7, (double)((float)var7 - var20) * 100.0 / (double)var2));
            }

            Collections.sort(var6);
            var6.add(0, new e(var1, 100.0, (double)var7 * 100.0 / (double)var2));
            return var6;
         } catch (Exception var19) {
            return null;
         }
      }
   }

   public void fd(String var1) {
      if (net.minecraft.client.d.BL().aLB.bNq) {
         if (this.dlo) {
            this.akh();
            this.fb(var1);
         }
      }
   }

   public String aki() {
      return this.dli.size() == 0 ? "[UNKNOWN]" : this.dli.get(this.dli.size() - 1);
   }

   public void l(Class<?> var1) {
      if (this.dlk) {
         this.fb(var1.getSimpleName());
      }
   }
}
