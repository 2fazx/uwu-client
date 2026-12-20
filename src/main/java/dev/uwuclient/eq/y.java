package dev.uwuclient.eq;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B2;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.ScheduledFuture;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_10265;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_2602;
import net.minecraft.class_2661;
import net.minecraft.class_2678;
import net.minecraft.class_2708;
import net.minecraft.class_2724;
import net.minecraft.class_310;
import net.minecraft.class_8042;
import net.minecraft.class_8588;
import net.minecraft.class_9151;

public final class y extends dev.uwuclient.eb.v {
   public final t delay = this.number("delay", "Outgoing delay", "Fixed delay; increases your own input latency too", 100.0, 50.0, 250.0, 10.0, t.j.unit(" ms"));
   private static volatile boolean wanted;
   private static volatile int millis;
   private static volatile y.o active;

   public y() {
      super("fake_lag", "Fake Lag", "Delay outgoing gameplay packets while preserving their order", "hourglass", b.COMBAT);
   }

   void tick() {
      class_310 var1 = class_310.method_1551();
      millis = this.delay.intValue();
      wanted = this.enabled()
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var1.field_1724.method_5805()
         && !var1.field_1724.method_7325()
         && var1.field_1755 == null
         && var1.method_18506() == null
         && !var1.method_1493()
         && (var1.field_1729.method_1613() || B2.m135())
         && !dev.uwuclient.eb.y.BACKTRACK.enabled()
         && !dev.uwuclient.h.t.driving()
         && !dev.uwuclient.o5.z.driving();
      y.o var2 = active;
      if (var2 != null && var2.ctx != null) {
         var2.ctx.executor().execute(var2::refresh);
      }
   }

   public static void install(class_2535 var0, ChannelHandlerContext var1) {
      if (var0.method_36121() == class_2598.field_11942 && !var0.method_10756()) {
         var1.pipeline().addBefore("packet_handler", "uwuclient_fake_lag", new y.o(var0));
      }
   }

   public String diagnostics() {
      y.o var1 = active;
      return "holding="
         + wanted
         + " queued="
         + (var1 == null ? 0 : var1.size)
         + " delayed="
         + (var1 == null ? 0L : var1.delayed)
         + " released="
         + (var1 == null ? 0L : var1.released)
         + " oldestMs="
         + (var1 != null && var1.oldest != 0L ? TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - var1.oldest) : 0L);
   }

   @Override
   protected void onDisable() {
      wanted = false;
      y.o var1 = active;
      if (var1 != null && var1.ctx != null) {
         var1.ctx.executor().execute(var1::refresh);
      }
   }

   private static boolean critical(Object var0) {
      if (var0 instanceof class_8042 var1) {
         for (class_2596 var3 : var1.method_48324()) {
            if (critical(var3)) {
               return true;
            }
         }
      }

      return var0 instanceof class_2708
         || var0 instanceof class_10265
         || var0 instanceof class_2724
         || var0 instanceof class_2678
         || var0 instanceof class_8588
         || var0 instanceof class_2661
         || var0 instanceof class_9151;
   }

   private record d(Object message, ChannelPromise promise, long due, long arrived) {
   }

   private static final class o extends ChannelDuplexHandler {
      final class_2535 connection;
      final ArrayDeque<y.d> queue = new ArrayDeque<>();
      ChannelHandlerContext ctx;
      ScheduledFuture<?> scheduled;
      long pausedUntil;
      long lastDue;
      volatile int size;
      volatile long delayed;
      volatile long released;
      volatile long oldest;

      o(class_2535 var1) {
         this.connection = var1;
      }

      public void handlerAdded(ChannelHandlerContext var1) {
         this.ctx = var1;
         y.active = this;
      }

      private boolean holding() {
         return y.wanted && this.connection.method_10744() instanceof class_2602 && System.nanoTime() >= this.pausedUntil;
      }

      public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) {
         if (var2 instanceof class_2596 && this.holding()) {
            long var4 = System.nanoTime();
            long var6 = Math.max(this.lastDue, var4 + TimeUnit.MILLISECONDS.toNanos(y.millis));
            this.lastDue = var6;
            this.queue.addLast(new y.d(var2, var3, var6, var4));
            this.delayed++;
            this.snapshot();
            if (this.queue.size() >= 1024) {
               this.pausedUntil = var4 + TimeUnit.SECONDS.toNanos(1L);
               this.drain(true);
            } else {
               this.schedule();
            }
         } else {
            this.drain(true);
            var1.write(var2, var3);
         }
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
         if (y.critical(var2)) {
            this.pausedUntil = System.nanoTime() + TimeUnit.SECONDS.toNanos(!(var2 instanceof class_2678) && !(var2 instanceof class_2724) ? 1L : 5L);
            this.drain(true);
         }

         super.channelRead(var1, var2);
      }

      void refresh() {
         if (!this.holding()) {
            this.drain(true);
         }
      }

      private void snapshot() {
         this.size = this.queue.size();
         this.oldest = this.queue.isEmpty() ? 0L : this.queue.peekFirst().arrived;
      }

      private void schedule() {
         if (this.scheduled == null && !this.queue.isEmpty()) {
            this.scheduled = this.ctx.executor().schedule(() -> {
               this.scheduled = null;
               this.drain(false);
               this.schedule();
            }, Math.max(0L, this.queue.peekFirst().due - System.nanoTime()), TimeUnit.NANOSECONDS);
         }
      }

      private void drain(boolean var1) {
         boolean var2;
         for (var2 = false; !this.queue.isEmpty() && (var1 || this.queue.peekFirst().due <= System.nanoTime()); var2 = true) {
            y.d var3 = this.queue.removeFirst();
            this.ctx.write(var3.message, var3.promise);
            this.released++;
         }

         this.snapshot();
         if (var2) {
            this.ctx.flush();
         }

         if (this.queue.isEmpty()) {
            this.lastDue = 0L;
            if (this.scheduled != null) {
               this.scheduled.cancel(false);
               this.scheduled = null;
            }
         }
      }

      public void channelInactive(ChannelHandlerContext var1) throws Exception {
         if (this.scheduled != null) {
            this.scheduled.cancel(false);
            this.scheduled = null;
         }

         while (!this.queue.isEmpty()) {
            y.d var2 = this.queue.removeFirst();
            ReferenceCountUtil.release(var2.message);
            var2.promise.tryFailure(new ClosedChannelException());
         }

         this.snapshot();
         if (y.active == this) {
            y.active = null;
         }

         super.channelInactive(var1);
      }
   }
}
