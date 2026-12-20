package dev.uwuclient.qe;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ProcessBuilder.Redirect;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.regex.Pattern;

final class x {
   static final String[] FORMATS = new String[]{"mp3", "wav", "flac", "ogg", "opus", "aac", "m4a", "webm", "mp4", "mkv"};
   private static final Set<String> HOSTS = Set.of("youtube.com", "www.youtube.com", "m.youtube.com", "music.youtube.com", "youtu.be");
   private static final Pattern ID = Pattern.compile("[a-zA-Z0-9_-]{11}");
   private static volatile x.j current;
   private static volatile int volume;
   private static String source = "";
   private static long changed;
   private static volatile String status = "Off";

   private x() {
   }

   static String status() {
      return status;
   }

   static void stop() {
      x.j var0 = current;
      current = null;
      if (var0 != null) {
         var0.close();
      }

      status = "Off";
   }

   static void tick(dd var0) {
      if (!var0.loop.get()) {
         stop();
      } else {
         update(var0.media.get().strip(), (int)Math.round(100.0 * var0.loopVolume.get()), System.nanoTime());
      }
   }

   static void update(String var0, int var1, long var2) {
      if (!var0.equals(source)) {
         stop();
         source = var0;
         changed = var2;
      }

      volume = Math.clamp((long)var1, 0, 100);
      if (source.isBlank() || var2 - changed < 750000000L) {
         status = "Choose a file or paste a YouTube link";
      } else if (!dr.ready(var2)) {
         stop();
         status = "Waiting for unmuted proximity voice chat";
      } else {
         x.j var4 = current;
         if (var4 == null) {
            var4 = new x.j(source);
            current = var4;
            var4.start();
         }

         status = var4.status;
      }
   }

   static short[] frame() {
      x.j var0 = current;
      if (var0 == null) {
         return null;
      } else {
         short[] var1 = var0.poll();
         int var2 = volume;
         if (var1 != null && var2 != 0 && current == var0) {
            for (int var3 = 0; var3 < var1.length; var3++) {
               var1[var3] = (short)(var1[var3] * var2 / 100);
            }

            return var1;
         } else {
            return null;
         }
      }
   }

