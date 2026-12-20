package dev.uwuclient.e;

import dev.uwuclient.qo;
import dev.uwuclient.e.i.i;
import dev.uwuclient.e.l.p;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.loader.api.FabricLoader;

public final class q {
   private static final q INSTANCE = new q();
   private static final long LOOKUP_DELAY = 350000000L;
   private static final long[] RETRY_AFTER = new long[]{3L, 6L, 12L, 20L, 30L};
   private static final long LENGTH_CHANGED = 2000L;
   private static final long[] WORDS_AGAIN = new long[]{20L, 45L, 90L};
   private static final long VOLUME_EVERY = 40000000L;
   private final s live = new s(false, new e());
   private final s sample = new s(true, null);
   private long frame = -1L;
   private dev.uwuclient.e.l.j service;
   private CompletableFuture<p> lookup;
   private long lookupAt;
   private long lookupLength;
   private long retryAt;
   private int retries;
   private boolean partial;
   private long wordsAt = Long.MAX_VALUE;
   private int wordsTries;
   private boolean devSample;
   private boolean devSync;
   private boolean devLookups;
   private long devLookupAt;
   private long devSyncAt;
   private long devSyncBase = Long.MIN_VALUE;
   private final Map<String, String> shown = new HashMap<>();
   private long shownAt;

   private q() {
      dev.uwuclient.e.i.m.get().logTo(var0 -> qo.LOGGER.warn("Spotify Player: {}", var0));
      this.sample.track = new s.f("sample", "Violet Hour", "uwu client", "Nightfall Sessions", 46000L);
      this.sample.lyrics = b.LYRICS;
      this.sample.lyricsState = s.c.READY;
      this.sample.playing = true;
      this.sample.volume = 0.72F;
      this.sample.controls = 255;
      this.sample.shuffle = true;
      this.sample.position = 1800.0;
   }

   public static q get() {
      return INSTANCE;
   }

   public s live() {
      return this.live;
   }

   public s sample() {
      return this.sample;
   }

   public s pick(boolean var1) {
      return !this.devSample && (!var1 || this.live.track != null) ? this.live : this.sample;
   }

   public void devSample(boolean var1) {
      this.devSample = var1;
   }

   public void devSync(boolean var1) {
      this.devSync = var1;
      this.devSyncBase = Long.MIN_VALUE;
   }

   public void devLookups(boolean var1) {
      this.devLookups = var1;
   }

   public void keepAlive(boolean var1) {
      dev.uwuclient.e.i.m.get().keepAlive(var1);
   }

   static double timingMillis() {
      return dev.uwuclient.eb.y.SPOTIFY.timing.get() * 1000.0;
   }

   public String shown(String var1) {
      long var2 = System.nanoTime();
      if (var2 - this.shownAt > 3000000000L) {
         this.shown.clear();
         this.shownAt = var2;
      }

      return this.shown.computeIfAbsent(var1, dev.uwuclient.i.c::plain);
   }

   public void frame() {
      dev.uwuclient.er.t var1 = dev.uwuclient.er.t.get();
      if (var1.frame() != this.frame) {
         this.frame = var1.frame();
         float var2 = var1.delta();
         float var3 = var1.time();
         long var4 = System.nanoTime();
         this.updateLive(var4, var2, var3);
         this.updateSample(var2, var3);
      }
   }

