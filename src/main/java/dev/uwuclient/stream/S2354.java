package dev.uwuclient.stream;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.w;
import dev.uwuclient.mixin.StreamM1735;
import dev.uwuclient.mixin.StreamM1741;
import dev.uwuclient.mixin.StreamM1742;
import dev.uwuclient.mixin.StreamM1744;
import dev.uwuclient.mixin.StreamM1747;
import dev.uwuclient.mixin.StreamM1751;
import dev.uwuclient.mixin.StreamM1757;
import dev.uwuclient.mixin.StreamM1759;
import dev.uwuclient.o.d;
import dev.uwuclient.qe.c;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1041;
import net.minecraft.class_1113;
import net.minecraft.class_11398;
import net.minecraft.class_1140;
import net.minecraft.class_11400;
import net.minecraft.class_12202;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_313;
import net.minecraft.class_319;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_6367;
import net.minecraft.class_638;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.system.Platform;

public final class S2354 {
   private static final S2354 INSTANCE = new S2354();
   public static boolean comparing;
   private static final String CLIENT = "dev.uwuclient.";
   private static final long RETRY_NANOS = 1000000000L;
   private static final int MAX_FAILURES = 3;
   private static final String GAVE_UP = "Switched off: your picture could not be shown";
   private static final StackWalker WALKER = StackWalker.getInstance(Set.of(), 16);
   private static final double BUDGET = 0.25;
   private static final double MIN_RATE = 20.0;
   static boolean before = Boolean.getBoolean("uwuclient.stream.before");
   static boolean scopes = true;
   private S2357 window;
   private class_1041 borderless;
   private long monitor;
   private int decoration;
   private int resizable;
   private int restoreWidth;
   private int restoreHeight;
   private int restoreHz;
   private class_6367 clean;
   private boolean cleanReady;
   private long lastClean;
   private long retryAt;
   private boolean complained;
   private boolean worked;
   private int failures;
   private boolean windowBroken;
   private long windowRetryAt;
   private boolean wasMuting;
   private boolean announced;
   private final class_12202 cleanProbe = new class_12202();
   private class_1937 probeLevel;
   private float gameTicks;
   private float realTicks;
   private float cleanRainFog;
   private float cleanSpin;
   private float cleanScope;
   private boolean cleanKept;
   private float passRealTicks;
   private StreamM1741 rainFog;
   private boolean fogSearched;
   private long passes;
   private long shownFrames;
   private long timePass;
   private long timeFill;
   private long timedFrames;
   private long particlesChecked;
   private long particlesMarked;
   private long particlesVanilla;
   private long particleNanos;
   private long mutedSounds;
   private final Map<Class<?>, Object> parentFields = new IdentityHashMap<>();
   private boolean due;
   private boolean dueCompare;
   private boolean frameLevel;
   private long frameStart;
   private boolean framePassed;
   private double frameWith;
   private double frameWithout;
   private double passCost;
   private long frameNanos;
   private long frameCount;
   private long passCount;

   private S2354() {
   }

   public static S2354 get() {
      return INSTANCE;
   }

   private static S2356 module() {
      return y.STREAM_PRO;
   }

   public GpuTextureView cleanView() {
      return this.cleanReady && this.clean != null ? this.clean.method_71639() : null;
   }

   public boolean running() {
      return module().enabled() && this.window != null && this.cleanReady && this.clean != null;
   }

