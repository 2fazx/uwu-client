package dev.uwuclient.qe;

import com.sun.jna.Function;
import com.sun.jna.NativeLibrary;
import dev.uwuclient.qo;
import java.util.Locale;
import net.minecraft.class_310;

final class e {
   private static final int SYSTEM = 1;
   private static final int DISPLAY = 2;
   private static final int EVERY = 500;
   private static final boolean WINDOWS = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows");
   private static int ticks;
   private static boolean broken;

   private e() {
   }

   static void tick(class_310 var0) {
      var0.method_61964().method_61939();
      if (ticks++ % 500 == 0 && WINDOWS && !broken) {
         try {
            e.q.SET.invokeInt(new Object[]{3});
         } catch (Throwable var2) {
            broken = true;
            qo.LOGGER.warn("Auto Base Finder cannot keep the computer awake", var2);
         }
      }
   }

   private static final class q {
      static final Function SET = NativeLibrary.getInstance("kernel32").getFunction("SetThreadExecutionState", 63);
   }
}
