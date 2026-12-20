package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;

final class d1 {
   private static final int RESEND = 280;
   private static final int MOST = 8;
   private static final int LATER = 70;
   private static final int NO = 85;
   static final Pattern NOT_NOW = Pattern.compile(
      "^\\W*(you (cannot|can't|can not) (do this|teleport|use|/?rtp)|you (need|have) to wait|you must wait|please wait|you moved|you are (still )?(in combat|on cooldown)|(your )?teleport(ation)? (has been |was |is )?cancell?ed|cancell?ed)"
   );
   private static final double JUMP = 60.0;
   private d1.h state = d1.h.IDLE;
   private String why = "";
   private final Set<dev.uwuclient.o4.o.p> been = new HashSet<>();
   private int ticks;
   private int sentAt;
   private int dueAt;
   private int unanswered;
   private int noes;
   private boolean refused;
   private String sent = "";
   private class_243 last;
   private class_1937 level;
   int jumps;

   d1.h state() {
      return this.state;
   }

   String why() {
      return this.why;
   }

   boolean working() {
      return this.state == d1.h.DUE || this.state == d1.h.WAITING;
   }

   boolean due() {
      return this.state == d1.h.DUE && this.ticks >= this.dueAt;
   }

   boolean refused() {
      return this.refused;
   }

   void notYet() {
      if (this.due()) {
         this.dueAt = this.ticks + 1;
      }
   }

   void begin() {
      this.state = d1.h.DUE;
      this.why = "";
      this.unanswered = this.noes = 0;
      this.refused = false;
      this.dueAt = this.ticks;
   }

   void stop() {
      this.state = d1.h.IDLE;
   }

   boolean tick(class_310 var1, class_746 var2) {
      this.ticks++;
      class_243 var3 = var2.method_73189();
      boolean var4 = this.last != null && (var1.field_1687 != this.level || var3.method_1025(this.last) > 3600.0);
      this.last = var3;
      this.level = var1.field_1687;
      if (var4 && this.working()) {
         this.state = d1.h.LANDED;
         this.jumps++;
      } else if (this.state == d1.h.WAITING && this.ticks - this.sentAt > 280) {
         if (++this.unanswered >= 8) {
            this.state = d1.h.FAILED;
            this.why = "/rtp is not answering";
         } else {
            this.state = d1.h.DUE;
         }
      }

      return var4;
   }

   void endTick(class_310 var1, dd var2) {
      if (this.state == d1.h.DUE && this.ticks >= this.dueAt && i.free(var1) && var1.field_1724 != null) {
         if (dev.uwuclient.oy.t.status(var1) == dev.uwuclient.oy.t.k.CHAT_HIDDEN) {
            this.state = d1.h.FAILED;
            this.why = "your chat is hidden";
         } else {
            String var3 = this.command(var1, var2);
            if (var3.isEmpty()) {
               this.state = d1.h.FAILED;
               this.why = "no command to go somewhere new";
            } else {
               if (dev.uwuclient.oy.t.send(var1, var3)) {
                  d0.say("Auto Base Finder: /{}", var3);
                  this.sent = var3;
                  this.state = d1.h.WAITING;
                  this.sentAt = this.ticks;
               }
            }
         }
      }
   }

   void heard(String var1) {
      if (this.state == d1.h.WAITING) {
         if (!var1.startsWith("unknown command") && !var1.startsWith("unknown or incomplete command")) {
            if (NOT_NOW.matcher(var1).find()) {
               if (this.noes == 0) {
                  d0.say("Auto Base Finder: no /rtp now, the server says: {}", var1);
               }

               this.refused = true;
               if (++this.noes >= 85) {
                  this.state = d1.h.FAILED;
                  this.why = "the server does not let you /rtp";
                  return;
               }

               this.state = d1.h.DUE;
               this.dueAt = this.ticks + 70;
            }
         } else {
            this.state = d1.h.FAILED;
            this.why = "this server has no /" + this.sent.split(" ")[0];
         }
      }
   }

   private String command(class_310 var1, dd var2) {
      if (!B0.m65(var1)) {
         String var8 = var2.command.get().strip();
         return var8.startsWith("/") ? var8.substring(1) : var8;
      } else {
         dev.uwuclient.o4.o.l var3 = var2.region();
         if (var3 != null) {
            return "rtp " + var3.rtp;
         } else {
            dev.uwuclient.o4.o.p var4 = var1.field_1724 != null && var1.field_1687 != null && var1.field_1687.method_27983() == class_1937.field_25179
               ? dev.uwuclient.o4.o.at(var1.field_1724.method_23317(), var1.field_1724.method_23321())
               : null;
            if (var4 != null) {
               this.been.add(var4);
            }

            List var5 = this.left();
            if (var5.isEmpty()) {
               this.been.clear();
               var5 = this.left();
            }

            dev.uwuclient.o4.o.l var6 = var4 == null ? null : var4.region();
            dev.uwuclient.o4.o.l var7 = B0.m72(var6, var5);
            if (var7 == null || var7.rtp == null) {
               var7 = var6 == null ? dev.uwuclient.o4.o.l.EU_CENTRAL : var6.hop();
            }

            return "rtp " + var7.rtp;
         }
      }
   }

   private List<dev.uwuclient.o4.o.p> left() {
      ArrayList var1 = new ArrayList();

      for (dev.uwuclient.o4.o.p var3 : dev.uwuclient.o4.o.all()) {
         if (var3.region().hasRtp() && !this.been.contains(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   static enum h {
      IDLE,
      DUE,
      WAITING,
      LANDED,
      FAILED;
   }
}