   private void syncDisplay(class_1041 var1, boolean var2) {
      if (this.borderless != null || var2) {
         long var3 = var1.method_4490();
         long var5 = GLFW.glfwGetWindowMonitor(var3);
         if (this.borderless != null) {
            if (var2 && var1.method_4498() && var5 == 0L) {
               return;
            }

            this.restoreDisplay();
         }

         if (var2 && var1.method_4498() && var5 != 0L) {
            class_313 var7 = var1.method_20831();
            GLFWVidMode var8 = GLFW.glfwGetVideoMode(var5);
            if (var7 != null && var7.method_1622() == var5 && var8 != null) {
               this.decoration = GLFW.glfwGetWindowAttrib(var3, 131077);
               this.resizable = GLFW.glfwGetWindowAttrib(var3, 131075);
               this.restoreWidth = var8.width();
               this.restoreHeight = var8.height();
               this.restoreHz = var8.refreshRate();
               this.monitor = var5;
               this.borderless = var1;
               GLFW.glfwSetWindowAttrib(var3, 131077, 0);
               GLFW.glfwSetWindowAttrib(var3, 131075, 0);
               class_319 var9 = var7.method_1617();
               GLFW.glfwSetWindowMonitor(var3, 0L, var7.method_1616(), var7.method_1618(), var9.method_1668(), var9.method_1669(), -1);
               if (GLFW.glfwGetWindowMonitor(var3) == 0L && GLFW.glfwGetWindowAttrib(var3, 131077) == 0) {
                  qo.LOGGER.info("Stream Pro: using borderless fullscreen ({}x{})", var9.method_1668(), var9.method_1669());
               } else {
                  throw new IllegalStateException("Borderless fullscreen unavailable. Use windowed mode");
               }
            } else {
               throw new IllegalStateException("Cannot determine fullscreen monitor");
            }
         }
      }
   }

   private void restoreDisplay() {
      class_1041 var1 = this.borderless;
      if (var1 != null) {
         this.borderless = null;
         long var2 = var1.method_4490();
         GLFW.glfwSetWindowAttrib(var2, 131075, this.resizable);
         GLFW.glfwSetWindowAttrib(var2, 131077, this.decoration);
         if (var1.method_4498() && GLFW.glfwGetWindowMonitor(var2) == 0L) {
            class_313 var4 = var1.method_20831();
            if (var4 != null && var4.method_1622() == this.monitor) {
               GLFW.glfwSetWindowMonitor(var2, this.monitor, var4.method_1616(), var4.method_1618(), this.restoreWidth, this.restoreHeight, this.restoreHz);
            }
         }

         qo.LOGGER.info("Stream Pro: restored Minecraft display mode");
      }
   }

   public void beforeFrame(class_310 var1, boolean var2) {
      long var3 = System.nanoTime();
      this.measure(var3);
      this.due = false;
      this.frameLevel = var2;
      boolean var5 = module().enabled();
      if (!var5 && !comparing) {
         this.stop();
      } else if (!var1.method_22683().method_65966()) {
         try {
            this.syncDisplay(var1.method_22683(), var5 && Platform.get() == Platform.WINDOWS);
         } catch (RuntimeException var10) {
            this.giveUp(var10);
            this.stop();
            return;
         }

         class_9779 var6 = var1.method_61966();
         this.gameTicks = this.gameTicks + var6.method_60636();
         this.realTicks = this.realTicks + var6.method_60638();
         if (var5) {
            boolean var7 = module().mute.enabled();
            if (var7 && !this.wasMuting) {
               silence(var1);
            }

            this.wasMuting = var7;
            if (this.windowBroken && this.window != null) {
               this.window.close();
               this.window = null;
               this.windowBroken = false;
               this.windowRetryAt = var3 + 1000000000L;
            }

            if (this.window == null && var3 >= this.windowRetryAt) {
               try {
                  this.window = S2357.open(var1.method_22683());
                  this.announce();
               } catch (RuntimeException var9) {
                  qo.LOGGER.warn("Stream Pro could not make its window: {}", var9.getMessage());
                  this.failures++;
                  if (!this.worked) {
                     module().setEnabled(false);
                     d.push("Stream Pro", var9.getMessage() == null ? "Could not start" : var9.getMessage(), "screen-share-off", false);
                     return;
                  }

                  if (this.failures >= 3) {
                     this.giveUp(var9);
                     return;
                  }

                  this.windowRetryAt = var3 + 1000000000L;
               }
            }

            if (this.window != null) {
               this.window.follow(var1.method_22683());
            }
         }

         if (var3 >= this.retryAt) {
            class_276 var11 = var1.method_1522();
            boolean var8 = this.clean == null || this.clean.field_1482 != var11.field_1482 || this.clean.field_1481 != var11.field_1481;
            if (this.cleanReady && !var8 && (!before || var5 && !this.isDue(var3))) {
               if (!before) {
                  this.due = true;
                  this.dueCompare = !var5;
               }
            } else {
               this.timedPass(var1, var2, var3, true);
            }
         }
      }
   }

