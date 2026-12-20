package dev.uwuclient.t;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.z;
import dev.uwuclient.i.c;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_11719;
import net.minecraft.class_11767;
import net.minecraft.class_12137;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4588;
import net.minecraft.class_5224;
import net.minecraft.class_5251;
import net.minecraft.class_5481;
import net.minecraft.class_11719.class_11721;
import net.minecraft.class_11767.class_12238;
import net.minecraft.class_327.class_11464;
import net.minecraft.class_327.class_11465;
import org.joml.Matrix4f;

public final class l {
   private static final String SMALL_CAPS = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
   private static final float SMALL_CAPS_SCALE = 0.8F;
   private static final class_2960 UNIFORM = class_2960.method_60656("uniform");
   private static final Matrix4f IDENTITY = new Matrix4f();
   private static final int FULL_BRIGHT = 15728880;
   public final float size;
   private final float capHeight;
   private final List<l.m> spans;
   public final float width;
   public final boolean dynamic;

   private l(float var1, float var2, List<l.m> var3, float var4, boolean var5) {
      this.size = var1;
      this.capHeight = var2;
      this.spans = var3;
      this.width = var4;
      this.dynamic = var5;
   }

   public static l of(class_2561 var0, float var1, dev.uwuclient.er.o.q var2, dev.uwuclient.er.o.q var3, int var4, boolean var5, boolean var6) {
      return of(var0.method_30937(), var1, var2, var3, var4, var5, var6);
   }

   public static l of(class_5481 var0, float var1, dev.uwuclient.er.o.q var2, dev.uwuclient.er.o.q var3, int var4, boolean var5, boolean var6) {
      l.u var7 = new l.u();
      c.sequence(var0).accept(var7);
      return new l.e(var7, var1, var2, var3, var4, var5, var6).build();
   }

   public l truncated(float var1, dev.uwuclient.er.o.q var2) {
      if (this.width <= var1) {
         return this;
      } else {
         String var3 = "…";
         float var4 = Math.max(0.0F, var1 - var2.measure(var3, this.size, 0.0F));
         ArrayList var5 = new ArrayList();
         float var6 = 0.0F;
         int var7 = -1;

         for (l.m var9 : this.spans) {
            if (!(var9.end <= var4)) {
               if (var9.font != null) {
                  float var10 = this.size * var9.scale;
                  int var11 = var9.text.length();

                  while (var11 > 0 && var9.x + var9.font.measure(var9.text.substring(0, var11), var10, 0.0F) > var4) {
                     var11 = var9.text.offsetByCodePoints(var11, -1);
                  }

                  String var12 = var9.text.substring(0, var11).stripTrailing();
                  if (!var12.isEmpty()) {
                     var6 = var9.x + var9.font.measure(var12, var10, 0.0F);
                     var5.add(l.m.inter(var9.font, var12, var9.x, var6, var9.scale, var9.color, var9.underline, var9.strike));
                  }

                  var7 = var9.color;
               } else if (var9.quads != null) {
                  ArrayList var14 = new ArrayList();

                  for (l.k var16 : var9.quads) {
                     if (var16.x1 <= var4) {
                        var14.add(var16);
                        var6 = Math.max(var6, var16.x1);
                     }
                  }

                  if (!var14.isEmpty()) {
                     var5.add(l.m.glyphs(var14, var9.x, var6));
                  }
               }
               break;
            }

            var5.add(var9);
            var6 = var9.end;
            var7 = var9.color;
         }

         float var13 = var6 + var2.measure(var3, this.size, 0.0F);
         var5.add(l.m.inter(var2, var3, var6, var13, 1.0F, var7, false, false));
         return new l(this.size, this.capHeight, var5, var13, this.dynamic);
      }
   }

   private float pixel() {
      return this.size * this.capHeight / 7.0F;
   }

