package dev.uwuclient.e;

import dev.uwuclient.e.l.p;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;

final class t<S> {
   static final float EM = 64.0F;
   static final float LINE = 1.08F;
   static final dev.uwuclient.er.o.q FONT = dev.uwuclient.er.o.y.BOLD;
   static final long LEAD = 110L;
   static final long ESTIMATED_LEAD = 110L;
   static final long LINE_LEAD = 520L;
   private static final long SILENCE = 6500L;
   private static final long SILENCE_AFTER = 2500L;
   static final float MESSAGE_HOLD = 5.0F;
   static final float PREVIOUS = 0.42F;
   static final float OLDER = 0.5F;
   static final float LINGER = 1.1F;
   final List<t.s<S>> shown = new ArrayList<>();
   private float clock;
   private String key = "";
   private List<t.y> items = List.of();
   private p builtFor;
   private float builtWidth = -1.0F;
   private int current = Integer.MIN_VALUE;
   private boolean messageWritten;
   private float messageAt;

   float clock() {
      return this.clock;
   }

   void update(dev.uwuclient.e.s var1, boolean var2, float var3, int var4, boolean var5, float var6, t.c<S> var7) {
      this.clock += var3;
      dev.uwuclient.e.s.f var8 = var1 == null ? null : var1.track();
      if (var2 && var8 != null) {
         String var9 = var8.key() + "|" + var1.lyricsState() + "|" + var1.lyrics().kind();
         if (!var9.equals(this.key)) {
            this.key = var9;
            this.leaveAll();
            this.current = Integer.MIN_VALUE;
            this.messageWritten = false;
         }

         if (var1.lyrics().synced() && var1.lyricsState() == dev.uwuclient.e.s.c.READY) {
            this.sing(var1, var8, var4, var5, var6, var7);
         } else {
            this.message(var1, var8, var6, var7);
         }
      } else {
         this.leaveAll();
         this.current = Integer.MIN_VALUE;
         this.key = "";
      }

      t.s var15 = this.front();
      if (var15 != null && !var7.keeps(var15, var3)) {
         this.shown.remove(var15);
         if (var15.spot != null) {
            t.s var10 = new t.s(var15.item, var15.born);
            var10.spot = var15.spot;
            var10.replay = var15.replay;
            var10.ghost = true;
            var10.role = var15.role;
            var10.leaving = this.clock;
            this.shown.add(var10);
         }

         var15.spot = var7.place(var15, this.shown);
         var15.replay = this.clock;
         this.shown.add(var15);
      }

      float var16 = 1.0F - (float)Math.exp(-7.0F * var3);
      float var11 = 1.1F * Math.max(1, var4 - 1);

      for (int var12 = this.shown.size() - 1; var12 >= 0; var12--) {
         t.s var13 = this.shown.get(var12);
         float var14 = var13.rank == 0 ? 1.0F : 0.42F * (float)Math.pow(0.5, var13.rank - 1);
         var13.role = var13.role + (var14 - var13.role) * var16;
         if (var13.rank > 0 && !var13.leaving() && this.clock - var13.pushed > var11) {
            var13.leaving = this.clock;
         }

         if (var13.leaving() && this.clock - var13.leaving > dev.uwuclient.e.y.leaveTime(var13)) {
            this.shown.remove(var12);
         }
      }
   }

   t.s<S> front() {
      for (int var1 = this.shown.size() - 1; var1 >= 0; var1--) {
         t.s var2 = this.shown.get(var1);
         if (!var2.leaving()) {
            return var2.rank == 0 ? var2 : null;
         }
      }

      return null;
   }

   void clear() {
      this.shown.clear();
      this.current = Integer.MIN_VALUE;
      this.key = "";
   }

   private void sing(dev.uwuclient.e.s var1, dev.uwuclient.e.s.f var2, int var3, boolean var4, float var5, t.c<S> var6) {
      this.build(var1.lyrics(), var2.durationMs(), var5);
      if (!this.items.isEmpty()) {
         double var7 = var1.lyricsTime();
         int var9 = this.activeAt(var7 + (var4 ? 520L : (var1.lyrics().wordTimed() ? 110L : 110L)));
         if (var9 >= 0) {
            t.y var10 = this.items.get(var9);
            if (var10.next - var10.end >= 6500L && var7 > var10.end + 2500L) {
               var9 = -1;
            }
         }

         if (var9 != this.current) {
            boolean var12 = this.current != Integer.MIN_VALUE && (var9 < this.current || var9 > this.current + 2);
            t.y var11 = var9 >= 0 ? this.items.get(var9) : null;
            this.current = var9;
            if (!var12 && var11 != null) {
               this.pushBack(var3);
            } else {
               this.leaveAll();
            }

            if (var11 != null) {
               this.write(var11, var6);
            }
         }
      }
   }