   public void afterFrame(class_310 var1) {
      if (this.due) {
         this.due = false;
         long var2 = System.nanoTime();
         if (var2 >= this.retryAt && !var1.method_22683().method_65966() && (this.dueCompare || this.isDue(var2))) {
            this.timedPass(var1, this.frameLevel, var2, false);
         }
      }
   }

   private boolean isDue(long var1) {
      if (c.camera() != null) {
         return false;
      } else {
         double var3 = 1.0E9 / Math.max(1.0, module().rate.get());
         if (module().smooth.enabled()) {
            double var5 = Math.max(this.passCost, this.frameWith - this.frameWithout);
            if (var5 > 0.0) {
               var3 = Math.max(var3, Math.min(var5 / 0.25, 5.0E7));
            }
         }

         return var1 - this.lastClean >= var3 - 400000.0;
      }
   }

   private void measure(long var1) {
      if (this.frameStart != 0L) {
         long var3 = var1 - this.frameStart;
         if (var3 > 0L && var3 < 200000000L) {
            if (this.framePassed) {
               this.frameWith = ema(this.frameWith, var3, 0.15);
            } else {
               this.frameWithout = ema(this.frameWithout, var3, 0.05);
            }

            this.frameNanos += var3;
            this.frameCount++;
         }
      }

      this.frameStart = var1;
      this.framePassed = false;
   }

   private static double ema(double var0, double var2, double var4) {
      return var0 == 0.0 ? var2 : var0 + (var2 - var0) * var4;
   }

   private void timedPass(class_310 var1, boolean var2, long var3, boolean var5) {
      this.pass(var1, var2, var3, var5);
      long var6 = System.nanoTime() - var3;
      this.timePass += var6;
      this.passCost = ema(this.passCost, var6, 0.15);
      this.framePassed = true;
      this.passCount++;
   }

   private void pass(class_310 var1, boolean var2, long var3, boolean var5) {
      class_757 var6 = var1.field_1773;
      S2354.S2355 var7 = new S2354.S2355(var1.method_61966(), this.gameTicks, this.realTicks);
      this.passRealTicks = this.realTicks;
      this.gameTicks = 0.0F;
      this.realTicks = 0.0F;
      refreshWorld(var1);
      class_638 var8 = var1.field_1687;
      class_4184 var9 = var6.method_19418();
      StreamM1735 var10 = (StreamM1735)var9;
      class_12202 var11 = var10.uwuclient$streamProbe();
      if (var8 != null) {
         if (this.probeLevel != var8) {
            this.cleanProbe.method_75686();
            this.tickCleanProbe(var8, var9.method_71156());
         }

         var10.uwuclient$streamSetProbe(this.cleanProbe);
      }

      StreamM1741 var12 = this.rainFog();
      StreamM1751 var13 = (StreamM1751)var6.method_71649();
      StreamM1744 var14 = (StreamM1744)var1.field_1705;
      float var15 = var12 == null ? 0.0F : var12.uwuclient$streamRainFog();
      float var16 = var13.uwuclient$streamSpin();
      float var17 = var14.uwuclient$streamScope();
      if (!this.cleanKept) {
         this.cleanRainFog = var15;
         this.cleanSpin = var16;
         this.cleanScope = var17;
         this.cleanKept = true;
      }

      if (var12 != null) {
         var12.uwuclient$streamSetRainFog(this.cleanRainFog);
      }

      var13.uwuclient$streamSetSpin(this.cleanSpin);
      var14.uwuclient$streamSetScope(this.cleanScope);
      class_276 var18 = var1.method_1522();
      CommandEncoder var19 = RenderSystem.getDevice().createCommandEncoder();
      S2349.begin();

      try {
         var19.clearColorAndDepthTextures(var18.method_30277(), 0, var18.method_30278(), 1.0);
         var6.method_3192(var7, var2);
         if (this.clean == null) {
            this.clean = new class_6367("uwu client Stream Pro", var18.field_1482, var18.field_1481, false);
         } else if (this.clean.field_1482 != var18.field_1482 || this.clean.field_1481 != var18.field_1481) {
            this.clean.method_1234(var18.field_1482, var18.field_1481);
         }

         var19.copyTextureToTexture(var18.method_30277(), this.clean.method_30277(), 0, 0, 0, 0, 0, var18.field_1482, var18.field_1481);
         RenderSystem.getDynamicUniforms().method_71105();
         var1.field_1769.method_71118();
         this.cleanReady = true;
         this.lastClean = var3;
         this.complained = false;
         this.passes++;
      } catch (RuntimeException var29) {
         this.retryAt = var3 + 1000000000L;
         if (!this.complained) {
            this.complained = true;
            qo.LOGGER.error("Stream Pro: the clean picture could not be drawn; viewers keep the last one", var29);
         }
      } finally {
         S2349.end();
         if (var12 != null) {
            this.cleanRainFog = var12.uwuclient$streamRainFog();
            var12.uwuclient$streamSetRainFog(var15);
         }

         this.cleanSpin = var13.uwuclient$streamSpin();
         var13.uwuclient$streamSetSpin(var16);
         this.cleanScope = var14.uwuclient$streamScope();
         var14.uwuclient$streamSetScope(var17);
         var10.uwuclient$streamSetProbe(var11);
         refreshWorld(var1);
         if (var5) {
            try {
               var19.clearColorAndDepthTextures(var18.method_30277(), 0, var18.method_30278(), 1.0);
            } catch (RuntimeException var28) {
               qo.LOGGER.warn("Stream Pro: could not clear the picture after the clean one", var28);
            }
         }
      }
   }

