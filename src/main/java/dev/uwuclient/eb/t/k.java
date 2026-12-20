package dev.uwuclient.eb.t;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.or.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_310;
import net.minecraft.class_3414;

public final class k extends v {
   public final dev.uwuclient.eb.k.y soundStyle;
   public final dev.uwuclient.eb.k.v keyboard;
   public final dev.uwuclient.eb.k.v mouse;
   public final dev.uwuclient.eb.k.v scrollWheel;
   public final t keyboardVolume;
   public final t releaseVolume;
   public final t mouseVolume;
   public final t scrollVolume;
   public final t pitch;
   public final t variation;
   private final Map<Integer, k.c> heldKeys = new HashMap<>();
   private final Map<Integer, k.c> heldButtons = new HashMap<>();
   private final Map<Integer, Integer> lastKeySamples = new HashMap<>();
   private final Map<Integer, Integer> lastMouseSamples = new HashMap<>();
   private final List<k.p> previewReleases = new ArrayList<>();
   private final Map<Integer, Long> physicalKeys = new HashMap<>();
   private final Map<Integer, Long> lastPresses = new HashMap<>();
   private final long[] lastClicks = new long[3];
   private final boolean[] buttonsDown = new boolean[3];
   private long lastScroll;
   private int scrollDirection;
   private long auditionUntil;
   private double scrollRemainder;
   private long lastScrollNanos;

