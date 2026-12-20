package dev.uwuclient.el;

import dev.uwuclient.qo;
import java.io.EOFException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.sound.sampled.AudioFormat;
import net.minecraft.class_4234;
import org.lwjgl.BufferUtils;

final class q {
   private static final int KEEP_SECONDS = 12;
   private static final int HISTORY = 262144;
   final n station;
   private final Thread thread;
   private volatile boolean closed;
   private volatile w connection;
   private volatile q.p state = q.p.CONNECTING;
   private volatile String failure;
   private volatile String title = "";
   private volatile String nextTitle;
   private volatile long nextTitleAt;
   private final Object lock = new Object();
   private int rate;
   private int channels;
   private int format;
   private byte[] ring = new byte[0];
   private long written;
   private long taken;
   private final float[] history = new float[262144];
   private volatile long handed;
   private volatile Object clockView;
   private volatile long clockFrames;
   private volatile long clockNanos;
   private volatile int clockRate = 44100;

   q(n var1) {
      this.station = var1;
      this.thread = new Thread(this::run, "uwu client radio");
      this.thread.setDaemon(true);
   }

   void start() {
      this.thread.start();
   }

   void close() {
      this.closed = true;
      this.thread.interrupt();
      w var1 = this.connection;
      if (var1 != null) {
         try {
            var1.close();
         } catch (Exception var3) {
         }
      }
   }

   q.p state() {
      return this.state;
   }

   String failure() {
      return this.failure;
   }

   float buffered() {
      synchronized (this.lock) {
         int var2 = this.rate * this.channels * 2;
         return var2 == 0 ? 0.0F : (float)(this.written - this.taken) / var2;
      }
   }

   int format() {
      synchronized (this.lock) {
         return this.format;
      }
   }

   String title() {
      String var1 = this.nextTitle;
      if (var1 != null && System.nanoTime() >= this.nextTitleAt) {
         this.title = var1;
         this.nextTitle = null;
      }

      return this.title;
   }

   private void heardTitle(String var1) {
      if (!var1.equals(this.nextTitle) && (this.nextTitle != null || !var1.equals(this.title))) {
         float var2 = this.buffered() + Math.max(0.0F, (float)(this.handed - this.heardFrame()) / this.clockRate);
         this.nextTitleAt = System.nanoTime() + (long)(var2 * 1.0E9F);
         this.nextTitle = var1;
      }
   }

   private void run() {
      int var1 = 0;

      while (!this.closed) {
         boolean var2 = false;

         for (String var4 : this.station.urls()) {
            if (this.closed) {
               return;
            }

            try (w var5 = w.open(var4, this::heardTitle)) {
               label237: {
                  this.connection = var5;
                  if (!this.closed) {
                     dev.uwuclient.el.b.v var6 = new dev.uwuclient.el.b.v(new k(var5.audio()));
                     this.begin(var6.getSamplingFrequency(), var6.isStereo() ? 2 : 1);
                     byte[] var7 = new byte[18432];

                     while (true) {
                        if (this.closed) {
                           break label237;
                        }

                        int var8 = var6.read(var7, 0, var7.length);
                        if (var8 < 0) {
                           throw new EOFException("The station ended the stream");
                        }

                        if (var8 > 0) {
                           this.write(var7, var8);
                           var2 = true;
                           var1 = 0;
                           this.failure = null;
                           this.state = q.p.LIVE;
                        }
                     }
                  }

                  return;
               }
            } catch (Exception var18) {
               if (this.closed) {
                  return;
               }

               this.failure = var18.getMessage() == null ? var18.getClass().getSimpleName() : var18.getMessage();
               qo.LOGGER.info("Christmas Radio: {} via {} stopped: {}", new Object[]{this.station.name(), host(var4), var18.toString()});
            } finally {
               this.connection = null;
            }

            if (var2) {
               break;
            }
         }

         if (this.closed) {
            return;
         }

         if (!var2) {
            if (++var1 >= 3) {
               this.state = q.p.FAILED;
               return;
            }
         }

         this.state = q.p.RECONNECTING;

         try {
            Thread.sleep(var2 ? 600L : 1500L << var1);
         } catch (InterruptedException var15) {
            return;
         }
      }
   }

   private static String host(String var0) {
      try {
         return URI.create(var0).getHost();
      } catch (IllegalArgumentException var2) {
         return "?";
      }
   }

