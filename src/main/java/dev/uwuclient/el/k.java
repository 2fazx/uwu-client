package dev.uwuclient.el;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

final class k extends InputStream {
   private static final int[] KBITS = new int[]{0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320};
   private static final int[] RATES = new int[]{44100, 48000, 32000};
   private static final int GIVE_UP = 262144;
   private final InputStream in;
   private final byte[] buf = new byte[16384];
   private int start;
   private int end;
   private final byte[] frame = new byte[2048];
   private int pos;
   private int len;

   k(InputStream var1) {
      this.in = var1;
   }

   static int length(int var0) {
      if ((var0 & -2097152) != -2097152) {
         return -1;
      } else {
         int var1 = var0 >>> 19 & 3;
         int var2 = var0 >>> 17 & 3;
         int var3 = var0 >>> 12 & 15;
         int var4 = var0 >>> 10 & 3;
         return var1 == 3 && var2 == 1 && var3 != 0 && var3 != 15 && var4 != 3 && (var0 & 3) != 2 ? 144000 * KBITS[var3] / RATES[var4] + (var0 >>> 9 & 1) : -1;
      }
   }

   private static boolean alike(int var0, int var1) {
      return (var0 & -128000) == (var1 & -128000) && (var0 >>> 6 & 3) == 3 == ((var1 >>> 6 & 3) == 3);
   }

   private int header(int var1) {
      return (this.buf[var1] & 0xFF) << 24 | (this.buf[var1 + 1] & 0xFF) << 16 | (this.buf[var1 + 2] & 0xFF) << 8 | this.buf[var1 + 3] & 0xFF;
   }

   private void fill(int var1) throws IOException {
      if (this.start + var1 > this.buf.length) {
         System.arraycopy(this.buf, this.start, this.buf, 0, this.end - this.start);
         this.end = this.end - this.start;
         this.start = 0;
      }

      while (this.end - this.start < var1) {
         int var2 = this.in.read(this.buf, this.end, this.buf.length - this.end);
         if (var2 < 0) {
            throw new EOFException("The station ended the stream");
         }

         this.end += var2;
      }
   }

   private void next() throws IOException {
      int var1 = 0;

      do {
         this.fill(4);
         int var2 = this.header(this.start);
         int var3 = length(var2);
         if (var3 > 0) {
            this.fill(var3 + 4);
            int var4 = this.header(this.start + var3);
            if (length(var4) > 0 && alike(var2, var4)) {
               System.arraycopy(this.buf, this.start, this.frame, 0, var3);
               this.start += var3;
               this.pos = 0;
               this.len = var3;
               return;
            }
         }

         this.start++;
      } while (++var1 <= 262144);

      throw new IOException("No MP3 audio in the stream");
   }

   @Override
   public int read() throws IOException {
      if (this.pos == this.len) {
         this.next();
      }

      return this.frame[this.pos++] & 0xFF;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (var3 <= 0) {
         return 0;
      } else {
         if (this.pos == this.len) {
            this.next();
         }

         int var4 = Math.min(var3, this.len - this.pos);
         System.arraycopy(this.frame, this.pos, var1, var2, var4);
         this.pos += var4;
         return var4;
      }
   }

   @Override
   public void close() throws IOException {
      this.in.close();
   }
}