   public void tickProbe(class_4184 var1, class_1937 var2, class_243 var3) {
      if ((module().enabled() || comparing) && var1 == class_310.method_1551().field_1773.method_19418()) {
         if (this.probeLevel != var2) {
            this.cleanProbe.method_75686();
         }

         this.tickCleanProbe(var2, var3);
      }
   }

   private void tickCleanProbe(class_1937 var1, class_243 var2) {
      invalidate(var1);
      S2349.begin();

      try {
         this.cleanProbe.method_75690(var1, var2);
      } finally {
         S2349.end();
         invalidate(var1);
      }

      this.probeLevel = var1;
   }

   private static void invalidate(class_1937 var0) {
      if (var0 instanceof class_638 var1) {
         var1.method_75728().method_76405();
      }
   }

   public float cleanRealTicks() {
      return this.passRealTicks;
   }

   private StreamM1741 rainFog() {
      if (!this.fogSearched) {
         this.fogSearched = true;

         try {
            for (class_11400 var2 : StreamM1742.uwuclient$streamEnvironments()) {
               if (var2 instanceof class_11398) {
                  this.rainFog = (StreamM1741)var2;
               }
            }
         } catch (RuntimeException var3) {
            qo.LOGGER.warn("Stream Pro: the game's rain fog was not found; both pictures share it", var3);
         }
      }

      return this.rainFog;
   }

   private static void refreshWorld(class_310 var0) {
      ((StreamM1747)var0.field_1773.method_22974()).uwuclient$streamRefresh(true);
      if (var0.field_1687 != null) {
         var0.field_1687.method_75728().method_76405();
      }
   }

   public void blit(class_276 var1, Operation<Void> var2) {
      S2357 var3 = this.window;
      class_6367 var4 = this.clean;
      GpuTextureView var5 = var4 == null ? null : var4.method_71639();
      GpuTextureView var6 = var1.method_71639();
      if (this.cleanReady && var5 != null && var6 != null && module().enabled() && (var3 != null || this.worked)) {
         CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
         if (var3 != null && !this.windowBroken) {
            try {
               long var8 = System.nanoTime();
               if (var3.blit(var7, var6)) {
                  this.timeFill = this.timeFill + (System.nanoTime() - var8);
                  this.shownFrames++;
                  this.worked = true;
                  this.failures = 0;
               }
            } catch (RuntimeException var10) {
               if (this.broken(var10)) {
                  var2.call(new Object[]{var1});
                  return;
               }
            }
         }

         var7.presentTexture(var5);
         this.timedFrames++;
      } else {
         var2.call(new Object[]{var1});
      }
   }

