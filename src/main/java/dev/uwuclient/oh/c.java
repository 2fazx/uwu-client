package dev.uwuclient.oh;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.t.m;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1041;
import net.minecraft.class_1059;
import net.minecraft.class_10725;
import net.minecraft.class_1109;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_410;
import net.minecraft.class_4189;
import net.minecraft.class_419;
import net.minecraft.class_426;
import net.minecraft.class_429;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_446;
import net.minecraft.class_500;
import net.minecraft.class_525;
import net.minecraft.class_526;
import net.minecraft.class_5375;
import net.minecraft.class_641;
import net.minecraft.class_642;
import net.minecraft.class_6599;
import net.minecraft.class_642.class_8678;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

public final class c {
   private static final c INSTANCE = new c();
   private static final long TERRAIN_SEED = 20261003L;
   private static final float FOV = 64.0F;
   private final k renderer = new k();
   private final r sky = new r();
   private final s particles = new s();
   private final f clouds = new f();
   private final k.a frame = new k.a();
   private final c.u lyricsStage = new c.u();
   private i particleMesh;
   private v world;
   private dev.uwuclient.oh.u forest;
   private dev.uwuclient.oh.u oldForest;
   private e sprites;
   private CompletableFuture<c.j> terrainBuild;
   private CompletableFuture<c.t> forestBuild;
   private long terrainSeed = 20261003L;
   private String style = "Mixed";
   private boolean failed;
   private String lastError = "";
   private boolean winter;
   private boolean snowman;
   private double clock;
   private double growStart = -1000000.0;
   private double shrinkStart = -1000000.0;
   private double introStart = -1.0;
   private boolean introDone;
   private boolean firstForest = true;
   private long drawnFrame = -1L;
   private int framesDrawn;
   private long drawnAt;
   private boolean frozen;
   private float orbit;
   private float baseYaw;
   private final dev.uwuclient.ex.z orbitSpeed = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z lookX = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z lookY = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z blur = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z dim = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z vignette = dev.uwuclient.ex.z.smooth(0.22F);
   private final List<dev.uwuclient.oh.u.c> bySprout = new ArrayList<>();
   private final List<dev.uwuclient.oh.u.c> byBloom = new ArrayList<>();
   private int sprouted;
   private int bloomed;
   private double lastSound = -1.0;

   private c() {
   }

   public static c get() {
      return INSTANCE;
   }

