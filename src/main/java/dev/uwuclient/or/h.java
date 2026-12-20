package dev.uwuclient.or;

import dev.uwuclient.qo;
import net.minecraft.class_3414;

public enum h {
   HOVER("hover", h.u.HOVER, 0.55F, 0.05F, 70),
   TYPE("type", h.u.TICKS, 0.55F, 0.07F, 24),
   SLIDER_TICK("slider_tick", h.u.TICKS, 0.5F, 0.0F, 34),
   ORBIT_TICK("orbit_tick", h.u.FEEDBACK, 0.6F, 0.025F, 45),
   TAB("tab", h.u.FEEDBACK, 0.6F, 0.02F, 60),
   CLICK("click", h.u.FEEDBACK, 0.6F, 0.03F, 50),
   TOGGLE_ON("toggle_on", h.u.FEEDBACK, 0.6F, 0.0F, 70),
   TOGGLE_OFF("toggle_off", h.u.FEEDBACK, 0.6F, 0.0F, 70),
   SELECT("select", h.u.TRANSITIONS, 0.55F, 0.0F, 150),
   OPEN("open", h.u.TRANSITIONS, 0.55F, 0.0F, 300),
   CLOSE("close", h.u.TRANSITIONS, 0.55F, 0.0F, 250),
   EXPAND("expand", h.u.TRANSITIONS, 0.6F, 0.0F, 110),
   COLLAPSE("collapse", h.u.TRANSITIONS, 0.6F, 0.0F, 110),
   KEY_SET("key_set", h.u.FEEDBACK, 0.6F, 0.0F, 110),
   DENY("deny", h.u.FEEDBACK, 0.55F, 0.0F, 200),
   TARGET_LOCK("target_lock", h.u.TRANSITIONS, 0.5F, 0.02F, 350),
   TARGET_RELEASE("target_release", h.u.TRANSITIONS, 0.45F, 0.02F, 350),
   TARGET_POP("target_pop", h.u.FEEDBACK, 0.6F, 0.0F, 90),
   TARGET_KILL("target_kill", h.u.FEEDBACK, 0.6F, 0.0F, 600),
   STAFF_ALERT("staff_alert", h.u.TRANSITIONS, 0.55F, 0.0F, 900);

   public final class_3414 event;
   public final h.u group;
   public final float volume;
   public final float pitchJitter;
   public final long minIntervalNanos;
   public long lastPlayed;

   private h(String var3, h.u var4, float var5, float var6, int var7) {
      this.event = class_3414.method_47908(qo.id("ui." + var3));
      this.group = var4;
      this.volume = var5;
      this.pitchJitter = var6;
      this.minIntervalNanos = var7 * 1000000L;
   }

   public static enum u {
      HOVER,
      TICKS,
      FEEDBACK,
      TRANSITIONS;
   }
}
