package net.minecraft.client.audio;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import io.netty.util.internal.ThreadLocalRandom;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.settings.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemException;
import paulscode.sound.libraries.LibraryLWJGLOpenAL;

public class SoundManager {
   private static final Marker bmV = MarkerManager.getMarker("SOUNDS");
   static final Logger bmW = LogManager.getLogger();
   private final SoundHandler bmX;
   private final a bmY;
   private SoundManager$SoundSystemStarterThread bmZ;
   private boolean loaded;
   private int bna = 0;
   private final Map<String, ISound> bnb = HashBiMap.create();
   private final Map<ISound, String> bnc = ((BiMap)this.bnb).inverse();
   private final Map<ISound, SoundPoolEntry> bnd = Maps.newHashMap();
   private final Multimap<SoundCategory, String> bne = HashMultimap.create();
   private final List<ITickableSound> bnf = Lists.newArrayList();
   private final Map<ISound, Integer> bng = Maps.newHashMap();
   private final Map<String, Integer> bnh = Maps.newHashMap();

   public SoundManager(SoundHandler var1, a var2) {
      this.bmX = var1;
      this.bmY = var2;

      try {
         SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
         SoundSystemConfig.setCodec("ogg", CodecMonoToStereo.class);
      } catch (SoundSystemException var4) {
         bmW.error(bmV, "Error linking with the LibraryJavaSound plug-in", (Throwable)var4);
      }
   }

   public void Dy() {
      this.DA();
      this.Dz();
   }

   private synchronized void Dz() {
      if (!this.loaded) {
         try {
            new Thread(() -> {
               SoundSystemConfig.setLogger(new SoundManager$1(this));
               this.bmZ = new SoundManager$SoundSystemStarterThread(this);
               this.loaded = true;
               this.bmZ.setMasterVolume(this.bmY.d(SoundCategory.bmf));
               bmW.info(bmV, "Sound engine started");
            }, "Sound Library Loader").start();
         } catch (RuntimeException var2) {
            bmW.error(bmV, "Error starting SoundSystem. Turning off sounds & music", (Throwable)var2);
            this.bmY.a(SoundCategory.bmf, 0.0F);
            this.bmY.Rw();
         }
      }
   }

   private float b(SoundCategory var1) {
      return var1 != null && var1 != SoundCategory.bmf ? this.bmY.d(var1) : 1.0F;
   }

   public void b(SoundCategory var1, float var2) {
      if (this.loaded) {
         if (var1 == SoundCategory.bmf) {
            this.bmZ.setMasterVolume(var2);
         } else {
            for (String var4 : this.bne.get(var1)) {
               ISound var5 = this.bnb.get(var4);
               float var6 = this.a(var5, this.bnd.get(var5), var1);
               if (var6 <= 0.0F) {
                  this.b(var5);
               } else {
                  this.bmZ.setVolume(var4, var6);
               }
            }
         }
      }
   }

   public void DA() {
      if (this.loaded) {
         this.DB();
         this.bmZ.cleanup();
         this.loaded = false;
      }
   }

   public void DB() {
      if (this.loaded) {
         for (String var2 : this.bnb.keySet()) {
            this.bmZ.stop(var2);
         }

         this.bnb.clear();
         this.bng.clear();
         this.bnf.clear();
         this.bne.clear();
         this.bnd.clear();
         this.bnh.clear();
      }
   }

   public void DC() {
      this.bna++;

      for (ITickableSound var2 : this.bnf) {
         var2.jR();
         if (var2.CZ()) {
            this.b(var2);
         } else {
            String var3 = this.bnc.get(var2);
            this.bmZ.setVolume(var3, this.a(var2, this.bnd.get(var2), this.bmX.d(var2.CO()).Dk()));
            this.bmZ.setPitch(var3, this.a(var2, this.bnd.get(var2)));
            this.bmZ.setPosition(var3, var2.CR(), var2.CS(), var2.CT());
         }
      }

      Iterator var10 = this.bnb.entrySet().iterator();

      try {
         while (var10.hasNext()) {
            Entry var11 = (Entry)var10.next();
            String var13 = (String)var11.getKey();
            ISound var4 = (ISound)var11.getValue();
            if (!this.bmZ.playing(var13)) {
               int var5 = this.bnh.get(var13);
               if (var5 <= this.bna) {
                  int var6 = var4.CQ();
                  if (var4.CP() && var6 > 0) {
                     this.bng.put(var4, this.bna + var6);
                  }

                  var10.remove();
                  bmW.debug(bmV, "Removed channel {} because it's not playing anymore", var13);
                  this.bmZ.removeSource(var13);
                  this.bnh.remove(var13);
                  this.bnd.remove(var4);

                  try {
                     this.bne.remove(this.bmX.d(var4.CO()).Dk(), var13);
                  } catch (RuntimeException var8) {
                  }

                  if (var4 instanceof ITickableSound) {
                     this.bnf.remove(var4);
                  }
               }
            }
         }
      } catch (Exception var9) {
      }

      Iterator var12 = this.bng.entrySet().iterator();

      while (var12.hasNext()) {
         Entry var14 = (Entry)var12.next();
         if (this.bna >= (Integer)var14.getValue()) {
            ISound var15 = (ISound)var14.getKey();
            if (var15 instanceof ITickableSound) {
               ((ITickableSound)var15).jR();
            }

            this.a(var15);
            var12.remove();
         }
      }
   }

