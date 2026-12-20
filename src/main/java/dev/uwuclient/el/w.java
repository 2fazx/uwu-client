package dev.uwuclient.el;

import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.function.Consumer;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

final class w implements Closeable {
   private static final int CONNECT_TIMEOUT = 8000;
   private static final int READ_TIMEOUT = 12000;
   private static final String AGENT = "RadioPlayer/1.0";
   private final Socket socket;
   private final InputStream audio;

   private w(Socket var1, InputStream var2) {
      this.socket = var1;
      this.audio = var2;
   }

   InputStream audio() {
      return this.audio;
   }

   static w open(String var0, Consumer<String> var1) throws IOException {
      URI var2;
      try {
         var2 = URI.create(var0);
      } catch (IllegalArgumentException var24) {
         throw new IOException("Not a web address: " + var0);
      }

      for (int var3 = 0; var3 < 6; var3++) {
         String var4 = var2.getScheme() == null ? "" : var2.getScheme().toLowerCase(Locale.ROOT);
         boolean var5 = var4.equals("https");
         if (!var5 && !var4.equals("http") || var2.getHost() == null) {
            throw new IOException("Not a web address: " + var2);
         }

         String var6 = var2.getHost();
         int var7 = var2.getPort() > 0 ? var2.getPort() : (var5 ? 443 : 80);
         Socket var8 = new Socket();

         try {
            var8.connect(new InetSocketAddress(var6, var7), 8000);
            var8.setSoTimeout(12000);
            if (var5) {
               SSLSocket var9 = (SSLSocket)((SSLSocketFactory)SSLSocketFactory.getDefault()).createSocket((Socket)var8, var6, var7, true);
               SSLParameters var10 = var9.getSSLParameters();
               var10.setEndpointIdentificationAlgorithm("HTTPS");
               var9.setSSLParameters(var10);
               var9.startHandshake();
               var8 = var9;
            }

            String var26 = var2.getRawPath() != null && !var2.getRawPath().isEmpty() ? var2.getRawPath() : "/";
            if (var2.getRawQuery() != null) {
               var26 = var26 + "?" + var2.getRawQuery();
            }

            String var27 = "GET "
               + var26
               + " HTTP/1.0\r\nHost: "
               + var6
               + (var2.getPort() > 0 ? ":" + var2.getPort() : "")
               + "\r\nUser-Agent: RadioPlayer/1.0\r\nAccept: */*\r\nIcy-MetaData: 1\r\nConnection: close\r\n\r\n";
            OutputStream var11 = var8.getOutputStream();
            var11.write(var27.getBytes(StandardCharsets.ISO_8859_1));
            var11.flush();
            BufferedInputStream var12 = new BufferedInputStream(var8.getInputStream(), 16384);
            String var13 = line(var12);
            String[] var14 = var13.split(" +");
            int var15 = var14.length > 1 && var14[1].matches("\\d{3}") ? Integer.parseInt(var14[1]) : 0;
            HashMap<String, String> var16 = new HashMap<>();

            for (String var17 = line(var12); !var17.isEmpty(); var17 = line(var12)) {
               int var18 = var17.indexOf(58);
               if (var18 > 0) {
                  var16.put(var17.substring(0, var18).strip().toLowerCase(Locale.ROOT), var17.substring(var18 + 1).strip());
               }
            }

            String var28 = (String)var16.get("location");
            if (var15 < 300 || var15 >= 400 || var28 == null) {
               if (var15 != 200) {
                  throw new IOException("The station answered " + (var13.isEmpty() ? "nothing" : var13));
               }

               String var29 = var16.getOrDefault("content-type", "").toLowerCase(Locale.ROOT);
               if (!var29.contains("aac") && !var29.contains("ogg") && !var29.contains("mpegurl") && !var29.contains("html")) {
                  InputStream var19 = "chunked".equalsIgnoreCase((String)var16.get("transfer-encoding")) ? new w.h(var12) : var12;
                  int var20 = 0;

                  try {
                     var20 = Integer.parseInt(var16.getOrDefault("icy-metaint", "0").strip());
                  } catch (NumberFormatException var22) {
                  }

                  return new w((Socket)var8, (InputStream)(var20 > 0 ? new w.e((InputStream)var19, var20, var1) : var19));
               }

               throw new IOException("Not an MP3 stream (" + var29 + ")");
            }

            var8.close();

            try {
               var2 = var2.resolve(var28.replace(" ", "%20"));
            } catch (IllegalArgumentException var23) {
               throw new IOException("The station sent a broken address");
            }
         } catch (RuntimeException | IOException var25) {
            var8.close();
            throw var25;
         }
      }

      throw new IOException("Too many redirects");
   }

