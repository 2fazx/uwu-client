package dev.uwuclient.el.b;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import javax.sound.sampled.AudioFormat;

public final class v extends FilterInputStream {
   private y.l soundData;
   private int index;
   private AudioFormat audioFormat;

   public v(InputStream var1) throws IOException {
      super(Objects.requireNonNull(var1, "The specified InputStream must be non-null!"));
      this.soundData = y.init(var1);
      if (this.soundData == null) {
         throw new IOException("No MPEG data in the specified input stream!");
      }
   }

   @Override
   public int read() throws IOException {
      if (this.index == -1) {
         return -1;
      } else if (this.index == this.soundData.samplesBuffer.length) {
         if (!y.decodeFrame(this.soundData)) {
            this.index = -1;
            this.soundData.samplesBuffer = null;
            return -1;
         } else {
            this.index = 1;
            return this.soundData.samplesBuffer[0] & 0xFF;
         }
      } else {
         return this.soundData.samplesBuffer[this.index++] & 0xFF;
      }
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.read(var1, 0, var1.length);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var2 >= 0 && var3 >= 0 && var3 <= var1.length - var2) {
         if (var3 == 0) {
            return 0;
         } else if (this.index == -1) {
            return -1;
         } else {
            int var4 = var3;

            while (var3 > 0) {
               if (this.index == this.soundData.samplesBuffer.length) {
                  if (!y.decodeFrame(this.soundData)) {
                     this.index = -1;
                     this.soundData.samplesBuffer = null;
                     return var4 == var3 ? -1 : var4 - var3;
                  }

                  this.index = 0;
               }

               int var5 = this.soundData.samplesBuffer.length - this.index;
               if (var5 > 0) {
                  if (var5 >= var3) {
                     System.arraycopy(this.soundData.samplesBuffer, this.index, var1, var2, var3);
                     this.index += var3;
                     return var4;
                  }

                  System.arraycopy(this.soundData.samplesBuffer, this.index, var1, var2, var5);
                  var2 += var5;
                  var3 -= var5;
                  this.index = this.soundData.samplesBuffer.length;
               }
            }

            throw new IllegalStateException("Shouldn't happen (internal error)");
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public long skip(long var1) throws IOException {
      return super.skip(var1);
   }

   @Override
   public int available() throws IOException {
      return this.soundData.samplesBuffer == null ? 0 : this.soundData.samplesBuffer.length - this.index;
   }

   @Override
   public void close() throws IOException {
      if (this.in != null) {
         this.in.close();
         this.in = null;
         this.soundData.samplesBuffer = null;
      }

      this.index = -1;
   }

   @Override
   public synchronized void mark(int var1) {
      super.mark(var1);
   }

   @Override
   public synchronized void reset() throws IOException {
      throw new IOException("mark/reset not supported");
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   public int decodeFullyInto(OutputStream var1) throws IOException {
      Objects.requireNonNull(var1);
      if (this.index == -1) {
         return 0;
      } else {
         int var2 = this.soundData.samplesBuffer.length - this.index;
         if (var2 > 0) {
            var1.write(this.soundData.samplesBuffer, this.index, var2);
         }

         int var3;
         for (var3 = var2; !y.decodeFrame(this.soundData); var3 += this.soundData.samplesBuffer.length) {
            var1.write(this.soundData.samplesBuffer);
         }

         this.soundData.samplesBuffer = null;
         this.index = -1;
         return var3;
      }
   }

   public int getSamplingFrequency() {
      return this.soundData.frequency;
   }

   public boolean isStereo() {
      return this.soundData.stereo == 1;
   }

   public AudioFormat getAudioFormat() {
      if (this.audioFormat == null) {
         this.audioFormat = new AudioFormat(this.getSamplingFrequency(), 16, this.isStereo() ? 2 : 1, true, false);
      }

      return this.audioFormat;
   }
}
