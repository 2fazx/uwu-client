package dev.uwuclient.e8;

import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;

public final class u {
   private static final g[] PRESETS = (g[])((g[])EnumValues.values(g.class));
   private static final c[] STAGES = new c[PRESETS.length];
   private final c.l pose = new c.l();
   private final c.y light = new c.y();
   private float lastTime = -1.0F;
   private int frames;
   private boolean quick;
   private final float[] lastW = new float[PRESETS.length];
   private final float[] lastH = new float[PRESETS.length];
   private final boolean[] rendered = new boolean[PRESETS.length];

   public static int count() {
      return PRESETS.length;
   }

   public static String label(int var0) {
      return PRESETS[var0].label;
   }

   public static String family(int var0) {
      return PRESETS[var0].family;
   }

   public static int accent(int var0) {
      return PRESETS[var0].accent;
   }

   public void draw(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      g var9 = PRESETS[var2];
      v var10 = dev.uwuclient.eb.y.SKINS_3D;
      class_8685 var11 = w.own();
      class_2960 var12 = var9 == g.OWN ? (var11 == null ? null : var11.comp_1626().comp_3627()) : var9.texture();
      float var13 = var6 * 0.1F;
      float var14 = var4 + var6 - var13;
      var1.push();
      var1.translate(var3 + var5 / 2.0F, var14);
      var1.scale(1.0F, 0.26F);
      var1.softCircle(0.0F, 0.0F, var5 * 0.24F, var5 * 0.15F, -1610414840);
      var1.pop();
      if (var12 != null) {
         if (var8 != this.lastTime) {
            this.quick = this.lastTime >= 0.0F && var8 - this.lastTime < 0.02F;
            this.lastTime = var8;
            this.frames++;
         }

         if (!this.rendered[var2]
            || !this.quick
            || !(var7 < 0.01F)
            || (this.frames + var2 & 1) != 1
            || this.lastW[var2] != var5
            || this.lastH[var2] != var6
            || !STAGES[var2].redraw(var1, var3, var4, var5, var6)) {
            g.u var15 = var10.size.enabled() ? var9.build : g.u.PLAIN;
            float var16 = var10.size.enabled() ? var9.height : 1.0F;
            c.l var17 = this.pose;
            var17.yaw = 0.42F * (1.0F - var7) + 0.1F * (float)Math.sin(var8 * 0.8F + var2) * (0.4F + 0.6F * var7);
            var17.time = var8 + var2 * 0.7F;
            var17.headYaw = 0.12F * (float)Math.sin(var8 * 0.5F + var2 * 1.3F) * (1.0F - var7);
            var17.headPitch = 0.04F;
            var17.lift = var7 * 1.2F;
            var17.wave = 0.0F;
            var17.build(var15);
            this.light.rim = var9.accent;
            this.light.hover = var7;
            float var18 = var6 * 0.8F / 33.0F;
            boolean var19 = var9 == g.OWN ? var11 != null && var11.comp_1629() == class_7920.field_41122 : var9.slim;
            boolean var20 = STAGES[var2]
               .draw(var1, var12, var19, null, false, var17, this.light, var10.depth.floatValue(), var3, var4, var5, var6, var18 * var15.scale(var16), var13);
            this.rendered[var2] = var20;
            this.lastW[var2] = var5;
            this.lastH[var2] = var6;
            if (!var20) {
               float var21 = var3 + var5 / 2.0F;
               var1.roundRect(var21 - 4.0F * var18, var14 - 32.0F * var18, 8.0F * var18, 8.0F * var18, 3.0F, dev.uwuclient.er.v.withAlpha(-1, 0.13F));
               var1.roundRect(var21 - 4.0F * var18, var14 - 24.0F * var18, 8.0F * var18, 24.0F * var18, 3.0F, dev.uwuclient.er.v.withAlpha(-1, 0.09F));
            }
         }
      }
   }

   public static int chosen() {
      return Math.max(0, Arrays.asList(PRESETS).indexOf(g.byLabel(dev.uwuclient.eb.y.SKINS_3D.skin.get())));
   }

   static g preset(int var0) {
      return var0 >= 0 && var0 < PRESETS.length ? PRESETS[var0] : null;
   }

   static {
      for (int var0 = 0; var0 < PRESETS.length; var0++) {
         STAGES[var0] = new c("atelier " + PRESETS[var0].key);
      }
   }
}
