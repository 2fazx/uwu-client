package dev.uwuclient.o8;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.uwuclient.qo;
import dev.uwuclient.om.d;
import dev.uwuclient.om.l;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_1109;
import net.minecraft.class_124;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3675;
import net.minecraft.class_5250;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2902.class_2903;

public final class y {
   private static final Pattern NUMBER = Pattern.compile("[-+]?\\d+(?:\\.\\d+)?");
   private static final double TELEPORT = 60.0;
   private static y.t parsed;
   private static String parsedFrom = "";
   private static String parsedWorld = "";
   private static boolean primed;
   private static float setAt = -10.0F;
   private static double closing;
   private static double lastDistance = -1.0;
   private static boolean arrived;
   private static float arrivedAt = -10.0F;
   private static int clearIn = -1;
   private static boolean clearHeld;
   private static float ground = Float.NaN;
   private static final double[] AT = new double[3];

   private y() {
   }

   public static d module() {
      return dev.uwuclient.eb.y.AUTO_ELYTRA;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(y::tick);
      ClientCommandRegistrationCallback.EVENT
         .register(
            (ClientCommandRegistrationCallback)(var0, var1) -> var0.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal("flyto").executes(var0x -> status(var0x)))
                  .then(ClientCommandManager.argument("where", StringArgumentType.greedyString()).executes(y::command))
            )
         );
   }

   public static y.t destination() {
      d var0 = module();
      String var1 = var0.target.get();
      if (!var1.equals(parsedFrom) || !var0.world.get().equals(parsedWorld)) {
         y.t var2 = parsed;
         parsedFrom = var1;
         parsedWorld = var0.world.get();
         parsed = parse(var1, parsedWorld);
         if (parsed != null && (var2 == null || var2.x != parsed.x || var2.z != parsed.z || !var2.world.equals(parsed.world))) {
            setAt = dev.uwuclient.er.t.get().time();
            arrived = false;
            arrivedAt = -10.0F;
            lastDistance = -1.0;
            closing = 0.0;
            ground = Float.NaN;
            if (primed) {
               l.destinationChanged();
            }
         }

         primed = true;
      }

      return parsed;
   }

   static y.t parse(String var0, String var1) {
      String var2 = var0.trim();
      if (var2.isEmpty()) {
         return null;
      } else {
         Matcher var3 = NUMBER.matcher(var2);
         double[] var4 = new double[3];
         int var5 = 0;

         int var6;
         for (var6 = 0; var5 < 3 && var3.find(); var6 = var3.end()) {
            String var7 = var2.substring(var6, var3.start());
            if (!var7.matches("[\\s,;:/xyzXYZ=]*")) {
               break;
            }

            var4[var5++] = Double.parseDouble(var3.group());
         }

         if (var5 < 2) {
            return null;
         } else {
            String var8 = var2.substring(var6).replaceFirst("^[\\s,;:·|-]+", "").trim();
            return var5 == 2 ? new y.t(var4[0], 0.0, var4[1], false, var8, var1) : new y.t(var4[0], var4[1], var4[2], true, var8, var1);
         }
      }
   }

   static String worldOf(class_1937 var0) {
      if (var0.method_27983() == class_1937.field_25180) {
         return "Nether";
      } else {
         return var0.method_27983() == class_1937.field_25181 ? "The End" : "Overworld";
      }
   }

   public static boolean here(class_1937 var0, double[] var1) {
      y.t var2 = destination();
      if (var2 == null) {
         return false;
      } else {
         String var3 = worldOf(var0);
         double var4;
         if (var3.equals(var2.world)) {
            var4 = 1.0;
         } else if (var3.equals("Nether") && var2.world.equals("Overworld")) {
            var4 = 0.125;
         } else {
            if (!var3.equals("Overworld") || !var2.world.equals("Nether")) {
               return false;
            }

            var4 = 8.0;
         }

         var1[0] = centre(var2.x * var4);
         var1[2] = centre(var2.z * var4);
         var1[1] = var4 == 1.0 && var2.hasY ? var2.y : Double.NaN;
         return true;
      }
   }

   public static boolean carried(class_1937 var0) {
      y.t var1 = destination();
      return var1 != null && !worldOf(var0).equals(var1.world);
   }

   private static double centre(double var0) {
      return var0 == Math.floor(var0) ? var0 + 0.5 : var0;
   }

   public static float groundAt(class_638 var0, double var1, double var3) {
      int var5 = (int)Math.floor(var1);
      int var6 = (int)Math.floor(var3);
      class_2818 var7 = var0.method_2935().method_12126(var5 >> 4, var6 >> 4, false);
      if (var7 != null && !var7.method_12223()) {
         int var8 = var7.method_12005(class_2903.field_13203, var5 & 15, var6 & 15) + 1;
         return var0.method_27983() == class_1937.field_25180 && var8 >= 127 ? Float.NaN : var8;
      } else {
         return Float.NaN;
      }
   }

   static float baseY(class_638 var0, double[] var1, double var2) {
      if (!Double.isNaN(var1[1])) {
         return (float)var1[1];
      } else {
         float var4 = groundAt(var0, var1[0], var1[2]);
         if (!Float.isNaN(var4)) {
            ground = Float.isNaN(ground) ? var4 : ground;
            return ground;
         } else {
            return Float.isNaN(ground) ? (float)Math.min(var2, (double)(var0.method_8615() + 8)) : ground;
         }
      }
   }

   public static double closing() {
      return closing;
   }

   public static boolean arrived() {
      return arrived;
   }

   public static float arrivedAt() {
      return arrivedAt;
   }

   public static float setAt() {
      return setAt;
   }

   public static boolean active() {
      return module().enabled() && destination() != null;
   }

   public static void disabled() {
      arrived = false;
      lastDistance = -1.0;
      closing = 0.0;
   }

   private static void tick(class_310 var0) {
      pollClearKey(var0);
      if (clearIn > 0 && --clearIn == 0) {
         module().target.set("");
      }

      class_746 var1 = var0.field_1724;
      if (active() && var1 != null && var0.field_1687 != null && here(var0.field_1687, AT)) {
         if (Double.isNaN(AT[1])) {
            float var2 = groundAt(var0.field_1687, AT[0], AT[2]);
            if (!Float.isNaN(var2)) {
               ground = Float.isNaN(ground) ? var2 : ground + (var2 - ground) * 0.2F;
            }
         }

         double var10 = AT[0] - var1.method_23317();
         double var4 = AT[2] - var1.method_23321();
         double var6 = Math.sqrt(var10 * var10 + var4 * var4);
         if (lastDistance >= 0.0 && Math.abs(var6 - lastDistance) < 60.0) {
            double var8 = (lastDistance - var6) * 20.0;
            closing = closing + (var8 - closing) * 0.12;
         } else {
            closing = 0.0;
         }

         lastDistance = var6;
         double var11 = module().arrive.get();
         if (!arrived && var6 <= var11) {
            arrived = true;
            arrivedAt = dev.uwuclient.er.t.get().time();
            if (!l.landing()) {
               announceArrival(var0, false);
            }
         } else if (arrived && var6 > var11 + 16.0) {
            arrived = false;
         }
      } else {
         lastDistance = -1.0;
         closing = 0.0;
      }
   }

   public static void announceArrival(class_310 var0, boolean var1) {
      y.t var2 = destination();
      String var3 = var2 != null && !var2.name.isEmpty() ? var2.name : null;
      String var4 = var1 ? (var3 != null ? "You landed at " + var3 : "You landed") : (var3 != null ? "You arrived at " + var3 : "You arrived");
      dev.uwuclient.o.d.push("Auto Elytra", var4, "map-pin-check", true);
      if (module().sound.get()) {
         var0.method_1483().method_4873(class_1109.method_4757((class_3414)class_3417.field_14725.comp_349(), 1.5F, 0.55F));
         var0.method_1483().method_4873(class_1109.method_4757(class_3417.field_26980, 1.0F, 0.7F));
      }

      if (module().clearOnArrival.get()) {
         clearIn = 60;
      }
   }

   private static void pollClearKey(class_310 var0) {
      int var1 = module().clear.key();
      boolean var2 = var1 != -1 && var1 > 0 && var0.field_1755 == null && class_3675.method_15987(var0.method_22683(), var1);
      if (var2 && !clearHeld && module().enabled() && destination() != null) {
         clear();
         dev.uwuclient.o.d.push("Auto Elytra", "Destination cleared", "navigation-2", false);
      }

      clearHeld = var2;
   }

   static void clear() {
      module().target.set("");
      clearIn = -1;
   }

   private static int status(CommandContext<FabricClientCommandSource> var0) {
      y.t var1 = destination();
      if (var1 == null) {
         say(
            var0,
            prefix()
               .method_10852(
                  class_2561.method_43470("/flyto <x> <z> [name], /flyto <x> <y> <z>, /flyto here, /flyto go, /flyto stop, /flyto clear")
                     .method_27692(class_124.field_1080)
               )
         );
      } else {
         l.b var2 = l.phase();
         say(
            var0,
            prefix()
               .method_10852(class_2561.method_43470(describe(var1)).method_27692(class_124.field_1068))
               .method_10852(class_2561.method_43470(var2 != null ? " · " + var2.label.toLowerCase(Locale.ROOT) : "").method_27692(class_124.field_1080))
         );
      }

      return 1;
   }

   private static int command(CommandContext<FabricClientCommandSource> var0) {
      String var1 = StringArgumentType.getString(var0, "where").trim();
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      String var4 = var1.toLowerCase(Locale.ROOT);
      if (var4.equals("clear") || var4.equals("off")) {
         l.stop(null);
         clear();
         say(var0, prefix().method_10852(class_2561.method_43470("destination cleared").method_27692(class_124.field_1080)));
         return 1;
      } else if (var4.equals("stop") || var4.equals("pause")) {
         l.stop(null);
         say(var0, prefix().method_10852(class_2561.method_43470("autopilot stopped").method_27692(class_124.field_1080)));
         return 1;
      } else if (var3 == null || var2.field_1687 == null) {
         return 0;
      } else if (!var4.equals("go") && !var4.equals("fly") && !var4.equals("start")) {
         boolean var6 = var4.equals("here") || var4.startsWith("here ");
         String var11;
         if (var6) {
            String var7 = var1.length() > 4 ? var1.substring(5).trim() : "";
            var11 = format(var3.method_31477(), var3.method_31478(), var3.method_31479(), true) + (var7.isEmpty() ? "" : " " + var7);
         } else {
            var11 = resolve(var1, var3);
            if (var11 == null) {
               say(
                  var0,
                  prefix()
                     .method_10852(class_2561.method_43470("use /flyto <x> <z> or /flyto <x> <y> <z>, a name may follow").method_27692(class_124.field_1061))
               );
               return 0;
            }
         }

         d var12 = module();
         String var8 = worldOf(var2.field_1687);
         Runnable var9 = () -> {
            var12.world.set(var8);
            var12.target.set(var11);
            var12.setEnabled(true);
            destination();
         };
         if (var6) {
            l.quietly(var9);
         } else {
            var9.run();
            l.arm(var2, true);
         }

         y.t var10 = destination();
         say(var0, prefix().method_10852(class_2561.method_43470(var10 != null ? describe(var10) : var11).method_27692(class_124.field_1068)));
         return 1;
      } else {
         d var5 = module();
         if (!var5.autopilot()) {
            say(var0, prefix().method_10852(class_2561.method_43470("set Mode to Autopilot first").method_27692(class_124.field_1061)));
            return 0;
         } else {
            var5.setEnabled(true);
            l.arm(var2, false);
            return 1;
         }
      }
   }

   private static String resolve(String var0, class_746 var1) {
      String[] var2 = var0.replace(',', ' ').trim().split("\\s+");
      double[] var3 = new double[3];
      int var4 = 0;

      int var5;
      for (var5 = 0; var5 < var2.length && var4 < 3; var5++) {
         String var6 = var2[var5];
         Double var7 = number(var6, var4, var2, var1);
         if (var7 == null) {
            break;
         }

         var3[var4++] = var7;
      }

      if (var4 < 2) {
         return null;
      } else {
         StringBuilder var8 = new StringBuilder();

         for (int var9 = var5; var9 < var2.length; var9++) {
            var8.append(var9 > var5 ? " " : "").append(var2[var9]);
         }

         String var10 = var4 == 2 ? format(var3[0], 0.0, var3[1], false) : format(var3[0], var3[1], var3[2], true);
         return var8.isEmpty() ? var10 : var10 + " " + var8;
      }
   }

   private static Double number(String var0, int var1, String[] var2, class_746 var3) {
      try {
         if (!var0.startsWith("~")) {
            return NUMBER.matcher(var0).matches() ? Double.parseDouble(var0) : null;
         } else {
            int var4 = 0;

            for (String var8 : var2) {
               if (!var8.startsWith("~") && !NUMBER.matcher(var8).matches()) {
                  break;
               }

               var4++;
            }
            double var10 = switch (var1) {
               case 0 -> var3.method_23317();
               case 1 -> var4 >= 3 ? var3.method_23318() : var3.method_23321();
               default -> var3.method_23321();
            };
            return Math.floor(var10) + (var0.length() > 1 ? Double.parseDouble(var0.substring(1)) : 0.0);
         }
      } catch (NumberFormatException var9) {
         return null;
      }
   }

   private static String format(double var0, double var2, double var4, boolean var6) {
      return var6 ? number(var0) + " " + number(var2) + " " + number(var4) : number(var0) + " " + number(var4);
   }

   private static String number(double var0) {
      return var0 == Math.rint(var0) ? Long.toString((long)var0) : String.format(Locale.ROOT, "%.1f", var0);
   }

   private static String describe(y.t var0) {
      String var1 = var0.hasY ? format(var0.x, var0.y, var0.z, true) : format(var0.x, 0.0, var0.z, false);
      String var2 = var0.world.equals("Overworld") ? "" : " (" + var0.world + ")";
      return (var0.name.isEmpty() ? "" : var0.name + " · ") + var1 + var2;
   }

   private static class_5250 prefix() {
      return class_2561.method_43470("Auto Elytra: ").method_27692(class_124.field_1076);
   }

   private static void say(CommandContext<FabricClientCommandSource> var0, class_2561 var1) {
      ((FabricClientCommandSource)var0.getSource()).sendFeedback(var1);
   }

   public static void render() {
      if (active()) {
         b.render(class_310.method_1551());
      }
   }

   public static void dev(String var0) {
      class_310 var1 = class_310.method_1551();
      y.t var2 = destination();
      boolean var3 = var1.field_1687 != null && here(var1.field_1687, AT);
      qo.LOGGER
         .info(
            "Fly To: {} here={} at={} {} {} closing={} arrived={} pill={}",
            new Object[]{var2, var3, AT[0], AT[1], AT[2], String.format(Locale.ROOT, "%.2f", closing), arrived, s.state()}
         );
   }

   public record t(double x, double y, double z, boolean hasY, String name, String world) {
   }
}
