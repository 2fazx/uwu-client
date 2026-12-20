package dev.uwuclient.e.l;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

final class e {
   static final double WORD_LENGTH_OFF = 2.5;
   static final double LYRICSPLUS_LONGER = 5.43;
   private static final long SAME_AS_NEXT = 60L;

   private e() {
   }

   static List<e.n> sources(j.d var0) {
      String var1 = j.encode(j.cleanTitle(var0.title()));
      String var2 = j.encode(j.primaryArtist(var0.artist()));
      String var3 = var0.durationMs() > 0L ? "&duration=" + var0.durationMs() / 1000.0 : "";
      String var4 = "https://lrclib.net/api/get?track_name=" + j.encode(var0.title()) + "&artist_name=" + j.encode(var0.artist());
      if (!var0.album().isBlank()) {
         var4 = var4 + "&album_name=" + j.encode(var0.album());
      }

      String var5 = "title=" + j.encode(var0.title()) + "&artist=" + j.encode(var0.artist());
      if (!var0.album().isBlank()) {
         var5 = var5 + "&album=" + j.encode(var0.album());
      }

      ArrayList var6 = new ArrayList<>(
         List.of(
            new e.n("LRCLIB exact", var4 + var3, true, true, false, var0x -> var0x == null ? p.NONE : j.fromRecord(object(var0x))),
            new e.n(
               "LyricsPlus",
               "https://lyricsplus.binimum.org/v2/lyrics/get?" + var5 + var3,
               false,
               true,
               true,
               var1x -> lyricsPlus(var1x, var0),
               var1x -> lyricsPlus(var1x, var0, Double.MAX_VALUE)
            )
         )
      );
      String var7 = "title=" + var1 + "&artist=" + var2;
      if (!var7.equals(var5)) {
         var6.add(
            new e.n(
               "LyricsPlus search",
               "https://lyricsplus.binimum.org/v2/lyrics/get?" + var7 + var3,
               false,
               false,
               true,
               var1x -> lyricsPlus(var1x, var0),
               var1x -> lyricsPlus(var1x, var0, Double.MAX_VALUE)
            )
         );
      }

      var6.addAll(
         List.of(
            new e.n(
               "LRCLIB search", "https://lrclib.net/api/search?track_name=" + var1 + "&artist_name=" + var2, false, false, false, var1x -> match(var1x, var0)
            ),
            new e.n("LRCLIB text search", "https://lrclib.net/api/search?q=" + var1 + "+" + var2, false, false, false, var1x -> match(var1x, var0)),
            new e.n("LrcAPI", "https://api.lrc.cx/jsonapi?title=" + var1 + "&artist=" + var2, false, false, false, var1x -> lrcApi(var1x, var0)),
            new e.n(
               "Better Lyrics",
               "https://api.betterlyrics.org/getLyrics?s="
                  + j.encode(var0.title())
                  + "&a="
                  + j.encode(var0.artist())
                  + "&al="
                  + j.encode(var0.album())
                  + (var0.durationMs() > 0L ? "&d=" + Math.round(var0.durationMs() / 1000.0) : ""),
               false,
               false,
               false,
               var0x -> var0x == null ? p.NONE : u.parse(j.string(object(var0x), "ttml"))
            ),
            new e.n("lyrics.ovh", "https://api.lyrics.ovh/v1/" + var2.replace("+", "%20") + "/" + var1.replace("+", "%20"), false, false, false, e::ovh)
         )
      );
      return List.copyOf(var6);
   }

   private static JsonObject object(JsonElement var0) {
      if (!var0.isJsonObject()) {
         throw new IllegalArgumentException("Expected a lyrics object");
      } else {
         JsonObject var1 = var0.getAsJsonObject();
         JsonElement var2 = var1.get("error");
         if (var2 != null && !var2.isJsonNull() && !var2.toString().equals("false")) {
            throw new IllegalArgumentException("Provider returned an error");
         } else {
            return var1;
         }
      }
   }

   private static p match(JsonElement var0, j.d var1) {
      if (var0 == null) {
         return p.NONE;
      } else if (!var0.isJsonArray()) {
         throw new IllegalArgumentException("Expected lyrics search results");
      } else {
         JsonObject var2 = j.bestMatch(var0.getAsJsonArray(), var1);
         return var2 == null ? p.NONE : j.fromRecord(var2);
      }
   }

   static p lrcApi(JsonElement var0, j.d var1) {
      if (var0 == null) {
         return p.NONE;
      } else if (!var0.isJsonArray()) {
         throw new IllegalArgumentException("Expected LrcAPI results");
      } else {
         JsonArray var2 = new JsonArray();

         for (JsonElement var4 : var0.getAsJsonArray()) {
            if (var4.isJsonObject()) {
               JsonObject var5 = var4.getAsJsonObject();
               JsonObject var6 = new JsonObject();
               var6.addProperty("trackName", j.string(var5, "title"));
               var6.addProperty("artistName", j.string(var5, "artist"));
               var6.addProperty("albumName", j.string(var5, "album"));
               if (var5.has("duration")) {
                  var6.add("duration", var5.get("duration"));
               }

               var6.addProperty("syncedLyrics", j.string(var5, "lrc"));
               var2.add(var6);
            }
         }

         return match(var2, var1);
      }
   }

