package dev.uwuclient.ot;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.d;
import dev.uwuclient.qe.dh;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1659;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;

final class k {
   static final double RESEND = 9.0;
   static final int MAX_UNANSWERED = 8;
   private static final Set<dev.uwuclient.o4.o.p> scanned = new HashSet<>();
   private static k.i phase = k.i.OFF;
   private static String reason = "";
   private static int jumps;
   private static int unanswered;
   private static double scanFrom;
   private static double sentAt;
   private static float health = -1.0F;

   private k() {
   }

   static void reset() {
      phase = k.i.OFF;
      reason = "";
   }

   private static void start(double var0) {
      phase = k.i.SCANNING;
      reason = "";
      jumps = 0;
      unanswered = 0;
      scanFrom = var0;
      health = -1.0F;
      scanned.clear();
   }

   private static void stop(h var0, String var1) {
      if (phase != k.i.OFF && phase != k.i.STOPPED) {
         phase = k.i.STOPPED;
         reason = var1;
         var0.autoRtp.set(false);
         d.push(var0.name(), "Auto RTP stopped: " + var1, var0.icon(), false);
         qo.LOGGER.info("Opsec Avengers Auto RTP stopped: {} ({} jumps)", var1, jumps);
      }
   }

   static void landed(double var0) {
      if (phase == k.i.WAITING || phase == k.i.DUE || phase == k.i.SCANNING) {
         if (phase == k.i.WAITING) {
            unanswered = 0;
         }

         phase = k.i.SCANNING;
         scanFrom = var0;
      }
   }

   static void flagged(h var0) {
      if (phase == k.i.SCANNING || phase == k.i.DUE || phase == k.i.WAITING) {
         stop(var0, "area flagged");
         B0.m37(dev.uwuclient.or.h.TARGET_LOCK);
      }
   }

   static void tick(class_310 var0, h var1, double var2) {
      if (var1.autoRtp.enabled() && !dh.leads()) {
         if (phase == k.i.OFF || phase == k.i.STOPPED) {
            start(var2);
         }

         class_746 var4 = var0.field_1724;
         class_634 var5 = var0.method_1562();
         if (var4 != null && var5 != null) {
            if (var4.method_29504()) {
               stop(var1, "you died");
            } else {
               float var6 = var4.method_6032();
               if (health >= 0.0F && var6 < health - 0.01F && !var4.method_68878()) {
                  stop(var1, "you were hurt");
               } else {
                  health = var6;
                  switch (phase) {
                     case SCANNING:
                        if (var2 - scanFrom >= var1.lookAround.get()) {
                           dev.uwuclient.o4.o.p var7 = y.goliath();
                           if (var7 != null) {
                              scanned.add(var7);
                           }

                           phase = k.i.DUE;
                        }
                        break;
                     case DUE:
                        send(var0, var1, var4, var5, var2);
                        break;
                     case WAITING:
                        if (var2 - sentAt > 9.0) {
                           if (++unanswered >= 8) {
                              stop(var1, "/rtp is not answering");
                              return;
                           }

                           phase = k.i.DUE;
                        }
                  }
               }
            }
         }
      } else {
         phase = k.i.OFF;
      }
   }

   private static void send(class_310 var0, h var1, class_746 var2, class_634 var3, double var4) {
      if (jumps >= var1.maxJumps.intValue()) {
         stop(var1, "did " + jumps + " jumps");
      } else if (var0.field_1690.method_42539().method_41753() == class_1659.field_7536) {
         stop(var1, "your chat is hidden");
      } else {
         boolean var6 = var2.method_18798().method_37268() > 0.003 || var2.field_3913.method_20622();
         if (var0.field_1755 == null && !var6) {
            String var7;
            if (B0.m65(var0)) {
               dev.uwuclient.o4.o.l var8 = next(y.goliath());
               if (var8 == null || var8.rtp == null) {
                  stop(var1, "no region to /rtp to");
                  return;
               }

               var7 = "rtp " + var8.rtp;
            } else {
               String var9 = var1.command.get().strip();
               var7 = var9.startsWith("/") ? var9.substring(1) : var9;
               if (var7.isEmpty()) {
                  stop(var1, "no command set");
                  return;
               }
            }

            var3.method_45730(var7);
            qo.LOGGER.info("Opsec Avengers Auto RTP: /{} (jump {})", var7, jumps + 1);
            jumps++;
            sentAt = var4;
            phase = k.i.WAITING;
         }
      }
   }

   private static dev.uwuclient.o4.o.l next(dev.uwuclient.o4.o.p var0) {
      List var1 = picks();
      if (var1.isEmpty()) {
         scanned.clear();
         var1 = picks();
      }

      dev.uwuclient.o4.o.l var2 = var0 == null ? null : var0.region();
      dev.uwuclient.o4.o.l var3 = B0.m72(var2, var1);
      return var3 != null ? var3 : (var2 != null ? var2.hop() : dev.uwuclient.o4.o.l.EU_CENTRAL);
   }

   private static List<dev.uwuclient.o4.o.p> picks() {
      ArrayList var0 = new ArrayList();

      for (dev.uwuclient.o4.o.p var2 : dev.uwuclient.o4.o.all()) {
         if (var2.region().hasRtp() && !scanned.contains(var2)) {
            var0.add(var2);
         }
      }

      return var0;
   }

   static String describe() {
      return phase.name().toLowerCase(Locale.ROOT) + (reason.isEmpty() ? "" : " (" + reason + ")") + ", " + jumps + " jumps";
   }

   static enum i {
      OFF,
      SCANNING,
      DUE,
      WAITING,
      STOPPED;
   }
}