   private void message(dev.uwuclient.e.s var1, dev.uwuclient.e.s.f var2, float var3, t.c<S> var4) {
      if (var1.lyricsState() == dev.uwuclient.e.s.c.READY) {
         if (!this.messageWritten) {
            this.messageWritten = true;
            this.messageAt = this.clock;
            this.leaveAll();
            this.write(this.messageItem(var1, var2, var3), var4);
         } else if (this.clock - this.messageAt > 5.0F) {
            this.leaveAll();
         }
      }
   }

   private void write(t.y var1, t.c<S> var2) {
      t.s var3 = new t.s(var1, this.clock);
      var3.spot = var2.place(var3, this.shown);
      this.shown.add(var3);
   }

   private void pushBack(int var1) {
      for (t.s var3 : this.shown) {
         if (!var3.leaving()) {
            var3.rank++;
            var3.pushed = this.clock;
            if (var3.rank >= var1 || var3.item.kind != t.q.LINE) {
               var3.leaving = this.clock;
            }
         }
      }
   }

   private void leaveAll() {
      for (t.s var2 : this.shown) {
         if (!var2.leaving()) {
            var2.leaving = this.clock;
         }
      }
   }

   private int activeAt(double var1) {
      int var3 = 0;
      int var4 = this.items.size() - 1;
      int var5 = -1;

      while (var3 <= var4) {
         int var6 = var3 + var4 >>> 1;
         if (this.items.get(var6).start <= var1) {
            var5 = var6;
            var3 = var6 + 1;
         } else {
            var4 = var6 - 1;
         }
      }

      return var5;
   }

   private void build(p var1, long var2, float var4) {
      if (this.builtFor != var1 || this.builtWidth != var4) {
         this.builtFor = var1;
         this.builtWidth = var4;
         this.current = Integer.MIN_VALUE;
         List var5 = var1.lines();
         ArrayList var6 = new ArrayList();
         if (var5.isEmpty()) {
            this.items = var6;
         } else {
            long var7 = var2 > 0L ? var2 : ((p.n)var5.getLast()).startMs() + 8000L;
            dev.uwuclient.e.q var9 = dev.uwuclient.e.q.get();

            for (int var10 = 0; var10 < var5.size(); var10++) {
               p.n var11 = (p.n)var5.get(var10);
               long var12 = var1.nextStart(var10, var7);
               if (!var11.isBreak()) {
                  long var14 = B0.m434(var1, var10, var7);
                  String var16 = var9.shown(var11.text());
                  p.n var17 = var16.equals(var11.text()) ? var11 : new p.n(var11.startMs(), var16, List.of(), var11.endMs());
                  int var18 = var10 + 1;

                  while (var18 < var5.size() && ((p.n)var5.get(var18)).isBreak()) {
                     var18++;
                  }

                  long var19 = var18 < var5.size() ? ((p.n)var5.get(var18)).startMs() : var7;
                  var6.add(layout(t.q.LINE, var6.size(), var11.startMs(), var14, var19, var17, var16, var4 * 64.0F, null));
               }
            }

            this.items = var6;
         }
      }
   }

   private t.y messageItem(dev.uwuclient.e.s var1, dev.uwuclient.e.s.f var2, float var3) {
      String var4 = switch (var1.lyrics().kind()) {
         case INSTRUMENTAL -> "Instrumental";
         case UNSYNCED -> "The lyrics of this song are not synced";
         default -> "No lyrics for this song";
      };
      dev.uwuclient.e.q var5 = dev.uwuclient.e.q.get();
      String var6 = var5.shown(var2.title());
      String var7 = var5.shown(var2.artist());
      String var8 = var7.isEmpty() ? var6 : var6 + " · " + var7;
      return layout(t.q.MESSAGE, -1, 0L, 0L, 0L, null, var8, var3 * 64.0F, B0.m50(var4));
   }

