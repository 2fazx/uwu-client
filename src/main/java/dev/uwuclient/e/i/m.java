package dev.uwuclient.e.i;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;

public final class m {
   private static final long LINGER = 4000000000L;
   private static final m INSTANCE = new m();
   private final boolean supported = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows");
   private final ConcurrentLinkedQueue<dev.uwuclient.e.i.i> commands = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<dev.uwuclient.e.i.i> audioCommands = new ConcurrentLinkedQueue<>();
   private final Object wake = new Object();
   private volatile f state;
   private volatile m.i artwork;
   private volatile m.t health = m.t.IDLE;
   private volatile boolean spotifyOnly = true;
   private volatile long wantedUntil;
   private volatile long meterWantedUntil;
   private volatile float volume = -1.0F;
   private volatile boolean muted;
   private volatile float peak;
   private volatile String lastError;
   private Consumer<String> log;
   private volatile Thread mediaThread;
   private volatile Thread audioThread;
   private volatile long retryWorkersAt;

   private m() {
   }

   public static m get() {
      return INSTANCE;
   }

   public boolean supported() {
      return this.supported;
   }

   public m.t health() {
      return this.supported ? this.health : m.t.UNSUPPORTED;
   }

   public void logTo(Consumer<String> var1) {
      this.log = var1;
   }

   public void spotifyOnly(boolean var1) {
      this.spotifyOnly = var1;
   }

   public void keepAlive(boolean var1) {
      if (this.supported) {
         long var2 = System.nanoTime();
         boolean var4 = var2 > this.wantedUntil;
         this.wantedUntil = var2 + 4000000000L;
         if (var1) {
            this.meterWantedUntil = var2 + 4000000000L;
         }

         if (this.mediaThread != null && this.mediaThread.isAlive() && this.audioThread != null && this.audioThread.isAlive()) {
            if (var4) {
               synchronized (this.wake) {
                  this.wake.notifyAll();
               }
            }
         } else if (var2 >= this.retryWorkersAt) {
            this.startThreads();
         }
      }
   }

   public f state() {
      return this.state;
   }

   public m.i artwork() {
      return this.artwork;
   }

   public float volume() {
      return this.volume;
   }

   public boolean muted() {
      return this.muted;
   }

   public float peak() {
      return this.peak;
   }

   public String lastError() {
      return this.lastError;
   }

   public void send(dev.uwuclient.e.i.i var1) {
      if (this.supported) {
         if (!(var1 instanceof dev.uwuclient.e.i.i.n) && !(var1 instanceof dev.uwuclient.e.i.i.a)) {
            this.commands.add(var1);
         } else {
            this.audioCommands.add(var1);
         }

         synchronized (this.wake) {
            this.wake.notifyAll();
         }
      }
   }

   private synchronized void startThreads() {
      if (this.mediaThread == null || !this.mediaThread.isAlive()) {
         this.mediaThread = new Thread(this::runMedia, "uwu client Media");
         this.mediaThread.setDaemon(true);
         this.mediaThread.setUncaughtExceptionHandler((var1, var2) -> this.workerFailed("media startup", var2));
         this.mediaThread.start();
      }

      if (this.audioThread == null || !this.audioThread.isAlive()) {
         this.audioThread = new Thread(this::runAudio, "uwu client Audio");
         this.audioThread.setDaemon(true);
         this.audioThread.setUncaughtExceptionHandler((var1, var2) -> this.workerFailed("audio startup", var2));
         this.audioThread.start();
      }
   }

   private void workerFailed(String var1, Throwable var2) {
      this.retryWorkersAt = System.nanoTime() + 5000000000L;
      if (var1.startsWith("media")) {
         this.health = m.t.FAILED;
      }

      this.fail(var1, var2);
   }

   private boolean wanted() {
      return System.nanoTime() < this.wantedUntil;
   }