   public boolean stale() {
      for (l.m var2 : this.spans) {
         if (var2.quads != null) {
            for (l.k var4 : var2.quads) {
               if (var4.view.isClosed()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void draw(w var1, float var2, float var3) {
      B0.m35();

      try {
         this.drawSpans(var1, var2, var3);
      } finally {
         B0.m36();
      }
   }

   private void drawSpans(w var1, float var2, float var3) {
      float var4 = var3 + this.capHeight * this.size * 0.5F;
      class_12137 var5 = null;

      for (l.m var7 : this.spans) {
         if (var7.symbol != 0) {
            B0.m109(var1, var2 + var7.x, var4, this.pixel(), var7.color);
         } else if (var7.font != null) {
            float var11 = this.size * var7.scale;
            var1.text(var7.font, var7.text, var2 + var7.x, var4, var11, var7.color, b.LEFT, z.BASELINE);
            float var12 = var7.end - var7.x;
            float var10 = Math.max(0.6F, this.size * 0.075F);
            if (var7.underline) {
               var1.rect(var2 + var7.x, var4 + this.size * 0.13F, var12, var10, var7.color);
            }

            if (var7.strike) {
               var1.rect(var2 + var7.x, var4 - this.capHeight * this.size * 0.45F - var10 / 2.0F, var12, var10, var7.color);
            }
         } else {
            if (var5 == null) {
               var5 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            }

            for (l.k var9 : var7.quads) {
               if (!var9.view.isClosed()) {
                  var1.image(
                     var9.view,
                     var5,
                     false,
                     var2 + var9.x0,
                     var4 + var9.y0,
                     var9.x1 - var9.x0,
                     var9.y1 - var9.y0,
                     var9.u0,
                     var9.v0,
                     var9.u1,
                     var9.v1,
                     0.0F,
                     var9.color
                  );
               }
            }
         }
      }
   }

   public void drawShadow(w var1, float var2, float var3, float var4) {
      B0.m35();

      try {
         this.drawSpanShadows(var1, var2, var3, var4);
      } finally {
         B0.m36();
      }
   }

   private void drawSpanShadows(w var1, float var2, float var3, float var4) {
      float var5 = var3 + this.capHeight * this.size * 0.5F;
      int var6 = v.withAlpha(-16777216, 0.75F * var4);
      class_12137 var7 = null;

      for (l.m var9 : this.spans) {
         if (var9.symbol != 0) {
            float var13 = this.size * 0.08F;
            B0.m200(var1, var2 + var9.x + var13, var5 + var13, this.pixel(), v.withAlpha(-16777216, 0.6F * var4));
         } else if (var9.font != null) {
            var1.textGlow(var9.font, var9.text, var2 + var9.x, var5 + this.size * 0.07F, this.size * var9.scale, var6, b.LEFT, z.BASELINE, 0.0F, 0.6F, 1.6F);
         } else {
            if (var7 == null) {
               var7 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            }

            float var10 = this.size * 0.08F;

            for (l.k var12 : var9.quads) {
               if (!var12.view.isClosed()) {
                  var1.image(
                     var12.view,
                     var7,
                     false,
                     var2 + var12.x0 + var10,
                     var5 + var12.y0 + var10,
                     var12.x1 - var12.x0,
                     var12.y1 - var12.y0,
                     var12.u0,
                     var12.v0,
                     var12.u1,
                     var12.v1,
                     0.0F,
                     v.withAlpha(-16777216, 0.6F * var4 * v.alpha(var12.color) / 255.0F)
                  );
               }
            }
         }
      }
   }

   private static boolean plainFont(class_11719 var0) {
      return var0.equals(class_11719.field_61972) || var0 instanceof class_11721 var1 && var1.comp_4590().equals(UNIFORM);
   }

   private static boolean smallCaps(int var0) {
      return var0 >= 128 && "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".indexOf(var0) >= 0;
   }

   private static boolean sameLook(class_2583 var0, class_2583 var1) {
      return var0.method_10984() == var1.method_10984()
         && var0.method_10965() == var1.method_10965()
         && var0.method_10986() == var1.method_10986()
         && Objects.equals(var0.method_10973(), var1.method_10973());
   }

   private static final class e {
      private final l.u letters;
      private final float size;
      private final dev.uwuclient.er.o.q base;
      private final dev.uwuclient.er.o.q bold;
      private final int color;
      private final boolean colours;
      private final boolean minecraft;
      private final float k;
      private final List<l.m> spans = new ArrayList<>();
      private boolean dynamic;

      e(l.u var1, float var2, dev.uwuclient.er.o.q var3, dev.uwuclient.er.o.q var4, int var5, boolean var6, boolean var7) {
         this.letters = var1;
         this.size = var2;
         this.base = var3;
         this.bold = var4;
         this.color = var5;
         this.colours = var6;
         this.minecraft = var7;
         this.k = var2 * var3.capHeight / 7.0F;
      }

      l build() {
         l.u var1 = this.letters;
         float var2 = 0.0F;
         int var3 = 0;

         while (var3 < var1.n) {
            if (this.symbol(var3)) {
               float var14 = 8.0F * this.k;
               this.spans.add(l.m.symbol(var1.cps[var3], var2, var2 + var14, this.colour(var1.styles[var3])));
               var2 += var14;
               var3++;
            } else if (this.vanilla(var3)) {
               int var13 = var3 + 1;

               while (var13 < var1.n && this.vanilla(var13) && !this.symbol(var13)) {
                  var13++;
               }

               var2 = this.glyphRun(var3, var13, var2);
               var3 = var13;
            } else {
               class_2583 var4 = var1.styles[var3];
               boolean var5 = l.smallCaps(var1.cps[var3]);
               dev.uwuclient.er.o.q var6 = var4.method_10984() ? this.bold : this.base;
               int var7 = this.colour(var4);
               StringBuilder var8 = new StringBuilder();

               int var9;
               for (var9 = var3; var9 < var1.n && !this.vanilla(var9) && l.smallCaps(var1.cps[var9]) == var5 && l.sameLook(var4, var1.styles[var9]); var9++) {
                  int var10 = var1.cps[var9];
                  var8.appendCodePoint(var5 ? 65 + "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".indexOf(var10) : var10);
               }

               float var15 = var5 ? 0.8F : 1.0F;
               String var11 = var8.toString();
               float var12 = var6.measure(var11, this.size * var15, 0.0F);
               this.spans.add(l.m.inter(var6, var11, var2, var2 + var12, var15, var7, var4.method_10965(), var4.method_10986()));
               var2 += var12;
               var3 = var9;
            }
         }

         return new l(this.size, this.base.capHeight, this.spans, var2, this.dynamic);
      }

      private boolean symbol(int var1) {
         return !this.minecraft && B0.m398(this.letters.styles[var1], this.letters.cps[var1]);
      }

      private boolean vanilla(int var1) {
         class_2583 var2 = this.letters.styles[var1];
         int var3 = this.letters.cps[var1];
         if (this.minecraft || var2.method_10987() || !l.plainFont(var2.method_27708())) {
            return true;
         } else if (!Character.isWhitespace(var3) && !l.smallCaps(var3)) {
            dev.uwuclient.er.o.q var4 = var2.method_10984() ? this.bold : this.base;
            return !var4.hasGlyph(var3);
         } else {
            return false;
         }
      }

      private int colour(class_2583 var1) {
         class_5251 var2 = var1.method_10973();
         return this.colours && var2 != null ? B0.m101(0xFF000000 | var2.method_27716(), this.color) : this.color;
      }

      private float glyphRun(int var1, int var2, float var3) {
         l.u var4 = this.letters;
         this.dynamic = this.dynamic | anyObfuscated(var4, var1, var2);
         l.o var5 = new l.o(var4, var1, var2);
         class_327 var6 = class_310.method_1551().field_1772;
         class_11465 var7 = var6.method_71795(var5, 0.0F, 0.0F, -1, false, false, 0);
         final l.i var8 = new l.i(this.k, this.colours ? -1 : this.color);
         var7.method_71801(new class_11464() {
            public void method_71797(class_12238 var1) {
               var8.take(var1);
            }

            public void method_71798(class_11767 var1) {
               var8.take(var1);
            }
         });
         float var9 = var6.method_27527().method_30875(var5) * this.k;
         if (!var8.quads.isEmpty()) {
            this.spans.add(l.m.glyphs(var8.quads, var3, var3 + var9));

            for (l.k var11 : var8.quads) {
               var11.x0 += var3;
               var11.x1 += var3;
            }
         }

         return var3 + var9;
      }

      private static boolean anyObfuscated(l.u var0, int var1, int var2) {
         for (int var3 = var1; var3 < var2; var3++) {
            if (var0.styles[var3].method_10987()) {
               return true;
            }
         }

         return false;
      }
   }

   private static final class i implements class_4588 {
      final List<l.k> quads = new ArrayList<>();
      private final float k;
      private final int color;
      private final float[] x = new float[4];
      private final float[] y = new float[4];
      private final float[] u = new float[4];
      private final float[] v = new float[4];
      private final int[] c = new int[4];
      private int n;
      private GpuTextureView view;

      i(float var1, int var2) {
         this.k = var1;
         this.color = var2;
      }

      void take(class_11767 var1) {
         this.view = var1.comp_4629();
         this.n = 0;
         var1.method_73403(l.IDENTITY, this, 15728880, false);
         this.flush();
         this.view = null;
      }

      private void flush() {
         if (this.n == 4 && this.view != null) {
            int var1 = 0;
            int var2 = 0;

            for (int var3 = 1; var3 < 4; var3++) {
               if (this.x[var3] + this.y[var3] < this.x[var1] + this.y[var1]) {
                  var1 = var3;
               }

               if (this.x[var3] + this.y[var3] > this.x[var2] + this.y[var2]) {
                  var2 = var3;
               }
            }

            float var9 = Math.min(Math.min(this.x[0], this.x[1]), Math.min(this.x[2], this.x[3]));
            float var4 = Math.max(Math.max(this.x[0], this.x[1]), Math.max(this.x[2], this.x[3]));
            float var5 = Math.min(Math.min(this.y[0], this.y[1]), Math.min(this.y[2], this.y[3]));
            float var6 = Math.max(Math.max(this.y[0], this.y[1]), Math.max(this.y[2], this.y[3]));
            int var7 = this.c[var1];
            int var8 = this.color == -1 ? B0.m101(var7, dev.uwuclient.e7.w.TEXT) : dev.uwuclient.er.v.withAlpha(this.color, dev.uwuclient.er.v.alpha(var7) / 255.0F);
            this.quads
               .add(
                  new l.k(
                     this.view,
                     var9 * this.k,
                     (var5 - 7.0F) * this.k,
                     var4 * this.k,
                     (var6 - 7.0F) * this.k,
                     this.u[var1],
                     this.v[var1],
                     this.u[var2],
                     this.v[var2],
                     var8
                  )
               );
         }

         this.n = 0;
      }

      public class_4588 method_22912(float var1, float var2, float var3) {
         if (this.n == 4) {
            this.flush();
         }

         this.x[this.n] = var1;
         this.y[this.n] = var2;
         this.c[this.n] = -1;
         this.n++;
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         return this.method_39415(dev.uwuclient.er.v.argb(var4, var1, var2, var3));
      }

      public class_4588 method_39415(int var1) {
         if (this.n > 0) {
            this.c[this.n - 1] = var1;
         }

         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         if (this.n > 0) {
            this.u[this.n - 1] = var1;
            this.v[this.n - 1] = var2;
         }

         return this;
      }

      public class_4588 method_60796(int var1, int var2) {
         return this;
      }

      public class_4588 method_22921(int var1, int var2) {
         return this;
      }

      public class_4588 method_22914(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_75298(float var1) {
         return this;
      }
   }

   private static final class k {
      final GpuTextureView view;
      float x0;
      final float y0;
      float x1;
      final float y1;
      final float u0;
      final float v0;
      final float u1;
      final float v1;
      final int color;

      k(GpuTextureView var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
         this.view = var1;
         this.x0 = var2;
         this.y0 = var3;
         this.x1 = var4;
         this.y1 = var5;
         this.u0 = var6;
         this.v0 = var7;
         this.u1 = var8;
         this.v1 = var9;
         this.color = var10;
      }
   }

   private static final class m {
      final dev.uwuclient.er.o.q font;
      final String text;
      final float x;
      final float scale;
      final int color;
      final boolean underline;
      final boolean strike;
      final List<l.k> quads;
      final int symbol;
      final float end;

      private m(
         dev.uwuclient.er.o.q var1,
         String var2,
         float var3,
         float var4,
         float var5,
         int var6,
         boolean var7,
         boolean var8,
         List<l.k> var9,
         int var10
      ) {
         this.font = var1;
         this.text = var2;
         this.x = var3;
         this.end = var4;
         this.scale = var5;
         this.color = var6;
         this.underline = var7;
         this.strike = var8;
         this.quads = var9;
         this.symbol = var10;
      }

      static l.m inter(dev.uwuclient.er.o.q var0, String var1, float var2, float var3, float var4, int var5, boolean var6, boolean var7) {
         return new l.m(var0, var1, var2, var3, var4, var5, var6, var7, null, 0);
      }

      static l.m glyphs(List<l.k> var0, float var1, float var2) {
         return new l.m(null, "", var1, var2, 1.0F, var0.isEmpty() ? -1 : ((l.k)var0.getFirst()).color, false, false, var0, 0);
      }

      static l.m symbol(int var0, float var1, float var2, int var3) {
         return new l.m(null, "", var1, var2, 1.0F, var3, false, false, null, var0);
      }
   }

   private record o(l.u letters, int from, int to) implements class_5481, c.s {
      public boolean accept(class_5224 var1) {
         for (int var2 = this.from; var2 < this.to; var2++) {
            if (!var1.accept(var2 - this.from, this.letters.styles[var2], this.letters.cps[var2])) {
               return false;
            }
         }

         return true;
      }
   }

   private static final class u implements class_5224 {
      int[] cps = new int[32];
      class_2583[] styles = new class_2583[32];
      int n;

      public boolean accept(int var1, class_2583 var2, int var3) {
         if (!Character.isISOControl(var3) && Character.getType(var3) != 16) {
            if (this.n == this.cps.length) {
               this.cps = Arrays.copyOf(this.cps, this.n * 2);
               this.styles = Arrays.copyOf(this.styles, this.n * 2);
            }

            this.cps[this.n] = var3;
            this.styles[this.n++] = var2;
            return true;
         } else {
            return true;
         }
      }
   }
}
