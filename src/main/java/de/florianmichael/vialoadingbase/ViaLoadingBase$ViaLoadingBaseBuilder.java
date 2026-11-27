package de.florianmichael.vialoadingbase;

import com.viaversion.viaversion.ViaManagerImpl.ViaManagerBuilder;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.libs.gson.JsonObject;
import de.florianmichael.vialoadingbase.model.Platform;
import java.io.File;
import java.util.LinkedList;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ViaLoadingBase$ViaLoadingBaseBuilder {
   private final LinkedList<Platform> platforms = new LinkedList<>();
   private File runDirectory;
   private Integer nativeVersion;
   private BooleanSupplier forceNativeVersionCondition;
   private Supplier<JsonObject> dumpSupplier;
   private Consumer<ViaProviders> providers;
   private Consumer<ViaManagerBuilder> managerBuilderConsumer;
   private Consumer<ProtocolVersion> onProtocolReload;

   public ViaLoadingBase$ViaLoadingBaseBuilder() {
      this.platforms.add(ViaLoadingBase.PSEUDO_VIA_VERSION);
      this.platforms.add(ViaLoadingBase.PLATFORM_VIA_BACKWARDS);
      this.platforms.add(ViaLoadingBase.PLATFORM_VIA_REWIND);
   }

   public static ViaLoadingBase$ViaLoadingBaseBuilder create() {
      return new ViaLoadingBase$ViaLoadingBaseBuilder();
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder platform(Platform var1) {
      this.platforms.add(var1);
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder platform(Platform var1, int var2) {
      this.platforms.add(var2, var1);
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder runDirectory(File var1) {
      this.runDirectory = var1;
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder nativeVersion(int var1) {
      this.nativeVersion = var1;
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder forceNativeVersionCondition(BooleanSupplier var1) {
      this.forceNativeVersionCondition = var1;
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder dumpSupplier(Supplier<JsonObject> var1) {
      this.dumpSupplier = var1;
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder providers(Consumer<ViaProviders> var1) {
      this.providers = var1;
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder managerBuilderConsumer(Consumer<ViaManagerBuilder> var1) {
      this.managerBuilderConsumer = var1;
      return this;
   }

   public ViaLoadingBase$ViaLoadingBaseBuilder onProtocolReload(Consumer<ProtocolVersion> var1) {
      this.onProtocolReload = var1;
      return this;
   }

   public void build() {
      if (ViaLoadingBase.getInstance() != null) {
         ViaLoadingBase.LOGGER.severe("ViaLoadingBase has already started the platform!");
      } else if (this.runDirectory != null && this.nativeVersion != null) {
         new ViaLoadingBase(
            this.platforms,
            this.runDirectory,
            this.nativeVersion,
            this.forceNativeVersionCondition,
            this.dumpSupplier,
            this.providers,
            this.managerBuilderConsumer,
            this.onProtocolReload
         );
      } else {
         ViaLoadingBase.LOGGER.severe("Please check your ViaLoadingBaseBuilder arguments!");
      }
   }
}
