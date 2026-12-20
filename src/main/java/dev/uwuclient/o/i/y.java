package dev.uwuclient.o.i;

import net.minecraft.class_642;

public final class y extends q {
   public y() {
      super("server_info", "Server", "The address of the server you are on", "server", 0.0, 0.0);
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      if (var1.mc.method_1496()) {
         return "Singleplayer";
      } else {
         class_642 var2 = var1.mc.method_1558();
         return var2 == null ? "Offline" : var2.field_3761;
      }
   }

   @Override
   protected String sample() {
      return "play.uwuclient.dev";
   }
}