   private void updateLive(long var1, float var3, float var4) {
      s var5 = this.live;
      dev.uwuclient.e.i.m var6 = dev.uwuclient.e.i.m.get();
      var6.spotifyOnly(!dev.uwuclient.eb.y.SPOTIFY.source.is("Any player"));
      dev.uwuclient.e.i.f var7 = var6.state();
      if (var7 != null && !var7.title().isBlank()) {
         String var8 = var7.app() + "\n" + var7.title() + "\n" + var7.artist() + "\n" + var7.album();
         if (var5.track == null || !var8.equals(var5.track.key())) {
            this.newTrack(var5, var8, var1);
         }

         var5.track = new s.f(var8, var7.title(), var7.artist(), var7.album(), var7.durationMs());
         var5.controls = var7.controls();
         if (var5.playWanted >= 0 && (var5.playWanted == 1 == var7.playing() || var1 > var5.playWantedUntil)) {
            var5.playWanted = -1;
         }

         var5.playing = var5.playWanted >= 0 ? var5.playWanted == 1 : var7.playing();
         if (var5.shuffleWanted >= 0 && (var5.shuffleWanted == 1 == (var7.shuffle() == 1) || var1 > var5.shuffleWantedUntil)) {
            var5.shuffleWanted = -1;
         }

         var5.shuffle = var5.shuffleWanted >= 0 ? var5.shuffleWanted == 1 : var7.shuffle() == 1;
         if (var5.repeatWanted != null && (var5.repeatWanted == var7.repeat() || var1 > var5.repeatWantedUntil)) {
            var5.repeatWanted = null;
         }

         var5.repeat = var5.repeatWanted != null ? var5.repeatWanted : var7.repeat();
         var5.clock.report(var7.positionMs(), var5.playing, var7.anchorNanos());
         var5.position = Math.max(0.0, Math.min(var7.durationMs() > 0L ? var7.durationMs() : Double.MAX_VALUE, var5.clock.update(var1)));
         if (this.devSync) {
            this.logSync(var5, var7, var1);
         }

         if (var5.volumeToSend >= 0.0F && var1 - var5.volumeSentAt > 40000000L) {
            var6.send(new i.n(var5.volumeToSend));
            var5.volumeToSend = -1.0F;
            var5.volumeSentAt = var1;
         }

         float var9 = var6.volume();
         if (var5.volumeWanted >= 0.0F && (var1 > var5.volumeWantedUntil || Math.abs(var9 - var5.volumeWanted) < 0.005F)) {
            var5.volumeWanted = -1.0F;
         }

         var5.volume = var5.volumeWanted >= 0.0F ? var5.volumeWanted : var9;
         var5.muted = var6.muted();
         float var10 = var6.peak();
         float var11 = 20.0F * (float)Math.log10(Math.max(var10, 1.0E-5F));
         this.level(var5, var5.playing ? Math.max(0.0F, Math.min(1.0F, (var11 + 44.0F) / 44.0F)) : 0.0F, var3, var4);
         dev.uwuclient.e.i.m.i var12 = var6.artwork();
         if (var5.art != null) {
            var5.art.want(var8);
            if (var12 != null && var12.track() == var7.track()) {
               var5.art.offer(var8, var12.data());
            }

            var5.art.update(var3);
         }

         this.updateLyrics(var5, var7, var1);
      } else {
         if (var5.track != null) {
            var5.track = null;
            var5.clock.reset();
            var5.lyrics = p.NONE;
            var5.lyricsState = s.c.LOADING;
            this.lookup = null;
            if (var5.art != null) {
               var5.art.clear();
            }
         }

         var5.level = 0.0F;
         if (var5.art != null) {
            var5.art.update(var3);
         }
      }
   }

   private void newTrack(s var1, String var2, long var3) {
      var1.clock.reset();
      var1.lyrics = p.NONE;
      var1.lyricsState = s.c.LOADING;
      this.lookup = null;
      this.lookupAt = var3 + 350000000L;
      this.retries = 0;
      this.partial = false;
      this.wordsAt = Long.MAX_VALUE;
      this.wordsTries = 0;
      if (var1.track != null) {
         var1.skipDirection = var3 - var1.askedAt < 2000000000L ? var1.askedDirection : 1;
         var1.skips++;
      }
   }

