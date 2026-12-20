package dev.uwuclient.qe;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.function.Supplier;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

public final class m {
   private static final String SHORT = "Too short. Speak for at least 1 second after the timer starts";
   private static final String SELECT = "Select a microphone in Simple Voice Chat";
   private static final String MISSING = "Simple Voice Chat is required to record";
   private static final String UNAVAILABLE = "Cannot read the mic. Test it in Simple Voice Chat";
   private final m.x source;
   private final Supplier<Path> file;
   private volatile m.i phase = m.i.IDLE;
   private volatile String feedback = "Hold the left mouse button for 1 to 8 seconds. Release to save";
   private volatile int tenths;
   private volatile float level;

   m() {
      this(y::open, dr::file);
   }

   m(m.x var1, Supplier<Path> var2) {
      this.source = var1;
      this.file = var2;
   }

   public static String microphoneLabel() {
      try {
         String var0 = y.selected();
         return var0 != null && !var0.isBlank() ? "Simple Voice Chat · " + var0 : "Select a microphone in Simple Voice Chat";
      } catch (ClassNotFoundException var1) {
         return "Simple Voice Chat is required to record";
      } catch (LinkageError | Exception var2) {
         return "Cannot read the mic. Test it in Simple Voice Chat";
      }
   }

   public boolean busy() {
      return this.phase != m.i.IDLE;
   }

   public boolean holding() {
      m.i var1 = this.phase;
      return var1 == m.i.OPENING || var1 == m.i.RECORDING;
   }

   public float level() {
      return this.phase == m.i.RECORDING ? this.level : 0.0F;
   }

   public String status() {
      return switch (this.phase) {
         case IDLE -> this.feedback;
         case OPENING -> "Opening microphone…";
         case RECORDING -> "Recording · " + seconds(this.tenths) + " / 8 s";
         case SAVING -> "Saving recording…";
         case CANCELLED -> "Recording cancelled";
         case LISTENING -> "Playing locally…";
      };
   }

   private static String seconds(int var0) {
      return var0 / 10 + "." + var0 % 10;
   }

   public synchronized void press() {
      if (!this.busy()) {
         this.tenths = 0;
         this.level = 0.0F;
         this.phase = m.i.OPENING;
         Thread.ofPlatform().daemon().name("uwu client voice recording").start(() -> {
            try {
               this.feedback = this.record();
            } catch (ClassNotFoundException var7) {
               this.feedback = "Simple Voice Chat is required to record";
            } catch (SecurityException var8) {
               this.feedback = "Microphone access denied. Check your privacy settings";
               d0.warn("Microphone access denied", var8);
            } catch (LinkageError | Exception var9) {
               this.feedback = "Cannot read the mic. Test it in Simple Voice Chat";
               d0.warn("Base finder could not read the Simple Voice Chat microphone", var9);
            } finally {
               this.finish();
            }
         });
      }
   }

   public synchronized void release(boolean var1) {
      if (this.holding()) {
         this.phase = var1 ? m.i.SAVING : m.i.CANCELLED;
      }
   }

   private synchronized void finish() {
      if (this.phase == m.i.CANCELLED) {
         this.feedback = "Recording cancelled";
      }

      this.phase = m.i.IDLE;
   }

   private synchronized boolean beginCapture() {
      if (this.phase != m.i.OPENING) {
         return false;
      } else {
         this.phase = m.i.RECORDING;
         return true;
      }
   }

   private String record() throws Exception {
      if (!this.holding()) {
         return "Too short. Speak for at least 1 second after the timer starts";
      } else {
         ByteBuffer var1 = ByteBuffer.allocate(768000).order(ByteOrder.LITTLE_ENDIAN);

         try (m.a var2 = this.source.open()) {
            if (var2 == null) {
               return "Select a microphone in Simple Voice Chat";
            }

            long var3 = System.nanoTime();
            long var5 = var3;

            while (this.holding() && var1.hasRemaining()) {
               long var7 = System.nanoTime();
               if (var7 - var5 > 2000000000L || var7 - var3 > 10000000000L) {
                  throw new IOException("No microphone frames received");
               }

               short[] var9 = var2.poll();
               if (var9 != null && var9.length != 0) {
                  if (var1.position() == 0 && !this.beginCapture() || this.phase != m.i.RECORDING) {
                     break;
                  }

                  int var10 = 0;
                  short[] var11 = var9;
                  int var12 = var9.length;
                  int var13 = 0;

                  while (true) {
                     if (var13 < var12) {
                        short var14 = var11[var13];
                        if (var1.hasRemaining()) {
                           var10 = Math.max(var10, Math.abs((int)var14));
                           var1.putShort(var14);
                           var13++;
                           continue;
                        }
                     }

                     this.level = Math.max(this.level * 0.85F, (float)Math.sqrt(var10 / 32768.0));
                     this.tenths = var1.position() * 5 / 48000;
                     var5 = var7;
                     break;
                  }
               } else {
                  Thread.sleep(2L);
               }
            }

            this.release(true);
         }

         if (this.phase != m.i.CANCELLED && var1.position() >= 96000) {
            byte[] var18 = Arrays.copyOf(var1.array(), var1.position());
            if (!dr.usable(var18)) {
               return "No voice detected. Check the mic and gain in Simple Voice Chat";
            } else {
               try {
                  dr.save(this.file.get(), var18);
                  return "Recording saved · " + seconds(this.tenths) + " s";
               } catch (Exception var16) {
                  d0.warn("Base finder could not save voice.wav", var16);
                  return "Cannot save voice.wav. Check the game folder";
               }
            }
         } else {
            return "Too short. Speak for at least 1 second after the timer starts";
         }
      }
   }

   public synchronized void preview() {
      if (!this.busy()) {
         this.phase = m.i.LISTENING;
         Thread.ofPlatform().daemon().name("uwu client voice preview").start(() -> {
            try {
               Path var1 = this.file.get();
               if (Files.isRegularFile(var1)) {
                  byte[] var2 = dr.read(var1);

                  try (SourceDataLine var3 = AudioSystem.getSourceDataLine(dr.FORMAT)) {
                     var3.open(dr.FORMAT);
                     var3.start();
                     var3.write(var2, 0, var2.length);
                     var3.drain();
                  }

                  this.feedback = "Recording saved · " + seconds(var2.length * 5 / 48000) + " s";
                  return;
               }

               this.feedback = "No recording yet. Hold the record button to speak";
            } catch (Exception var13) {
               this.feedback = "Cannot play recording. Check the recording and speaker";
               return;
            } finally {
               this.finish();
            }
         });
      }
   }

   interface a extends AutoCloseable {
      short[] poll() throws Exception;
   }

   private static enum i {
      IDLE,
      OPENING,
      RECORDING,
      SAVING,
      CANCELLED,
      LISTENING;
   }

   interface x {
      m.a open() throws Exception;
   }
}