   public boolean c(ISound var1) {
      if (!this.loaded) {
         return false;
      } else {
         String var2 = this.bnc.get(var1);
         return var2 != null && (this.bmZ.playing(var2) || this.bnh.containsKey(var2) && this.bnh.get(var2) <= this.bna);
      }
   }

   public void b(ISound var1) {
      if (this.loaded) {
         String var2 = this.bnc.get(var1);
         if (var2 != null) {
            this.bmZ.stop(var2);
         }
      }
   }

   public void a(ISound var1) {
      if (this.loaded) {
         if (this.bmZ.getMasterVolume() <= 0.0F) {
            bmW.debug(bmV, "Skipped playing soundEvent: {}, master volume was zero", var1.CO());
         } else {
            SoundEventAccessorComposite var2 = this.bmX.d(var1.CO());
            if (var2 == null) {
               bmW.warn(bmV, "Unable to play unknown soundEvent: {}", var1.CO());
            } else {
               SoundPoolEntry var3 = var2.Di();
               if (var3 != SoundHandler.bmE) {
                  float var4 = var1.getVolume();
                  float var5 = 16.0F;
                  if (var4 > 1.0F) {
                     var5 *= var4;
                  }

                  SoundCategory var6 = var2.Dk();
                  float var7 = this.a(var1, var3, var6);
                  double var8 = (double)this.a(var1, var3);
                  ResourceLocation var10 = var3.DG();
                  if (var7 == 0.0F) {
                     bmW.debug(bmV, "Skipped playing sound {}, volume was zero.", var10);
                  } else {
                     boolean var11 = var1.CP() && var1.CQ() == 0;
                     String var12 = bt.h(ThreadLocalRandom.current()).toString();
                     if (var3.DI()) {
                        this.bmZ.newStreamingSource(false, var12, e(var10), var10.toString(), var11, var1.CR(), var1.CS(), var1.CT(), var1.CU().CV(), var5);
                     } else {
                        this.bmZ.newSource(false, var12, e(var10), var10.toString(), var11, var1.CR(), var1.CS(), var1.CT(), var1.CU().CV(), var5);
                     }

                     bmW.debug(bmV, "Playing sound {} for event {} as channel {}", var3.DG(), var2.Dj(), var12);
                     this.bmZ.setPitch(var12, (float)var8);
                     this.bmZ.setVolume(var12, var7);
                     this.bmZ.play(var12);
                     this.bnh.put(var12, this.bna + 20);
                     this.bnb.put(var12, var1);
                     this.bnd.put(var1, var3);
                     if (var6 != SoundCategory.bmf) {
                        this.bne.put(var6, var12);
                     }

                     if (var1 instanceof ITickableSound) {
                        this.bnf.add((ITickableSound)var1);
                     }
                  }
               }
            }
         }
      }
   }

   private float a(ISound var1, SoundPoolEntry var2) {
      return (float)bt.aj((double)var1.getPitch() * var2.ax(), 0.5, 2.0);
   }

   private float a(ISound var1, SoundPoolEntry var2, SoundCategory var3) {
      return (float)bt.aj((double)var1.getVolume() * var2.DH(), 0.0, 1.0) * this.b(var3);
   }

   public void DD() {
      for (String var2 : this.bnb.keySet()) {
         bmW.debug(bmV, "Pausing channel {}", var2);
         this.bmZ.pause(var2);
      }
   }

   public void DE() {
      for (String var2 : this.bnb.keySet()) {
         bmW.debug(bmV, "Resuming channel {}", var2);
         this.bmZ.play(var2);
      }
   }

   public void a(ISound var1, int var2) {
      this.bng.put(var1, this.bna + var2);
   }

   private static URL e(ResourceLocation var0) {
      String var1 = String.format("%s:%s:%s", "mcsounddomain", var0.aun(), var0.aum());
      SoundManager$2 var2 = new SoundManager$2(var0);

      try {
         return new URL(null, var1, var2);
      } catch (MalformedURLException var4) {
         throw new Error("TODO: Sanely handle url exception! :D");
      }
   }

   public void b(EntityPlayer var1, float var2) {
      if (this.loaded && var1 != null) {
         float var3 = var1.cvj + (var1.po - var1.cvj) * var2;
         float var4 = var1.cvh + (var1.pn - var1.cvh) * var2;
         double var5 = var1.aTq + (var1.gW - var1.aTq) * (double)var2;
         double var7 = var1.aTr + (var1.gX - var1.aTr) * (double)var2 + (double)var1.getEyeHeight();
         double var9 = var1.aTs + (var1.gY - var1.aTs) * (double)var2;
         float var11 = bt.bB((var4 + 90.0F) * (float) (Math.PI / 180.0));
         float var12 = bt.bx((var4 + 90.0F) * (float) (Math.PI / 180.0));
         float var13 = bt.bB(-var3 * (float) (Math.PI / 180.0));
         float var14 = bt.bx(-var3 * (float) (Math.PI / 180.0));
         float var15 = bt.bB((-var3 + 90.0F) * (float) (Math.PI / 180.0));
         float var16 = bt.bx((-var3 + 90.0F) * (float) (Math.PI / 180.0));
         float var17 = var11 * var13;
         float var18 = var12 * var13;
         float var19 = var11 * var15;
         float var20 = var12 * var15;
         this.bmZ.setListenerPosition((float)var5, (float)var7, (float)var9);
         this.bmZ.setListenerOrientation(var17, var14, var18, var19, var16, var20);
      }
   }
}
