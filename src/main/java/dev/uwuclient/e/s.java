package dev.uwuclient.e;

import dev.uwuclient.e.i.i;
import dev.uwuclient.e.l.p;
import dev.uwuclient.e7.w;

public final class s {
   private static final long HOLD = 1500000000L;
   final boolean sample;
   s.f track;
   double position;
   boolean playing;
   boolean shuffle;
   dev.uwuclient.e.i.f.b repeat = dev.uwuclient.e.i.f.b.OFF;
   int controls;
   float volume = -1.0F;
   boolean muted;
   float level;
   final float[] bars = new float[4];
   p lyrics = p.NONE;
   s.c lyricsState = s.c.LOADING;
   int skips;
   int skipDirection = 1;
   int askedDirection = 1;
   long askedAt;
   final e art;
   final m clock = new m();
   int playWanted = -1;
   long playWantedUntil;
   int shuffleWanted = -1;
   long shuffleWantedUntil;
   dev.uwuclient.e.i.f.b repeatWanted;
   long repeatWantedUntil;
   float volumeWanted = -1.0F;
   long volumeWantedUntil;
   float volumeToSend = -1.0F;
   long volumeSentAt;

   s(boolean var1, e var2) {
      this.sample = var1;
      this.art = var2;
   }

   public boolean sample() {
      return this.sample;
   }

   public s.f track() {
      return this.track;
   }

   public double position() {
      return this.position;
   }

   public double lyricsTime() {
      return this.position - q.timingMillis();
   }

   public long duration() {
      return this.track == null ? 0L : this.track.durationMs();
   }

   public boolean playing() {
      return this.playing;
   }

   public boolean shuffle() {
      return this.shuffle;
   }

   public dev.uwuclient.e.i.f.b repeat() {
      return this.repeat;
   }

   public boolean can(int var1) {
      return (this.controls & var1) != 0;
   }

   public float volume() {
      return this.volume;
   }

   public boolean muted() {
      return this.muted;
   }

   public float level() {
      return this.level;
   }

   public float bar(int var1) {
      return this.bars[var1];
   }

   public p lyrics() {
      return this.lyrics;
   }

   public s.c lyricsState() {
      return this.lyricsState;
   }

   public int skips() {
      return this.skips;
   }

   public int skipDirection() {
      return this.skipDirection;
   }

   public dev.uwuclient.er.m.t art() {
      return this.art == null ? null : this.art.current();
   }

   public dev.uwuclient.er.m.t previousArt() {
      return this.art == null ? null : this.art.previous();
   }

   public float artFade() {
      return this.art == null ? 1.0F : this.art.fade();
   }

   public int accent() {
      return this.art == null ? w.PURPLE : this.art.accent();
   }

   public void togglePlay() {
      if (this.track != null) {
         boolean var1 = !this.playing;
         this.playing = var1;
         if (!this.sample) {
            this.playWanted = var1 ? 1 : 0;
            this.playWantedUntil = System.nanoTime() + 1500000000L;
            dev.uwuclient.e.i.m.get().send((i)(this.can(128) ? new i.c() : (var1 ? new i.w() : new i.o())));
         }
      }
   }

   public void next() {
      if (this.sample) {
         this.skips++;
         this.skipDirection = 1;
         this.position = 0.0;
      } else {
         this.askedDirection = 1;
         this.askedAt = System.nanoTime();
         dev.uwuclient.e.i.m.get().send(new i.e());
      }
   }

   public void previous() {
      if (this.sample) {
         this.skips++;
         this.skipDirection = -1;
         this.position = 0.0;
      } else {
         this.askedDirection = -1;
         this.askedAt = System.nanoTime();
         dev.uwuclient.e.i.m.get().send(new i.p());
      }
   }

   public void seek(double var1) {
      if (this.track != null) {
         double var3 = Math.max(0.0, Math.min((double)Math.max(0L, this.duration() - 250L), var1));
         this.position = var3;
         if (!this.sample) {
            this.clock.seek(var3, System.nanoTime());
            dev.uwuclient.e.i.m.get().send(new i.r((long)var3));
         }
      }
   }

   public void setVolume(float var1) {
      float var2 = Math.max(0.0F, Math.min(1.0F, var1));
      this.volume = var2;
      if (this.muted && var2 > 0.0F) {
         this.toggleMute();
      }

      if (!this.sample) {
         this.volumeWanted = var2;
         this.volumeWantedUntil = System.nanoTime() + 1500000000L;
         this.volumeToSend = var2;
      }
   }

   public void toggleMute() {
      this.muted = !this.muted;
      if (!this.sample) {
         dev.uwuclient.e.i.m.get().send(new i.a(this.muted));
      }
   }

   public void toggleShuffle() {
      this.shuffle = !this.shuffle;
      if (!this.sample) {
         this.shuffleWanted = this.shuffle ? 1 : 0;
         this.shuffleWantedUntil = System.nanoTime() + 1500000000L;
         dev.uwuclient.e.i.m.get().send(new i.h(this.shuffle));
      }
   }

   public void cycleRepeat() {
      this.repeat = switch (this.repeat) {
         case OFF, UNKNOWN -> dev.uwuclient.e.i.f.b.LIST;
         case LIST -> dev.uwuclient.e.i.f.b.TRACK;
         case TRACK -> dev.uwuclient.e.i.f.b.OFF;
      };
      if (!this.sample) {
         this.repeatWanted = this.repeat;
         this.repeatWantedUntil = System.nanoTime() + 1500000000L;
         dev.uwuclient.e.i.m.get().send(new i.s(this.repeat));
      }
   }

   public static enum c {
      LOADING,
      READY,
      OFFLINE;
   }

   public record f(String key, String title, String artist, String album, long durationMs) {
   }
}
