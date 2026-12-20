package dev.uwuclient.e5;

import dev.uwuclient.qo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;

public final class h {
   private static final String OLD_ID = "vespera";

   private h() {
   }

   public static void run() {
      Path var0 = FabricLoader.getInstance().getConfigDir();
      Path var1 = FabricLoader.getInstance().getGameDir();
      copyOver(var0.resolve("vespera"), var0.resolve("uwuclient"));
      copyOver(var1.resolve("vespera"), var1.resolve("uwuclient"));
      keyBindings(var1.resolve("options.txt"));
   }

   private static void copyOver(final Path var0, Path var1) {
      if (Files.isDirectory(var0) && !Files.exists(var1)) {
         final Path var2 = var1.resolveSibling(var1.getFileName() + ".moving");

         try {
            deleteTree(var2);
            Files.walkFileTree(
               var0,
               new SimpleFileVisitor<Path>() {
                  public FileVisitResult preVisitDirectory(Path var1, BasicFileAttributes var2x) throws IOException {
                     Files.createDirectories(this.target(var1));
                     return FileVisitResult.CONTINUE;
                  }

                  public FileVisitResult visitFile(Path var1, BasicFileAttributes var2x) throws IOException {
                     Path var3 = this.target(var1);
                     String var4 = var1.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".json") ? h.utf8(var1) : null;
                     if (var4 != null) {
                        Files.writeString(var3, h.rename(var4), StandardCharsets.UTF_8);
                     } else {
                        Files.copy(var1, var3, StandardCopyOption.COPY_ATTRIBUTES);
                     }

                     Files.getFileAttributeView(var3, BasicFileAttributeView.class)
                        .setTimes(var2x.lastModifiedTime(), var2x.lastAccessTime(), var2x.creationTime());
                     return FileVisitResult.CONTINUE;
                  }

                  private Path target(Path var1) {
                     Path var2x = var2;

                     for (Path var4 : var0.relativize(var1)) {
                        if (!var4.toString().isEmpty()) {
                           var2x = var2x.resolve(h.rename(var4.toString()));
                        }
                     }

                     return var2x;
                  }
               }
            );
            Files.move(var2, var1);
            qo.LOGGER.info("Brought {} over from Vespera to {}", var0, var1);
         } catch (RuntimeException | IOException var6) {
            qo.LOGGER.error("Could not bring {} over from Vespera", var0, var6);

            try {
               deleteTree(var2);
            } catch (IOException var5) {
            }
         }
      }
   }

   private static void keyBindings(Path var0) {
      if (Files.isRegularFile(var0)) {
         try {
            List<String> var1 = Files.readAllLines(var0, StandardCharsets.UTF_8);
            String var2 = "key_key.vespera.";
            String var3 = "key_key.uwuclient.";
            if (var1.stream().anyMatch(var1x -> var1x.startsWith(var3))) {
               return;
            }

            ArrayList var4 = new ArrayList();

            for (String var6 : var1) {
               if (var6.startsWith(var2)) {
                  var4.add(var3 + var6.substring(var2.length()));
               }
            }

            if (var4.isEmpty()) {
               return;
            }

            var1.addAll(var4);
            Path var8 = var0.resolveSibling("options.txt.uwuclient");
            Files.write(var8, var1, StandardCharsets.UTF_8);
            Files.move(var8, var0, StandardCopyOption.REPLACE_EXISTING);
            qo.LOGGER.info("Brought {} key bindings over from Vespera", var4.size());
         } catch (RuntimeException | IOException var7) {
            qo.LOGGER.error("Could not bring the key bindings over from Vespera", var7);
         }
      }
   }

   private static String rename(String var0) {
      return var0.replace("VESPERA", "UWU CLIENT").replace("Vespera", "uwu client").replace("vespera", "uwuclient");
   }

   private static String utf8(Path var0) throws IOException {
      try {
         return StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(Files.readAllBytes(var0))).toString();
      } catch (CharacterCodingException var2) {
         return null;
      }
   }

   private static void deleteTree(Path var0) throws IOException {
      if (Files.exists(var0)) {
         Files.walkFileTree(var0, new SimpleFileVisitor<Path>() {
            public FileVisitResult visitFile(Path var1, BasicFileAttributes var2) throws IOException {
               Files.delete(var1);
               return FileVisitResult.CONTINUE;
            }

            public FileVisitResult postVisitDirectory(Path var1, IOException var2) throws IOException {
               Files.delete(var1);
               return FileVisitResult.CONTINUE;
            }
         });
      }
   }
}
