package dev.uwuclient.e.i;

import dev.uwuclient.opt.EnumValues;

public record f(
   String app,
   long track,
   String title,
   String artist,
   String album,
   long durationMs,
   long positionMs,
   long anchorNanos,
   f.n status,
   int shuffle,
   f.b repeat,
   int controls
) {
   public static final int PLAY = 1;
   public static final int PAUSE = 2;
   public static final int NEXT = 4;
   public static final int PREVIOUS = 8;
   public static final int SEEK = 16;
   public static final int SHUFFLE = 32;
   public static final int REPEAT = 64;
   public static final int TOGGLE = 128;

   public boolean playing() {
      return this.status == f.n.PLAYING;
   }

   public boolean can(int var1) {
      return (this.controls & var1) != 0;
   }

   public long positionAt(long var1) {
      long var3 = this.positionMs;
      if (this.playing()) {
         var3 += (var1 - this.anchorNanos) / 1000000L;
      }

      return this.durationMs > 0L ? Math.max(0L, Math.min(this.durationMs, var3)) : Math.max(0L, var3);
   }

   public boolean sameTrack(f var1) {
      return var1 != null && this.track == var1.track;
   }

   public static enum b {
      OFF,
      TRACK,
      LIST,
      UNKNOWN;

      static f.b of(int var0) {
         return switch (var0) {
            case 0 -> OFF;
            case 1 -> TRACK;
            case 2 -> LIST;
            default -> UNKNOWN;
         };
      }

      int winrt() {
         return switch (this) {
            case TRACK -> 1;
            case LIST -> 2;
            default -> 0;
         };
      }
   }

   public static enum n {
      CLOSED,
      OPENED,
      CHANGING,
      STOPPED,
      PLAYING,
      PAUSED;

      static f.n of(int var0) {
         f.n[] var1 = (f.n[])((f.n[])EnumValues.values(f.n.class));
         return var0 >= 0 && var0 < var1.length ? var1[var0] : CLOSED;
      }
   }
}
