package dev.uwuclient.d;

import dev.uwuclient.e7.i.y;
import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.ey.d;

public final class c extends v {
   public final dev.uwuclient.eb.k.v atOnce = this.section("Breaking")
      .bool("at_once", "Break at once", "Taps it as soon as it blocks, no waiting for your charge", true);
   public final dev.uwuclient.eb.k.v stunSlam = this.bool("stun_slam", "Stun slam", "Falling with a mace: axe first, then the smash", true);
   public final dev.uwuclient.eb.k.v crack = this.section("Look").bool("crack", "Shield crack", "A lilac crack as their shield breaks", true);
   public final dev.uwuclient.eb.k.v timer = this.bool("timer", "Shield timer", "Counts down until their shield is back", true);
   public final dev.uwuclient.eb.k.v friends = this.section("Targets")
      .bool("ignore_friends", "Ignore friends", "Never breaks the shields of your friends", true);

   public c() {
      super("shield_breaker", "Shield Breaker", "Knocks a raised shield out with your axe", "shield-off", b.COMBAT);
   }

   @Override
   protected void onDisable() {
      g.release();
   }

   @Override
   public y studio() {
      return d.of(this);
   }
}
