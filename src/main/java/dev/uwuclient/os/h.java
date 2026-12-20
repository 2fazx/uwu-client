package dev.uwuclient.os;

import dev.uwuclient.loader.api.winter.B0;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

final class h extends k {
   private static final float ROW = 60.0F;
   private static final float CODE_BOX = 34.0F;
   final y entry;
   private final h.w actions;
   private final String code;
   private final o.j copy = new o.j();
   private final o.j share = new o.j();
   private final o.c copyShare = new o.c();
   private final o.j file = new o.j();
   private final o.j publish = new o.j();
   private final o.j done = new o.j();
   private float copiedAt = -100.0F;
   private float shareCopiedAt = -100.0F;
   private float savedAt = -100.0F;
   private g.p shared;
   private boolean asking;
   private String problem;
   private float time;

   h(float[] var1, y var2, h.w var3) {
      super(var1);
      this.entry = var2;
      this.actions = var3;
      this.code = i.encode(var2);
      this.shared = g.known(var2);
      m.checkStatus(false);
   }

   @Override
   float width() {
      return 520.0F;
   }

   @Override
   String title() {
      return "Export “" + this.entry.name + "”";
   }

   @Override
   String subtitle() {
      return "Anyone with uwu client can import it. Your keybinds and typed text stay yours.";
   }

   private boolean discover() {
      return m.online();
   }

   private boolean behind() {
      return i.isActive(this.entry) && i.changedSinceSaved();
   }

   @Override
   float bodyHeight(dev.uwuclient.er.w var1, float var2) {
      return 224.0F + (this.discover() ? 60.0F : 0.0F) + (this.behind() ? 30 : 0);
   }

