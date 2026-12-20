package dev.uwuclient.b;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B0;
import java.util.StringJoiner;

public final class k extends v {
   public final dev.uwuclient.eb.k.v entityFlight = this.section("Entity flight")
      .bool("entity_flight", "Entity flight", "Hover near server boats or shulkers; GSit needs its real crawl entity", true);
   public final t entityHorizontalSpeed = this.number(
      "entity_horizontal_speed", "Entity flight speed", "Horizontal speed while a nearby entity permits the attempt", 6.0, 1.0, 16.0, 0.5, t.j.unit(" b/s")
   );
   public final t entityVerticalSpeed = this.number(
      "entity_vertical_speed", "Entity vertical speed", "Jump to rise, sneak to descend; release both to hover", 3.0, 0.5, 8.0, 0.5, t.j.unit(" b/s")
   );
   public final dev.uwuclient.eb.k.k crawlKey = this.keybind(
      "crawl_key", "GSit crawl key", "Send /crawl once per press; requires GSit and permission on the server"
   );
   public final dev.uwuclient.eb.k.v elytraHop = this.section("Elytra")
      .bool("elytra_hop", "Elytra hop", "Sprint, jump and open your equipped elytra while moving forward", false);
   public final dev.uwuclient.eb.k.v permittedFlight = this.section("Permitted flight")
      .bool("permitted_flight", "Permitted flight", "Adjust speed only while the server has already allowed and enabled flight", true);
   public final t flightHorizontalSpeed = this.number(
      "flight_horizontal_speed", "Flight speed", "Horizontal speed during existing flight", 12.0, 1.0, 40.0, 0.5, t.j.unit(" b/s")
   );
   public final t flightVerticalSpeed = this.number(
      "flight_vertical_speed", "Flight vertical speed", "Jump and sneak control height during existing flight", 6.0, 0.5, 20.0, 0.5, t.j.unit(" b/s")
   );
   public final dev.uwuclient.eb.k.v fastMine = this.section("Mining")
      .bool("fast_mine", "Fast mine", "Experimental early completion while holding attack; Grim may reject it", false);
   public final t finishProgress = this.number(
      "finish_progress",
      "Finish progress",
      "Actual mining progress required before finishing; lower values are more aggressive",
      0.7,
      0.7,
      1.0,
      0.01,
      t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v noBreakDelay = this.bool(
      "no_break_delay", "No break delay", "Remove the local wait after breaking a block; FastBreak can detect this", false
   );
   public final dev.uwuclient.eb.k.v multiBreak = this.bool(
      "multi_break", "Instant multibreak", "Break successive one-hit blocks along your crosshair while holding attack", false
   );
   public final t blocksPerTick = this.number(
      "blocks_per_tick", "Extra blocks per tick", "Bounded extra attempts on visible, reachable one-hit blocks", 2.0, 1.0, 4.0, 1.0, t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.v autoTool = this.bool(
      "auto_tool", "Mining auto tool", "Choose a hotbar tool before mining and restore it when you release attack", true
   );
   public final dev.uwuclient.eb.k.v showStatus = this.section("Feedback")
      .bool("show_status", "Show Grim status", "Show active controls, missing conditions and correction pauses above the hotbar", true);
   public final t correctionPause = this.number(
      "correction_pause",
      "Correction pause",
      "Pause movement after an actual position correction; mining remains available",
      40.0,
      10.0,
      100.0,
      5.0,
      t.j.unit(" ticks")
   );

   public k() {
      super("grim_bypasses", "Grim Bypasses", "Conditional flight, elytra hopping and experimental mining controls", "shield", b.MOVEMENT);
      this.entityHorizontalSpeed.visibleWhen(this.entityFlight::enabled);
      this.entityVerticalSpeed.visibleWhen(this.entityFlight::enabled);
      this.crawlKey.visibleWhen(this.entityFlight::enabled);
      this.flightHorizontalSpeed.visibleWhen(this.permittedFlight::enabled);
      this.flightVerticalSpeed.visibleWhen(this.permittedFlight::enabled);
      this.finishProgress.visibleWhen(this.fastMine::enabled);
      this.blocksPerTick.visibleWhen(this.multiBreak::enabled);
   }

   public boolean miningEnabled() {
      return this.fastMine.enabled() || this.noBreakDelay.enabled() || this.multiBreak.enabled() || this.autoTool.enabled();
   }

   public boolean movementEnabled() {
      return this.entityFlight.enabled() || this.elytraHop.enabled() || this.permittedFlight.enabled();
   }

   public String selectedControls() {
      StringJoiner var1 = new StringJoiner(", ");

      for (dev.uwuclient.eb.k.v var5 : new dev.uwuclient.eb.k.v[]{
         this.entityFlight, this.elytraHop, this.permittedFlight, this.fastMine, this.noBreakDelay, this.multiBreak, this.autoTool
      }) {
         if (var5.enabled()) {
            var1.add(B0.m50(var5.name()));
         }
      }

      return var1.length() == 0 ? B0.m50("Choose a control in settings") : var1.toString();
   }

   public o.y movementOptions() {
      return new o.y(
         this.entityFlight.enabled(),
         this.entityHorizontalSpeed.get(),
         this.entityVerticalSpeed.get(),
         this.elytraHop.enabled(),
         this.permittedFlight.enabled(),
         this.flightHorizontalSpeed.get(),
         this.flightVerticalSpeed.get()
      );
   }

   public y.i miningOptions() {
      return new y.i(
         this.fastMine.enabled(),
         this.finishProgress.get(),
         this.noBreakDelay.enabled(),
         this.multiBreak.enabled(),
         this.blocksPerTick.intValue(),
         this.autoTool.enabled()
      );
   }

   @Override
   protected void onEnable() {
      B0.m18();
   }

   @Override
   protected void onDisable() {
      B0.m18();
   }
}
