package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bi;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SoundHandler implements IResourceManagerReloadListener, bi {
   private static final Logger bmB = LogManager.getLogger();
   private static final Gson bmC = new GsonBuilder().registerTypeAdapter(SoundList.class, new SoundListSerializer()).create();
   private static final ParameterizedType bmD = new SoundHandler$1();
   public static final SoundPoolEntry bmE = new SoundPoolEntry(new ResourceLocation("meta:missing_sound"), 0.0, 0.0, false);
   final SoundRegistry bmF = new SoundRegistry();
   private final SoundManager bmG;
   private final IResourceManager bmH;

   public SoundHandler(IResourceManager var1, a var2) {
      this.bmH = var1;
      this.bmG = new SoundManager(this, var2);
   }

   @Override
   public void a(IResourceManager var1) {
      this.bmG.Dy();
      this.bmF.DK();

      for (String var3 : var1.PT()) {
         try {
            for (IResource var5 : var1.w(new ResourceLocation(var3, "sounds.json"))) {
               try {
                  Map var6 = this.c(var5.getInputStream());

                  for (Entry var8 : var6.entrySet()) {
                     this.a(new ResourceLocation(var3, (String)var8.getKey()), (SoundList)var8.getValue());
                  }
               } catch (RuntimeException var9) {
                  bmB.warn("Invalid sounds.json", (Throwable)var9);
               }
            }
         } catch (IOException var10) {
         }
      }
   }

   protected Map<String, SoundList> c(InputStream var1) {
      Map var2;
      try {
         var2 = (Map)bmC.fromJson(new InputStreamReader(var1), bmD);
      } finally {
         IOUtils.closeQuietly(var1);
      }

      return var2;
   }

   private void a(ResourceLocation var1, SoundList var2) {
      boolean var3 = !this.bmF.containsKey(var1);
      SoundEventAccessorComposite var4;
      if (!var3 && !var2.Dq()) {
         var4 = this.bmF.w(var1);
      } else {
         if (!var3) {
            bmB.debug("Replaced sound event location {}", var1);
         }

         var4 = new SoundEventAccessorComposite(var1, 1.0, 1.0, var2.Dk());
         this.bmF.a(var4);
      }

      for (SoundList$SoundEntry var6 : var2.Dp()) {
         String var7 = var6.Dr();
         ResourceLocation var8 = new ResourceLocation(var7);
         String var9 = var7.contains(":") ? var8.aun() : var1.aun();
         Object var10;
         switch (var6.Dv()) {
            case bmR:
               ResourceLocation var11 = new ResourceLocation(var9, "sounds/" + var8.aum() + ".ogg");
               InputStream var12 = null;

               try {
                  var12 = this.bmH.v(var11).getInputStream();
               } catch (FileNotFoundException var18) {
                  bmB.warn("File {} does not exist, cannot add it to event {}", var11, var1);
                  continue;
               } catch (IOException var19) {
                  bmB.warn("Could not load sound file " + var11 + ", cannot add it to event " + var1, (Throwable)var19);
                  continue;
               } finally {
                  IOUtils.closeQuietly(var12);
               }

               var10 = new SoundEventAccessor(new SoundPoolEntry(var11, (double)var6.Dt(), (double)var6.Ds(), var6.Dw()), var6.Du());
               break;
            case bmS:
               var10 = new SoundHandler$2(this, var9, var6);
               break;
            default:
               throw new IllegalStateException("IN YOU FACE");
         }

         var4.a((ISoundEventAccessor<SoundPoolEntry>)var10);
      }
   }

   public SoundEventAccessorComposite d(ResourceLocation var1) {
      return this.bmF.w(var1);
   }

   public void a(ISound var1) {
      this.bmG.a(var1);
   }

   public void a(ISound var1, int var2) {
      this.bmG.a(var1, var2);
   }

   public void b(EntityPlayer var1, float var2) {
      this.bmG.b(var1, var2);
   }

   public void Dl() {
      this.bmG.DD();
   }

   public void Dm() {
      this.bmG.DB();
   }

   public void Dn() {
      this.bmG.DA();
   }

   @Override
   public void jR() {
      this.bmG.DC();
   }

   public void Do() {
      this.bmG.DE();
   }

   public void a(SoundCategory var1, float var2) {
      if (var1 == SoundCategory.bmf && var2 <= 0.0F) {
         this.Dm();
      }

      this.bmG.b(var1, var2);
   }

   public void b(ISound var1) {
      this.bmG.b(var1);
   }

   public SoundEventAccessorComposite a(SoundCategory... var1) {
      ArrayList var2 = Lists.newArrayList();

      for (ResourceLocation var4 : this.bmF.auk()) {
         SoundEventAccessorComposite var5 = this.bmF.w(var4);
         if (ArrayUtils.contains(var1, var5.Dk())) {
            var2.add(var5);
         }
      }

      return var2.isEmpty() ? null : (SoundEventAccessorComposite)var2.get(new Random().nextInt(var2.size()));
   }

   public boolean c(ISound var1) {
      return this.bmG.c(var1);
   }
}
