package dev.uwuclient.eo;

import com.google.gson.GsonBuilder;
import dev.uwuclient.qo;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

final class z {
   private static final ExecutorService IO = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Packet Probe export");
      var1.setDaemon(true);
      return var1;
   });
   private static Future<?> pending;
   static volatile String lastError = "";

   static Path save(Path var0, z.h var1, boolean var2) {
      if (var2 && pending != null && !pending.isDone()) {
         return var0;
      } else {
         pending = IO.submit(
            () -> {
               try {
                  Files.createDirectories(var0);
                  write(var0.resolve("report.json"), new GsonBuilder().setPrettyPrinting().create().toJson(var1));
                  StringBuilder var2x = new StringBuilder(
                     "score,source,detail,x,y,z,count,first_ms,last_ms,observer_x,observer_y,observer_z,camera_x,camera_y,camera_z,freecam,seen_from_above,max_chunk_distance,unloaded\n"
                  );

                  for (b.a var4 : var1.hits()) {
                     var2x.append(var4.score())
                        .append(',')
                        .append(quote(var4.source()))
                        .append(',')
                        .append(quote(var4.detail()))
                        .append(',')
                        .append(var4.x())
                        .append(',')
                        .append(var4.y())
                        .append(',')
                        .append(var4.z())
                        .append(',')
                        .append(var4.count())
                        .append(',')
                        .append(var4.first())
                        .append(',')
                        .append(var4.last())
                        .append(',')
                        .append(var4.observer().x())
                        .append(',')
                        .append(var4.observer().y())
                        .append(',')
                        .append(var4.observer().z())
                        .append(',')
                        .append(var4.observer().cameraX())
                        .append(',')
                        .append(var4.observer().cameraY())
                        .append(',')
                        .append(var4.observer().cameraZ())
                        .append(',')
                        .append(var4.observer().freecam())
                        .append(',')
                        .append(var4.seenFromAbove())
                        .append(',')
                        .append(var4.maxChunkDistance())
                        .append(',')
                        .append(var4.unloaded())
                        .append('\n');
                  }

                  write(var0.resolve("hits.csv"), var2x.toString());
                  StringBuilder var9 = new StringBuilder(
                     "chunk_x,chunk_z,packets,non_air_below_zero,block_counts,last_ms,observer_x,observer_y,observer_z,camera_x,camera_y,camera_z,freecam,unloaded\n"
                  );

                  for (b.n var5 : var1.chunks()) {
                     var9.append(var5.x())
                        .append(',')
                        .append(var5.z())
                        .append(',')
                        .append(var5.packets())
                        .append(',')
                        .append(var5.nonAir())
                        .append(',')
                        .append(quote(var5.blocks()))
                        .append(',')
                        .append(var5.last())
                        .append(',')
                        .append(var5.observer().x())
                        .append(',')
                        .append(var5.observer().y())
                        .append(',')
                        .append(var5.observer().z())
                        .append(',')
                        .append(var5.observer().cameraX())
                        .append(',')
                        .append(var5.observer().cameraY())
                        .append(',')
                        .append(var5.observer().cameraZ())
                        .append(',')
                        .append(var5.observer().freecam())
                        .append(',')
                        .append(var5.unloaded())
                        .append('\n');
                  }

                  write(var0.resolve("chunks.csv"), var9.toString());
                  StringBuilder var11 = new StringBuilder("time_ms,observer_x,observer_y,observer_z,camera_x,camera_y,camera_z,freecam\n");

                  for (b.i var6 : var1.route()) {
                     var11.append(var6.time())
                        .append(',')
                        .append(var6.x())
                        .append(',')
                        .append(var6.y())
                        .append(',')
                        .append(var6.z())
                        .append(',')
                        .append(var6.cameraX())
                        .append(',')
                        .append(var6.cameraY())
                        .append(',')
                        .append(var6.cameraZ())
                        .append(',')
                        .append(var6.freecam())
                        .append('\n');
                  }

                  write(var0.resolve("route.csv"), var11.toString());
                  StringBuilder var13 = new StringBuilder(
                     "chunk_x,chunk_z,packets,arrays,zero_arrays,empty_sections,omitted_sections,lit_voxels,peak_light,last_ms,observer_x,observer_y,observer_z\n"
                  );

                  for (b.r var7 : var1.lightCoverage()) {
                     var13.append(var7.x())
                        .append(',')
                        .append(var7.z())
                        .append(',')
                        .append(var7.packets())
                        .append(',')
                        .append(var7.arrays())
                        .append(',')
                        .append(var7.zeroArrays())
                        .append(',')
                        .append(var7.emptySections())
                        .append(',')
                        .append(var7.omittedSections())
                        .append(',')
                        .append(var7.litVoxels())
                        .append(',')
                        .append(var7.peakLight())
                        .append(',')
                        .append(var7.last())
                        .append(',')
                        .append(var7.observer().x())
                        .append(',')
                        .append(var7.observer().y())
                        .append(',')
                        .append(var7.observer().z())
                        .append('\n');
                  }

                  write(var0.resolve("light-coverage.csv"), var13.toString());
                  lastError = "";
               } catch (RuntimeException | IOException var8) {
                  lastError = var8.toString();
                  qo.LOGGER.error("Packet Probe could not export {}", var0, var8);
               }
            }
         );
         return var0;
      }
   }

   private static String quote(String var0) {
      return "\"" + var0.replace("\"", "\"\"") + "\"";
   }

   private static void write(Path var0, String var1) throws IOException {
      Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
      Files.writeString(var2, var1, StandardCharsets.UTF_8);
      Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
   }

   static void finish() {
      IO.shutdown();

      try {
         if (!IO.awaitTermination(5L, TimeUnit.SECONDS)) {
            qo.LOGGER.warn("Packet Probe export still pending at shutdown");
         }
      } catch (InterruptedException var1) {
         Thread.currentThread().interrupt();
      }
   }

   record h(
      int format,
      String session,
      String server,
      String dimension,
      long exportedAt,
      String interpretation,
      long errors,
      long observations,
      long evictedHits,
      long evictedChunks,
      long rejected,
      Map<String, Long> packets,
      List<b.a> hits,
      List<b.n> chunks,
      List<String> marks,
      boolean scanChunks,
      boolean scanLights,
      List<b.i> route,
      List<b.r> lightCoverage,
      long evictedRoute,
      long evictedLightCoverage
   ) {
   }
}