   private static String line(InputStream var0) throws IOException {
      StringBuilder var1 = new StringBuilder();

      while (true) {
         int var2 = var0.read();
         if (var2 < 0) {
            if (var1.isEmpty()) {
               throw new EOFException("The station closed the connection");
            }
            break;
         }

         if (var2 == 10) {
            break;
         }

         if (var2 != 13) {
            var1.append((char)var2);
         }

         if (var1.length() > 8192) {
            throw new IOException("The station's answer is too long");
         }
      }

      return var1.toString();
   }

   @Override
   public void close() throws IOException {
      this.socket.close();
   }

   static String title(byte[] var0, int var1) {
      int var2 = var1;

      while (var2 > 0 && var0[var2 - 1] == 0) {
         var2--;
      }

      String var3;
      try {
         var3 = StandardCharsets.UTF_8
            .newDecoder()
            .onMalformedInput(CodingErrorAction.REPORT)
            .onUnmappableCharacter(CodingErrorAction.REPORT)
            .decode(ByteBuffer.wrap(var0, 0, var2))
            .toString();
      } catch (CharacterCodingException var7) {
         var3 = new String(var0, 0, var2, StandardCharsets.ISO_8859_1);
      }

      int var4 = var3.indexOf("StreamTitle='");
      if (var4 < 0) {
         return null;
      } else {
         int var5 = var4 + "StreamTitle='".length();
         int var6 = var3.indexOf("';", var5);
         if (var6 < 0) {
            var6 = Math.max(var5, var3.lastIndexOf(39));
         }

         return var3.substring(var5, var6).strip();
      }
   }

   private static final class e extends InputStream {
      private final InputStream in;
      private final int every;
      private final Consumer<String> titles;
      private final byte[] meta = new byte[4080];
      private int left;

      e(InputStream var1, int var2, Consumer<String> var3) {
         this.in = var1;
         this.every = var2;
         this.titles = var3;
         this.left = var2;
      }

      private void metadata() throws IOException {
         int var1 = this.in.read();
         if (var1 < 0) {
            throw new EOFException("The station ended the stream");
         } else {
            var1 *= 16;
            int var2 = 0;

            while (var2 < var1) {
               int var3 = this.in.read(this.meta, var2, var1 - var2);
               if (var3 < 0) {
                  throw new EOFException("The station ended the stream");
               }

               var2 += var3;
            }

            if (var1 > 0) {
               String var5 = w.title(this.meta, var1);
               if (var5 != null) {
                  this.titles.accept(var5);
               }
            }

            this.left = this.every;
         }
      }

      @Override
      public int read() throws IOException {
         if (this.left == 0) {
            this.metadata();
         }

         int var1 = this.in.read();
         if (var1 >= 0) {
            this.left--;
         }

         return var1;
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         if (var3 <= 0) {
            return 0;
         } else {
            if (this.left == 0) {
               this.metadata();
            }

            int var4 = this.in.read(var1, var2, Math.min(var3, this.left));
            if (var4 > 0) {
               this.left -= var4;
            }

            return var4;
         }
      }
   }

   private static final class h extends InputStream {
      private final InputStream in;
      private int left;
      private boolean started;
      private boolean done;

      h(InputStream var1) {
         this.in = var1;
      }

      private boolean next() throws IOException {
         if (this.done) {
            return false;
         } else {
            if (this.started) {
               w.line(this.in);
            }

            this.started = true;
            String var1 = w.line(this.in);
            int var2 = var1.indexOf(59);

            try {
               this.left = Integer.parseInt((var2 >= 0 ? var1.substring(0, var2) : var1).strip(), 16);
            } catch (NumberFormatException var4) {
               throw new IOException("A broken chunk from the station");
            }

            if (this.left == 0) {
               this.done = true;
               return false;
            } else {
               return true;
            }
         }
      }

      @Override
      public int read() throws IOException {
         if (this.left == 0 && !this.next()) {
            return -1;
         } else {
            int var1 = this.in.read();
            if (var1 >= 0) {
               this.left--;
            }

            return var1;
         }
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         if (var3 <= 0) {
            return 0;
         } else if (this.left == 0 && !this.next()) {
            return -1;
         } else {
            int var4 = this.in.read(var1, var2, Math.min(var3, this.left));
            if (var4 > 0) {
               this.left -= var4;
            }

            return var4;
         }
      }
   }
}
