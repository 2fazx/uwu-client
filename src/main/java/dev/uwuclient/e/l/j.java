package dev.uwuclient.e.l;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.loader.api.winter.B0;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public final class j {
   private static final int CACHE_VERSION = 4;
   private static final long FORGET_NONE_AFTER = Duration.ofHours(6L).toMillis();
   private static final long FORGET_PLAIN_AFTER = Duration.ofDays(1L).toMillis();
   private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(5L);
   private static final long GONE_FOR = Duration.ofHours(1L).toMillis();
   private static final long[] RETRIES = new long[]{600L, 1500L};
   private static final long RETRY_WAIT_MAX = 2500L;
   private static final long COOLDOWN = Duration.ofSeconds(8L).toMillis();
   private static final long COOLDOWN_MAX = Duration.ofMinutes(1L).toMillis();
   private static final int DISK_ENTRIES = 600;
   private static final Pattern VERSION = Pattern.compile(
      "(?i)\\s+[-–—]\\s+(?:\\d{4}\\s+)?(?:remaster|re-?master|live|radio|single|album|edit|mono|stereo|version|acoustic|from|feat|with|bonus|deluxe|original|extended|re-?recorded|sped|slowed|instrumental|demo|mix|remix|bonus).*$"
   );
   private static final Pattern FEATURE = Pattern.compile("(?i)\\s*[(\\[](?:feat\\.?|ft\\.?|featuring|with|prod\\.?)\\s[^)\\]]*[)\\]]");
   private static final Pattern PAREN_VERSION = Pattern.compile(
      "(?i)\\s*[(\\[](?:\\d{4}\\s+)?(?:re-?master(?:ed)?|remaster(?:ed)?|radio edit|single version|album version|mono|stereo)(?:\\s[^)\\]]*)?[)\\]]"
   );
   static final double MAX_LENGTH_OFF = 4.0;
   private static final Pattern ARTIST_SPLIT = Pattern.compile("(?i)\\s*(?:,|;|&|/|\\sfeat\\.?\\s|\\sft\\.?\\s|\\sx\\s|\\sand\\s|\\sen\\s)\\s*");
   private final j.c transport;
   private final long[] retries;
   private final String userAgent;
   private final Path cache;
   private final Consumer<String> log;
   private final ExecutorService worker = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1x = new Thread(var0, "uwu client Lyrics");
      var1x.setDaemon(true);
      return var1x;
   });
   private final AtomicLong generation = new AtomicLong();
   private final Map<String, Long> cooldowns = new LinkedHashMap<>();
   private final Map<String, Long> gone = new LinkedHashMap<>();
   private final Map<String, j.a> memory = new LinkedHashMap<String, j.a>(64, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<String, j.a> var1) {
         return this.size() > 48;
      }
   };

   public j(String var1, Path var2, Consumer<String> var3) {
      this(var1, var2, var3, network());
   }

   j(String var1, Path var2, Consumer<String> var3, j.c var4) {
      this(var1, var2, var3, var4, RETRIES);
   }

   j(String var1, Path var2, Consumer<String> var3, j.c var4, long[] var5) {
      this.userAgent = var1;
      this.cache = var2;
      this.log = var3;
      this.transport = var4;
      this.retries = (long[])var5.clone();
   }

   private static j.c network() {
      HttpClient var0 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3L)).followRedirects(Redirect.NORMAL).build();
      return var1 -> {
         CompletableFuture<HttpResponse<String>> var2 = var0.sendAsync(var1, BodyHandlers.ofString(StandardCharsets.UTF_8));
         CompletableFuture<j.s> var3 = var2.thenApply(
            var0xx -> new j.s(var0xx.statusCode(), (String)var0xx.body(), var0xx.headers().firstValue("Retry-After").orElse(""))
         );
         var3.whenComplete((var2x, var3x) -> {
            if (var3.isCancelled()) {
               var2.cancel(true);
            }
         });
         return var3;
      };
   }

   public synchronized p cached(j.d var1) {
      j.a var2 = this.memory.get(var1.key());
      if (var2 != null && var2.expiresAt() > System.currentTimeMillis()) {
         return var2.upgrade() ? null : var2.lyrics();
      } else {
         this.memory.remove(var1.key());
         return null;
      }
   }

   public synchronized boolean wordsPending(j.d var1) {
      j.a var2 = this.memory.get(var1.key());
      return var2 != null && var2.upgrade();
   }

   public CompletableFuture<p> lookup(j.d var1) {
      long var2 = this.generation.incrementAndGet();
      p var4 = this.cached(var1);
      if (var4 != null) {
         return CompletableFuture.completedFuture(var4);
      } else {
         CompletableFuture<p> var5 = new CompletableFuture<>();
         CompletableFuture.runAsync(() -> {
            try {
               j.a var5x = this.resolve(var1, var2);
               synchronized (this) {
                  this.checkCurrent(var2);
                  this.memory.put(var1.key(), var5x);
               }

               var5.complete(var5x.lyrics());
            } catch (j.l var9) {
               var5.cancel(false);
            } catch (Throwable var10) {
               var5.completeExceptionally(var10);
            }
         }, this.worker);
         return var5;
      }
   }

   private void checkCurrent(long var1) {
      if (var1 != this.generation.get()) {
         throw new j.l();
      }
   }

   private j.a resolve(j.d var1, long var2) throws j.t {
      this.checkCurrent(var2);
      j.a var4 = this.readDisk(var1);
      if (var4 != null && !var4.upgrade()) {
         return var4;
      } else if (var4 != null) {
         p var8 = this.wordTimed(var1, var4.lyrics(), var2);
         this.checkCurrent(var2);
         if (var8 != null) {
            j.a var9 = new j.a(var8.synced() ? var8 : var4.lyrics(), var4.expiresAt());
            this.writeDisk(var1, var9);
            return var9;
         } else {
            return var4;
         }
      } else {
         j.u var5 = this.fetch(var1, var2);
         this.checkCurrent(var2);
         if (!var5.complete()) {
            throw new j.t("Some lyrics sources could not be checked; retry later", var5.lyrics());
         } else {
            boolean var6 = var5.lyrics().synced() && !var5.lyrics().wordTimed() && !var5.wordsAsked();
            j.a var7 = new j.a(var5.lyrics(), expiry(var5.lyrics(), System.currentTimeMillis()), var6);
            this.writeDisk(var1, var7);
            return var7;
         }
      }
   }

   private p wordTimed(j.d var1, p var2, long var3) {
      boolean var5 = true;

      for (e.n var7 : e.sources(var1)) {
         if (var7.words()) {
            try {
               JsonElement var8 = this.receive(this.send(var7.url(), var3), var3);
               p var9 = var7.parse().apply(var8);
               if (var9.synced() && var9.wordTimed()) {
                  return var9;
               }

               p var10 = otherRecording(var7, var8, var2);
               if (var10 != null) {
                  return var10;
               }
            } catch (j.l var11) {
               throw var11;
            } catch (RuntimeException | j.t var12) {
               var5 = false;
            }
         }
      }

      return var5 ? p.NONE : null;
   }

   private j.u fetch(j.d var1, long var2) throws j.t {
      if (!var1.title().isBlank() && !var1.artist().isBlank()) {
         List<e.n> var4 = e.sources(var1);
         p var5 = p.NONE;
         boolean var6 = true;
         ArrayList<e.n> var7 = new ArrayList<>();
         ArrayList<j.h> var8 = new ArrayList<>();

         try {
            for (e.n var10 : var4) {
               if (var10.first()) {
                  var7.add(var10);
                  var8.add(this.send(var10.url(), var2));
               }
            }
         } catch (j.l var26) {
            var8.forEach(j.h::cancel);
            throw var26;
         }

         ArrayList<p> var27 = new ArrayList();
         ArrayList<JsonElement> var28 = new ArrayList<>();
         boolean var11 = true;
         boolean var12 = false;
         boolean var13 = false;

         for (int var14 = 0; var14 < var7.size(); var14++) {
            e.n var15 = (e.n)var7.get(var14);

            try {
               JsonElement var16 = this.receive((j.h)var8.get(var14), var2);
               p var17 = var15.parse().apply(var16);
               var28.add(var16);
               var27.add(var17);
               var12 |= var17.synced() && var17.wordTimed();
               var13 |= var15.words() && var16 != null;
            } catch (j.l var24) {
               var8.forEach(j.h::cancel);
               throw var24;
            } catch (RuntimeException | j.t var25) {
               var28.add(null);
               var27.add(null);
               var6 = false;
               var11 &= !var15.words();
               this.logFailure(var15, var25);
            }
         }

         for (e.n var36 : var4) {
            if (!var12 && !var13 && !var36.first() && var36.words()) {
               var7.add(var36);

               try {
                  JsonElement var43 = this.receive(this.send(var36.url(), var2), var2);
                  p var47 = var36.parse().apply(var43);
                  var28.add(var43);
                  var27.add(var47);
                  var12 = var47.synced() && var47.wordTimed();
               } catch (j.l var22) {
                  throw var22;
               } catch (RuntimeException | j.t var23) {
                  var28.add(null);
                  var27.add(null);
                  var6 = false;
                  var11 = false;
                  this.logFailure(var36, var23);
               }
            }
         }

         for (p var37 : var27) {
            if (var37 != null && var37.synced() && var37.wordTimed()) {
               return new j.u(var37, true);
            }
         }

         for (int var31 = 0; var31 < var7.size(); var31++) {
            p var38 = (p)var27.get(var31);
            if (var38 != null && ((e.n)var7.get(var31)).exact() && var38.synced()) {
               for (int var44 = 0; var44 < var7.size(); var44++) {
                  p var48 = otherRecording((e.n)var7.get(var44), (JsonElement)var28.get(var44), var38);
                  if (var48 != null) {
                     return new j.u(var48, true);
                  }
               }
            }
         }

         for (p var39 : var27) {
            if (var39 != null && var39.synced() && endsKnown(var39)) {
               return new j.u(var39, true, var11);
            }
         }

         for (boolean var49 : new boolean[]{true, false}) {
            for (int var18 = 0; var18 < var7.size(); var18++) {
               p var19 = (p)var27.get(var18);
               if (var19 != null && var19.synced() && (!var49 || ((e.n)var7.get(var18)).exact())) {
                  return new j.u(var19, true, var11);
               }
            }
         }

         for (int var34 = 0; var34 < var7.size(); var34++) {
            p var41 = (p)var27.get(var34);
            if (var41 != null && ((e.n)var7.get(var34)).exact() && var41.kind() == p.m.INSTRUMENTAL) {
               return new j.u(var41, true);
            }

            if (var41 != null && var5.kind() == p.m.NONE && var41.kind() == p.m.UNSYNCED) {
               var5 = var41;
            }
         }

         for (e.n var42 : var4) {
            if (!var7.contains(var42)) {
               this.checkCurrent(var2);

               try {
                  p var46 = var42.parse().apply(this.receive(this.send(var42.url(), var2), var2));
                  if (var46.synced() || var42.exact() && var46.kind() == p.m.INSTRUMENTAL) {
                     return new j.u(var46, true, var11);
                  }

                  if (var5.kind() == p.m.NONE && var46.kind() == p.m.UNSYNCED) {
                     var5 = var46;
                  }
               } catch (j.l var20) {
                  throw var20;
               } catch (RuntimeException | j.t var21) {
                  var6 = false;
                  this.logFailure(var42, var21);
               }
            }
         }

         if (var5.kind() == p.m.NONE && !var6) {
            throw new j.t("Some lyrics sources could not be checked; retry later");
         } else {
            return new j.u(var5, var6);
         }
      } else {
         return new j.u(p.NONE, true);
      }
   }

   private static boolean endsKnown(p var0) {
      int var1 = 0;
      int var2 = 0;

      for (p.n var4 : var0.lines()) {
         if (!var4.isBreak()) {
            var1++;
            var2 += var4.hasEnd() ? 1 : 0;
         }
      }

      return var1 > 0 && var2 * 2 >= var1;
   }

   private static p otherRecording(e.n var0, JsonElement var1, p var2) {
      if (var0.otherRecording() != null && var1 != null && var2.synced() && !var2.wordTimed()) {
         try {
            p var3 = var0.otherRecording().apply(var1);
            if (var3.synced() && var3.wordTimed()) {
               p var4 = w.wordsOnto(var2, var3);
               return var4 != null && var4.wordTimed() ? var4 : null;
            } else {
               return null;
            }
         } catch (RuntimeException var5) {
            return null;
         }
      } else {
         return null;
      }
   }

   private void logFailure(e.n var1, Exception var2) {
      if (this.log != null && var2 instanceof RuntimeException) {
         this.log.accept("Lyrics source " + var1.name() + " unavailable (" + var2.getClass().getSimpleName() + "); trying next source");
      }
   }

   private j.h send(String var1, long var2) {
      this.checkCurrent(var2);
      URI var4 = URI.create(var1);
      String var5 = var4.getHost();
      long var6 = System.currentTimeMillis();
      if (this.gone.getOrDefault(var5, 0L) > var6) {
         return new j.h(var1, var5, System.nanoTime(), null, null);
      } else if (this.cooldowns.getOrDefault(var5, 0L) > var6) {
         return new j.h(var1, var5, System.nanoTime(), null, new j.t("Source is cooling down"));
      } else {
         try {
            HttpRequest var8 = HttpRequest.newBuilder(var4)
               .timeout(REQUEST_TIMEOUT)
               .header("User-Agent", this.userAgent)
               .header("Accept", "application/json")
               .GET()
               .build();
            return new j.h(var1, var5, System.nanoTime(), this.transport.send(var8), null);
         } catch (RuntimeException var9) {
            this.cooldowns.put(var5, var6 + COOLDOWN);
            return new j.h(var1, var5, System.nanoTime(), null, new j.t(var9.getClass().getSimpleName()));
         }
      }
   }

   private JsonElement receive(j.h var1, long var2) throws j.t {
      if (var1.refused() != null) {
         throw var1.refused();
      } else if (var1.future() == null) {
         return null;
      } else {
         String var4 = var1.host();
         int var5 = 0;

         while (true) {
            CompletableFuture<j.s> var6 = var1.future();
            long var7 = -1L;

            String var9;
            try {
               j.s var10 = this.await(var1, var2);
               int var11 = var10.status();
               if (var11 == 404 || var11 == 204) {
                  return null;
               }

               if (var11 == 401 || var11 == 403) {
                  this.gone.put(var4, System.currentTimeMillis() + GONE_FOR);
                  if (this.log != null) {
                     this.log.accept("Lyrics source " + var4 + " refused the request (HTTP " + var11 + "); skipping it for an hour");
                  }

                  return null;
               }

               if (var11 >= 200 && var11 < 300) {
                  JsonElement var25 = JsonParser.parseString(var10.body());
                  if (!var25.isJsonObject() && !var25.isJsonArray()) {
                     throw new j.t("Invalid JSON response");
                  }

                  return var25;
               }

               var9 = "HTTP " + var11;
               if (var11 == 429) {
                  long var12 = retryAfter(var10.retryAfter());
                  var7 = var12 > 0L ? var12 : COOLDOWN_MAX;
               } else if (var11 >= 500) {
                  var7 = retryAfter(var10.retryAfter());
               }
            } catch (j.l var20) {
               throw var20;
            } catch (InterruptedException var21) {
               Thread.currentThread().interrupt();
               throw new j.t("Interrupted");
            } catch (ExecutionException var22) {
               var9 = var22.getCause() != null ? var22.getCause().getClass().getSimpleName() : var22.getClass().getSimpleName();
               var7 = 0L;
            } catch (RuntimeException | j.t var23) {
               var9 = var23 instanceof j.t ? var23.getMessage() : var23.getClass().getSimpleName();
            } finally {
               if (!var6.isDone()) {
                  var6.cancel(true);
               }
            }

            if (var7 < 0L || var5 >= this.retries.length || var7 > 2500L) {
               this.cooldowns.put(var4, System.currentTimeMillis() + Math.min(COOLDOWN_MAX, Math.max(COOLDOWN, var7)));
               if (this.log != null) {
                  this.log.accept("Lyrics source " + var4 + " unavailable (" + var9 + "); trying next source");
               }

               throw new j.t(var9);
            }

            this.pause(Math.max(var7, this.retries[var5]), var2);
            var1 = this.send(var1.url(), var2);
            if (var1.future() == null) {
               return this.receive(var1, var2);
            }

            var5++;
         }
      }
   }

   private j.s await(j.h var1, long var2) throws j.t, InterruptedException, ExecutionException {
      CompletableFuture<j.s> var4 = var1.future();
      long var5 = var1.sentAt() + REQUEST_TIMEOUT.toNanos();

      while (true) {
         this.checkCurrent(var2);

         try {
            j.s var7 = (j.s)var4.get(100L, TimeUnit.MILLISECONDS);
            this.checkCurrent(var2);
            return var7;
         } catch (TimeoutException var8) {
            if (System.nanoTime() >= var5) {
               throw new j.t("Request timed out");
            }
         }
      }
   }

   private void pause(long var1, long var3) throws j.t {
      long var5 = System.nanoTime() + var1 * 1000000L;

      try {
         while (true) {
            this.checkCurrent(var3);
            long var7 = (var5 - System.nanoTime()) / 1000000L;
            if (var7 <= 0L) {
               return;
            }

            Thread.sleep(Math.min(50L, var7));
         }
      } catch (InterruptedException var9) {
         Thread.currentThread().interrupt();
         throw new j.t("Interrupted");
      }
   }

   private static long retryAfter(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            return Math.max(0L, Math.min(3600L, Long.parseLong(var0.strip()))) * 1000L;
         } catch (NumberFormatException var5) {
            try {
               long var2 = ZonedDateTime.parse(var0.strip(), DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
               return Math.max(0L, Math.min(Duration.ofHours(1L).toMillis(), var2 - System.currentTimeMillis()));
            } catch (DateTimeException var4) {
               return 0L;
            }
         }
      } else {
         return 0L;
      }
   }

   static p fromRecord(JsonObject var0) {
      String var1 = string(var0, "syncedLyrics");
      if (!var1.isBlank()) {
         p var2 = B0.m435(var1);
         if (var2.synced()) {
            return var2;
         }
      }

      String var4 = string(var0, "plainLyrics");
      if (!var4.isBlank()) {
         return p.unsynced(var4);
      } else {
         JsonElement var3 = var0.get("instrumental");
         return var3 != null && var3.isJsonPrimitive() && var3.getAsBoolean() ? p.INSTRUMENTAL : p.NONE;
      }
   }

   static JsonObject bestMatch(JsonArray var0, j.d var1) {
      return bestMatch(var0, var1, 4.0);
   }

   static JsonObject bestMatch(JsonArray var0, j.d var1, double var2) {
      String var4 = normalize(cleanTitle(var1.title()));
      String var5 = normalize(var1.artist());
      String var6 = normalize(primaryArtist(var1.artist()));
      double var7 = var1.durationMs() / 1000.0;
      JsonObject var9 = null;
      double var10 = 0.0;

      for (JsonElement var13 : var0) {
         if (var13.isJsonObject()) {
            JsonObject var14 = var13.getAsJsonObject();
            p var15 = fromRecord(var14);
            if (var15.kind() != p.m.NONE && var15.kind() != p.m.INSTRUMENTAL) {
               double var16 = similarity(normalize(cleanTitle(string(var14, "trackName"))), var4);
               String var18 = normalize(string(var14, "artistName"));
               double var19 = Math.max(
                  similarity(var18, var5), Math.max(similarity(var18, var6), (" " + var18 + " ").contains(" " + var6 + " ") && !var6.isEmpty() ? 0.9 : 0.0)
               );
               if (!(var16 < 0.8) && !(var19 < 0.7)) {
                  double var21 = var16 * 4.0 + var19 * 3.0;
                  JsonElement var23 = var14.get("duration");
                  if (var7 > 0.0 && var23 != null && !var23.isJsonNull()) {
                     double var24 = number(var14, "duration");
                     if (var24 <= 0.0) {
                        continue;
                     }

                     double var26 = Math.abs(var24 - var7);
                     if (var26 > var2) {
                        continue;
                     }

                     var21 += (var26 <= 2.0 ? 3.0 : (var26 <= 5.0 ? 1.5 : 0.0)) - var26 * 0.1;
                  }

                  if (var15.synced()) {
                     var21 += 10.0;
                  } else if (var15.kind() == p.m.UNSYNCED) {
                     var21++;
                  }

                  if (!var1.album().isBlank() && normalize(string(var14, "albumName")).equals(normalize(var1.album()))) {
                     var21++;
                  }

                  if (var21 > var10) {
                     var10 = var21;
                     var9 = var14;
                  }
               }
            }
         }
      }

      return var9;
   }

   public static String cleanTitle(String var0) {
      String var1 = FEATURE.matcher(var0).replaceAll("");
      var1 = PAREN_VERSION.matcher(var1).replaceAll("");
      var1 = VERSION.matcher(var1).replaceAll("");
      var1 = var1.strip();
      return var1.isEmpty() ? var0.strip() : var1;
   }

   public static String primaryArtist(String var0) {
      String[] var1 = ARTIST_SPLIT.split(var0.strip(), 2);
      return var1.length == 0 ? "" : var1[0].strip();
   }

   public static String normalize(String var0) {
      String var1 = Normalizer.normalize(var0, Form.NFD).replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT).replace("&", " and ");
      StringBuilder var2 = new StringBuilder(var1.length());
      boolean var3 = false;
      int var4 = 0;

      while (var4 < var1.length()) {
         int var5 = var1.codePointAt(var4);
         var4 += Character.charCount(var5);
         if (Character.isLetterOrDigit(var5)) {
            if (var3 && !var2.isEmpty()) {
               var2.append(' ');
            }

            var3 = false;
            var2.appendCodePoint(var5);
         } else if (var5 != 39 && var5 != 8217) {
            var3 = true;
         }
      }

      return var2.toString();
   }

   static double similarity(String var0, String var1) {
      if (var0.equals(var1)) {
         return var0.isEmpty() ? 0.0 : 1.0;
      } else if (!var0.isEmpty() && !var1.isEmpty()) {
         List<String> var2 = List.of(var0.split(" "));
         ArrayList<String> var3 = new ArrayList<>(List.of(var1.split(" ")));
         int var4 = 0;

         for (String var6 : var2) {
            if (var3.remove(var6)) {
               var4++;
            }
         }

         return 2.0 * var4 / (var2.size() + var1.split(" ").length);
      } else {
         return 0.0;
      }
   }

   static String string(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() && var2.isJsonPrimitive() ? var2.getAsString() : "";
   }

   static double number(JsonObject var0, String var1) {
      try {
         double var2 = Double.parseDouble(string(var0, var1));
         return Double.isFinite(var2) ? var2 : -1.0;
      } catch (NumberFormatException var4) {
         return -1.0;
      }
   }

   static String encode(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   private Path file(j.d var1) {
      if (this.cache == null) {
         return null;
      } else {
         try {
            byte[] var2 = MessageDigest.getInstance("SHA-1").digest(var1.key().getBytes(StandardCharsets.UTF_8));
            return this.cache.resolve(HexFormat.of().formatHex(var2, 0, 12) + ".json");
         } catch (NoSuchAlgorithmException var3) {
            return null;
         }
      }
   }

   private static long expiry(p var0, long var1) {
      return switch (var0.kind()) {
         case NONE -> var1 + FORGET_NONE_AFTER;
         case UNSYNCED -> var1 + FORGET_PLAIN_AFTER;
         default -> Long.MAX_VALUE;
      };
   }

   private j.a readDisk(j.d var1) {
      Path var2 = this.file(var1);
      if (var2 != null && Files.isRegularFile(var2)) {
         try {
            JsonObject var3 = JsonParser.parseString(Files.readString(var2, StandardCharsets.UTF_8)).getAsJsonObject();
            p.m var4 = p.m.valueOf(string(var3, "kind"));
            long var5 = var3.has("time") ? var3.get("time").getAsLong() : 0L;
            boolean var7 = var4 == p.m.NONE || var4 == p.m.UNSYNCED;
            double var8 = number(var3, "v");
            if (var7 && var8 != 4.0) {
               return null;
            } else {
               Files.setLastModifiedTime(var2, FileTime.fromMillis(System.currentTimeMillis()));

               p var10 = switch (var4) {
                  case NONE -> p.NONE;
                  case UNSYNCED -> p.unsynced(string(var3, "plain"));
                  case SYNCED -> {
                     p var11 = B0.m435(string(var3, "lrc"));
                     yield var11.synced() ? var11 : null;
                  }
                  case INSTRUMENTAL -> p.INSTRUMENTAL;
               };
               if (var10 != null && (var4 != p.m.UNSYNCED || !var10.plain().isBlank())) {
                  long var15 = var3.has("expires") ? var3.get("expires").getAsLong() : expiry(var10, var5);
                  boolean var13 = var10.synced() && !var10.wordTimed() && (var8 < 4.0 || string(var3, "words").equals("later"));
                  return var15 > System.currentTimeMillis() ? new j.a(var10, var15, var13) : null;
               } else {
                  return null;
               }
            }
         } catch (Exception var14) {
            return null;
         }
      } else {
         return null;
      }
   }

   private void writeDisk(j.d var1, j.a var2) {
      Path var3 = this.file(var1);
      if (var3 != null) {
         JsonObject var4 = new JsonObject();
         p var5 = var2.lyrics();
         var4.addProperty("v", 4);
         var4.addProperty("kind", var5.kind().name());
         var4.addProperty("time", System.currentTimeMillis());
         var4.addProperty("expires", var2.expiresAt());
         if (var2.upgrade()) {
            var4.addProperty("words", "later");
         }

         if (var5.synced()) {
            var4.addProperty("lrc", toLrc(var5));
         } else if (var5.kind() == p.m.UNSYNCED) {
            var4.addProperty("plain", var5.plain());
         }

         try {
            Files.createDirectories(var3.getParent());
            Path var6 = var3.resolveSibling(var3.getFileName() + ".tmp");
            Files.writeString(var6, var4.toString(), StandardCharsets.UTF_8);
            Files.move(var6, var3, StandardCopyOption.REPLACE_EXISTING);
            this.trimDisk();
         } catch (IOException var7) {
         }
      }
   }

   private void trimDisk() throws IOException {
      if (this.cache != null) {
         List<Path> var1;
         try (Stream<Path> var2 = Files.list(this.cache)) {
            var1 = var2.filter(var0 -> var0.getFileName().toString().endsWith(".json")).toList();
         }

         if (var1.size() > 600) {
            ArrayList<Path> var7 = new ArrayList<>(var1);
            var7.sort(Comparator.comparingLong(var0 -> {
               try {
                  return Files.getLastModifiedTime(var0).toMillis();
               } catch (IOException var2x) {
                  return 0L;
               }
            }));

            for (int var3 = 0; var3 < var7.size() - 600; var3++) {
               Files.deleteIfExists((Path)var7.get(var3));
            }
         }
      }
   }

   static String toLrc(p var0) {
      StringBuilder var1 = new StringBuilder();

      for (p.n var3 : var0.lines()) {
         var1.append(stamp('[', var3.startMs(), ']'));
         List var4 = var3.words();
         if (var4.isEmpty()) {
            var1.append(var3.text());
            if (var3.hasEnd()) {
               var1.append(stamp('<', var3.endMs(), '>'));
            }
         } else {
            for (int var5 = 0; var5 < var4.size(); var5++) {
               p.e var6 = (p.e)var4.get(var5);
               var1.append(stamp('<', var6.startMs(), '>')).append(var6.text());
               boolean var7 = var5 + 1 == var4.size();
               long var8 = var6.hasEnd() ? var6.endMs() : (var7 && var3.hasEnd() ? var3.endMs() : -1L);
               if (var8 > var6.startMs() && (var7 || var8 < ((p.e)var4.get(var5 + 1)).startMs())) {
                  var1.append(stamp('<', var8, '>'));
               }
            }
         }

         var1.append('\n');
      }

      return var1.toString();
   }

   private static String stamp(char var0, long var1, char var3) {
      return String.format(Locale.ROOT, "%c%02d:%02d.%03d%c", var0, var1 / 60000L, var1 / 1000L % 60L, var1 % 1000L, var3);
   }

   private record a(p lyrics, long expiresAt, boolean upgrade) {
      a(p var1, long var2) {
         this(var1, var2, false);
      }
   }

   @FunctionalInterface
   interface c {
      CompletableFuture<j.s> send(HttpRequest var1);
   }

   public record d(String title, String artist, String album, long durationMs) {
      String key() {
         return j.normalize(this.title) + "|" + j.normalize(this.artist) + "|" + j.normalize(this.album) + "|" + Math.round(this.durationMs / 1000.0);
      }
   }

   private record h(String url, String host, long sentAt, CompletableFuture<j.s> future, j.t refused) {
      void cancel() {
         if (this.future != null && !this.future.isDone()) {
            this.future.cancel(true);
         }
      }
   }

   private static final class l extends RuntimeException {
      l() {
         super(null, null, false, false);
      }
   }

   record s(int status, String body, String retryAfter) {
   }

   public static final class t extends Exception {
      private final p found;

      public t(String var1) {
         this(var1, p.NONE);
      }

      public t(String var1, p var2) {
         super(var1);
         this.found = var2;
      }

      public p found() {
         return this.found;
      }
   }

   private record u(p lyrics, boolean complete, boolean wordsAsked) {
      u(p var1, boolean var2) {
         this(var1, var2, true);
      }
   }
}