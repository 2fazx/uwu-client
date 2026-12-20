package dev.uwuclient.e.l;

import java.util.List;

public final class p {
   public static final p NONE = new p(p.m.NONE, List.of(), "");
   public static final p INSTRUMENTAL = new p(p.m.INSTRUMENTAL, List.of(), "");
   private final p.m kind;
   private final List<p.n> lines;
   private final String plain;
   public float pace = -1.0F;

   public p(p.m var1, List<p.n> var2, String var3) {
      this.kind = var1;
      this.lines = List.copyOf(var2);
      this.plain = var3;
   }

   public static p unsynced(String var0) {
      return new p(p.m.UNSYNCED, List.of(), var0);
   }

   public p.m kind() {
      return this.kind;
   }

   public boolean synced() {
      return this.kind == p.m.SYNCED && !this.lines.isEmpty();
   }

   public boolean wordTimed() {
      int var1 = 0;
      int var2 = 0;

      for (p.n var4 : this.lines) {
         if (!var4.isBreak()) {
            var1++;
            var2 += var4.wordTimed() ? 1 : 0;
         }
      }

      return var1 > 0 && var2 * 2 >= var1;
   }

   public List<p.n> lines() {
      return this.lines;
   }

   public String plain() {
      return this.plain;
   }

   public int indexAt(long var1) {
      int var3 = 0;
      int var4 = this.lines.size() - 1;
      int var5 = -1;

      while (var3 <= var4) {
         int var6 = var3 + var4 >>> 1;
         if (this.lines.get(var6).startMs() <= var1) {
            var5 = var6;
            var3 = var6 + 1;
         } else {
            var4 = var6 - 1;
         }
      }

      return var5;
   }

   public long nextStart(int var1, long var2) {
      return var1 + 1 < this.lines.size() ? this.lines.get(var1 + 1).startMs() : var2;
   }

   public record e(long startMs, String text, long endMs) {
      public e(long var1, String var3) {
         this(var1, var3, -1L);
      }

      public boolean hasEnd() {
         return this.endMs > this.startMs;
      }
   }

   public static enum m {
      SYNCED,
      UNSYNCED,
      INSTRUMENTAL,
      NONE;
   }

   public record n(long startMs, String text, List<p.e> words, long endMs) {
      public n(long var1, String var3, List<p.e> var4) {
         this(var1, var3, var4, -1L);
      }

      public boolean isBreak() {
         return this.text.isBlank();
      }

      public boolean wordTimed() {
         return !this.words.isEmpty();
      }

      public boolean hasEnd() {
         return this.endMs > this.startMs;
      }
   }
}
