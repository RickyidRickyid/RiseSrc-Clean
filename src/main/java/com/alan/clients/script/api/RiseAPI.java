package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import com.alan.clients.script.api.wrapper.impl.ScriptCommand;
import com.alan.clients.script.api.wrapper.impl.ScriptModule;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector2f;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector3d;
import com.alan.clients.script.util.ScriptModuleInfo;
import hackclient.rise.ChatUtil;
import hackclient.rise.Command;
import hackclient.rise.Vector2f;
import hackclient.rise.Vector3d;
import hackclient.rise.a;
import hackclient.rise.ahk;
import hackclient.rise.aho;
import hackclient.rise.ajj;
import hackclient.rise.bl;
import hackclient.rise.bm;
import hackclient.rise.bs;
import hackclient.rise.bx;
import hackclient.rise.cb;
import hackclient.rise.cg;
import hackclient.rise.gj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import javax.script.ScriptException;
import net.minecraft.client.d;
import org.openjdk.nashorn.api.scripting.JSObject;

public class RiseAPI {
   private static final Map<gj, ScriptModule> SCRIPT_MODULE_MAP = new HashMap<>();
   private static final Map<Command, ScriptCommand> SCRIPT_COMMAND_MAP = new HashMap<>();

   private static ScriptModule getModule(gj var0) {
      SCRIPT_MODULE_MAP.putIfAbsent(var0, new ScriptModule(var0, true));
      return SCRIPT_MODULE_MAP.get(var0);
   }

   private static ScriptCommand getCommand(Command var0) {
      SCRIPT_COMMAND_MAP.putIfAbsent(var0, new ScriptCommand(var0));
      return SCRIPT_COMMAND_MAP.get(var0);
   }

   public ScriptModule registerModule(String var1, String var2) {
      AtomicReference var3 = new AtomicReference(null);
      RiseAPI$1 var4 = new RiseAPI$1(this, new ScriptModuleInfo(var1, var2), var3);
      var3.set(getModule(var4));
      a.a.g().f(var4);
      if (a.a.v() != null) {
         a.a.v().pD();
      }

      return (ScriptModule)var3.get();
   }

   public ScriptModule[] getModules() {
      ArrayList var1 = a.a.g().eh();
      ScriptModule[] var2 = new ScriptModule[var1.size()];

      for (int var3 = 0; var3 < var1.size(); var3++) {
         var2[var3] = new ScriptModule((gj)var1.get(var3));
      }

      return var2;
   }

   public ScriptModule getModule(String var1) {
      return new ScriptModule(a.a.g().q(var1));
   }

   public void rotate(float var1, float var2, double var3) {
      bs.a(new Vector2f(var1, var2), var3, cb.gG);
   }

   public float[] getRotations(int var1) {
      Vector2f var2 = ajj.z(d.BL().bkd.cn(var1));
      return new float[]{var2.x, var2.y};
   }

   public float[] getRotations(ScriptVector3d var1) {
      Vector2f var2 = ajj.d(new Vector3d(var1.getX(), var1.getY(), var1.getZ()));
      return new float[]{var2.x, var2.y};
   }

   public ScriptCommand registerCommand(String var1, String var2) {
      AtomicReference var3 = new AtomicReference(null);
      RiseAPI$2 var4 = new RiseAPI$2(this, var2, new String[]{var1}, var3);
      var3.set(getCommand(var4));
      a.a.i().aQ().add(var4);
      return (ScriptCommand)var3.get();
   }

   public ScriptCommand[] getCommands() {
      List var1 = a.a.i().aQ();
      ScriptCommand[] var2 = new ScriptCommand[var1.size()];

      for (int var3 = 0; var3 < var1.size(); var3++) {
         var2[var3] = getCommand((Command)var1.get(var3));
      }

      return var2;
   }

   public ScriptCommand getCommand(String var1) {
      return getCommand(a.a.i().b(var1));
   }

   public void displayChat(String var1) {
      ChatUtil.b(var1);
   }

   public void displayInfoNotification(String var1, String var2) {
      cg.e(var1, var2);
   }

   public void displayInfoNotification(String var1, String var2, int var3) {
      cg.a(var1, var2, var3);
   }

   public void pingspoof(int var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      bm.a(var1, var2, var3, var4, var5);
   }

   public void blink() {
      bm.blink();
   }

   public void dispatch() {
      bm.dispatch();
   }

   public void pingspoof(int var1) {
      bm.a(var1, true, false, false, false);
   }

   public String getRiseName() {
      return a.b;
   }

   public String getRiseVersion() {
      return "6";
   }

   public long getSystemMillis() {
      return System.currentTimeMillis();
   }

   public ScriptVector2f newVec2(float var1, float var2) {
      return new ScriptVector2f(var1, var2);
   }

   public ScriptVector3d newVec3(double var1, double var3, double var5) {
      return new ScriptVector3d(var1, var3, var5);
   }

   public int getFPS() {
      return d.Cu();
   }

   public long getPing() {
      return bl.getPing();
   }

   public boolean isBot(int var1) {
      return a.a.x().a(d.BL().bkd.cn(var1));
   }

   public boolean isFriend(String var1) {
      return bx.isFriend(var1);
   }

   public ScriptBlockPos newBlockPos(int var1, int var2, int var3) {
      ChatUtil.b("Please use world.newBlockPos(), instead of rise.newBlockPos().");
      return null;
   }

   public void setName(String var1) {
      a.b = var1;
   }

   public void threadPool(JSObject var1) {
      try {
      if (!var1.isFunction()) {
         throw new ScriptException("Not a function!");
      } else {
         ahk.aQf.execute(() -> var1.call(null, new Object[0]));
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void thread(JSObject var1) {
      try {
      if (!var1.isFunction()) {
         throw new ScriptException("Not a function!");
      } else {
         new Thread(() -> var1.call(null, new Object[0])).start();
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public String translate(String var1) {
      return aho.cf(var1);
   }

   public String getLocale() {
      return a.a.d().vn();
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
