package dev.uwuclient.oy;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_124;

public final class w {
   private static final int FLAGS = 2;
   private static final Pattern SENT = Pattern.compile(
      "^(?:you sent ([a-z0-9_]{3,16}) an? (?:tpahere|tpa|teleport(?: here)? request)|(?:teleport )?request sent to ([a-z0-9_]{3,16}))\\.?$", 2
   );
   private static final Pattern OFF = Pattern.compile(
      "^(?:user disabled tpa(?:here)? requests|[a-z0-9_]{3,16} has teleportation disabled|this (?:user|player) is not accepting (?:teleport |tpa |tpahere )?requests)\\.?$",
      2
   );
   private static final Pattern OFFLINE = Pattern.compile("^(?:this (?:user|player) is not online|(?:error: )?player not found)\\.?$", 2);
   private static final Pattern UNSAFE = Pattern.compile("^you cannot tpa(?:here)? because .{1,60}$", 2);
   private static final Pattern COOLDOWN = Pattern.compile("^you cannot do this right now, on cooldown\\.?$", 2);
   private static final Pattern WAIT = Pattern.compile("^you need to wait another ([0-9]+(?:\\.[0-9]+)?) seconds? to execute a command\\.?$", 2);

   private w() {
   }

   public static w.l read(String var0) {
      String var1 = class_124.method_539(var0);
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.strip();
         if (var1.length() > 120) {
            return null;
         } else {
            Matcher var2 = SENT.matcher(var1);
            if (var2.find()) {
               String var3 = var2.group(1) != null ? var2.group(1) : var2.group(2);
               return new w.l(w.k.SENT, var3, 0.0);
            } else {
               var2 = WAIT.matcher(var1);
               if (var2.find()) {
                  return new w.l(w.k.WAIT, null, Double.parseDouble(var2.group(1)));
               } else if (OFF.matcher(var1).find()) {
                  return new w.l(w.k.OFF, null, 0.0);
               } else if (OFFLINE.matcher(var1).find()) {
                  return new w.l(w.k.OFFLINE, null, 0.0);
               } else if (UNSAFE.matcher(var1).find()) {
                  return new w.l(w.k.UNSAFE, null, 0.0);
               } else {
                  return COOLDOWN.matcher(var1).find() ? new w.l(w.k.COOLDOWN, null, 0.0) : null;
               }
            }
         }
      }
   }

   static String key(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   public static enum k {
      SENT,
      OFF,
      OFFLINE,
      UNSAFE,
      COOLDOWN,
      WAIT;
   }

   public record l(w.k kind, String name, double seconds) {
   }
}