   static p lyricsPlus(JsonElement var0, j.d var1) {
      return lyricsPlus(var0, var1, 2.5);
   }

   static p lyricsPlus(JsonElement var0, j.d var1, double var2) {
      if (var0 == null) {
         return p.NONE;
      } else {
         JsonObject var4 = object(var0);
         String var5 = j.string(var4, "type");
         if (!var5.equalsIgnoreCase("Word") && !var5.equalsIgnoreCase("Line")) {
            return p.NONE;
         } else if (var4.has("lyrics") && var4.get("lyrics").isJsonArray()) {
            JsonObject var6 = var4.has("metadata") && var4.get("metadata").isJsonObject() ? var4.getAsJsonObject("metadata") : new JsonObject();
            JsonObject var7 = new JsonObject();
            var7.addProperty("trackName", j.string(var6, "title"));
            var7.addProperty("artistName", j.string(var6, "artist"));
            var7.addProperty("albumName", j.string(var6, "album"));
            long var8 = u.time(j.string(var6, "totalDuration"));
            if (var8 > 0L) {
               double var10 = var8 / 1000.0;
               double var12 = var10 - 5.43;
               double var14 = var1.durationMs() / 1000.0;
               var7.addProperty("duration", var14 > 0.0 && Math.abs(var12 - var14) < Math.abs(var10 - var14) ? var12 : var10);
            }

            ArrayList var37 = new ArrayList();

            for (JsonElement var40 : var4.getAsJsonArray("lyrics")) {
               if (var40.isJsonObject()) {
                  JsonObject var13 = var40.getAsJsonObject();
                  double var43 = j.number(var13, "time");
                  String var16 = j.string(var13, "text");
                  if (!(var43 < 0.0) && !(var43 > 8.64E7) && !var16.isBlank()) {
                     double var17 = j.number(var13, "duration");
                     long var19 = var17 > 0.0 ? (long)(var43 + var17) : -1L;
                     ArrayList var21 = new ArrayList();
                     StringBuilder var22 = new StringBuilder();
                     long var23 = (long)var43;
                     if (var13.has("syllabus") && var13.get("syllabus").isJsonArray()) {
                        for (JsonElement var26 : var13.getAsJsonArray("syllabus")) {
                           if (var26.isJsonObject()) {
                              JsonObject var27 = var26.getAsJsonObject();
                              double var28 = j.number(var27, "time");
                              String var30 = j.string(var27, "text");
                              if (!(var28 < 0.0) && !(var28 > 8.64E7) && !var30.isEmpty()) {
                                 long var31 = Math.max(var23, (long)var28);
                                 double var33 = j.number(var27, "duration");
                                 long var35 = var33 > 0.0 ? (long)(var28 + var33) : -1L;
                                 var21.add(new p.e(var31, var30, var35 > var31 ? var35 : -1L));
                                 var23 = var31;
                                 var22.append(var30);
                                 var19 = Math.max(var19, var35);
                              }
                           }
                        }
                     }

                     if (!var22.toString().strip().equals(var16.strip())) {
                        var21.clear();
                     }

                     var37.add(new p.n((long)var43, var16, List.copyOf(var21), var19));
                  }
               }
            }

            var37.sort(Comparator.comparingLong(p.n::startMs));

            for (int var38 = 0; var38 + 1 < var37.size(); var38++) {
               p.n var41 = (p.n)var37.get(var38);
               if (var41.hasEnd() && Math.abs(var41.endMs() - ((p.n)var37.get(var38 + 1)).startMs()) <= 60L && !var41.wordTimed()) {
                  var37.set(var38, new p.n(var41.startMs(), var41.text(), var41.words(), -1L));
               }
            }

            var7.addProperty("syncedLyrics", j.toLrc(new p(p.m.SYNCED, var37, "")));
            JsonArray var39 = new JsonArray();
            var39.add(var7);
            JsonObject var42 = j.bestMatch(var39, var1, var2);
            return var42 == null ? p.NONE : j.fromRecord(var42);
         } else {
            return p.NONE;
         }
      }
   }

   private static p ovh(JsonElement var0) {
      if (var0 == null) {
         return p.NONE;
      } else {
         String var1 = j.string(object(var0), "lyrics").strip();
         if (var1.isEmpty()) {
            return p.NONE;
         } else {
            p var2 = B0.m435(var1);
            return var2.synced() ? var2 : p.unsynced(var1);
         }
      }
   }

   record n(
      String name, String url, boolean exact, boolean first, boolean words, Function<JsonElement, p> parse, Function<JsonElement, p> otherRecording
   ) {
      n(String var1, String var2, boolean var3, boolean var4, boolean var5, Function<JsonElement, p> var6) {
         this(var1, var2, var3, var4, var5, var6, null);
      }
   }
}