   @Override
   void body(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, boolean var6) {
      this.time = var1.time;
      float var7 = var3 + var5;
      float var8 = var4 + 30.0F - 4.0F;
      k.iconTile(var2, var3, var8, 36.0F, "braces", dev.uwuclient.e7.w.MAGENTA, 0.6F);
      this.words(
         var2,
         var3 + 50.0F,
         var8,
         "Config code",
         this.code.length() + " letters  ·  the whole config as text",
         dev.uwuclient.e7.w.TEXT_2,
         var5 - 50.0F - 110.0F
      );
      boolean var9 = var1.time - this.copiedAt < 1.6F;
      float var10 = o.j.width(var2, var9 ? "check" : "copy", var9 ? "Copied" : "Copy", 32.0F);
      this.copy.render(var1, var7 - var10, var8, 32.0F, var9 ? "check" : "copy", var9 ? "Copied" : "Copy", var9 ? o.u.DONE : o.u.PRIMARY, var6);
      float var11 = var4 + 60.0F - 6.0F;
      var2.roundRect(var3 + 50.0F, var11, var5 - 50.0F, 34.0F, 10.0F, 1073741824);
      var2.roundRectOutline(var3 + 50.0F, var11, var5 - 50.0F, 34.0F, 10.0F, 1.0F, 318767103);
      B0.m35();
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         B0.m34(dev.uwuclient.er.o.y.MEDIUM, this.code, 11.0F, var5 - 50.0F - 24.0F, 0.02F),
         var3 + 62.0F,
         var11 + 17.0F,
         11.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 0.8F),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.02F
      );
      B0.m36();
      var4 = var11 + 34.0F + 10.0F;
      var2.rect(var3, var4, var5, 1.0F, 285212671);
      var8 = var4 + 30.0F;
      this.shareRow(var1, var2, var3, var8, var5, var6);
      var4 += 60.0F;
      var2.rect(var3, var4, var5, 1.0F, 285212671);
      var8 = var4 + 30.0F;
      boolean var12 = var1.time - this.savedAt < 1.6F;
      k.iconTile(var2, var3, var8, 36.0F, "file-down", dev.uwuclient.e7.w.MAGENTA, 0.35F);
      this.words(var2, var3 + 50.0F, var8, "Save as a file", "A .json in your configs folder, with its photo", dev.uwuclient.e7.w.TEXT_2, var5 - 50.0F - 110.0F);
      var10 = o.j.width(var2, var12 ? "check" : null, var12 ? "Saved" : "Save", 32.0F);
      this.file.render(var1, var7 - var10, var8, 32.0F, var12 ? "check" : null, var12 ? "Saved" : "Save", var12 ? o.u.DONE : o.u.QUIET, var6);
      var4 += 60.0F;
      if (this.discover()) {
         var2.rect(var3, var4, var5, 1.0F, 285212671);
         var8 = var4 + 30.0F;
         boolean var13 = i.isShared(this.entry);
         k.iconTile(var2, var3, var8, 36.0F, "globe", dev.uwuclient.e7.w.MAGENTA, var13 ? 0.8F : 0.35F);
         this.words(
            var2,
            var3 + 50.0F,
            var8,
            "Publish in Discover",
            var13 ? "Everyone can find it  ·  " + i.shared().size() + " of 5 published" : "Everyone can find it, with its photo",
            dev.uwuclient.e7.w.TEXT_2,
            var5 - 50.0F - 120.0F
         );
         String var14 = var13 ? "Stop" : "Publish";
         var10 = o.j.width(var2, null, var14, 32.0F);
         this.publish.render(var1, var7 - var10, var8, 32.0F, null, var14, o.u.QUIET, var6);
         var4 += 60.0F;
      } else {
         this.publish.shown = false;
      }

      if (this.behind()) {
         int var23 = i.unsavedChanges();
         var2.circle(var3 + 4.0F, var4 + 16.0F, 2.6F, B0.m32(-1783297));
         var2.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(
               dev.uwuclient.er.o.y.REGULAR,
               "This is the config as you saved it: save first to take your " + var23 + (var23 == 1 ? " change" : " changes") + " along",
               11.5F,
               var5 - 14.0F,
               0.0F
            ),
            var3 + 14.0F,
            var4 + 16.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void shareRow(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, boolean var6) {
      float var7 = var3 + var5;
      boolean var8 = m.shareCodes();
      g.p var9 = this.shared;
      k.iconTile(var2, var3, var4, 36.0F, "hash", dev.uwuclient.e7.w.MAGENTA, var9 != null ? 0.8F : 0.35F);
      if (var9 != null) {
         String var17 = var9.code();
         float var18 = 0.0F;

         for (int var20 = 0; var20 < var17.length(); var20++) {
            var18 += var2.textWidth(dev.uwuclient.er.o.y.BOLD, String.valueOf(var17.charAt(var20)), 22.0F) + (var20 < var17.length() - 1 ? 7 : 0);
         }

         var2.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "Share code",
            var3 + 50.0F,
            var4 - 9.0F,
            13.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var2.text(
            dev.uwuclient.er.o.y.REGULAR,
            "Lasts until " + until(var9.expiresAt()),
            var3 + 50.0F,
            var4 + 10.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         boolean var21 = var1.time - this.shareCopiedAt < 1.6F;
         float var23 = var7 - 16.0F;
         this.copyShare.render(var1, var23, var4, 32.0F, var21 ? "check" : "copy", var21, B0.m32(-1783297), 1.0F, var6);
         float var24 = var23 - 16.0F - 14.0F - var18;
         B0.m35();

         for (int var15 = 0; var15 < var17.length(); var15++) {
            String var16 = String.valueOf(var17.charAt(var15));
            var24 += var2.text(dev.uwuclient.er.o.y.BOLD, var16, var24, var4, 22.0F, B0.m32(-1783297), dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE)
               + 7.0F;
         }

         B0.m36();
         this.share.shown = false;
      } else {
         this.copyShare.shown = false;
         int var11 = dev.uwuclient.e7.w.TEXT_2;
         String var10;
         if (this.asking) {
            var10 = "Getting a code from the uwu client server…";
         } else if (this.problem != null) {
            String var12 = this.problem;

            var10 = switch (var12) {
               case "offline", "slow_down" -> "Can't reach the uwu client server: try again in a moment";
               case "too_large" -> "This config is too large for a share code";
               default -> "The server would not make a code";
            };
            var11 = -29785;
         } else if (!var8) {
            var10 = m.unknown() ? "Asking the uwu client server…" : "A 5-digit code: comes with the uwu client server";
         } else {
            var10 = "A 5-digit code anyone can type into Import";
         }

         this.words(var2, var3 + 50.0F, var4, "Share code", var10, var11, var5 - 50.0F - 120.0F);
         String var19 = this.problem != null ? "Try again" : "Get code";
         float var22 = o.j.width(var2, null, var19, 32.0F);
         if (this.asking) {
            float var14 = dev.uwuclient.ex.t.reduced() ? 0.5F : this.time * 1.4F % 1.0F;
            var2.arc(
               var7 - var22 / 2.0F, var4, 9.0F, 1.6F, var14 * 360.0F, 100.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-1783297), 0.0F), B0.m32(-1783297), true
            );
            this.share.shown = false;
         } else if (!var8 && this.problem == null) {
            k.disabled(var1, this.share, var7 - var22, var4, 32.0F, null, var19);
         } else {
            this.share.render(var1, var7 - var22, var4, 32.0F, null, var19, o.u.QUIET, var6);
         }
      }
   }

   private void words(dev.uwuclient.er.w var1, float var2, float var3, String var4, String var5, int var6, float var7) {
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var4, 13.5F, var7, 0.0F),
         var2,
         var3 - 9.0F,
         13.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.text(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m34(dev.uwuclient.er.o.y.REGULAR, var5, 11.5F, var7, 0.0F),
         var2,
         var3 + 10.0F,
         11.5F,
         var6,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private static String until(long var0) {
      return B0.m91(LocalDate.ofInstant(Instant.ofEpochMilli(var0), ZoneId.systemDefault()));
   }

   @Override
   void footer(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, boolean var6) {
      float var7 = o.j.width(var2, null, "Done", 34.0F);
      this.done.render(var1, var4 - var7, var5, 34.0F, null, "Done", o.u.QUIET, var6);
   }

   void copyCode() {
      i.toClipboard(this.code);
      this.copiedAt = this.time;
      this.actions.copied(this.entry);
      B0.m37(dev.uwuclient.or.h.KEY_SET);
   }

   void askCode() {
      if (!this.asking) {
         this.asking = true;
         this.problem = null;
         g.create(this.entry, (var1, var2) -> {
            this.asking = false;
            if (var1 == null) {
               this.problem = var2;
               B0.m37(dev.uwuclient.or.h.DENY);
            } else {
               this.shared = var1;
               B0.m37(dev.uwuclient.or.h.SELECT);
            }
         });
      }
   }

   @Override
   boolean press(float var1, float var2) {
      if (this.copy.hit(var1, var2)) {
         this.copy.press();
         this.copyCode();
         return true;
      } else if (this.share.hit(var1, var2)) {
         this.share.press();
         m.checkStatus(true);
         this.askCode();
         return true;
      } else if (this.copyShare.hit(var1, var2) && this.shared != null) {
         this.copyShare.press();
         i.toClipboard(this.shared.code());
         this.shareCopiedAt = this.time;
         B0.m37(dev.uwuclient.or.h.KEY_SET);
         return true;
      } else if (this.file.hit(var1, var2)) {
         this.file.press();
         this.savedAt = this.time;
         this.actions.saveFile(this.entry);
         return true;
      } else if (this.publish.hit(var1, var2)) {
         this.publish.press();
         this.actions.publish(this.entry, this.publish.x + this.publish.w / 2.0F, this.publish.y + this.publish.h / 2.0F);
         return true;
      } else if (this.done.hit(var1, var2)) {
         this.close();
         B0.m37(dev.uwuclient.or.h.COLLAPSE);
         return true;
      } else {
         return false;
      }
   }

   @Override
   void submit() {
      this.close();
      B0.m37(dev.uwuclient.or.h.COLLAPSE);
   }

   @Override
   boolean key(int var1, boolean var2) {
      if (var2 && var1 == 67) {
         this.copyCode();
         return true;
      } else {
         return false;
      }
   }

   interface w {
      void copied(y var1);

      void saveFile(y var1);

      void publish(y var1, float var2, float var3);
   }
}
