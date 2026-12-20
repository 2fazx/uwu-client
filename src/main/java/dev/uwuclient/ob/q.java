package dev.uwuclient.ob;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;

public final class q extends v {
   public final dev.uwuclient.eb.k.v builds = this.section("Detection")
      .bool("builds", "Received builds", "Mark construction blocks actually received from the server; structures can also generate naturally", true);
   public final dev.uwuclient.eb.k.v legacy = this.bool(
      "legacy", "Legacy sky signal", "Peace Debug's exact zero skylight payload; an encoding anomaly, not proof of a base", true
   );
   public final t ceiling = this.number("ceiling", "Below height", "Only inspect sections below this height", 0.0, -48.0, 64.0, 16.0, t.j.INTEGER);
   public final t range = this.number("range", "Range", "Chunks from your player; only received data is available", 16.0, 2.0, 32.0, 1.0, t.j.unit(" chunks"));
   public final dev.uwuclient.eb.k.v alerts = this.bool("alerts", "Alerts", "Notify when received construction blocks are found", true);
   public final dev.uwuclient.eb.k.v status = this.section("Look").bool("status", "Status", "Show whether usable data is arriving", true);
   public final dev.uwuclient.eb.k.v labels = this.bool("labels", "Labels", "Name the kind of received signal", true);
   public final w color = this.color("color", "Colour", "Highlight for received construction blocks", -6071041, false).followsAccent();

   public q() {
      super("bypass", "Bypass", "Received construction blocks and Peace Debug's sky signal", "scan-search", b.PLAYER);
   }

   @Override
   protected void onEnable() {
      f.reset();
   }

   @Override
   protected void onDisable() {
      f.reset();
   }
}
