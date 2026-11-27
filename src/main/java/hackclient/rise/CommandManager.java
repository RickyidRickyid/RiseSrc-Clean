package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import lombok.Generated;

public final class CommandManager {
   private final List<Command> bp = new ArrayList<>();
   @EventLink
   public final dk<Event_dq> bq = var1 -> {
      u var2 = this.a(var1.getMessage(), true);
      if (var2 != u.br) {
         var1.cF();
      }
   };

   public void init() {
      this.a(new BindCommand());
      this.a(new ModuleCommand());
      this.a(new ClipCommand());
      this.a(new ConfigCommand());
      this.a(new FriendCommand());
      this.a(new HelpCommand());
      this.a(new InsultsCommand());
      this.a(new NameCommand());
      this.a(new TitleCommand());
      this.a(new PanicCommand());
      this.a(new SayCommand());
      this.a(new ScriptCommand());
      this.a(new StuckCommand());
      this.a(new ToggleCommand());
      this.a(new SpotifyCommand());
      this.a(new TargetCommand());
      a.a.e().b(this);
   }

   public void a(Command var1) {
      this.bp.add(var1);
   }

   public <T extends Command> T b(String var1) {
      return (T)this.bp
         .stream()
         .filter(var1x -> Arrays.stream(var1x.getExpressions()).anyMatch(var1xx -> var1xx.equalsIgnoreCase(var1)))
         .findAny()
         .orElse(null);
   }

   public u c(String var1) {
      return this.a(var1, true);
   }

   public u a(String var1, boolean var2) {
      if (var1 == null) {
         return u.br;
      } else {
         String var3 = var1.trim();
         if (var3.isEmpty()) {
            return u.br;
         } else {
            boolean var4 = var3.startsWith(".");
            boolean var5 = !var2 && var3.startsWith("/");
            if (var4) {
               var3 = var3.substring(1);
            } else if (var5) {
               var3 = var3.substring(1);
            } else if (var2) {
               return u.br;
            }

            if (var3.isEmpty()) {
               ChatUtil.b("command.unknown");
               return u.bt;
            } else {
               String[] var6 = var3.trim().split("\\s+");
               AtomicBoolean var7 = new AtomicBoolean(false);
               AtomicReference var8 = new AtomicReference(null);

               try {
                  this.bp
                     .stream()
                     .filter(var1x -> Arrays.stream(var1x.getExpressions()).anyMatch(var1xx -> var1xx.equalsIgnoreCase(var6[0])))
                     .forEach(var3x -> {
                        var7.set(true);
                        var8.set(var3x);
                        var3x.execute(var6);
                     });
               } catch (Exception var11) {
                  var11.printStackTrace();
               }

               if (!var7.get()) {
                  ChatUtil.b("command.unknown");
                  return u.bt;
               } else {
                  try {
                     aft.ts().a((Command)var8.get(), var6);
                  } catch (Throwable var10) {
                  }

                  return u.bs;
               }
            }
         }
      }
   }

   @Generated
   public List<Command> aQ() {
      return this.bp;
   }
}
