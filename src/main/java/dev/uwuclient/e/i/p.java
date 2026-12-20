package dev.uwuclient.e.i;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.ByteArrayOutputStream;
import java.util.Locale;

final class p {
   private static final String MANAGER = "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager";
   private static final Memory IID_MANAGER_STATICS = a.guid("2050C4EE-11A0-57DE-AED7-C97C70338245");
   private static final long TICKS_PER_MS = 10000L;
   private static final long SESSIONS_EVERY = 1000000000L;
   private static final long CONTROLS_EVERY = 500000000L;
   private static final long PROPERTIES_EVERY = 250000000L;
   private static final int MAX_ART = 8388608;
   private Pointer manager;
   private Pointer session;
   private String app = "";
   private boolean spotifyOnly = true;
   private long sessionsAt;
   private long controlsAt;
   private long propertiesAt;
   private int controls;
   private String title = "";
   private String artist = "";
   private String album = "";
   private long track;
   private boolean artPending;
   private int artTries;
   private long durationTicks = -1L;
   private long lastPositionMs = -1L;
   private f.n lastStatus = f.n.CLOSED;
   byte[] art;

   boolean open() {
      return this.manager != null;
   }

   void start() throws a.q {
      a.initThread();
      Pointer var1 = a.activationFactory("Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager", IID_MANAGER_STATICS);

      try {
         Pointer var2 = a.getRequired(var1, 6, "RequestAsync");
         Pointer var3 = a.awaitObject(var2, 5000L, "RequestAsync");
         if (var3 == null) {
            throw new a.q("RequestAsync returned null", -2147467259);
         }

         this.manager = var3;
      } finally {
         a.release(var1);
      }
   }

   void close() {
      this.dropSession();
      a.release(this.manager);
      this.manager = null;
   }

   private void dropSession() {
      a.release(this.session);
      this.session = null;
      this.app = "";
      this.title = this.artist = this.album = "";
      this.durationTicks = -1L;
      this.controls = 0;
      this.artPending = false;
   }

   f poll(boolean var1, boolean var2) throws a.q {
      Pointer var3 = this.manager;
      if (var3 == null) {
         return null;
      } else {
         long var4 = System.nanoTime();
         if (var1 != this.spotifyOnly) {
            this.spotifyOnly = var1;
            this.sessionsAt = 0L;
         }

         if (this.session == null || var2 || var4 - this.sessionsAt > 1000000000L) {
            this.sessionsAt = var4;
            this.pickSession(var3);
         }

         Pointer var6 = this.session;
         if (var6 == null) {
            return null;
         } else {
            Pointer var7 = a.getRequired(var6, 8, "GetTimelineProperties");

            long var8;
            long var10;
            long var12;
            long var14;
            try {
               var8 = a.getLong(var7, 6, "StartTime");
               var10 = a.getLong(var7, 7, "EndTime");
               var12 = a.getLong(var7, 10, "Position");
               var14 = a.getLong(var7, 11, "LastUpdatedTime");
            } finally {
               a.release(var7);
            }

            long var16 = a.preciseFileTime();
            long var18 = System.nanoTime();
            Pointer var20 = a.getRequired(var6, 9, "GetPlaybackInfo");

            f.n var21;
            int var22;
            int var23;
            try {
               var21 = f.n.of(a.getInt(var20, 7, "PlaybackStatus"));
               var22 = a.getReferenceInt(var20, 9, "AutoRepeatMode", -1);
               var23 = a.getReferenceBoolean(var20, 11, "IsShuffleActive");
               if (var2 || var4 - this.controlsAt > 500000000L) {
                  this.controlsAt = var4;
                  this.controls = readControls(var20);
               }
            } finally {
               a.release(var20);
            }

            long var24 = var10 - var8;
            long var26 = (var12 - var8) / 10000L;
            if (var21 == f.n.PLAYING && var14 > 0L) {
               long var28 = var16 - var14;
               if (var28 > 0L && var28 < 36000000000L) {
                  var26 += var28 / 10000L;
               }
            }

            boolean var37 = var24 != this.durationTicks || var21 != this.lastStatus || this.lastPositionMs > 3000L && var26 < 1500L;
            this.durationTicks = var24;
            this.lastStatus = var21;
            this.lastPositionMs = var26;
            if (var2 || var37 || this.artPending || var4 - this.propertiesAt > 250000000L) {
               this.propertiesAt = var4;
               this.readProperties(var6);
            }

            long var29 = Math.max(0L, var24 / 10000L);
            return new f(
               this.app, this.track, this.title, this.artist, this.album, var29, Math.max(0L, var26), var18, var21, var23, f.b.of(var22), this.controls
            );
         }
      }
   }

