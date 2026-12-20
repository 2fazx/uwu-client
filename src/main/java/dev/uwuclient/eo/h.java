package dev.uwuclient.eo;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;

public final class h extends v {
   public final dev.uwuclient.eb.k.v hud = this.bool("hud", "Show results", "Strong signals below Y 0 first", true);
   public final dev.uwuclient.eb.k.v chunks = this.bool("chunks", "Read chunk sections", "Inspect received block states below Y 0", true);
   public final dev.uwuclient.eb.k.v lights = this.bool("lights", "Read light packets", "Light alone does not prove a base", true);
   public final t rows = this.number("rows", "Rows", null, 8.0, 3.0, 20.0, 1.0, t.j.INTEGER);

   public h() {
      super("packet_probe", "Packet Probe", "Temporary packet diagnostics below Y 0", "scan-search", dev.uwuclient.eb.b.WORLD);
   }

   @Override
   protected void onEnable() {
      e.start();
   }

   @Override
   protected void onDisable() {
      e.stop();
   }
}
