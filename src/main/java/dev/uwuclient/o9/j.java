package dev.uwuclient.o9;

import dev.uwuclient.qo;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_3414;

public final class j {
   static final class_3414 CHIME = class_3414.method_47908(qo.id("ui.vanish"));
   private static final Map<String, class_3414> VOICES = Map.of();

   private j() {
   }

   static class_3414 of(String var0) {
      return VOICES.get(var0.toLowerCase(Locale.ROOT));
   }
}
