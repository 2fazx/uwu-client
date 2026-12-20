package dev.uwuclient.ei;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.er.w;
import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_6367;
import org.joml.Matrix4f;

public final class x {
   private static final h[] DESIGNS = (h[])((h[])EnumValues.values(h.class));
   private static final class_6367[] TARGETS = new class_6367[DESIGNS.length];
   private final e shape = new e();
   private final b mesh = new b();
   private final v renderer = new v();
   private final e.m frame = new e.m();
   private final e.j look = new e.j();
   private final g.o view = new g.o();
   private final Matrix4f projection = new Matrix4f();
   private final Matrix4f camera = new Matrix4f();
   private String lastError;

   public static int count() {
      return DESIGNS.length;
   }

   public static String label(int var0) {
      return DESIGNS[var0].label;
   }

   public static String family(int var0) {
      return DESIGNS[var0].family;
   }

   public static int accent(int var0) {
      return DESIGNS[var0].accent;
   }

   public static int colour() {
      return k.colour();
   }

   public void draw(w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!(var5 < 2.0F) && !(var6 < 2.0F) && !(var1.alpha() <= 0.004F)) {
         try {
            h var9 = DESIGNS[var2];
            y var10 = k.module();
            e.j var11 = this.look;
            var11.colour = k.colour();
            var11.glow = var10.glow.floatValue();
            var11.size = 1.0F;
            var11.time = var8 + var2 * 1.7F;
            var11.reveal = 1.0F;
            var11.flash = 0.0F;
            var11.flourish = 0.0F;
            e.m var12 = this.frame;
            var12.cx = var12.cz = 0.0F;
            var12.cy = 0.8F * var7;
            var12.basis(0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F);
            var12.px = 1.0F;
            var12.spin = var8 * 0.25F + var2;
            this.shape.build(this.mesh, var9, var12, var11);
            float var13 = (float)Math.toRadians(30.0);
            float var14 = (float)Math.toRadians(var9 == h.CROWN ? 18.0 : 26.0);
            float var15 = 24.0F;
            this.projection.setPerspective(var13, var5 / var6, 1.0F, 80.0F);
            float var16 = -0.4F + var15 * (float)Math.sin(var14);
            float var17 = var15 * (float)Math.cos(var14);
            this.camera.setLookAt(0.0F, var16, var17, 0.0F, -0.4F, 0.0F, 0.0F, 1.0F, 0.0F);
            float var18 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
            float var19 = Math.max(0.5F, var1.pixelScale() * var18);
            int var20 = Math.max(1, Math.round(var5 * var19));
            int var21 = Math.max(1, Math.round(var6 * var19));
            class_6367 var22 = TARGETS[var2];
            if (var22 == null) {
               var22 = new class_6367("uwu client atelier halo " + var2, var20, var21, false);
               TARGETS[var2] = var22;
            } else if (var22.field_1482 != var20 || var22.field_1481 != var21) {
               var22.method_1234(var20, var21);
            }

            g.o var23 = this.view;
            this.projection.mul(this.camera, var23.viewProj);
            var23.viewProj.invert(var23.inverse);
            var23.camX = 0.0F;
            var23.camY = var16;
            var23.camZ = var17;
            var23.centreX = var12.cx;
            var23.centreY = var12.cy;
            var23.centreZ = var12.cz;
            var23.fade = var1.alpha();
            var23.focal = this.projection.m11() * var21 * 0.5F;
            this.renderer.drawPreview(this.mesh, var23, var22);
            var1.image(
               var22.method_71639(),
               RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
               true,
               var3,
               var4,
               var5,
               var6,
               0.0F,
               1.0F,
               1.0F,
               0.0F,
               0.0F,
               -1
            );
         } catch (RuntimeException var24) {
            if (!var24.toString().equals(this.lastError)) {
               qo.LOGGER.error("uwu client atelier halo could not render", var24);
            }

            this.lastError = var24.toString();
         }
      }
   }
}