   private void updateLyrics(s var1, dev.uwuclient.e.i.f var2, long var3) {
      boolean var5 = this.lookup != null || var1.lyricsState == s.c.READY;
      if (var5 && Math.abs(var2.durationMs() - this.lookupLength) > 2000L && !var1.lyrics.synced()) {
         this.lookup = null;
         var1.lyrics = p.NONE;
         var1.lyricsState = s.c.LOADING;
         this.lookupAt = var3;
      }

      boolean var6 = var1.lyricsState == s.c.OFFLINE || this.partial;
      boolean var7 = var1.lyricsState == s.c.LOADING || var6 && var3 > this.retryAt;
      boolean var8 = var1.lyricsState == s.c.READY && !this.partial && var1.lyrics.synced() && !var1.lyrics.wordTimed();
      if (var8 && this.lookup == null && var3 > this.wordsAt) {
         this.wordsAt = this.wordsTries < WORDS_AGAIN.length ? var3 + WORDS_AGAIN[this.wordsTries++] * 1000000000L : Long.MAX_VALUE;
         var7 = this.service().wordsPending(new dev.uwuclient.e.l.j.d(var2.title(), var2.artist(), var2.album(), var2.durationMs()));
      }

      if (var7 && this.lookup == null && var3 >= this.lookupAt) {
         this.lookup = this.service().lookup(new dev.uwuclient.e.l.j.d(var2.title(), var2.artist(), var2.album(), var2.durationMs()));
         this.lookupLength = var2.durationMs();
         if (this.devLookups) {
            this.devLookupAt = var3;
            qo.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "Spotify dev: looking up \"%s\" by \"%s\" (%d ms long), try %d",
                     var2.title(),
                     var2.artist(),
                     var2.durationMs(),
                     this.retries + 1
                  )
               );
         }
      }

      CompletableFuture var9 = this.lookup;
      if (var9 != null && var9.isDone()) {
         this.lookup = null;

         try {
            p var10 = (p)var9.join();
            if (var1.lyricsState != s.c.READY || this.partial || var10.wordTimed() || !var1.lyrics.synced()) {
               var1.lyrics = var10;
            }

            if (var1.lyricsState != s.c.READY) {
               this.wordsAt = var3 + WORDS_AGAIN[0] * 1000000000L;
            }

            var1.lyricsState = s.c.READY;
            this.partial = false;
            if (this.devLookups) {
               qo.LOGGER
                  .info(
                     String.format(
                        Locale.ROOT,
                        "Spotify dev: lyrics %s, %d lines%s, after %d ms",
                        var1.lyrics.kind(),
                        var1.lyrics.lines().size(),
                        var1.lyrics.wordTimed() ? " (words timed)" : "",
                        (var3 - this.devLookupAt) / 1000000L
                     )
                  );
            }
         } catch (CancellationException var14) {
         } catch (RuntimeException var15) {
            p var11 = var15.getCause() instanceof dev.uwuclient.e.l.j.t var12 ? var12.found() : p.NONE;
            if (var11.kind() != p.m.NONE) {
               var1.lyrics = var11;
               var1.lyricsState = s.c.READY;
               this.partial = true;
            } else if (!this.partial && (var1.lyricsState != s.c.READY || !var1.lyrics.synced())) {
               var1.lyricsState = s.c.OFFLINE;
            }

            this.retryAt = var3 + RETRY_AFTER[Math.min(this.retries, RETRY_AFTER.length - 1)] * 1000000000L;
            this.retries++;
            if (this.devLookups) {
               qo.LOGGER
                  .info(
                     String.format(
                        Locale.ROOT,
                        "Spotify dev: lyrics sources unreachable after %d ms (%s; meanwhile %s), asking again in %d s",
                        (var3 - this.devLookupAt) / 1000000L,
                        var15.getCause() != null ? var15.getCause().getMessage() : var15.getMessage(),
                        var11.kind(),
                        (this.retryAt - var3) / 1000000000L
                     )
                  );
            }
         }
      }
   }

   private void logSync(s var1, dev.uwuclient.e.i.f var2, long var3) {
      long var5 = var2.anchorNanos() / 1000000L - var2.positionMs();
      boolean var7 = this.devSyncBase == Long.MIN_VALUE || Math.abs(var5 - this.devSyncBase) > 2L;
      if (var7 || var3 - this.devSyncAt >= 100000000L) {
         this.devSyncAt = var3;
         qo.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "Spotify sync: wall %d shown %.0f reported %d lyrics %.0f %s%s",
                  System.currentTimeMillis(),
                  var1.position,
                  var2.positionAt(var3),
                  var1.lyricsTime(),
                  var2.playing() ? "playing" : "paused",
                  var7 && this.devSyncBase != Long.MIN_VALUE ? String.format(Locale.ROOT, " report moved %+d ms", var5 - this.devSyncBase) : ""
               )
            );
         this.devSyncBase = var5;
      }
   }

   private void updateSample(float var1, float var2) {
      s var3 = this.sample;
      if (var3.playing) {
         var3.position += var1 * 1000.0;
         if (var3.position >= 46000.0) {
            var3.position -= 46000.0;
         }
      }

      float var4 = (float)Math.pow(Math.max(0.0, Math.sin(var2 * Math.PI * 2.0 * 1.35)), 3.0);
      float var5 = var3.playing ? 0.45F + 0.3F * var4 + 0.12F * (float)Math.sin(var2 * 0.9) : 0.0F;
      this.level(var3, var5, var1, var2);
   }

   private void level(s var1, float var2, float var3, float var4) {
      float var5 = var2 > var1.level ? 22.0F : 5.5F;
      var1.level = var1.level + (var2 - var1.level) * Math.min(1.0F, var5 * var3);

      for (int var6 = 0; var6 < var1.bars.length; var6++) {
         float var7 = 0.5F + 0.5F * (float)(Math.sin(var4 * (7.3 + var6 * 2.9) + var6 * 1.7) * Math.sin(var4 * (3.1 + var6 * 1.3) + var6));
         float var8 = var1.playing ? Math.max(0.14F, var1.level * (0.45F + 0.55F * var7)) : 0.14F;
         float var9 = var8 > var1.bars[var6] ? 26.0F : 7.0F;
         var1.bars[var6] = var1.bars[var6] + (var8 - var1.bars[var6]) * Math.min(1.0F, var9 * var3);
      }
   }

   private dev.uwuclient.e.l.j service() {
      if (this.service == null) {
         String var1 = FabricLoader.getInstance()
            .getModContainer("uwuclient_loader")
            .map(var0 -> var0.getMetadata().getVersion().getFriendlyString())
            .orElse("dev");
         Path var2 = FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("cache").resolve("lyrics");
         this.service = new dev.uwuclient.e.l.j(
            "uwu client/" + var1 + " (Minecraft mod; Spotify Player lyrics)", var2, var0 -> qo.LOGGER.warn("Spotify Player: {}", var0)
         );
      }

      return this.service;
   }

   public String problem() {
      return switch (dev.uwuclient.e.i.m.get().health()) {
         case UNSUPPORTED -> "The Spotify Player works on Windows 10 and 11";
         case FAILED -> "Windows' media controls are not available";
         default -> null;
      };
   }
}
