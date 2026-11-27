package de.florianmichael.vialoadingbase.platform;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.UnsupportedSoftware;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.libs.gson.JsonObject;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.vialoadingbase.platform.viaversion.VLBViaAPIWrapper;
import de.florianmichael.vialoadingbase.platform.viaversion.VLBViaConfig;
import de.florianmichael.vialoadingbase.util.VLBTask;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class ViaVersionPlatformImpl implements ViaPlatform<UserConnection> {
   private final ViaAPI<UserConnection> api = new VLBViaAPIWrapper();
   private final Logger logger;
   private final VLBViaConfig config;

   public ViaVersionPlatformImpl(Logger var1) {
      this.logger = var1;
      this.config = new VLBViaConfig(new File(ViaLoadingBase.getInstance().getRunDirectory(), "viaversion.yml"), var1);
   }

   public static List<ProtocolVersion> createVersionList() {
      List var0 = new ArrayList<>(ProtocolVersion.getProtocols())
         .stream()
         .filter(var0x -> var0x.isKnown() && var0x.newerThanOrEqualTo(ProtocolVersion.v1_8))
         .collect(Collectors.toList());
      Collections.reverse(var0);
      return var0;
   }

   public VLBTask runAsync(Runnable var1) {
      return new VLBTask(Via.getManager().getScheduler().execute(var1));
   }

   public VLBTask runRepeatingAsync(Runnable var1, long var2) {
      return new VLBTask(Via.getManager().getScheduler().scheduleRepeating(var1, 0L, var2 * 50L, TimeUnit.MILLISECONDS));
   }

   public VLBTask runSync(Runnable var1) {
      return this.runAsync(var1);
   }

   public VLBTask runSync(Runnable var1, long var2) {
      return new VLBTask(Via.getManager().getScheduler().schedule(var1, var2 * 50L, TimeUnit.MILLISECONDS));
   }

   public VLBTask runRepeatingSync(Runnable var1, long var2) {
      return this.runRepeatingAsync(var1, var2);
   }

   public boolean isProxy() {
      return true;
   }

   public void onReload() {
   }

   public Logger getLogger() {
      return this.logger;
   }

   public ViaVersionConfig getConf() {
      return this.config;
   }

   public ViaAPI<UserConnection> getApi() {
      return this.api;
   }

   public File getDataFolder() {
      return ViaLoadingBase.getInstance().getRunDirectory();
   }

   public String getPluginVersion() {
      return "5.7.1";
   }

   public String getPlatformName() {
      return "ViaLoadingBase";
   }

   public String getPlatformVersion() {
      return "${vialoadingbase_version}";
   }

   public VLBViaConfig getConfig() {
      return this.config;
   }

   public Collection<UnsupportedSoftware> getUnsupportedSoftwareClasses() {
      return ViaPlatform.super.getUnsupportedSoftwareClasses();
   }

   public boolean hasPlugin(String var1) {
      return false;
   }

   public JsonObject getDump() {
      return ViaLoadingBase.getInstance().getDumpSupplier() == null ? new JsonObject() : ViaLoadingBase.getInstance().getDumpSupplier().get();
   }
}