   static String youtube(String var0) {
      URI var1 = URI.create(var0);
      if ("https".equalsIgnoreCase(var1.getScheme())
         && var1.getHost() != null
         && var1.getUserInfo() == null
         && var1.getPort() == -1
         && HOSTS.contains(var1.getHost().toLowerCase(Locale.ROOT))) {
         String var2 = var1.getPath();
         String var3 = "";
         if ("youtu.be".equalsIgnoreCase(var1.getHost())) {
            if (var2.length() > 1) {
               var3 = var2.substring(1);
            }
         } else if (var2.equals("/watch") && var1.getQuery() != null) {
            for (String var7 : var1.getQuery().split("&")) {
               if (var7.startsWith("v=")) {
                  var3 = var7.substring(2);
               }
            }
         } else if (var2.startsWith("/shorts/") || var2.startsWith("/embed/") || var2.startsWith("/live/")) {
            var3 = var2.substring(var2.lastIndexOf(47) + 1);
         }

         if (!ID.matcher(var3).matches()) {
            throw new IllegalArgumentException();
         } else {
            return "https://www.youtube.com/watch?v=" + var3;
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static String tool(String var0) throws IOException {
      String var1 = File.separatorChar == '\\' ? var0 + ".exe" : var0;
      ArrayList<String> var2 = new ArrayList();
      String var3 = System.getenv("LOCALAPPDATA");
      if (var3 != null) {
         var2.add(Path.of(var3, "uwu client", "tools").toString());
      }

      String var4 = System.getenv("PATH");
      if (var4 != null) {
         var2.addAll(List.of(var4.split(Pattern.quote(File.pathSeparator))));
      }

      for (String var6 : var2) {
         Path var7 = Path.of(var6.replace("\"", ""), var1);
         if (var7.isAbsolute() && Files.isRegularFile(var7) && Files.isExecutable(var7)) {
            return var7.toString();
         }
      }

      throw new IOException("Missing " + var0);
   }

   static List<ProcessBuilder> commands(String var0) throws IOException {
      boolean var1 = var0.contains("://");
      ArrayList<ProcessBuilder> var2 = new ArrayList();
      ArrayList var3 = new ArrayList<>(List.of(tool("ffmpeg"), "-nostdin", "-loglevel", "error", "-protocol_whitelist", var1 ? "pipe" : "file"));
      if (var1) {
         String var4 = youtube(var0);
         var2.add(
            new ProcessBuilder(
               tool("yt-dlp"),
               "--ignore-config",
               "--no-cache-dir",
               "--no-playlist",
               "--quiet",
               "--no-progress",
               "--socket-timeout",
               "12",
               "--retries",
               "2",
               "--js-runtimes",
               "node",
               "-f",
               "bestaudio/best",
               "-o",
               "-",
               "--",
               var4
            )
         );
         var3.addAll(List.of("-i", "pipe:0"));
      } else {
         if (var0.startsWith("\"") && var0.endsWith("\"") && var0.length() > 2) {
            var0 = var0.substring(1, var0.length() - 1);
         }

         Path var6 = Path.of(var0);
         String var5 = var0.toLowerCase(Locale.ROOT);
         if (!var6.isAbsolute()
            || var0.startsWith("\\\\")
            || var0.startsWith("//")
            || !List.of(FORMATS).contains(var5.substring(var5.lastIndexOf(46) + 1))
            || !Files.isRegularFile(var6)) {
            throw new IllegalArgumentException();
         }

         var3.addAll(List.of("-stream_loop", "-1", "-i", var6.toString()));
      }

      var3.addAll(List.of("-map", "0:a:0", "-vn", "-ac", "1", "-ar", Integer.toString(48000), "-f", "s16le", "pipe:1"));
      var2.add(new ProcessBuilder(var3));

      for (ProcessBuilder var8 : var2) {
         var8.redirectError(Redirect.DISCARD);
      }

      return var2;
   }

   static final class j {
      private final ArrayBlockingQueue<short[]> frames = new ArrayBlockingQueue<>(500);
      private final String input;
      private final Thread worker;
      private volatile List<Process> processes = List.of();
      private volatile boolean closed;
      private volatile String status = "Loading audio…";

      j(String var1) {
         this.input = var1;
         this.worker = Thread.ofPlatform().daemon().name("uwu client voice loop").unstarted(this::decode);
      }

      void start() {
         this.worker.start();
      }

      short[] poll() {
         return this.closed ? null : this.frames.poll();
      }

      void close() {
         this.closed = true;
         this.worker.interrupt();
         List var1 = this.processes;
         if (!var1.isEmpty()) {
            Thread.startVirtualThread(() -> terminate(var1));
         }
      }

      private static void terminate(List<Process> var0) {
         for (Process var2 : var0) {
            if (var2.isAlive()) {
               var2.descendants().forEach(ProcessHandle::destroyForcibly);
               var2.destroyForcibly();
            }
         }
      }

      private void decode() {
         try {
            while (!this.closed) {
               List var1 = x.commands(this.input);
               this.processes = ProcessBuilder.startPipeline(var1);
               if (!this.closed) {
                  boolean var2 = false;

                  int var5;
                  try (InputStream var3 = this.processes.getLast().getInputStream()) {
                     for (byte[] var4 = new byte[1920]; !this.closed && (var5 = var3.readNBytes(var4, 0, var4.length)) > 0; var2 = true) {
                        this.frames.put(dr.frame(var5 == var4.length ? var4 : Arrays.copyOf(var4, var5), 0));
                        this.status = "Looping in proximity voice chat";
                     }
                  }

                  for (Process var20 : this.processes) {
                     if (var20.waitFor() != 0) {
                        throw new IOException();
                     }
                  }

                  if (var2 && var1.size() != 1) {
                     continue;
                  }

                  throw new IOException();
               }
               break;
            }
         } catch (IllegalArgumentException var15) {
            this.status = "Choose a local media file or a YouTube video";
         } catch (IOException var16) {
            this.status = var16.getMessage() != null && var16.getMessage().startsWith("Missing ")
               ? var16.getMessage()
               : "Audio unavailable. Check the source and decoder";
         } catch (InterruptedException var17) {
            Thread.currentThread().interrupt();
         } finally {
            terminate(this.processes);
         }
      }
   }
}