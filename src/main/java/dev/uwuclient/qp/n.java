package dev.uwuclient.qp;

import dev.uwuclient.loader.api.winter.B0;

final class n extends t {
   n(dev.uwuclient.qp.k var1) {
      super(var1, "The essentials", "A few last things", "Settle these once and you are good to go.");
      this.rows.add(new t.k("keyboard", "Menu key", "Opens uwu client anywhere, even on the title screen", B0::m210, B0::m211));
      this.rows
         .add(
            new t.s(
               "chart-line",
               "Profile statistics",
               "Play time, distance and records. They never leave your computer.",
               dev.uwuclient.eb.y.PROFILE.track::enabled,
               dev.uwuclient.eb.y.PROFILE.track::set
            )
         );
      this.rows
         .add(
            new t.s(
               "venetian-mask",
               "Streamer mode",
               "Hides your Minecraft name on screen, for streams and videos",
               dev.uwuclient.eb.y.NICK_HIDER::switchedOn,
               dev.uwuclient.eb.y.NICK_HIDER::setEnabled
            )
         );
   }

   static int menuKey() {
      return B0.m210();
   }
}
