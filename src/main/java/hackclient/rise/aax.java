package hackclient.rise;

import java.lang.reflect.Method;

public final class aax extends aau {
   private static final String[] aAj = new String[]{
      "sun.instrument.InstrumentationImpl",
      "java.lang.instrument.Instrumentation",
      "java.lang.instrument.ClassDefinition",
      "java.lang.instrument.ClassFileTransformer",
      "java.lang.instrument.IllegalClassFormatException",
      "java.lang.instrument.UnmodifiableClassException"
   };
   private final Method aAk;

   public aax() {
      super(aav.aAc, true);
      try {

      try {
         this.aAk = ClassLoader.class.getDeclaredMethod("findLoadedClass0", String.class);
      } catch (Throwable var2) {
         throw var2;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @Override
   public boolean oI() {
      try {
      ClassLoader var1 = ClassLoader.getSystemClassLoader();

      for (String var5 : aAj) {
         Object var6 = this.aAk.invoke(var1, var5);
         if (var6 != null) {
            a.a.f().oN();
            return true;
         }
      }

      return false;
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