   static t.y layout(t.q var0, int var1, long var2, long var4, long var6, p.n var8, String var9, float var10, String var11) {
      int[] var12 = j.spans(var9);
      int var13 = var12.length / 2;
      String[] var14 = new String[var13];
      float[] var15 = new float[var13];
      int[] var16 = new int[var13];

      for (int var17 = 0; var17 < var13; var17++) {
         var14[var17] = var9.substring(var12[var17 * 2], var12[var17 * 2 + 1]);
         var15[var17] = FONT.measure(var14[var17], 64.0F, 0.0F);
         var16[var17] = var12[var17 * 2];
      }

      float var28 = FONT.measure(" ", 64.0F, 0.0F);
      int var18 = wrap(var15, var28, var10, null);
      float var19 = 0.0F;
      float var20 = var10;
      if (var18 > 1) {
         for (int var21 = 0; var21 < 14; var21++) {
            float var22 = (var19 + var20) / 2.0F;
            if (wrap(var15, var28, var22, null) <= var18) {
               var20 = var22;
            } else {
               var19 = var22;
            }
         }
      }

      int[] var30 = new int[var13];
      var18 = Math.max(1, wrap(var15, var28, var20, var30));
      String[] var31 = new String[var18];
      float[] var23 = new float[var18];
      float[] var24 = new float[var13];
      StringBuilder[] var25 = new StringBuilder[var18];

      for (int var26 = 0; var26 < var13; var26++) {
         int var27 = var30[var26];
         if (var25[var27] == null) {
            var25[var27] = new StringBuilder();
         } else {
            var25[var27].append(' ');
            var23[var27] += var28;
         }

         var24[var26] = var23[var27];
         var25[var27].append(var14[var26]);
         var23[var27] += var15[var26];
      }

      for (int var32 = 0; var32 < var18; var32++) {
         var31[var32] = var25[var32] == null ? "" : var25[var32].toString();
      }

      long[] var33 = var8 != null ? j.appearAt(var8, var4, var16) : new long[var13];
      return new t.y(var0, var1, var2, var4, var6, var8, var31, var23, var14, var30, var24, var15, var16, var33, var11);
   }

   private static int wrap(float[] var0, float var1, float var2, int[] var3) {
      int var4 = 0;
      float var5 = -1.0F;

      for (int var6 = 0; var6 < var0.length; var6++) {
         if (var5 < 0.0F) {
            var5 = var0[var6];
         } else if (var5 + var1 + var0[var6] <= var2) {
            var5 += var1 + var0[var6];
         } else {
            var4++;
            var5 = var0[var6];
         }

         if (var3 != null) {
            var3[var6] = var4;
         }
      }

      return var0.length == 0 ? 0 : var4 + 1;
   }

   interface c<S> {
      S place(t.s<S> var1, List<t.s<S>> var2);

      boolean keeps(t.s<S> var1, float var2);
   }

   static enum q {
      LINE,
      MESSAGE;
   }

   static final class s<S> {
      final t.y item;
      S spot;
      final float born;
      float replay = Float.NaN;
      float leaving = Float.NaN;
      boolean ghost;
      int rank;
      float role = 1.0F;
      float pushed;
      boolean spelled;

      s(t.y var1, float var2) {
         this.item = var1;
         this.born = var2;
      }

      boolean leaving() {
         return !Float.isNaN(this.leaving);
      }
   }

   static final class y {
      final t.q kind;
      final int index;
      final long start;
      final long end;
      final long next;
      final p.n line;
      final String[] rows;
      final float[] rowWidth;
      final String[] words;
      final int[] wordRow;
      final float[] wordX;
      final float[] wordWidth;
      final int[] wordChar;
      final long[] appear;
      final long lead;
      final String hint;
      final float width;
      final float height;

      y(
         t.q var1,
         int var2,
         long var3,
         long var5,
         long var7,
         p.n var9,
         String[] var10,
         float[] var11,
         String[] var12,
         int[] var13,
         float[] var14,
         float[] var15,
         int[] var16,
         long[] var17,
         String var18
      ) {
         this.lead = var9 != null && var9.wordTimed() ? 110L : 110L;
         this.kind = var1;
         this.index = var2;
         this.start = var3;
         this.end = var5;
         this.next = var7;
         this.line = var9;
         this.rows = var10;
         this.rowWidth = var11;
         this.words = var12;
         this.wordRow = var13;
         this.wordX = var14;
         this.wordWidth = var15;
         this.wordChar = var16;
         this.appear = var17;
         this.hint = var18;
         float var19 = 0.0F;

         for (float var23 : var11) {
            var19 = Math.max(var19, var23);
         }

         this.width = Math.max(var19, var18 != null ? t.FONT.measure(var18, 29.44F, 0.0F) : 0.0F) / 64.0F;
         this.height = var10.length * 1.08F + (var18 != null ? 0.62F : 0.0F);
      }
   }
}