   public k() {
      super("creamy_keys", "Creamy Keys", "Your keyboard, with a sound of its own", "keyboard", b.CLIENT);
      this.soundStyle = this.mode(
         "style",
         "Sound style",
         "Click a key to select and listen",
         "Creamy",
         Arrays.stream(((f.m[])EnumValues.values(f.m.class))).map(var0 -> var0.label).toArray(String[]::new)
      );
      this.section("Keyboard");
      this.keyboard = this.bool("keyboard", "Keyboard sounds", "Hear each press and release", true);
      this.keyboardVolume = this.number("keyboard_volume", "Keyboard volume", null, 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.releaseVolume = this.number("release_volume", "Release volume", "Relative to the key press", 0.85, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.section("Mouse");
      this.mouse = this.bool("mouse", "Mouse clicks", "Distinct left, right and middle clicks", true);
      this.mouseVolume = this.number("mouse_volume", "Click volume", null, 0.65, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.scrollWheel = this.bool("scroll", "Scroll wheel", "A soft notch in either direction", true);
      this.scrollVolume = this.number("scroll_volume", "Scroll volume", null, 0.5, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.section("Tuning");
      this.pitch = this.number("pitch", "Pitch", "Deep to bright", 1.0, 0.88, 1.12, 0.01, t.j.PERCENT);
      this.variation = this.number("variation", "Natural variation", "Alternate recorded takes with subtle touch variation", 0.02, 0.0, 0.08, 0.01, t.j.PERCENT);
      this.keyboardVolume.visibleWhen(this.keyboard::enabled);
      this.releaseVolume.visibleWhen(this.keyboard::enabled);
      this.mouseVolume.visibleWhen(this.mouse::enabled);
      this.scrollVolume.visibleWhen(this.scrollWheel::enabled);
   }

   public f.m style() {
      return f.m.fromLabel(this.soundStyle.get());
   }

   public void onKeyboardInput(int var1, int var2, int var3) {
      int var4 = var1 == -1 ? -var2 - 2 : var1;
      long var5 = System.nanoTime();
      if (var3 == 0) {
         this.physicalKeys.remove(var4);
      } else if (var3 == 1 && this.physicalKeys.putIfAbsent(var4, var5) == null) {
         this.lastPresses.put(var4, var5);
      }

      if (!class_310.method_1551().method_1569()) {
         this.heldKeys.clear();
      } else if (var3 == 0) {
         k.c var11 = this.heldKeys.remove(var4);
         if (var11 != null) {
            this.play(var11.release(), var11.pitch(), var11.gain() * this.keyboardVolume.floatValue() * this.releaseVolume.floatValue(), 0);
         }
      } else if (!this.keysSound()) {
         this.heldKeys.clear();
      } else if (var3 == 1 && !this.heldKeys.containsKey(var4)) {
         f.m var7 = this.style();
         int var8 = this.keySample(var4);
         float var9 = this.tunedPitch(deterministicPitch(var4), true);
         float var10 = this.touchGain();
         this.heldKeys.put(var4, new k.c(var7.release(var8), var9, var10));
         this.play(var7.press(var8), var9, var10 * this.keyboardVolume.floatValue(), 0);
      }
   }

   public void onMouseInput(int var1, int var2) {
      if (var1 >= 0 && var1 < 3) {
         if (var2 == 1 && !this.buttonsDown[var1]) {
            this.lastClicks[var1] = System.nanoTime();
         }

         this.buttonsDown[var1] = var2 == 1 || var2 != 0 && this.buttonsDown[var1];
      }

      if (!this.enabled() || !this.mouse.enabled() || !class_310.method_1551().method_1569()) {
         this.heldButtons.clear();
      } else if (var2 == 0) {
         k.c var6 = this.heldButtons.remove(var1);
         if (var6 != null) {
            this.play(var6.release(), var6.pitch(), var6.gain() * this.mouseVolume.floatValue(), 0);
         }
      } else if (var2 == 1 && !this.heldButtons.containsKey(var1)) {
         int var3 = this.mouseSample(var1);
         float var4 = this.tunedPitch(1.0F, true);
         float var5 = this.touchGain();
         this.heldButtons.put(var1, new k.c(f.mouseRelease(var1, var3), var4, var5));
         this.play(f.mousePress(var1, var3), var4, var5 * this.mouseVolume.floatValue(), 0);
      }
   }

   public void onMouseScroll(double var1) {
      if (Double.isFinite(var1) && var1 != 0.0) {
         this.lastScroll = System.nanoTime();
         this.scrollDirection = var1 > 0.0 ? 1 : -1;
      }

      if (!this.enabled() || !this.scrollWheel.enabled() || !class_310.method_1551().method_1569()) {
         this.scrollRemainder = 0.0;
         this.lastScrollNanos = 0L;
      } else if (Double.isFinite(var1) && var1 != 0.0) {
         this.scrollRemainder += var1;
         if (!(Math.abs(this.scrollRemainder) < 1.0)) {
            boolean var3 = this.scrollRemainder > 0.0;
            this.scrollRemainder %= 1.0;
            long var4 = System.nanoTime();
            if (var4 - this.lastScrollNanos >= 9000000L) {
               this.lastScrollNanos = var4;
               this.play(var3 ? f.SCROLL_UP : f.SCROLL_DOWN, this.tunedPitch(1.0F, false), this.scrollVolume.floatValue(), 0);
            }
         }
      }
   }

   public void preview(f.m var1, int var2) {
      int var3 = this.keySample(var2);
      float var4 = this.tunedPitch(deterministicPitch(var2), true);
      float var5 = this.touchGain();
      this.play(var1.press(var3), var4, var5 * this.keyboardVolume.floatValue(), 0);
      this.play(var1.release(var3), var4, var5 * this.keyboardVolume.floatValue() * this.releaseVolume.floatValue(), 3);
   }

   public void previewMouse(int var1) {
      int var2 = this.mouseSample(var1);
      float var3 = this.tunedPitch(1.0F, true);
      float var4 = this.touchGain();
      this.play(f.mousePress(var1, var2), var3, var4 * this.mouseVolume.floatValue(), 0);
      this.play(f.mouseRelease(var1, var2), var3, var4 * this.mouseVolume.floatValue(), 2);
   }

   public boolean keyDown(int var1) {
      return this.heldKeys.containsKey(var1);
   }

   public void audition() {
      this.auditionUntil = System.nanoTime() + 250000000L;
   }

   private boolean keysSound() {
      return this.enabled() && this.keyboard.enabled() || System.nanoTime() < this.auditionUntil;
   }

   public boolean physicallyDown(int var1) {
      return this.physicalKeys.containsKey(var1);
   }

   public long lastPress(int var1) {
      return this.lastPresses.getOrDefault(var1, 0L);
   }

   public boolean buttonDown(int var1) {
      return var1 >= 0 && var1 < 3 && this.buttonsDown[var1];
   }

   public long lastClick(int var1) {
      return var1 >= 0 && var1 < 3 ? this.lastClicks[var1] : 0L;
   }

   public long lastScroll() {
      return this.lastScroll;
   }

   public int scrollDirection() {
      return this.scrollDirection;
   }

   public void tick() {
      long var1 = System.nanoTime();
      this.previewReleases.removeIf(var3x -> {
         if (var1 < var3x.due()) {
            return false;
         } else {
            this.play(var3x.sound(), var3x.pitch(), var3x.volume(), 0);
            return true;
         }
      });
      boolean var3 = class_310.method_1551().method_1569();
      if (!var3) {
         this.physicalKeys.clear();
         Arrays.fill(this.buttonsDown, false);
      }

      if (!var3 || !this.keysSound() && var1 > this.auditionUntil + 2000000000L) {
         this.heldKeys.clear();
      }

      if (!this.enabled() || !var3 || !this.mouse.enabled()) {
         this.heldButtons.clear();
      }

      if (!this.enabled() || !var3 || !this.scrollWheel.enabled()) {
         this.scrollRemainder = 0.0;
         this.lastScrollNanos = 0L;
      }
   }

   @Override
   protected void onDisable() {
      this.heldKeys.clear();
      this.heldButtons.clear();
      this.lastKeySamples.clear();
      this.lastMouseSamples.clear();
      this.scrollRemainder = 0.0;
      this.lastScrollNanos = 0L;
   }

   private void play(class_3414 var1, float var2, float var3, int var4) {
      if (!(var3 <= 0.001F)) {
         if (var4 > 0) {
            this.previewReleases.add(new k.p(var1, var2, var3, System.nanoTime() + var4 * 50000000L));
         } else {
            class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var1, var2, Math.min(var3, 1.0F)));
         }
      }
   }

   private float tunedPitch(float var1, boolean var2) {
      float var3 = var2 ? this.variation.floatValue() * 0.15F : 0.0F;
      float var4 = var3 > 0.0F ? ThreadLocalRandom.current().nextFloat(-var3, var3) : 0.0F;
      return Math.clamp(this.pitch.floatValue() * var1 * (1.0F + var4), 0.5F, 2.0F);
   }

   private static int sampleIndex(int var0) {
      if (var0 == 32) {
         return 12;
      } else if (var0 == 257 || var0 == 335) {
         return 13;
      } else if (var0 >= 65 && var0 <= 90) {
         return (var0 - 65) % 12;
      } else {
         return var0 >= 48 && var0 <= 57 ? (26 + var0 - 48) % 12 : Math.floorMod(var0 * 17, 12);
      }
   }

   private static float deterministicPitch(int var0) {
      return 0.997F + Math.floorMod(var0 * 13, 7) * 0.001F;
   }

   private int keySample(int var1) {
      int var2 = sampleIndex(var1);
      if (!(this.variation.floatValue() <= 0.001F) && var2 < 12) {
         Integer var3 = this.lastKeySamples.get(var1);
         int var4 = var3 == null ? var2 : (var3 + (ThreadLocalRandom.current().nextBoolean() ? 4 : 8)) % 12;
         this.lastKeySamples.put(var1, var4);
         return var4;
      } else {
         return var2;
      }
   }

   private int mouseSample(int var1) {
      if (!(this.variation.floatValue() <= 0.001F) && var1 != 2) {
         Integer var2 = this.lastMouseSamples.get(var1);
         int var3 = var2 == null ? 0 : (var2 + ThreadLocalRandom.current().nextInt(1, 3)) % 3;
         this.lastMouseSamples.put(var1, var3);
         return var3;
      } else {
         return 0;
      }
   }

   private float touchGain() {
      float var1 = this.variation.floatValue() * 1.5F;
      return var1 <= 0.0F ? 1.0F : 1.0F + ThreadLocalRandom.current().nextFloat(-var1, var1);
   }

   private record c(class_3414 release, float pitch, float gain) {
   }

   private record p(class_3414 sound, float pitch, float volume, long due) {
   }
}
