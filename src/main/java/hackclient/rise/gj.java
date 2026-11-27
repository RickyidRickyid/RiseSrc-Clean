package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;

public abstract class gj implements aeh, ahk, ahl, p {
   private String[] aliases;
   private final List<Value<?>> values = new ArrayList<>();
   private gm moduleInfo;
   private boolean enabled;
   private int key;

   public gj() {
      if (this.getClass().isAnnotationPresent(gm.class)) {
         this.moduleInfo = this.getClass().getAnnotation(gm.class);
         this.aliases = Arrays.stream(this.moduleInfo.aliases()).map(aho::cf).toArray(String[]::new);
         this.key = this.getModuleInfo().keyBind();
      } else {
         throw new RuntimeException("ModuleInfo annotation not found on " + this.getClass().getSimpleName());
      }
   }

   public gj(gm var1) {
      this.moduleInfo = var1;
      this.aliases = this.moduleInfo.aliases();
      this.key = this.getModuleInfo().keyBind();
   }

   @Override
   public String getName() {
      return this.aliases[0];
   }

   @Override
   public void onKey() {
      this.toggle();
   }

   @Override
   public int getKey() {
      return this.key;
   }

   @Override
   public void toggle() {
      this.setEnabled(!this.enabled);
   }

   public void setEnabled(boolean var1) {
      if (this.enabled != var1 && (this.moduleInfo.allowDisable() || var1)) {
         this.enabled = var1;
         a.a.e().d(new ModuleToggleEvent(this));
         if (var1) {
            this.superEnable();
         } else {
            this.superDisable();
         }
      }
   }

   public final void superEnable() {
      a.a.e().b(this);
      this.values.stream().filter(var0 -> var0 instanceof BooleanModeValue).forEach(var0 -> ((BooleanModeValue)var0).xq().a());
      this.values.stream().filter(var0 -> var0 instanceof BooleanValue).forEach(var0 -> {
         BooleanValue var1 = (BooleanValue)var0;
         if (var1.xw() != null && var1.xq()) {
            var1.xw().a();
         }
      });
      this.onEnable();
   }

   public final void superDisable() {
      a.a.e().c(this);
      this.values.stream().filter(var0 -> var0 instanceof BooleanModeValue).forEach(var0 -> ((BooleanModeValue)var0).xq().unregister());
      this.values.stream().filter(var0 -> var0 instanceof BooleanValue).forEach(var0 -> {
         BooleanValue var1 = (BooleanValue)var0;
         if (var1.xw() != null) {
            var1.xw().unregister();
         }
      });
      this.onDisable();
   }

   @Override
   public void onEnable() {
   }

   @Override
   public void onDisable() {
   }

   public List<Value<?>> getAllValues() {
      ArrayList var1 = new ArrayList();
      this.values.forEach(var1x -> {
         List var2 = var1x.xl();
         var1.add(var1x);
         if (var2 != null) {
            var1.addAll(var2);
         }
      });
      return var1;
   }

   @Generated
   @Override
   public String[] getAliases() {
      return this.aliases;
   }

   @Generated
   public List<Value<?>> getValues() {
      return this.values;
   }

   @Generated
   public gm getModuleInfo() {
      return this.moduleInfo;
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   @Generated
   public void setAliases(String[] var1) {
      this.aliases = var1;
   }

   @Generated
   public void setModuleInfo(gm var1) {
      this.moduleInfo = var1;
   }

   @Generated
   @Override
   public void setKey(int var1) {
      this.key = var1;
   }
}
