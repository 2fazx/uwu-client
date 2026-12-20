package dev.uwuclient.eb.t;

import dev.uwuclient.qo;
import dev.uwuclient.e5.p;
import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.ey.d;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;

public final class y extends v {
   private String feedback;
   private long feedbackAt;

   public y() {
      super("self_destruct", "Self-Destruct", "Turn off all modules", "power", b.CLIENT, false);
   }

   public void activate() {
      boolean var1 = true;

      try {
         d.stopCurrent();
      } catch (RuntimeException var6) {
         qo.LOGGER.error("Could not close the live preview", var6);
         var1 = false;
      }

      for (v var3 : dev.uwuclient.eb.y.all()) {
         try {
            var3.setEnabled(false);
            var3.setPreviewing(false);
         } catch (RuntimeException var5) {
            qo.LOGGER.error("Could not finish disabling {}", var3.id(), var5);
            var1 = false;
         }
      }

      p.save();
      this.feedback = var1 ? "All modules turned off" : "Cleanup incomplete. See the log.";
      this.feedbackAt = System.nanoTime();
      B0.m37(var1 ? h.TOGGLE_OFF : h.DENY);
   }

   public String buttonText() {
      return this.feedback != null && System.nanoTime() - this.feedbackAt < 3000000000L ? this.feedback : this.description();
   }
}
