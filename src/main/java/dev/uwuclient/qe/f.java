package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B0;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.FabricLoader;

final class f {
   private static final Pattern DONE = Pattern.compile("\\bhomes?\\b.*\\b(set|saved|created|updated|made)\\b");
   private static final Pattern NOT = Pattern.compile(
      "\\b(not|no|max|maximum|limit|already|reached|too many|unable|failed|full|first|delete|usage)\\b|n't\\b|cannot"
   );
   private static final Pattern MISSING = Pattern.compile("^unknown (or incomplete )?command|\\bpermissions?\\b");
   private static final DateTimeFormatter NAME = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss", Locale.ROOT).withZone(ZoneId.systemDefault());
   private static final ExecutorService WRITER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client base finder files");
      var1.setDaemon(true);
      return var1;
   });
   dm.m base;
   final int number;
   final String id = UUID.randomUUID().toString().replace("-", "");
   List<byte[]> pictures = List.of();
   f.o home = f.o.NONE;
   String place;
   dy.x verdict = dy.x.WHOLE;

   f(dm.m var1, int var2) {
      this.base = var1;
      this.number = var2;
   }

   static f.o answer(String var0) {
      if (var0.length() > 160) {
         return null;
      } else if (MISSING.matcher(var0).find()) {
         return f.o.REFUSED;
      } else if (!var0.contains("home")) {
         return null;
      } else if (NOT.matcher(var0).find()) {
         return f.o.REFUSED;
      } else {
         return DONE.matcher(var0).find() ? f.o.SET : null;
      }
   }

   void keep(List<byte[]> var1) {
      if (!var1.isEmpty() && this.pictures.isEmpty()) {
         this.pictures = List.copyOf(var1);
         List var2 = this.pictures;
         long var3 = this.base.time();
         WRITER.execute(() -> {
            try {
               Files.createDirectories(folder());

               for (int var3x = 0; var3x < var2.size(); var3x++) {
                  Files.write(file(var3, var3x), (byte[])var2.get(var3x));
               }
            } catch (IOException var4) {
               d0.warn("Auto Base Finder could not save a photo", var4);
            }
         });
      }
   }

   static Path folder() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("basefinder").resolve("photos");
   }

   private static Path file(long var0, int var2) {
      return folder().resolve(NAME.format(Instant.ofEpochMilli(var0)) + (var2 == 0 ? "" : "_" + (var2 + 1)) + ".jpg");
   }

   static Path photo(long var0) {
      Path var2 = file(var0, 0);
      return Files.isRegularFile(var2) ? var2 : null;
   }

   String homeWord() {
      return switch (this.home) {
         case NONE -> null;
         case SET -> B0.m50(this.place != null && this.place.matches("\\d+") ? "Home " + this.place + " set" : "Home set");
         case REFUSED -> B0.m50("No home set: the server says no");
         case UNSURE -> B0.m50("No answer about the home");
      };
   }

   static enum o {
      NONE("none"),
      SET("set"),
      REFUSED("refused"),
      UNSURE("unsure");

      final String id;

      private o(String var3) {
         this.id = var3;
      }
   }
}