   private boolean broken(RuntimeException var1) {
      this.windowBroken = true;
      this.failures++;
      if (this.worked && this.failures < 3) {
         qo.LOGGER.warn("Stream Pro: the shielded window failed and is made again", var1);
         return false;
      } else {
         this.giveUp(var1);
         return true;
      }
   }

   private void giveUp(RuntimeException var1) {
      qo.LOGGER.warn("Stream Pro switched itself off: your picture could not be shown in its window ({})", var1.getMessage());
      module().setEnabled(false);
      d.push("Stream Pro", "Switched off: your picture could not be shown", "screen-share-off", false, 12.0F);
   }

   public void stop() {
      if (this.window != null) {
         this.window.close();
         this.window = null;
         qo.LOGGER.info("Stream Pro: stopped after {} clean pictures", this.passes);
      }

      this.restoreDisplay();
      if (this.clean != null) {
         this.clean.method_1238();
         this.clean = null;
      }

      this.cleanReady = false;
      if (this.probeLevel != null) {
         this.cleanProbe.method_75686();
         this.probeLevel = null;
      }

      this.worked = false;
      this.failures = 0;
      this.windowBroken = false;
      this.windowRetryAt = 0L;
      this.wasMuting = false;
      this.retryAt = 0L;
      this.gameTicks = 0.0F;
      this.realTicks = 0.0F;
      this.cleanKept = false;
   }

   private void announce() {
      if (!this.announced) {
         this.announced = true;
         qo.LOGGER
            .info(
               "Stream Pro: {} hooks of the client step aside for viewers, {} cannot, {} not found",
               new Object[]{S2350.guarded().size(), S2350.refused().size(), S2350.missed().size()}
            );
         if (!S2350.missed().isEmpty()) {
            qo.LOGGER.warn("Stream Pro: hooks not found where they were mixed in: {}", S2350.missed());
         }
      }
   }

   public boolean muting() {
      return module().enabled() && module().mute.enabled();
   }

   public boolean mutes(class_1113 var1) {
      if (this.muting() && clientSound(var1)) {
         this.mutedSounds++;
         return true;
      } else {
         return false;
      }
   }

   private static boolean clientSound(class_1113 var0) {
      return "uwuclient".equals(var0.method_4775().method_12836()) || var0.getClass().getName().startsWith("dev.uwuclient.");
   }

   private static void silence(class_310 var0) {
      try {
         class_1140 var1 = ((StreamM1759)var0.method_1483()).uwuclient$streamEngine();

         for (class_1113 var3 : new ArrayList<>(((StreamM1757)var1).uwuclient$streamPlaying().keySet())) {
            if (clientSound(var3)) {
               var0.method_1483().method_4870(var3);
            }
         }
      } catch (RuntimeException var4) {
         qo.LOGGER.warn("Stream Pro: the client's sounds that were playing could not be stopped", var4);
      }
   }

   public boolean clientParticle(Object var1) {
      if (!module().enabled() && !comparing) {
         return false;
      } else {
         this.particlesChecked++;
         if (var1.getClass().getName().startsWith("dev.uwuclient.")) {
            this.particlesMarked++;
            return true;
         } else if (scopes && S2349.vanilla()) {
            this.particlesVanilla++;
            return false;
         } else {
            long var2 = System.nanoTime();
            boolean var4 = WALKER.walk(var0 -> var0.skip(2L).limit(12L).anyMatch(var0x -> {
               String var1x = var0x.getClassName();
               return var1x.startsWith("dev.uwuclient.") && !var1x.startsWith("dev.uwuclient.stream.");
            }));
            this.particleNanos = this.particleNanos + (System.nanoTime() - var2);
            if (var4) {
               this.particlesMarked++;
            }

            return var4;
         }
      }
   }

