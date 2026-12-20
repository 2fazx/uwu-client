package dev.uwuclient.stream;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;

public final class S2356 extends v {
   public final t rate = this.number("rate", "Frames for viewers", "Most frames a second your stream gets", 60.0, 20.0, 240.0, 10.0, t.j.unit(" fps"));
   public final dev.uwuclient.eb.k.v smooth = this.bool("smooth", "Keep your FPS", "Viewers get fewer frames when it's busy", true);
   public final dev.uwuclient.eb.k.v preview = this.bool("preview", "Preview", "What viewers see, small in a corner", false);
   public final dev.uwuclient.eb.k.v mute = this.bool("mute", "Mute uwu client's sounds", "Sound can't be hidden from viewers alone", false);

   public S2356() {
      super("stream_pro", "Stream Pro", "Viewers see vanilla, you see uwu client", "screen-share-off", b.PLAYER);
   }
}
