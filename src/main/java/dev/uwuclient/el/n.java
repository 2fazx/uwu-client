package dev.uwuclient.el;

import java.util.List;

public record n(String name, String about, List<String> urls) {
   public static final List<n> ALL = List.of(
      new n("Smooth Christmas", "Christmas classics", List.of("https://media-ice.musicradio.com/SmoothXmasMP3")),
      new n(
         "Sky Radio Christmas",
         "Christmas hits from the Netherlands",
         List.of("http://playerservices.streamtheworld.com/api/livestream-redirect/SRGSTR08.mp3", "https://29043.live.streamtheworld.com/SRGSTR08.mp3")
      ),
      new n("Kerstradio.nl", "Christmas radio from the Netherlands", List.of("https://mediacp.audiostreamen.nl:8168/stream")),
      new n("Radio Santa Claus", "Christmas hits", List.of("https://streaming.radiostreamlive.com/radiosantaclaus_devices")),
      new n("Christmas FM", "Christmas radio from Ireland", List.of("https://christmasfm.cdnstream1.com/2547_128.mp3")),
      new n("1.FM Always Christmas", "Christmas pop", List.of("http://strm112.1.fm/christmas_mobile_mp3")),
      new n("181.FM Christmas Mix", "Old and new Christmas songs", List.of("https://listen.181fm.com/181-xmix_128k.mp3")),
      new n("181.FM Christmas Classics", "Carols and classics", List.of("https://listen.181fm.com/181-xtraditional_128k.mp3")),
      new n("181.FM Christmas Oldies", "Christmas oldies", List.of("http://listen.181fm.com/181-xoldies_128k.mp3")),
      new n("181.FM Christmas Smooth Jazz", "Smooth jazz for the holidays", List.of("https://listen.181fm.com/181-xsmooth_128k.mp3")),
      new n("181.FM Christmas Kids", "Christmas songs for kids", List.of("https://listen.181fm.com/181-xkids_128k.mp3")),
      new n("Christmas Vinyl", "Old Christmas records", List.of("https://walmradio.com:8443/christmas?type=.mp3")),
      new n("Christmas Piano", "Christmas on the piano", List.of("https://stream.epic-piano.com/christmas-piano")),
      new n("Antenne Bayern Weihnachtshits", "Christmas hits from Germany", List.of("http://mp3channels.webradio.antenne.de/weihnachts-hits")),
      new n("FFH Weihnachtsradio", "Christmas radio from Germany", List.of("http://mp3.ffh.de/ffhchannels/hqspezial1.mp3")),
      new n("Novogodnee Radio", "New Year songs from Russia", List.of("https://s3.radiostreams.ru/novogodneeradio"))
   );

   public static String[] names() {
      String[] var0 = new String[ALL.size()];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = ALL.get(var1).name();
      }

      return var0;
   }

   public static n named(String var0) {
      for (n var2 : ALL) {
         if (var2.name().equals(var0)) {
            return var2;
         }
      }

      return ALL.get(0);
   }
}