   public void drawPreview() {
      class_6367 var1 = this.clean;
      if (module().preview.enabled() && this.running() && var1 != null && var1.method_71639() != null && var1.field_1481 > 0) {
         w var2 = t.get().canvas();
         float var3 = Math.min(300.0F, var2.width() * 0.24F);
         float var4 = var3 * var1.field_1481 / var1.field_1482;
         float var5 = var2.width() - var3 - 14.0F;
         float var6 = var2.height() - var4 - 14.0F;
         var2.shadow(var5, var6, var3, var4, 10.0F, 18.0F, 1711276032);
         var2.roundRect(var5, var6, var3, var4, 10.0F, -16777216);
         var2.screenPicture(
            var1.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), var5, var6, var3, var4, 0.0F, 1.0F, 1.0F, 0.0F, 10.0F
         );
         var2.roundRectOutline(var5, var6, var3, var4, 10.0F, 1.0F, 1090519039);
      }
   }

   public class_437 standIn(class_437 var1) {
      int var2 = 0;

      while (var1 != null && var1.getClass().getName().startsWith("dev.uwuclient.") && var2++ < 8) {
         var1 = this.parentOf(var1);
      }

      return var1;
   }

   private class_437 parentOf(class_437 var1) {
      Class var2 = var1.getClass();
      Object var3 = this.parentFields.get(var2);
      if (var3 == null) {
         var3 = Boolean.FALSE;

         for (Class var4 = var2; var4 != null && var4.getName().startsWith("dev.uwuclient.") && var3 == Boolean.FALSE; var4 = var4.getSuperclass()) {
            for (Field var8 : var4.getDeclaredFields()) {
               if (class_437.class.isAssignableFrom(var8.getType()) && !Modifier.isStatic(var8.getModifiers())) {
                  try {
                     var8.setAccessible(true);
                     var3 = var8;
                     break;
                  } catch (RuntimeException var11) {
                  }
               }
            }
         }

         this.parentFields.put(var2, var3);
      }

      if (var3 instanceof Field var12) {
         try {
            return (class_437)var12.get(var1);
         } catch (ReflectiveOperationException var10) {
            return null;
         }
      } else {
         return null;
      }
   }

   public long passes() {
      return this.passes;
   }

   public long shownFrames() {
      return this.shownFrames;
   }

   public class_276 cleanTarget() {
      return this.cleanReady ? this.clean : null;
   }

   public long windowHandle() {
      S2357 var1 = this.window;
      return var1 == null ? 0L : var1.hwnd();
   }

   public String timings() {
      double var1 = Math.max(1L, this.timedFrames) * 1000000.0;
      double var3 = Math.max(1L, this.frameNanos) / 1.0E9;
      String var5 = String.format(
         Locale.ROOT,
         "frame %.2f ms (%.0f fps), viewers %.1f fps, a clean picture %.2f ms (frames with one %.2f ms, without %.2f ms); per frame: clean %.2f ms, window %.3f ms [%s]; particles %d checked, %d of the client, %d from the game, %.3f ms walking; %d sounds muted",
         this.frameNanos / Math.max(1.0, (double)this.frameCount) / 1000000.0,
         this.frameCount / var3,
         this.passCount / var3,
         this.timePass / Math.max(1.0, (double)this.passCount) / 1000000.0,
         this.frameWith / 1000000.0,
         this.frameWithout / 1000000.0,
         this.timePass / var1,
         this.timeFill / var1,
         S2357.timings(),
         this.particlesChecked,
         this.particlesMarked,
         this.particlesVanilla,
         this.particleNanos / 1000000.0,
         this.mutedSounds
      );
      this.timePass = this.timeFill = this.timedFrames = 0L;
      this.frameNanos = this.frameCount = this.passCount = 0L;
      this.particlesChecked = this.particlesMarked = this.particlesVanilla = this.particleNanos = this.mutedSounds = 0L;
      return var5;
   }

   private record S2355(class_9779 base, float gameTicks, float realTicks) implements class_9779 {
      public float method_60636() {
         return this.gameTicks;
      }

      public float method_60637(boolean var1) {
         return this.base.method_60637(var1);
      }

      public float method_60638() {
         return this.realTicks;
      }
   }
}