   private void begin(int var1, int var2) {
      synchronized (this.lock) {
         if (var1 != this.rate || var2 != this.channels) {
            this.rate = var1;
            this.channels = var2;
            this.format++;
            this.ring = new byte[var1 * var2 * 2 * 12];
            this.written = 0L;
            this.taken = 0L;
         }
      }
   }

   private void write(byte[] var1, int var2) {
      synchronized (this.lock) {
         int var4 = this.ring.length;
         if (var2 <= var4) {
            if (this.written + var2 - this.taken > var4) {
               this.taken = this.written + var2 - var4;
            }

            int var5 = (int)(this.written % var4);
            int var6 = Math.min(var2, var4 - var5);
            System.arraycopy(var1, 0, this.ring, var5, var6);
            if (var6 < var2) {
               System.arraycopy(var1, var6, this.ring, 0, var2 - var6);
            }

            this.written += var2;
         }
      }
   }

   class_4234 open() {
      synchronized (this.lock) {
         if (this.rate == 0) {
            return null;
         } else {
            final int var2 = this.format;
            final int var3 = this.rate;
            final int var4 = this.channels;
            final AudioFormat var5 = new AudioFormat(var3, 16, var4, true, false);
            return new class_4234() {
               public AudioFormat method_19719() {
                  return var5;
               }

               public ByteBuffer method_19720(int var1) {
                  return q.this.take(var1, var2, var3, var4, this);
               }

               public void close() {
               }
            };
         }
      }
   }

   private ByteBuffer take(int var1, int var2, int var3, int var4, Object var5) {
      int var6 = var4 * 2;
      int var7 = var3 / 10 * var6;
      int var8 = Math.max(var6, var1 - var1 % var6);
      ByteBuffer var9;
      synchronized (this.lock) {
         long var11 = var2 == this.format ? this.written - this.taken : 0L;
         int var13 = (int)Math.min(2147483647L, var11);
         var13 -= var13 % var6;
         if (var13 > 0 && var13 >= Math.min(var7, var8)) {
            int var14 = Math.min(var8, var13);
            var9 = BufferUtils.createByteBuffer(var14);
            int var15 = this.ring.length;
            int var16 = (int)(this.taken % var15);
            int var17 = Math.min(var14, var15 - var16);
            var9.put(this.ring, var16, var17);
            if (var17 < var14) {
               var9.put(this.ring, 0, var14 - var17);
            }

            var9.flip();
            this.taken += var14;
         } else {
            var9 = BufferUtils.createByteBuffer(var7);
         }
      }

      this.remember(var9, var4, var3, var5);
      return var9;
   }

   private void remember(ByteBuffer var1, int var2, int var3, Object var4) {
      ByteBuffer var5 = var1.duplicate().order(ByteOrder.LITTLE_ENDIAN);
      int var6 = var5.remaining() / (var2 * 2);
      long var7 = this.handed;
      if (var4 != this.clockView) {
         this.clockView = var4;
         this.clockFrames = var7;
         this.clockNanos = System.nanoTime();
         this.clockRate = var3;
      }

      int var9 = var5.position();

      for (int var10 = 0; var10 < var6; var10++) {
         float var11 = var2 == 2
            ? (var5.getShort(var9 + var10 * 4) + var5.getShort(var9 + var10 * 4 + 2)) / 65536.0F
            : var5.getShort(var9 + var10 * 2) / 32768.0F;
         this.history[(int)(var7 + var10 & 262143L)] = var11;
      }

      this.handed = var7 + var6;
   }

   private long heardFrame() {
      double var1 = (System.nanoTime() - this.clockNanos) / 1.0E9;
      long var3 = this.clockFrames + (long)(var1 * this.clockRate);
      long var5 = this.handed;
      return Math.max(var5 - 260096L, Math.min(var5, var3));
   }

   boolean heard(float[] var1) {
      if (this.clockView != null && this.handed >= 1024L) {
         long var2 = this.heardFrame();
         long var4 = var2 - 1024L;
         if (var4 < 0L) {
            return false;
         } else {
            for (int var6 = 0; var6 < 1024; var6++) {
               var1[var6] = this.history[(int)(var4 + var6 & 262143L)];
            }

            return true;
         }
      } else {
         return false;
      }
   }

   int rate() {
      return this.clockRate;
   }

   static enum p {
      CONNECTING,
      LIVE,
      RECONNECTING,
      FAILED;
   }
}
