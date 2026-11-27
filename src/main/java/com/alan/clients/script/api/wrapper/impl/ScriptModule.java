package com.alan.clients.script.api.wrapper.impl;

import com.alan.clients.script.api.RenderAPI;
import com.alan.clients.script.api.wrapper.ScriptHandlerWrapper;
import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import hackclient.rise.BooleanModeValue;
import hackclient.rise.BooleanValue;
import hackclient.rise.BoundsNumberValue;
import hackclient.rise.ColorValue;
import hackclient.rise.Event;
import hackclient.rise.NumberValue;
import hackclient.rise.StringValue;
import hackclient.rise.SubMode;
import hackclient.rise.Value;
import hackclient.rise.a;
import hackclient.rise.gj;
import java.awt.Color;
import java.util.function.Function;
import org.openjdk.nashorn.api.scripting.JSObject;
import org.openjdk.nashorn.internal.runtime.Undefined;

public final class ScriptModule extends ScriptHandlerWrapper<gj> {
   private final Function<Event, Boolean> eventListenerFunction = var1x -> {
      if (!a.a.t().aP().contains(this.wrapped)) {
         return true;
      } else {
         if (this.wrapped.isEnabled()) {
            ScriptEvent var2x = var1x.cG();
            if (var2x != null) {
               this.call(var2x.getHandlerName(), var2x);
            }
         }

         return false;
      }
   };

   public ScriptModule(gj var1, boolean var2) {
      super(var1);
      if (var2) {
         a.a.e().a(this.eventListenerFunction);
      }
   }

   public ScriptModule(gj var1) {
      super(var1);
   }

   public void unregister() {
      if (this.wrapped.isEnabled()) {
         this.wrapped.setEnabled(false);
      }

      this.wrapped.getValues().clear();
      a.a.g().e(this.wrapped);
      a.a.v().pD();
   }

   public String getName() {
      return this.wrapped.getName();
   }

   public String getCategory() {
      return this.wrapped.getModuleInfo().category().getName();
   }

   public String getDescription() {
      return this.wrapped.getModuleInfo().description();
   }

   public boolean isEnabled() {
      return this.wrapped.isEnabled();
   }

   public void toggle() {
      this.wrapped.toggle();
   }

   public void setEnabled(boolean var1) {
      this.wrapped.setEnabled(var1);
   }

   public String getTag() {
      return !this.wrapped.getValues().isEmpty() && this.wrapped.getValues().get(0) instanceof BooleanModeValue
         ? ((BooleanModeValue)this.wrapped.getValues().get(0)).xq().getName()
         : null;
   }

   @Override
   public void handle(String var1, JSObject var2) {
      super.handle(var1, var2);
   }

   @Override
   public void call(String var1, Object... var2) {
      super.call(var1, var2);
   }

   public void registerSetting(String var1, String var2, Object var3, Object... var4) {
      label103: {
         label104: {
            label105: {
               label106: {
                  String var5 = var1.toLowerCase();
                  byte var6 = -1;
                  switch (var5.hashCode()) {
                     case -1034364087:
                        if (!var5.equals("number")) {
                           return;
                        }

                        boolean var16 = true;
                        break label106;
                     case -891985903:
                        if (!var5.equals("string")) {
                           return;
                        }

                        boolean var15 = false;
                        break label103;
                     case -169986498:
                        if (!var5.equals("boundsnumber")) {
                           return;
                        }

                        var6 = 2;
                        break label104;
                     case 3357091:
                        if (!var5.equals("mode")) {
                           return;
                        }

                        var6 = 4;
                        break;
                     case 64711720:
                        if (!var5.equals("boolean")) {
                           return;
                        }

                        var6 = 3;
                        break label105;
                     case 94842723:
                        if (!var5.equals("color")) {
                           return;
                        }

                        var6 = 5;
                     default:
                        switch (var6) {
                           case 0:
                              break label103;
                           case 1:
                              break label106;
                           case 2:
                              break label104;
                           case 3:
                              break label105;
                           case 4:
                              break;
                           case 5:
                              Color var7 = Color.WHITE;
                              if (var3 instanceof JSObject var8 && var8.isArray()) {
                                 int[] var9 = var8.values()
                                    .stream()
                                    .map(var0 -> var0 instanceof Number ? ((Number)var0).intValue() : 255)
                                    .mapToInt(Integer::intValue)
                                    .toArray();
                                 if (var9.length >= 3) {
                                    var7 = RenderAPI.intArrayToColor(var9);
                                 }
                              }

                              new ColorValue(var2, this.wrapped, var7);
                              return;
                           default:
                              return;
                        }
                  }

                  BooleanModeValue var17 = new BooleanModeValue(var2, this.wrapped);

                  for (Object var11 : var4) {
                     var17.add(new SubMode((String)var11));
                  }

                  var17.cr((String)var3);
                  return;
               }

               new NumberValue(var2, this.wrapped, (Number)var3, (Number)var4[0], (Number)var4[1], (Number)(var4.length >= 3 ? (Number)var4[2] : 1));
               return;
            }

            new BooleanValue(var2, this.wrapped, (Boolean)var3);
            return;
         }

         new BoundsNumberValue(var2, this.wrapped, (Number)var3, (Number)var4[0], (Number)var4[1], (Number)var4[2], (Number)var4[3]);
         return;
      }

      new StringValue(var2, this.wrapped, (String)var3);
   }

   public Object getSetting(String var1) {
      try {
         Value var2 = this.wrapped.getAllValues().stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().get();
         if (var2 instanceof ColorValue) {
            int[] var3 = new int[4];
            Color var4 = ((ColorValue)var2).xq();
            var3[0] = var4.getRed();
            var3[1] = var4.getGreen();
            var3[2] = var4.getBlue();
            var3[3] = var4.getAlpha();
            return var3;
         }

         if (var2 instanceof NumberValue) {
            return ((NumberValue)var2).xq().doubleValue();
         }

         if (var2 instanceof BoundsNumberValue) {
            return new double[]{((BoundsNumberValue)var2).xq().doubleValue(), ((BoundsNumberValue)var2).xC().doubleValue()};
         }

         if (var2 instanceof BooleanValue || var2 instanceof StringValue) {
            return var2.xq();
         }

         if (var2 instanceof BooleanModeValue) {
            return ((BooleanModeValue)var2).xq().getName();
         }
      } catch (Exception var5) {
      }

      return Undefined.getUndefined();
   }

   public void setSetting(String var1, Object var2) {
      try {
         Value var3 = this.wrapped.getAllValues().stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().get();
         if (var3 instanceof ColorValue) {
            int[] var4 = (int[])var2;
            ((ColorValue)var3).n(new Color(var4[0], var4[1], var4[2], var4[3]));
         } else if (var3 instanceof NumberValue) {
            ((NumberValue)var3).n((Number)var2);
         } else if (var3 instanceof BoundsNumberValue) {
            Number[] var6 = (Number[])var2;
            ((BoundsNumberValue)var3).n(var6[0]);
            ((BoundsNumberValue)var3).a(var6[1]);
         } else if (var3 instanceof BooleanValue) {
            ((BooleanValue)var3).c((Boolean)var2);
         } else if (var3 instanceof BooleanModeValue) {
            ((BooleanModeValue)var3).cs((String)var2);
         } else if (var3 instanceof StringValue) {
            ((StringValue)var3).n((String)var2);
         }
      } catch (Exception var5) {
      }
   }

   public void setSettingVisibility(String var1, boolean var2) {
      try {
         Value var3 = this.wrapped.getValues().stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().get();
         var3.a(() -> !var2);
      } catch (Exception var4) {
      }
   }
}