   private void pickSession(Pointer var1) throws a.q {
      Pointer var2 = preferred(var1, this.spotifyOnly);
      String var3 = "";
      if (var2 == null && !this.spotifyOnly) {
         var2 = a.getObject(var1, 6, "GetCurrentSession");
         if (var2 == null || !playing(var2)) {
            Pointer var4 = preferred(var1, false);
            if (var4 != null) {
               a.release(var2);
               var2 = var4;
            }
         }

         if (var2 != null) {
            var3 = a.getString(var2, 6, "SourceAppUserModelId");
         }
      }

      if (var2 == null && !this.spotifyOnly) {
         Pointer var13 = a.getRequired(var1, 7, "GetSessions");

         try {
            int var5 = a.getInt(var13, 7, "Sessions.Size");

            for (int var6 = 0; var6 < var5 && var2 == null; var6++) {
               PointerByReference var7 = new PointerByReference();
               a.check(a.call(var13, 6, var6, var7), "Sessions.GetAt");
               Pointer var8 = var7.getValue();
               if (var8 != null) {
                  String var9 = a.getString(var8, 6, "SourceAppUserModelId");
                  if (this.spotifyOnly && !isSpotify(var9)) {
                     a.release(var8);
                  } else {
                     var2 = var8;
                     var3 = var9;
                  }
               }
            }
         } finally {
            a.release(var13);
         }
      }

      if (var2 != null) {
         var3 = a.getString(var2, 6, "SourceAppUserModelId");
      }

      if (var2 != null && this.session != null && var3.equals(this.app)) {
         a.release(this.session);
         this.session = var2;
      } else {
         this.dropSession();
         this.session = var2;
         this.app = var3;
         if (var2 != null) {
            this.propertiesAt = 0L;
            this.controlsAt = 0L;
         }
      }
   }

   static boolean isSpotify(String var0) {
      return var0.toLowerCase(Locale.ROOT).contains("spotify");
   }

   private static boolean playing(Pointer var0) {
      try {
         Pointer var1 = a.getRequired(var0, 9, "GetPlaybackInfo");

         boolean var2;
         try {
            var2 = f.n.of(a.getInt(var1, 7, "PlaybackStatus")) == f.n.PLAYING;
         } finally {
            a.release(var1);
         }

         return var2;
      } catch (a.q var7) {
         return false;
      }
   }

   private static Pointer preferred(Pointer var0, boolean var1) throws a.q {
      Pointer var2 = a.getRequired(var0, 7, "GetSessions");
      Pointer var3 = null;
      int var4 = 0;
      boolean var5 = false;

      try {
         int var6 = a.getInt(var2, 7, "Sessions.Size");

         for (int var7 = 0; var7 < Math.min(var6, 128) && var4 < 4; var7++) {
            PointerByReference var8 = new PointerByReference();
            a.check(a.call(var2, 6, var7, var8), "Sessions.GetAt");
            Pointer var9 = var8.getValue();
            if (var9 != null) {
               boolean var10 = false;

               try {
                  String var11 = a.getString(var9, 6, "SourceAppUserModelId");
                  Pointer var12 = a.getRequired(var9, 9, "GetPlaybackInfo");

                  int var13;
                  try {
                     boolean var14 = f.n.of(a.getInt(var12, 7, "PlaybackStatus")) == f.n.PLAYING;
                     boolean var15 = a.getReferenceInt(var12, 8, "PlaybackType", -1) == 1;
                     var13 = o.rank(var11, var14, var15, var1);
                  } finally {
                     a.release(var12);
                  }

                  if (var13 > var4) {
                     a.release(var3);
                     var3 = var9;
                     var4 = var13;
                     var10 = true;
                  }
               } catch (a.q var32) {
               } finally {
                  if (!var10) {
                     a.release(var9);
                  }
               }
            }
         }

         var5 = true;
      } finally {
         a.release(var2);
         if (!var5) {
            a.release(var3);
         }
      }

      return var3;
   }

   private static int readControls(Pointer var0) throws a.q {
      Pointer var1 = a.getObject(var0, 6, "Controls");
      if (var1 == null) {
         return 0;
      } else {
         int var3;
         try {
            int var2 = 0;
            var2 |= a.getBoolean(var1, 6, "IsPlayEnabled") ? 1 : 0;
            var2 |= a.getBoolean(var1, 7, "IsPauseEnabled") ? 2 : 0;
            var2 |= a.getBoolean(var1, 12, "IsNextEnabled") ? 4 : 0;
            var2 |= a.getBoolean(var1, 13, "IsPreviousEnabled") ? 8 : 0;
            var2 |= a.getBoolean(var1, 16, "IsPlayPauseToggleEnabled") ? 128 : 0;
            var2 |= a.getBoolean(var1, 17, "IsShuffleEnabled") ? 32 : 0;
            var2 |= a.getBoolean(var1, 18, "IsRepeatEnabled") ? 64 : 0;
            var2 |= a.getBoolean(var1, 20, "IsPlaybackPositionEnabled") ? 16 : 0;
            var3 = var2;
         } finally {
            a.release(var1);
         }

         return var3;
      }
   }

