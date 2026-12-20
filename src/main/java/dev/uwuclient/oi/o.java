package dev.uwuclient.oi;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class o {
   private static final z[] STYLES = (z[])((z[])EnumValues.values(z.class));
   private static final float FOV = (float)Math.toRadians(30.0);
   private static final float ELEVATION = (float)Math.toRadians(13.0);
   private static final float DISTANCE = 4.3F;
   private static final float BODY = 1.25F;
   private static final class_6367[] TARGETS = new class_6367[STYLES.length];
   private static final a.w[] BATCHES = new a.w[STYLES.length];
   private final l geometry = new l();
   private final l.d look = new l.d();
   private final a.m frame = new a.m();
   private final o.k body = new o.k();
   private final Matrix4f projection = new Matrix4f();
   private final Matrix4f view = new Matrix4f();
   private final Vector3f eye = new Vector3f();
   private final Vector3f centre = new Vector3f();
   private double phase;
   private float lastTime = -1.0F;
   private int frames;
   private boolean quick;
   private String lastError;

   public static int count() {
      return STYLES.length;
   }

   public static String label(int var0) {
      return STYLES[var0].displayName;
   }

   public static String family(int var0) {
      return STYLES[var0].family;
   }

   public void draw(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!(var5 < 2.0F) && !(var6 < 2.0F) && !(var1.alpha() <= 0.004F) && a.ready(a.PREVIEW)) {
         j var9 = y.AURA;
         if (var8 != this.lastTime) {
            float var10 = this.lastTime < 0.0F ? 0.0F : Math.clamp(var8 - this.lastTime, 0.0F, 0.1F);
            this.quick = this.lastTime >= 0.0F && var8 - this.lastTime < 0.02F;
            this.lastTime = var8;
            this.phase = this.phase + var10 * var9.speed.floatValue();
            this.frames++;
         }

         float var20 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
         float var11 = Math.max(0.5F, var1.pixelScale() * var20);
         int var12 = Math.max(1, Math.round(var5 * var11));
         int var13 = Math.max(1, Math.round(var6 * var11));
         class_6367 var14 = TARGETS[var2];
         if (var14 != null && var14.field_1482 == var12 && var14.field_1481 == var13 && var7 < 0.01F && this.quick && (this.frames + var2 & 1) == 1) {
            var1.image(
               var14.method_71639(),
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
         } else {
            try {
               u.palette(var9, this.look.palette);
               this.centre.set(0.0F, 0.6875F, 0.0F);
               this.eye.set(0.0F, this.centre.y + 4.3F * (float)Math.sin(ELEVATION), 4.3F * (float)Math.cos(ELEVATION));
               this.body.set(this.eye, 1.25F, 1.0F);
               this.projection.setPerspective(FOV, var5 / var6, 0.5F, 20.0F);
               l.d var15 = this.look;
               var15.style = STYLES[var2];
               var15.size = 0.95F;
               var15.speed = var9.speed.floatValue();
               var15.phase = this.phase + var2 * 1.7;
               var15.presence = 1.0F;
               var15.pulse = 0.3F * var7;
               var15.bold = 1.2F;
               var15.haze = 0.0F;
               this.frame.side = 0.0F;
               a.w var16 = BATCHES[var2];
               if (var16 == null) {
                  var16 = new a.w("atelier " + var2);
                  BATCHES[var2] = var16;
               }

               var16.reset();
               this.geometry.draw(this.body, var15, var16);
               class_6367 var17 = TARGETS[var2];
               if (var17 == null) {
                  var17 = new class_6367("uwu client atelier aura " + var2, var12, var13, true);
                  TARGETS[var2] = var17;
               } else if (var17.field_1482 != var12 || var17.field_1481 != var13) {
                  var17.method_1234(var12, var13);
               }

               this.view.setLookAt(0.0F, 0.0F, 0.0F, this.centre.x - this.eye.x, this.centre.y - this.eye.y, this.centre.z - this.eye.z, 0.0F, 1.0F, 0.0F);
               a.m var18 = this.frame;
               var18.viewProj.set(this.projection).mul(this.view);
               var18.viewProj.invert(var18.inverse);
               var18.time = (float)(this.phase % 3600.0);
               var18.glow = var9.glow.floatValue();
               var18.focal = this.projection.m11() * var13 * 0.5F;
               var18.widest = Math.max(4.0F, var13 * 0.04F);
               var18.furthest = Math.max(12.0F, var13 * 0.22F);
               var18.thinnest = 0.7F;
               var18.nearGone = 0.0F;
               var18.nearWhole = 0.01F;
               a.drawPreview(var16, var18, var17);
               var1.image(
                  var17.method_71639(),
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
            } catch (RuntimeException var19) {
               if (!var19.toString().equals(this.lastError)) {
                  qo.LOGGER.error("uwu client atelier aura could not render", var19);
               }

               this.lastError = var19.toString();
            }
         }
      }
   }

   private static final class k implements l.z {
      private float x;
      private float y;
      private float z;
      private float height;
      private float width;

      void set(Vector3f var1, float var2, float var3) {
         this.x = -var1.x;
         this.y = -var1.y;
         this.z = -var1.z;
         this.height = var2;
         this.width = var3;
      }

      @Override
      public void feet(float var1, float[] var2) {
         var2[0] = this.x;
         var2[1] = this.y;
         var2[2] = this.z;
      }

      @Override
      public float height() {
         return this.height;
      }

      @Override
      public float width() {
         return this.width;
      }
   }
}