   public boolean drawBackground(class_437 var1) {
      class_310 var2 = class_310.method_1551();
      if (!this.failed && y.HOME.worldEnabled() && var2.field_1687 == null) {
         dev.uwuclient.er.t var3 = dev.uwuclient.er.t.get();
         if (this.drawnFrame == var3.frame()) {
            return true;
         } else {
            try {
               float var4 = this.frozen ? 0.0F : Math.min(var3.delta(), 0.05F);
               this.drawnFrame = var3.frame();
               this.drawnAt = System.nanoTime();
               this.clock += var4;
               this.prepare();
               if (this.introStart < 0.0 && !this.introDone && !p.holdsIntro()) {
                  this.beginIntro();
               }

               this.update(var1, var4, var2);
               this.renderer.render(this.frame);
               this.framesDrawn++;
               dev.uwuclient.e.h.draw(var1, this.lyricsStage);
               return true;
            } catch (Throwable var6) {
               String var5 = var6.toString();
               if (!var5.equals(this.lastError)) {
                  this.lastError = var5;
                  qo.LOGGER.error("uwu client main menu world failed to draw; Minecraft's panorama takes over", var6);
               }

               this.failed = true;
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean readyForIntro() {
      if (this.failed) {
         return true;
      } else if (this.world != null && this.forest != null && this.sprites != null && this.terrainBuild == null && this.forestBuild == null) {
         try {
            if (this.sprites.blockAtlas != e.key(class_310.method_1551().method_72703().method_73025(class_10725.field_56382))) {
               return false;
            }
         } catch (RuntimeException var2) {
            return false;
         }

         return this.renderer.terrain.quads > 0 && this.framesDrawn > 2 && dev.uwuclient.er.t.get().frame() - this.drawnFrame <= 2L;
      } else {
         return false;
      }
   }

   public boolean drawnThisFrame() {
      return this.drawnFrame == dev.uwuclient.er.t.get().frame();
   }

   public boolean drawnLately() {
      return dev.uwuclient.er.t.get().frame() - this.drawnFrame <= 3L;
   }

   public void tick() {
      if (this.drawnAt != 0L && System.nanoTime() - this.drawnAt > 8000000000L) {
         this.renderer.releaseTarget();
         this.drawnAt = 0L;
      }
   }

   private void update(class_437 var1, float var2, class_310 var3) {
      z var4 = y.HOME;
      r.m var5 = this.sky.update(var4.time.get(), this.clock, 2.2);
      k.a var6 = this.frame;
      var6.sky = var5;
      var6.sprites = this.sprites;
      var6.time = (float)(this.clock % 3600.0);
      boolean var7 = dev.uwuclient.ex.t.reduced();
      var6.sway = var7 ? 0.25F : 1.0F;
      boolean var8 = var1 instanceof class_442 || var1.getClass().getName().startsWith("dev.uwuclient.");
      float var9 = dev.uwuclient.ex.t.MENU.dt(var2 == 0.0F ? dev.uwuclient.er.t.get().delta() : var2);
      var6.blur = this.blur.target(var8 ? 0.0F : 1.0F).update(var9);
      var6.dim = this.dim.target(var8 ? 0.0F : 0.5F).update(var9);
      var6.vignette = this.vignette.target(var8 ? 0.2F : 0.36F).update(var9);
      var6.saturation = 1.0F - 0.12F * var6.dim;
      this.camera(var2, var3, var6);
      this.growth(var6);
      this.clouds(var6);
      dev.uwuclient.oh.u var10 = this.forest;
      float var11 = var10 == null ? 0.0F : (float)Math.min(1.0, (this.clock - this.growStart) / Math.max(0.1, var10.lastBirth + 0.3));
      if (this.world != null && this.sprites != null) {
         boolean var12 = var10 != null && var10.winter;
         boolean var13 = var12 && y.WINTER_MENU.snowfall.enabled();
         this.particles
            .update(var2, this.world, var10, var11, var5.night, var7 ? 0.4F : 1.0F, var13, var6.camX, var6.camY, var6.camZ, var6.forwardX, var6.forwardZ);
         if (this.particleMesh == null) {
            this.particleMesh = new i(800);
         }

         this.particleMesh.reset();
         this.particles.write(this.particleMesh, this.sprites, var6.time);
         if (var12 && y.WINTER_MENU.lights.enabled()) {
            this.particles.lights(this.particleMesh, this.sprites, var10, (float)Math.min(1000000.0, this.clock - this.growStart), var6.time, var5.night, var7);
         }

         this.renderer.particles.upload(this.particleMesh.data(), this.particleMesh.quads(), null);
      }
   }

   private void camera(float var1, class_310 var2, k.a var3) {
      z var4 = y.HOME;
      v var5 = this.world;
      boolean var6 = dev.uwuclient.ex.t.reduced();
      float var7 = var4.camera.is("Orbit") && !var6 ? (float)(1.7 * (Double)var2.field_1690.method_45581().method_41753()) : 0.0F;
      this.orbit = this.orbit + var1 * this.orbitSpeed.target(var7).update(var1);
      float var8 = this.baseYaw + this.orbit;
      float var9 = 9.0F;
      float var10 = var5 != null ? var5.eyeX : 0.5F;
      float var11 = var5 != null ? var5.eyeY : 70.0F;
      float var12 = var5 != null ? var5.eyeZ : 0.5F;
      if (var4.camera.is("Drift") && !var6) {
         var8 += (float)Math.sin(this.clock * 0.045) * 24.0F;
         var9 += (float)Math.sin(this.clock * 0.07) * 1.6F;
         var11 += (float)Math.sin(this.clock * 0.33) * 0.18F;
      }

      class_1041 var13 = var2.method_22683();
      float var14 = (float)(var2.field_1729.method_1603() / Math.max(1, var13.method_4480())) - 0.5F;
      float var15 = (float)(var2.field_1729.method_1604() / Math.max(1, var13.method_4507())) - 0.5F;
      float var16 = dev.uwuclient.ex.t.HOVER.dt(var1) * 0.35F;
      var8 += this.lookX.target(var6 ? 0.0F : var14).update(var16) * 3.2F;
      var9 += this.lookY.target(var6 ? 0.0F : var15).update(var16) * 2.0F;
      boolean var17 = this.introStart < 0.0 && !this.introDone && p.holdsIntro();
      if (this.introStart >= 0.0 || var17) {
         float var18 = var17 ? 0.0F : (float)Math.min(1.0, (this.clock - this.introStart) / 2.7);
         float var19 = 1.0F - (float)Math.pow(1.0F - var18, 3.0);
         var19 = var19 * var19 * (3.0F - 2.0F * var19);
         var9 = r.lerp(-20.0F, var9, var19);
         var11 += (1.0F - var19) * 2.5F;
         var8 -= (1.0F - var19) * 16.0F;
         if (var18 >= 1.0F) {
            this.introStart = -1.0;
            this.introDone = true;
         }
      }

      class_276 var24 = var2.method_1522();
      float var26 = (float)Math.max(1, var24.field_1482) / Math.max(1, var24.field_1481);
      Matrix4f var20 = new Matrix4f().rotateX((float)Math.toRadians(var9)).rotateY((float)Math.toRadians(var8)).translate(-var10, -var11, -var12);
      Matrix4f var21 = new Matrix4f().perspective((float)Math.toRadians(64.0), var26, 0.05F, 420.0F);
      var3.viewProj.set(var21).mul(var20);
      var3.viewProj.invert(var3.inverse);
      var3.projection.set(var21);
      var3.forwardX = -var20.m02();
      var3.forwardY = -var20.m12();
      var3.forwardZ = -var20.m22();
      var3.camX = var10;
      var3.camY = var11;
      var3.camZ = var12;
      var3.rightX = var20.m00();
      var3.rightY = var20.m10();
      var3.rightZ = var20.m20();
      var3.upX = var20.m01();
      var3.upY = var20.m11();
      var3.upZ = var20.m21();
   }

   private void growth(k.a var1) {
      dev.uwuclient.oh.u var2 = this.forest;
      var1.growAge = (float)Math.min(1000000.0, this.clock - this.growStart);
      dev.uwuclient.oh.u var3 = this.oldForest;
      if (var3 != null) {
         var1.shrinkAge = (float)(this.clock - this.shrinkStart);
         var1.shrinkSpan = var3.lastBirth;
         if (var1.shrinkAge > var3.lastBirth * 0.3F + 0.4F) {
            this.oldForest = null;
            this.renderer.oldForest.clear();
         }
      } else {
         var1.shrinkAge = 1000000.0F;
      }

      if (var2 != null) {
         double var4 = this.clock - this.growStart;

         while (this.sprouted < this.bySprout.size() && this.bySprout.get(this.sprouted).delay <= var4) {
            dev.uwuclient.oh.u.c var6 = this.bySprout.get(this.sprouted++);
            if (var4 - var6.delay < 0.5) {
               this.particles.boneMeal(var6.x + 0.5F, var6.y + 0.15F, var6.z + 0.5F, 9, 0.9F);
               this.sound(class_3417.field_33433, var6.x + 0.5F, var6.y, var6.z + 0.5F, 0.32F, 0.9F + (var6.x * 7 + var6.z * 13 & 7) * 0.04F);
            }
         }

         while (this.bloomed < this.byBloom.size() && this.byBloom.get(this.bloomed).done <= var4) {
            dev.uwuclient.oh.u.c var8 = this.byBloom.get(this.bloomed++);
            if (var4 - var8.done < 0.5 && var8.crownRadius > 0.0F) {
               this.particles.boneMeal(var8.crownX, var8.crownY - 0.5F, var8.crownZ, 6, var8.crownRadius * 1.6F);
               class_3414 var7 = var8.cherry() ? class_3417.field_42559 : class_3417.field_28558;
               this.sound(var7, var8.crownX, var8.crownY, var8.crownZ, 0.22F, 0.95F + (var8.x * 5 + var8.z * 3 & 7) * 0.03F);
            }
         }
      }
   }

   private void sound(class_3414 var1, float var2, float var3, float var4, float var5, float var6) {
      m var7 = y.SOUND;
      if (var7.enabled.enabled() && !(this.clock - this.lastSound < 0.05)) {
         k.a var8 = this.frame;
         float var9 = var2 - var8.camX;
         float var10 = var3 - var8.camY;
         float var11 = var4 - var8.camZ;
         float var12 = (float)Math.sqrt(var9 * var9 + var10 * var10 + var11 * var11);
         float var13 = var5 * (1.0F - v.smooth(6.0F, 42.0F, var12)) * (float)(var7.volume.get() / 0.6);
         if (!(var13 < 0.03F)) {
            this.lastSound = this.clock;
            class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var1, var6, Math.min(1.0F, var13)));
         }
      }
   }

   public void beginIntro() {
      if (!this.introDone) {
         this.introStart = this.clock;
         if (y.HOME.growOnStart.enabled() && !dev.uwuclient.ex.t.reduced()) {
            this.growStart = this.clock + 0.9;
            this.sprouted = this.bloomed = 0;
         }
      }
   }

   public void regrow() {
      if (this.world != null && this.sprites != null && this.forestBuild == null) {
         long var1 = class_156.method_648() ^ -7046029254386353131L * System.identityHashCode(this);
         y.HOME.forest.set(Long.toHexString(var1));
         this.buildForest(var1, y.HOME.trees.get(), true);
      }
   }

   public boolean plant(double var1, double var3) {
      v var5 = this.world;
      dev.uwuclient.oh.u var6 = this.forest;
      class_310 var7 = class_310.method_1551();
      if (var5 != null
         && var6 != null
         && this.sprites != null
         && this.forestBuild == null
         && var7.field_1755 != null
         && dev.uwuclient.er.t.get().frame() - this.drawnFrame <= 2L) {
         float var8 = (float)(var1 / Math.max(1, var7.field_1755.field_22789)) * 2.0F - 1.0F;
         float var9 = 1.0F - (float)(var3 / Math.max(1, var7.field_1755.field_22790)) * 2.0F;
         Vector4f var10 = new Vector4f(var8, var9, -1.0F, 1.0F).mul(this.frame.inverse);
         Vector4f var11 = new Vector4f(var8, var9, 1.0F, 1.0F).mul(this.frame.inverse);
         var10.div(var10.w);
         var11.div(var11.w);
         float var12 = var11.x - var10.x;
         float var13 = var11.y - var10.y;
         float var14 = var11.z - var10.z;
         float var15 = (float)Math.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
         var12 /= var15;
         var13 /= var15;
         var14 /= var15;

         for (float var16 = 1.0F; var16 < 70.0F; var16 += 0.15F) {
            float var17 = this.frame.camX + var12 * var16;
            float var18 = this.frame.camY + var13 * var16;
            float var19 = this.frame.camZ + var14 * var16;
            int var20 = (int)Math.floor(var17);
            int var21 = (int)Math.floor(var19);
            if (!v.inside(var20, var21)) {
               return false;
            }

            if (var18 <= var5.heightAt(var20, var21) + 1) {
               if (var20 * var20 + var21 * var21 >= 64 && !var5.water(var20, var21)) {
                  dev.uwuclient.oh.u.c var22 = var6.plant(var5, var20, var21, (float)(this.clock - this.growStart) + 0.05F);
                  if (var22 == null) {
                     return false;
                  }

                  this.particles.boneMeal(var20 + 0.5F, var22.y + 0.2F, var21 + 0.5F, 12, 1.1F);
                  this.buildForest(var6.seed, var6.style, false);
                  return true;
               }

               return false;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean growing() {
      dev.uwuclient.oh.u var1 = this.forest;
      return this.forestBuild != null || var1 != null && this.clock - this.growStart < var1.lastBirth + 0.3 && this.clock >= this.growStart - 1.0;
   }

   public float growProgress() {
      dev.uwuclient.oh.u var1 = this.forest;
      return this.forestBuild == null && var1 != null ? (float)Math.max(0.0, Math.min(1.0, (this.clock - this.growStart) / (var1.lastBirth + 0.3))) : 0.0F;
   }

   private void prepare() {
      class_310 var1 = class_310.method_1551();

      class_1059 var2;
      try {
         var2 = var1.method_72703().method_73025(class_10725.field_56382);
      } catch (RuntimeException var7) {
         return;
      }

      Object var3 = e.key(var2);
      boolean var4 = y.WINTER_MENU.winter();
      boolean var5 = var4 && y.WINTER_MENU.snowman.enabled();
      if (var4 != this.winter || var5 != this.snowman) {
         boolean var6 = var4 != this.winter;
         this.winter = var4;
         this.snowman = var5;
         if (this.sprites != null && this.terrainBuild == null) {
            this.buildTerrain();
         }

         if (var6 && this.forest != null && this.forestBuild == null) {
            this.buildForest(this.forest.seed, this.forest.style, true);
         }
      }

      if (this.sprites == null || this.sprites.blockAtlas != var3) {
         e var8 = e.read();
         if (var8 != null) {
            this.sprites = var8;
            this.clouds.load();
            if (this.terrainBuild == null) {
               this.buildTerrain();
            }

            if (this.forest != null && this.forestBuild == null) {
               this.buildForest(this.forest.seed, this.forest.style, false);
            }
         }
      }

      this.collect();
      String var9 = y.HOME.trees.get();
      if (this.forest != null && this.forestBuild == null && !var9.equals(this.style)) {
         this.regrow();
      }
   }

   private void buildTerrain() {
      e var1 = this.sprites;
      long var2 = this.terrainSeed;
      v var4 = this.world;
      boolean var5 = this.winter;
      boolean var6 = this.snowman;
      this.terrainBuild = CompletableFuture.supplyAsync(() -> {
         v var6x = var4 != null && var4.seed == var2 ? var4 : new v(var2);
         i[] var7 = b.terrain(var6x, var1, var5, var6);
         return new c.j(var6x, var7[0], var7[1], var1, var5, var6);
      }, class_156.method_18349());
   }

   private void buildForest(long var1, String var3, boolean var4) {
      v var5 = this.world;
      e var6 = this.sprites;
      dev.uwuclient.oh.u var7 = var4 ? null : this.forest;
      boolean var8 = this.winter;
      this.style = var3;
      this.forestBuild = CompletableFuture.supplyAsync(() -> {
         dev.uwuclient.oh.u var8x = var7 != null && var7.seed == var1 && var7.winter == var8 ? var7 : new dev.uwuclient.oh.u(var5, var1, var3, var8);
         return new c.t(var8x, b.forest(var5, var8x, var6), var6, var4);
      }, class_156.method_18349());
   }

   private void collect() {
      CompletableFuture<c.j> var1 = this.terrainBuild;
      if (var1 != null && var1.isDone()) {
         this.terrainBuild = null;
         c.j var2 = this.join(var1);
         if (var2 != null) {
            if (var2.sprites == this.sprites && var2.winter == this.winter && var2.snowman == this.snowman) {
               this.renderer.terrain.upload(var2.solid.data(), var2.solid.quads(), var2.sprites.blockAtlas);
               this.renderer.water.upload(var2.water.data(), var2.water.quads(), var2.sprites.blockAtlas);
               boolean var3 = this.world == null;
               this.world = var2.world;
               if (var3) {
                  this.baseYaw = var2.world.viewYaw();
               }
            } else {
               this.buildTerrain();
            }

            var2.solid.free();
            var2.water.free();
         }
      }

      if (this.world != null && this.forest == null && this.forestBuild == null && this.sprites != null) {
         this.buildForest(this.forestSeed(), y.HOME.trees.get(), false);
      }

      CompletableFuture<c.t> var8 = this.forestBuild;
      if (var8 != null && var8.isDone()) {
         this.forestBuild = null;
         c.t var9 = this.join(var8);
         if (var9 == null) {
            return;
         }

         if (var9.sprites != this.sprites || var9.forest.winter != this.winter) {
            var9.mesh.free();
            this.buildForest(var9.forest.seed, var9.forest.style, var9.regrow || var9.forest.winter != this.winter && this.forest != null);
            return;
         }

         Object var4 = var9.sprites.blockAtlas;
         if (var9.regrow && this.forest != null) {
            k.b var5 = this.renderer.forest;
            this.renderer.forest = this.renderer.oldForest;
            this.renderer.oldForest = var5;
            this.oldForest = this.forest;
            this.shrinkStart = this.clock;

            for (dev.uwuclient.oh.u.c var7 : this.oldForest.trees) {
               this.particles.scatter(var7, var7.cherry() ? 3 : 2, 7842607);
            }

            this.growStart = this.clock + 0.45;
            this.sprouted = this.bloomed = 0;
         } else if (this.firstForest) {
            this.firstForest = false;
            if (this.growStart > -100000.0) {
               this.growStart = Math.max(this.growStart, this.clock + 0.15);
            } else {
               this.growStart = this.clock - 100000.0;
            }
         }

         this.renderer.forest.upload(var9.mesh.data(), var9.mesh.quads(), var4);
         var9.mesh.free();
         this.forest = var9.forest;
         this.order(var9.forest);
      }
   }

   private void order(dev.uwuclient.oh.u var1) {
      this.bySprout.clear();
      this.bySprout.addAll(var1.trees);
      this.bySprout.sort(Comparator.comparingDouble(var0 -> var0.delay));
      this.byBloom.clear();
      this.byBloom.addAll(var1.trees);
      this.byBloom.sort(Comparator.comparingDouble(var0 -> var0.done));
      double var2 = this.clock - this.growStart;
      this.sprouted = 0;

      while (this.sprouted < this.bySprout.size() && this.bySprout.get(this.sprouted).delay < var2 - 0.5) {
         this.sprouted++;
      }

      this.bloomed = 0;

      while (this.bloomed < this.byBloom.size() && this.byBloom.get(this.bloomed).done < var2 - 0.5) {
         this.bloomed++;
      }
   }

   private <T> T join(CompletableFuture<T> var1) {
      try {
         return (T)var1.join();
      } catch (RuntimeException var3) {
         qo.LOGGER.error("uwu client main menu world could not be built", var3);
         this.failed = true;
         return null;
      }
   }

   private long forestSeed() {
      String var1 = y.HOME.forest.get();
      if (!var1.isEmpty()) {
         try {
            return Long.parseUnsignedLong(var1, 16);
         } catch (NumberFormatException var4) {
         }
      }

      long var2 = class_156.method_648() * -7046029254386353131L;
      y.HOME.forest.set(Long.toHexString(var2));
      return var2;
   }

   private void clouds(k.a var1) {
      float var2 = (float)(this.clock * 0.6F);
      var1.cloudOffset = var2;
      if (this.clouds.needsBuild(var2)) {
         i var3 = this.clouds.build(var2, var1.camY + 72.0F);
         if (var3 != null) {
            this.renderer.clouds.upload(var3.data(), var3.quads(), null);
            var3.free();
         }
      }
   }

   public void dev(String var1) {
      String[] var2 = var1.split(";");
      String var3 = var2[0];
      switch (var3) {
         case "grow":
            this.regrow();
            break;
         case "freeze":
            this.frozen = var2.length < 2 || Boolean.parseBoolean(var2[1]);
            break;
         case "age":
            this.growStart = this.clock - Double.parseDouble(var2[1]);
            break;
         case "orbit":
            this.orbit = Float.parseFloat(var2[1]);
            break;
         case "intro":
            this.introDone = false;
            this.beginIntro();
            break;
         case "terrain":
            this.terrainSeed = Long.parseLong(var2[1]);
            this.world = null;
            this.forest = null;
            this.buildTerrain();
            break;
         case "open":
            class_310 var19 = class_310.method_1551();
            class_442 var23 = new class_442();
            String var25 = var2[1];

            var19.method_1507((class_437)(switch (var25) {
               case "multiplayer" -> new class_500(var23);
               case "singleplayer" -> new class_526(var23);
               case "create" -> {
                  class_525.method_31130(var19, () -> var19.method_1507(var23));
                  yield var19.field_1755;
               }
               case "options" -> new class_429(var23, var19.field_1690);
               default -> var23;
            }));
            break;
         case "servers":
            class_641 var18 = new class_641(class_310.method_1551());
            var18.method_2981();
            String[][] var22 = new String[][]{{"Hypixel", "mc.hypixel.net"}, {"CubeCraft", "play.cubecraft.net"}, {"2b2t", "2b2t.org"}};

            for (String[] var30 : var22) {
               if (var18.method_44295(var30[1]) == null) {
                  var18.method_2988(new class_642(var30[0], var30[1], class_8678.field_45611), false);
               }
            }

            var18.method_2987();
            break;
         case "popover":
            h.devPopover();
            break;
         case "guiscale":
            class_310 var17 = class_310.method_1551();
            var17.field_1690.method_42474().method_41748(Integer.parseInt(var2[1]));
            var17.method_15993();
            break;
         case "cursor":
            class_310 var16 = class_310.method_1551();
            double var21 = var16.method_22683().method_4495();
            double var27 = Double.parseDouble(var2[1]) * var21;
            double var10 = Double.parseDouble(var2[2]) * var21;
            GLFW.glfwSetCursorPos(var16.method_22683().method_4490(), var27, var10);

            try {
               Field var12 = class_312.class.getDeclaredField("xpos");
               Field var13 = class_312.class.getDeclaredField("ypos");
               var12.setAccessible(true);
               var13.setAccessible(true);
               var12.setDouble(var16.field_1729, var27);
               var13.setDouble(var16.field_1729, var10);
            } catch (ReflectiveOperationException var14) {
               qo.LOGGER.warn("Could not place the pointer", var14);
            }
            break;
         case "click":
            class_310 var15 = class_310.method_1551();
            if (var15.field_1755 != null) {
               double var20 = Double.parseDouble(var2[1]);
               double var26 = Double.parseDouble(var2[2]);
               var15.field_1755.method_25402(new class_11909(var20, var26, new class_11910(0, 0)), false);
               var15.field_1755.method_25406(new class_11909(var20, var26, new class_11910(0, 0)));
            }
            break;
         case "screen":
            class_310 var5 = class_310.method_1551();
            class_437 var6 = var5.field_1755;
            String var7 = var2[1];
            switch (var7) {
               case "language":
                  var5.method_1507(new class_426(var6, var5.field_1690, var5.method_1526()));
                  return;
               case "video":
                  var5.method_1507(new class_446(var6, var5, var5.field_1690));
                  return;
               case "controls":
                  var5.method_1507(new class_6599(var6, var5.field_1690));
                  return;
               case "accessibility":
                  var5.method_1507(new class_4189(var6, var5.field_1690));
                  return;
               case "packs":
                  var5.method_1507(
                     new class_5375(var5.method_1520(), var2x -> var5.method_1507(var6), var5.method_1479(), class_2561.method_43470("Resource Packs"))
                  );
                  return;
               case "disconnected":
                  var5.method_1507(
                     new class_419(var6, class_2561.method_43470("Connection Lost"), class_2561.method_43470("The server closed the connection."))
                  );
                  return;
               case "confirm":
                  var5.method_1507(
                     new class_410(
                        var2x -> var5.method_1507(var6),
                        class_2561.method_43470("Delete this world?"),
                        class_2561.method_43470("It will be lost forever (a long time!)")
                     )
                  );
                  return;
               default:
                  qo.LOGGER.warn("Unknown screen {}", var2[1]);
                  return;
            }
         case "log":
            qo.LOGGER
               .info(
                  "Home world: {} fps, trees {}, terrain quads {}, forest quads {}, water quads {}, clouds {}, particles {}, clock {}",
                  new Object[]{
                     class_310.method_1551().method_47599(),
                     this.forest == null ? 0 : this.forest.trees.size(),
                     this.renderer.terrain.quads,
                     this.renderer.forest.quads,
                     this.renderer.water.quads,
                     this.renderer.clouds.quads,
                     this.particles.count(),
                     this.clock
                  }
               );
            break;
         default:
            qo.LOGGER.warn("Unknown home dev step {}", var1);
      }
   }

   private record j(v world, i solid, i water, e sprites, boolean winter, boolean snowman) {
   }

   private record t(dev.uwuclient.oh.u forest, i mesh, e sprites, boolean regrow) {
   }

   private final class u implements dev.uwuclient.e.h.t {
      private final Vector3f eye = new Vector3f();
      private final Vector3f right = new Vector3f();
      private final Vector3f up = new Vector3f();
      private final Vector3f forward = new Vector3f();

      @Override
      public Matrix4fc viewProj() {
         return c.this.frame.viewProj;
      }

      @Override
      public Matrix4fc projection() {
         return c.this.frame.projection;
      }

      @Override
      public Vector3fc eye() {
         k.a var1 = c.this.frame;
         return this.eye.set(var1.camX, var1.camY, var1.camZ);
      }

      @Override
      public Vector3fc right() {
         k.a var1 = c.this.frame;
         return this.right.set(var1.rightX, var1.rightY, var1.rightZ);
      }

      @Override
      public Vector3fc up() {
         k.a var1 = c.this.frame;
         return this.up.set(var1.upX, var1.upY, var1.upZ);
      }

      @Override
      public Vector3fc forward() {
         k.a var1 = c.this.frame;
         return this.forward.set(var1.forwardX, var1.forwardY, var1.forwardZ);
      }

      @Override
      public GpuTextureView depth() {
         return c.this.renderer.depth();
      }

      @Override
      public float trace(float var1, float var2, float var3, float var4, int[] var5) {
         v var6 = c.this.world;
         dev.uwuclient.oh.u var7 = c.this.forest;
         if (var6 == null) {
            return Float.POSITIVE_INFINITY;
         } else {
            k.a var8 = c.this.frame;
            float var9 = var8.camX;
            float var10 = var8.camY;
            float var11 = var8.camZ;
            int var12 = (int)Math.floor(var9);
            int var13 = (int)Math.floor(var10);
            int var14 = (int)Math.floor(var11);
            int var15 = var1 > 0.0F ? 1 : -1;
            int var16 = var2 > 0.0F ? 1 : -1;
            int var17 = var3 > 0.0F ? 1 : -1;
            float var18 = var1 != 0.0F ? Math.abs(1.0F / var1) : Float.POSITIVE_INFINITY;
            float var19 = var2 != 0.0F ? Math.abs(1.0F / var2) : Float.POSITIVE_INFINITY;
            float var20 = var3 != 0.0F ? Math.abs(1.0F / var3) : Float.POSITIVE_INFINITY;
            float var21 = var1 != 0.0F ? (var1 > 0.0F ? var12 + 1 - var9 : var9 - var12) * var18 : Float.POSITIVE_INFINITY;
            float var22 = var2 != 0.0F ? (var2 > 0.0F ? var13 + 1 - var10 : var10 - var13) * var19 : Float.POSITIVE_INFINITY;
            float var23 = var3 != 0.0F ? (var3 > 0.0F ? var14 + 1 - var11 : var11 - var14) * var20 : Float.POSITIVE_INFINITY;
            float var24 = 63.875F;
            float var25 = 0.0F;

            for (int var26 = 0; var26 < 2048 && var25 <= var4; var26++) {
               int var27 = var6.heightAt(var12, var14);
               if (var13 <= var27) {
                  var5[0] = 0;
                  return var25;
               }

               if (var13 >= var27 + 2 && var13 <= var27 + var6.plantHeight(var12, var14)) {
                  var5[0] = 2;
                  return var25;
               }

               if (var13 <= 63 && var6.water(var12, var14)) {
                  var5[0] = 1;
                  return var13 >= 63 && !(var2 >= 0.0F) ? Math.max(var25, (var24 - var10) / var2) : var25;
               }

               if (var7 != null) {
                  dev.uwuclient.oh.u.h var28 = var7.blocks.get(dev.uwuclient.oh.u.pack(var12, var13, var14));
                  if (var28 != null && var28.type <= 3) {
                     var5[0] = 2;
                     return var25;
                  }
               }

               if (var21 < var22 && var21 < var23) {
                  var25 = var21;
                  var21 += var18;
                  var12 += var15;
               } else if (var22 < var23) {
                  var25 = var22;
                  var22 += var19;
                  var13 += var16;
               } else {
                  var25 = var23;
                  var23 += var20;
                  var14 += var17;
               }
            }

            return Float.POSITIVE_INFINITY;
         }
      }

      @Override
      public float ground(float var1, float var2) {
         v var3 = c.this.world;
         if (var3 == null) {
            return 65.0F;
         } else {
            int var4 = (int)Math.floor(var1);
            int var5 = (int)Math.floor(var2);
            return var3.water(var4, var5) ? 63.875F : var3.heightAt(var4, var5) + 1;
         }
      }

      @Override
      public float dark() {
         r.m var1 = c.this.frame.sky;
         return var1 != null ? var1.night : 0.0F;
      }

      @Override
      public boolean settled() {
         return c.this.introDone && c.this.world != null && c.this.forest != null;
      }
   }
}