   private void readProperties(Pointer var1) throws a.q {
      Pointer var2 = a.getRequired(var1, 7, "TryGetMediaPropertiesAsync");
      Pointer var3 = a.awaitObject(var2, 1500L, "TryGetMediaPropertiesAsync");
      if (var3 != null) {
         try {
            String var4 = a.getString(var3, 6, "Title");
            String var5 = a.getString(var3, 9, "Artist");
            String var6 = a.getString(var3, 10, "AlbumTitle");
            if (var5.isEmpty()) {
               var5 = a.getString(var3, 8, "AlbumArtist");
            }

            if (!var4.equals(this.title) || !var5.equals(this.artist) || !var6.equals(this.album)) {
               this.title = var4;
               this.artist = var5;
               this.album = var6;
               this.track++;
               this.art = null;
               this.artPending = !var4.isEmpty();
               this.artTries = 0;
            }

            if (this.artPending) {
               byte[] var7 = readArt(var3);
               if (var7 != null && var7.length > 0) {
                  this.art = var7;
                  this.artPending = false;
               } else if (++this.artTries > 24) {
                  this.artPending = false;
               }
            }
         } finally {
            a.release(var3);
         }
      }
   }

   private static byte[] readArt(Pointer var0) throws a.q {
      Pointer var1 = a.getObject(var0, 15, "Thumbnail");
      if (var1 == null) {
         return null;
      } else {
         Object var4;
         try {
            Pointer var2 = a.getRequired(var1, 6, "OpenReadAsync");
            Pointer var3 = a.awaitObject(var2, 3000L, "OpenReadAsync");
            if (var3 != null) {
               try {
                  Pointer var25 = a.streamOver(var3);

                  try {
                     ByteArrayOutputStream var5 = new ByteArrayOutputStream(65536);
                     Memory var6 = new Memory(65536L);
                     IntByReference var7 = new IntByReference();

                     while (var5.size() < 8388608) {
                        int var8 = a.call(var25, 3, var6, (int)var6.size(), var7);
                        a.check(var8, "IStream.Read");
                        int var9 = var7.getValue();
                        if (var9 > 0) {
                           var5.write(var6.getByteArray(0L, var9), 0, var9);
                        }

                        if (var8 == 1 || var9 <= 0) {
                           break;
                        }
                     }

                     return var5.toByteArray();
                  } finally {
                     a.release(var25);
                  }
               } finally {
                  a.release(var3);
               }
            }

            var4 = null;
         } finally {
            a.release(var1);
         }

         return (byte[])var4;
      }
   }

   boolean send(i var1) throws a.q {
      Pointer var2 = this.session;
      if (var2 == null) {
         return false;
      } else {
         PointerByReference var3 = new PointerByReference();
         String var4;
         int var5;
         switch (var1) {
            case i.w var8:
               var4 = "TryPlayAsync";
               var5 = a.call(var2, 10, var3);
               break;
            case i.o var9:
               var4 = "TryPauseAsync";
               var5 = a.call(var2, 11, var3);
               break;
            case i.c var10:
               var4 = "TryTogglePlayPauseAsync";
               var5 = a.call(var2, 20, var3);
               break;
            case i.e var11:
               var4 = "TrySkipNextAsync";
               var5 = a.call(var2, 16, var3);
               break;
            case i.p var12:
               var4 = "TrySkipPreviousAsync";
               var5 = a.call(var2, 17, var3);
               break;
            case i.r var13:
               var4 = "TryChangePlaybackPositionAsync";
               var5 = a.call(var2, 24, Math.max(0L, var13.positionMs()) * 10000L, var3);
               break;
            case i.h var14:
               var4 = "TryChangeShuffleActiveAsync";
               var5 = a.call(var2, 23, (byte)(var14.on() ? 1 : 0), var3);
               break;
            case i.s var15:
               var4 = "TryChangeAutoRepeatModeAsync";
               var5 = a.call(var2, 21, var15.mode().winrt(), var3);
               break;
            default:
               return false;
         }

         a.check(var5, var4);
         Pointer var6 = var3.getValue();
         return var6 != null && a.awaitBoolean(var6, 2000L, var4);
      }
   }
}
