package dev.uwuclient.qe;

import dev.uwuclient.qo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MessageFormatter;

final class d0 {
   private static final ExecutorService PEN = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client base finder log");
      var1.setDaemon(true);
      return var1;
   });

   private d0() {
   }

   static void say(String var0, Object... var1) {
      FormattingTuple var2 = MessageFormatter.arrayFormat(var0, var1);
      PEN.execute(() -> qo.LOGGER.info(var2.getMessage()));
   }

   static void warn(String var0, Object... var1) {
      FormattingTuple var2 = MessageFormatter.arrayFormat(var0, var1);
      PEN.execute(() -> qo.LOGGER.warn(var2.getMessage(), var2.getThrowable()));
   }
}
