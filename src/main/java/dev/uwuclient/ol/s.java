package dev.uwuclient.ol;

import dev.uwuclient.qo;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;

final class s {
   static final int CREW = Math.clamp((long)(Runtime.getRuntime().availableProcessors() / 4), 1, 3);
   static final int AHEAD = CREW * 3;
   private final LinkedBlockingQueue<s.p> jobs = new LinkedBlockingQueue<>();
   private final ConcurrentLinkedQueue<s.v> made = new ConcurrentLinkedQueue<>();
   private final Runnable ring;
   private final Thread[] crew = new Thread[CREW];
   private volatile boolean stopped;
   private volatile boolean told;

   s(Runnable var1) {
      this.ring = var1;
   }

   void start() {
      for (int var1 = 0; var1 < CREW; var1++) {
         this.crew[var1] = new Thread(this::run, "uwu client Cave Analyzer ground " + (var1 + 1));
         this.crew[var1].setDaemon(true);
         this.crew[var1].setPriority(1);
         this.crew[var1].start();
      }
   }

   void make(o var1, int var2, int var3) {
      this.jobs.add(new s.p(var1, var2, var3));
   }

   void forget() {
      this.jobs.clear();
   }

   s.v next() {
      return this.made.poll();
   }

   void stop() {
      this.stopped = true;
      this.jobs.clear();

      for (Thread var4 : this.crew) {
         if (var4 != null) {
            var4.interrupt();
         }
      }
   }

   private void run() {
      while (!this.stopped) {
         s.p var1;
         try {
            var1 = this.jobs.take();
         } catch (InterruptedException var6) {
            return;
         }

         long var2 = System.nanoTime();
         k var4 = null;

         try {
            var4 = var1.world.ground(var1.cx, var1.cz);
         } catch (Throwable var7) {
            if (!this.told) {
               this.told = true;
               qo.LOGGER.error("uwu client Cave Analyzer could not make the ground of chunk {} {}", new Object[]{var1.cx, var1.cz, var7});
            }
         }

         this.made.add(new s.v(var1.world, var1.cx, var1.cz, var4, System.nanoTime() - var2));
         this.ring.run();
      }
   }

   private record p(o world, int cx, int cz) {
   }

   record v(o world, int cx, int cz, k ground, long nanos) {
   }
}
