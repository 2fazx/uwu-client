package dev.uwuclient.qe;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.AudioFileFormat.Type;
import net.fabricmc.loader.api.FabricLoader;

final class dr {
   static final int RATE = 48000;
   static final int FRAME = 960;
   static final int MAX = 768000;
   static final AudioFormat FORMAT = new AudioFormat(48000.0F, 16, 1, true, false);
   private static final long LIVE = 500000000L;
   private static byte[] clip;
   private static int offset = -1;
   private static long lastFrame;

   private dr() {
   }

   static Path file() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("basefinder").resolve("voice.wav");
   }

   static void save(Path var0, byte[] var1) throws IOException {
      if (!usable(var1)) {
         throw new IOException("Invalid voice recording");
      } else {
         Files.createDirectories(var0.getParent());
         Path var2 = Files.createTempFile(var0.getParent(), "voice-", ".wav");

         try {
            try (AudioInputStream var3 = new AudioInputStream(new ByteArrayInputStream(var1), FORMAT, var1.length / 2)) {
               AudioSystem.write(var3, Type.WAVE, var2.toFile());
            }

            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         } finally {
            Files.deleteIfExists(var2);
         }
      }
   }

   static boolean usable(byte[] var0) {
      if (var0.length >= 96000 && var0.length <= 768000 && var0.length % 2 == 0) {
         ShortBuffer var1 = ByteBuffer.wrap(var0).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
         int var2 = 0;

         while (var1.hasRemaining()) {
            if (Math.abs(var1.get()) >= 256) {
               if (++var2 >= 2400) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   static byte[] read(Path var0) throws Exception {
      byte[] var3;
      try (AudioInputStream var1 = AudioSystem.getAudioInputStream(var0.toFile())) {
         if (!FORMAT.matches(var1.getFormat())) {
            throw new IOException("Unexpected voice format");
         }

         byte[] var2 = var1.readNBytes(768002);
         if (!usable(var2)) {
            throw new IOException("Invalid voice recording");
         }

         var3 = var2;
      }

      return var3;
   }

   static String prepare(m var0) {
      if (var0.busy()) {
         return "Finish recording or listening first";
      } else {
         byte[] var1;
         try {
            var1 = read(file());
         } catch (Exception var3) {
            return "Open Voice chat in settings and hold the record button first";
         }

         return !arm(var1) ? "Connect and unmute Simple Voice Chat outside a group" : null;
      }
   }

   static synchronized boolean arm(byte[] var0) {
      offset = -1;
      clip = ready(System.nanoTime()) && usable(var0) ? var0 : null;
      return clip != null;
   }

   static synchronized void stop() {
      offset = -1;
      clip = null;
   }

   static synchronized void cancel() {
      offset = -1;
   }

   static synchronized void disconnect() {
      offset = -1;
      lastFrame = 0L;
      x.stop();
   }

   static synchronized boolean ready(long var0) {
      return lastFrame != 0L && var0 - lastFrame < 500000000L;
   }

   static synchronized boolean play() {
      if (clip != null && ready(System.nanoTime()) && offset < 0) {
         offset = 0;
         return true;
      } else {
         return false;
      }
   }

   static synchronized boolean playing() {
      return offset >= 0 && ready(System.nanoTime());
   }

   static synchronized short[] audio(boolean var0, long var1) {
      if (!var0 || !ready(var1)) {
         disconnect();
      }

      lastFrame = var0 ? var1 : 0L;
      if (offset >= 0 && clip != null) {
         short[] var3 = frame(clip, offset);
         offset += 1920;
         if (offset >= clip.length) {
            offset = -1;
         }

         return var3;
      } else {
         return var0 ? x.frame() : null;
      }
   }

   static short[] frame(byte[] var0, int var1) {
      short[] var2 = new short[960];
      ByteBuffer.wrap(var0, var1, var0.length - var1).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(var2, 0, Math.min(960, (var0.length - var1) / 2));
      return var2;
   }
}
