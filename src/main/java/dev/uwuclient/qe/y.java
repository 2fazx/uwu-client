package dev.uwuclient.qe;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Mixer;
import javax.sound.sampled.TargetDataLine;
import javax.sound.sampled.DataLine.Info;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.ALC11;

final class y {
   private static final String ROOT = "de.maxhenkel.voicechat.";
   private static final String CLIENT = "de.maxhenkel.voicechat.voice.client.";

   private y() {
   }

   private static Object setting(String var0) throws ReflectiveOperationException {
      Object var1 = Class.forName("de.maxhenkel.voicechat.VoicechatClient").getField("CLIENT_CONFIG").get(null);
      if (var1 == null) {
         throw new IllegalStateException("Simple Voice Chat has not initialized");
      } else {
         Field var2 = var1.getClass().getField(var0);
         return var2.getType().getMethod("get").invoke(var2.get(var1));
      }
   }

   static String selected() throws ReflectiveOperationException {
      return (String)setting("microphone");
   }

   static m.a open() throws Exception {
      String var0 = selected();
      if (var0 != null && !var0.isBlank()) {
         Object var1 = Class.forName("de.maxhenkel.voicechat.voice.client.ClientManager").getMethod("getClient").invoke(null);
         if (var1 != null) {
            Object var2 = var1.getClass().getMethod("getMicThread").invoke(var1);
            if (var2 != null) {
               return new y.v(var2);
            }
         }

         double var5 = Math.pow(10.0, ((Number)setting("microphoneGain")).doubleValue() / 20.0);
         boolean var4 = (Boolean)Class.forName("de.maxhenkel.voicechat.voice.client.microphone.MicrophoneManager")
            .getMethod("useJavaImplementation")
            .invoke(null);
         return var4 ? javaInput(var0, var5) : openAL(var0, var5);
      } else {
         return null;
      }
   }

   private static m.a openAL(String var0, final double var1) throws IOException {
      final long var3 = ALC11.alcCaptureOpenDevice(var0, 48000, 4353, 12000);
      if (var3 == 0L) {
         throw new IOException("Selected OpenAL microphone unavailable");
      } else {
         try {
            ALC11.alcCaptureStart(var3);
            if (ALC10.alcGetError(var3) != 0) {
               throw new IOException("Cannot start voice microphone");
            }
         } catch (RuntimeException | LinkageError | IOException var6) {
            ALC11.alcCaptureCloseDevice(var3);
            throw var6;
         }

         return new m.a() {
            private final short[] frame = new short[960];

            @Override
            public short[] poll() {
               if (ALC10.alcGetInteger(var3, 786) < this.frame.length) {
                  return null;
               } else {
                  ALC11.alcCaptureSamples(var3, this.frame, this.frame.length);
                  return y.amplify(this.frame, var1);
               }
            }

            @Override
            public void close() {
               try {
                  ALC11.alcCaptureStop(var3);
               } finally {
                  ALC11.alcCaptureCloseDevice(var3);
               }
            }
         };
      }
   }

   private static m.a javaInput(String var0, final double var1) throws Exception {
      Info var3 = new Info(TargetDataLine.class, dr.FORMAT);

      for (javax.sound.sampled.Mixer.Info var7 : AudioSystem.getMixerInfo()) {
         if (var0.equals(var7.getName())) {
            Mixer var8 = AudioSystem.getMixer(var7);
            if (var8.isLineSupported(var3)) {
               final TargetDataLine var9 = (TargetDataLine)var8.getLine(var3);

               try {
                  var9.open(dr.FORMAT);
                  var9.start();
               } catch (Exception var11) {
                  var9.close();
                  throw var11;
               }

               return new m.a() {
                  private final short[] frame = new short[960];
                  private final byte[] bytes = new byte[this.frame.length * 2];

                  @Override
                  public short[] poll() throws IOException {
                     if (var9.available() < this.bytes.length) {
                        return null;
                     } else if (var9.read(this.bytes, 0, this.bytes.length) != this.bytes.length) {
                        throw new IOException("Microphone closed");
                     } else {
                        ByteBuffer.wrap(this.bytes).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(this.frame);
                        return y.amplify(this.frame, var1);
                     }
                  }

                  @Override
                  public void close() {
                     var9.close();
                  }
               };
            }
         }
      }

      throw new IOException("Selected Java microphone unavailable");
   }

   static short[] amplify(short[] var0, double var1) {
      for (int var3 = 0; var3 < var0.length; var3++) {
         var0[var3] = (short)Math.clamp(Math.round(var0[var3] * var1), -32768, 32767);
      }

      return var0;
   }

   static final class v implements m.a {
      private final Object thread;
      private final Method lock;
      private final Method poll;
      private final Method closed;

      v(Object var1) throws ReflectiveOperationException, IOException {
         this.thread = var1;
         Class var2 = var1.getClass();
         this.lock = var2.getMethod("setMicrophoneLocked", boolean.class);
         this.poll = var2.getMethod("pollProcessedAudio", boolean.class);
         this.closed = var2.getMethod("isClosed");
         if ((Boolean)this.closed.invoke(var1)) {
            throw new IOException("Voice chat microphone closed");
         } else {
            try {
               this.lock.invoke(var1, true);
            } catch (ReflectiveOperationException var4) {
               this.close();
               throw var4;
            }
         }
      }

      @Override
      public short[] poll() throws Exception {
         if ((Boolean)this.closed.invoke(this.thread)) {
            throw new IOException("Voice chat microphone disconnected");
         } else {
            return (short[])this.poll.invoke(this.thread, true);
         }
      }

      @Override
      public void close() throws ReflectiveOperationException {
         this.lock.invoke(this.thread, false);
      }
   }
}
