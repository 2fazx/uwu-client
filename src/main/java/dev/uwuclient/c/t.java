package dev.uwuclient.c;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2338;

public final class t {
   private static final long LIFETIME = 1000000000L;
   private final List<t.j> marks = new ArrayList<>();
   private final q corners = new q();
   private final q outline = new q();
   private class_2338 preview;
   private int previewColor;

   t() {
      this.corners.style = "Corners";
      this.corners.bracket = 0.18F;
      this.corners.fill = 0.0F;
      this.corners.reach = 4.0F;
      this.outline.radius = 0.85F;
      this.outline.reach = 5.0F;
      this.outline.glint = 0.22F;
      this.outline.fill = 0.16F;
      this.outline.rim = 8.0F;

      for (q var2 : List.of(this.corners, this.outline)) {
         var2.hidden = var2.self = var2.fillHidden = var2.fillSelf = 0.0F;
      }
   }

   public void preview(class_2338 var1, int var2) {
      this.preview = var1 == null ? null : var1.method_10062();
      this.previewColor = var2;
   }

   public void placed(class_2338 var1, int var2, long var3) {
      this.marks.removeIf(var3x -> var3x.pos.equals(var1) || var3 - var3x.start >= 1000000000L);
      this.marks.add(new t.j(var1.method_10062(), var2, var3));
      if (var1.equals(this.preview)) {
         this.preview = null;
      }
   }

   public void clear() {
      this.preview = null;
      this.marks.clear();
   }

   boolean active(long var1) {
      while (!this.marks.isEmpty() && var1 - this.marks.getFirst().start >= 1000000000L) {
         this.marks.removeFirst();
      }

      return this.preview != null || !this.marks.isEmpty();
   }

   void collect(s var1, x var2, long var3) {
      if (this.preview != null) {
         box(var1, var2, this.corners, this.preview, dev.uwuclient.er.v.withAlpha(this.previewColor, 0.72F), 0.0F);
      }

      for (int var5 = 0; var5 < this.marks.size(); var5++) {
         t.j var6 = this.marks.get(var5);
         float var7 = (float)(var3 - var6.start) / 1.0E9F;
         float var8 = 1.0F - o.smoothstep(0.35F, 1.0F, var7);
         if (!(var8 <= 0.0F)) {
            float var9 = 0.45F * (1.0F - o.smoothstep(0.0F, 0.18F, var7));
            box(var1, var2, this.outline, var6.pos, dev.uwuclient.er.v.withAlpha(var6.color, var8), var9);
         }
      }
   }

   private static void box(s var0, x var1, q var2, class_2338 var3, int var4, float var5) {
      int var6 = var3.method_10263();
      int var7 = var3.method_10264();
      int var8 = var3.method_10260();
      o.box(var0, var1, var2, var6, var7, var8, var6 + 1, var7 + 1, var8 + 1, var4, 1.0F, var5);
   }

   private record j(class_2338 pos, int color, long start) {
   }
}
