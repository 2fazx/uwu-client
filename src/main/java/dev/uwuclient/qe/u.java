package dev.uwuclient.qe;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.uwuclient.qf;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.file.Path;
import java.util.List;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.class_124;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import net.minecraft.class_2558.class_10606;
import net.minecraft.class_2558.class_10607;
import net.minecraft.class_2558.class_10610;
import net.minecraft.class_2568.class_10613;

final class u {
   private static final int SHOWN = 10;

   private u() {
   }

   static void register() {
      ClientCommandRegistrationCallback.EVENT.register((ClientCommandRegistrationCallback)(var0, var1) -> {
         if (qf.allows("auto_base_finder")) {
            var0.register((LiteralArgumentBuilder)ClientCommandManager.literal("bases").executes(u::list));
         }
      });
   }

   private static int list(CommandContext<FabricClientCommandSource> var0) {
      FabricClientCommandSource var1 = (FabricClientCommandSource)var0.getSource();
      boolean var2 = B0.m65(var1.getClient());
      List var3 = dm.whole().stream().filter(var1x -> var1x.donut() == var2).toList();
      class_5250 var4 = class_2561.method_43470("Auto Base Finder: ").method_27692(class_124.field_1076);
      var1.sendFeedback(
         var4.method_10852(
            class_2561.method_43470(B0.m50(var3.isEmpty() ? "no bases found yet" : (var3.size() == 1 ? "1 base" : var3.size() + " bases")))
               .method_27692(class_124.field_1080)
         )
      );

      for (int var5 = var3.size() - 1; var5 >= Math.max(0, var3.size() - 10); var5--) {
         var1.sendFeedback(line((dm.m)var3.get(var5), var5 + 1));
      }

      return var3.size();
   }

   private static class_2561 line(dm.m var0, int var1) {
      String var2 = var0.x() + " " + var0.y() + " " + var0.z();
      boolean var3 = dev.uwuclient.eb.y.AUTO_BASE_FINDER.where.get();
      class_5250 var4 = class_2561.method_43470(var3 ? var2 : B0.m50("Base") + " " + var1)
         .method_27694(
            var1x -> var1x.method_10977(class_124.field_1068)
               .method_10958(new class_10606(var2))
               .method_10949(new class_10613(class_2561.method_43470(B0.m50("Click to copy"))))
         );
      var4.method_10852(
         class_2561.method_43470(" · " + z.shown(var0.words()) + " · " + B0.m50(ago(System.currentTimeMillis() - var0.time())))
            .method_27694(
               var2x -> var2x.method_10977(class_124.field_1080)
                  .method_10958((class_2558)(var3 ? new class_10610("/flyto " + var2 + " Base") : new class_10606(var2)))
                  .method_10949(new class_10613(class_2561.method_43470(B0.m50(var3 ? "Click to fly there" : "Click to copy"))))
            )
      );
      Path var5 = f.photo(var0.time());
      if (var5 != null) {
         var4.method_10852(
            class_2561.method_43470(" [" + B0.m50("Photo") + "]")
               .method_27694(
                  var1x -> var1x.method_10977(class_124.field_1076)
                     .method_10958(new class_10607(var5))
                     .method_10949(new class_10613(class_2561.method_43470(B0.m50("Click to see it"))))
               )
         );
      }

      return var4;
   }

   private static String ago(long var0) {
      long var2 = Math.max(0L, var0 / 60000L);
      return var2 < 1L ? "just now" : (var2 < 60L ? var2 + " min ago" : (var2 < 2880L ? var2 / 60L + " h ago" : var2 / 1440L + " days ago"));
   }
}
