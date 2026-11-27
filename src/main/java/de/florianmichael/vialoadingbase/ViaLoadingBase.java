package de.florianmichael.vialoadingbase;

import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.ViaManagerImpl.ViaManagerBuilder;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.protocol.ProtocolManagerImpl;
import de.florianmichael.vialoadingbase.model.Platform;
import de.florianmichael.vialoadingbase.platform.ViaBackwardsPlatformImpl;
import de.florianmichael.vialoadingbase.platform.ViaRewindPlatformImpl;
import de.florianmichael.vialoadingbase.platform.ViaVersionPlatformImpl;
import de.florianmichael.vialoadingbase.platform.viaversion.VLBViaCommandHandler;
import de.florianmichael.vialoadingbase.platform.viaversion.VLBViaInjector;
import de.florianmichael.vialoadingbase.platform.viaversion.VLBViaProviders;
import de.florianmichael.vialoadingbase.util.JLoggerToLog4j;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;

public class ViaLoadingBase {
   public static final String VERSION = "${vialoadingbase_version}";
   public static final Logger LOGGER = new JLoggerToLog4j(LogManager.getLogger());
   public static final Platform PSEUDO_VIA_VERSION = new Platform("ViaVersion", () -> true, () -> {
   }, var0 -> var0.addAll(ViaVersionPlatformImpl.createVersionList()));
   public static final Platform PLATFORM_VIA_BACKWARDS = new Platform(
      "ViaBackwards",
      () -> inClassPath("com.viaversion.viabackwards.api.ViaBackwardsPlatform"),
      () -> new ViaBackwardsPlatformImpl(Via.getManager().getPlatform().getDataFolder())
   );
   public static final Platform PLATFORM_VIA_REWIND = new Platform(
      "ViaRewind",
      () -> inClassPath("com.viaversion.viarewind.api.ViaRewindPlatform"),
      () -> new ViaRewindPlatformImpl(Via.getManager().getPlatform().getDataFolder())
   );
   public static final List<ProtocolVersion> PROTOCOLS = new ArrayList<>();
   private static ViaLoadingBase instance;
   private final LinkedList<Platform> platforms;
   private final File runDirectory;
   private final int nativeVersion;
   private final BooleanSupplier forceNativeVersionCondition;
   private final Supplier<JsonObject> dumpSupplier;
   private final Consumer<ViaProviders> providers;
   private final Consumer<ViaManagerBuilder> managerBuilderConsumer;
   private final Consumer<ProtocolVersion> onProtocolReload;
   private ProtocolVersion nativeProtocolVersion;
   private ProtocolVersion targetProtocolVersion;

   public ViaLoadingBase(
      LinkedList<Platform> var1,
      File var2,
      int var3,
      BooleanSupplier var4,
      Supplier<JsonObject> var5,
      Consumer<ViaProviders> var6,
      Consumer<ViaManagerBuilder> var7,
      Consumer<ProtocolVersion> var8
   ) {
      this.platforms = var1;
      this.runDirectory = new File(var2, "ViaLoadingBase");
      this.nativeVersion = var3;
      this.forceNativeVersionCondition = var4;
      this.dumpSupplier = var5;
      this.providers = var6;
      this.managerBuilderConsumer = var7;
      this.onProtocolReload = var8;
      instance = this;
      this.initPlatform();
   }

   public ProtocolVersion getTargetVersion() {
      return this.forceNativeVersionCondition != null && this.forceNativeVersionCondition.getAsBoolean()
         ? this.nativeProtocolVersion
         : this.targetProtocolVersion;
   }

   public void reload(ProtocolVersion var1) {
      this.targetProtocolVersion = var1;
      if (this.onProtocolReload != null) {
         this.onProtocolReload.accept(this.targetProtocolVersion);
      }
   }

   public void initPlatform() {
      for (Platform var2 : this.platforms) {
         var2.createProtocolPath();
      }

      this.nativeProtocolVersion = ProtocolVersion.getProtocol(this.nativeVersion);
      this.targetProtocolVersion = this.nativeProtocolVersion;
      ViaVersionPlatformImpl var4 = new ViaVersionPlatformImpl(LOGGER);
      ViaManagerBuilder var5 = ViaManagerImpl.builder()
         .platform(var4)
         .loader(new VLBViaProviders())
         .injector(new VLBViaInjector())
         .commandHandler(new VLBViaCommandHandler());
      if (this.managerBuilderConsumer != null) {
         this.managerBuilderConsumer.accept(var5);
      }

      Via.init(var5.build());
      ViaManagerImpl var3 = (ViaManagerImpl)Via.getManager();
      var3.addEnableListener(() -> {
         for (Platform var2x : this.platforms) {
            var2x.build(LOGGER);
         }
      });
      var3.init();
      var3.onServerLoaded();
      var3.getProtocolManager().setMaxProtocolPathSize(Integer.MAX_VALUE);
      var3.getProtocolManager().setMaxPathDeltaIncrease(-1);
      ((ProtocolManagerImpl)var3.getProtocolManager()).refreshVersions();
      LOGGER.info("ViaLoadingBase has loaded " + Platform.COUNT + "/" + this.platforms.size() + " platforms");
   }

   public static ViaLoadingBase getInstance() {
      return instance;
   }

   public List<Platform> getSubPlatforms() {
      return this.platforms;
   }

   public File getRunDirectory() {
      return this.runDirectory;
   }

   public int getNativeVersion() {
      return this.nativeVersion;
   }

   public Supplier<JsonObject> getDumpSupplier() {
      return this.dumpSupplier;
   }

   public Consumer<ViaProviders> getProviders() {
      return this.providers;
   }

   public static boolean inClassPath(String var0) {
      try {
         Class.forName(var0);
         return true;
      } catch (Exception var2) {
         return false;
      }
   }

   @Deprecated
   public static List<ProtocolVersion> getProtocols() {
      return PROTOCOLS;
   }
}