   private void pause(long var1) {
      synchronized (this.wake) {
         try {
            if (this.commands.isEmpty() || !this.wanted()) {
               this.wake.wait(this.wanted() ? var1 : 1000L);
            }
         } catch (InterruptedException var6) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private void runMedia() {
      p var1 = new p();
      long var2 = 0L;
      long var4 = 0L;

      while (!Thread.currentThread().isInterrupted()) {
         if (!this.wanted()) {
            this.state = null;
            if (var1.open()) {
               var1.close();
            }

            this.pause(1000L);
         } else {
            long var6 = System.nanoTime();

            try {
               if (!var1.open()) {
                  if (var6 < var4) {
                     this.pause(250L);
                     continue;
                  }

                  var1.start();
                  this.health = m.t.READY;
               }

               boolean var8;
               dev.uwuclient.e.i.i var9;
               for (var8 = false; (var9 = this.commands.poll()) != null; var8 = true) {
                  var1.send(var9);
               }

               if (var8) {
                  var2 = var6 + 1500000000L;
               }

               f var10 = var1.poll(this.spotifyOnly, var8);
               byte[] var11 = var1.art;
               if (var11 != null && var10 != null) {
                  var1.art = null;
                  this.artwork = new m.i(var10.track(), var11);
               }

               this.state = var10;
               this.lastError = null;
               this.pause(var6 < var2 ? 30L : (var10 == null ? 500L : 50L));
            } catch (Throwable var12) {
               this.fail("media", var12);
               this.state = null;
               var1.close();
               this.health = m.t.FAILED;
               var4 = System.nanoTime() + 5000000000L;
               this.pause(1000L);
            }
         }
      }
   }

   private void runAudio() {
      n var1 = new n();
      long var2 = 0L;
      long var4 = 0L;
      String var6 = "";

      while (!Thread.currentThread().isInterrupted()) {
         if (!this.wanted()) {
            this.volume = -1.0F;
            this.peak = 0.0F;
            if (var1.open()) {
               var1.close();
            }

            this.sleep(1000L);
         } else {
            long var7 = System.nanoTime();

            try {
               if (!var1.open()) {
                  var1.start();
               }

               f var9 = this.state;
               String var10 = var9 == null ? "" : var9.app();
               if (!var10.equals(var6) || var7 > var2 || var1.found() && !var1.alive()) {
                  var6 = var10;
                  var1.find(executables(var10));
                  var2 = var7 + (var1.found() ? 10000000000L : 2000000000L);
                  var4 = 0L;
               }

               dev.uwuclient.e.i.i var11;
               for (; (var11 = this.audioCommands.poll()) != null; var4 = var7 + 300000000L) {
                  if (var11 instanceof dev.uwuclient.e.i.i.n var12) {
                     var1.setVolume(var12.level());
                     this.volume = Math.max(0.0F, Math.min(1.0F, var12.level()));
                  } else if (var11 instanceof dev.uwuclient.e.i.i.a var13) {
                     var1.setMuted(var13.muted());
                     this.muted = var13.muted();
                  }
               }

               if (var7 > var4) {
                  var4 = var7 + 250000000L;
                  this.volume = var1.volume();
                  this.muted = var1.muted();
               }

               boolean var15 = var7 < this.meterWantedUntil && var9 != null && var9.playing();
               this.peak = var15 ? var1.peak() : 0.0F;
               this.sleep(var15 ? 16L : 100L);
            } catch (Throwable var14) {
               this.fail("audio", var14);
               var1.close();
               this.volume = -1.0F;
               this.peak = 0.0F;
               this.sleep(5000L);
            }
         }
      }
   }

   static Set<String> executables(String var0) {
      HashSet var1 = new HashSet();
      if (var0.isEmpty()) {
         return var1;
      } else {
         String var2 = var0.toLowerCase(Locale.ROOT);
         if (p.isSpotify(var2)) {
            var1.add("spotify.exe");
         }

         if (var2.endsWith(".exe")) {
            var1.add(var2.substring(Math.max(var2.lastIndexOf(92), var2.lastIndexOf(47)) + 1));
         }

         int var3 = var2.lastIndexOf(33);
         var1.add((var3 >= 0 ? var2.substring(var3 + 1) : var2) + ".exe");
         return var1;
      }
   }

   private void sleep(long var1) {
      try {
         Thread.sleep(var1);
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
      }
   }

   private void fail(String var1, Throwable var2) {
      String var3 = var1 + ": " + var2;
      if (!var3.equals(this.lastError)) {
         this.lastError = var3;
         if (this.log != null) {
            this.log.accept(var3);
         }
      }
   }

   public record i(long track, byte[] data) {
   }

   public static enum t {
      IDLE,
      READY,
      FAILED,
      UNSUPPORTED;
   }
}
