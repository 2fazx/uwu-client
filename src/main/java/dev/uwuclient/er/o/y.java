package dev.uwuclient.er.o;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class y {
   public static final String PRELOAD = " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~áàâäãåçéèêëíìîïñóòôöõúùûüýÿÁÀÂÄÃÅÇÉÈÊËÍÌÎÏÑÓÒÔÖÕÚÙÛÜÝ€£¥©®°±×÷·•–—…‘’“”«»→←↑↓";
   public static final w ATLAS = new w();
   private static final ExecutorService WORKERS = Executors.newFixedThreadPool(2, new y.z());
   public static q REGULAR;
   public static q MEDIUM;
   public static q SEMIBOLD;
   public static q BOLD;
   public static q ICONS;
   private static boolean loaded;

   private y() {
   }

   public static void load() {
      if (!loaded) {
         loaded = true;

         try {
            REGULAR = font("Inter Regular", "inter-regular.ttf");
            MEDIUM = font("Inter Medium", "inter-medium.ttf");
            SEMIBOLD = font("Inter SemiBold", "inter-semibold.ttf");
            BOLD = font("Inter Bold", "inter-bold.ttf");
            ICONS = font("Lucide", "lucide.ttf");
         } catch (IOException var4) {
            throw new IllegalStateException("uwu client: failed to load fonts", var4);
         }

         for (q var3 : new q[]{MEDIUM, SEMIBOLD, REGULAR, BOLD}) {
            var3.preload(
               " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~áàâäãåçéèêëíìîïñóòôöõúùûüýÿÁÀÂÄÃÅÇÉÈÊËÍÌÎÏÑÓÒÔÖÕÚÙÛÜÝ€£¥©®°±×÷·•–—…‘’“”«»→←↑↓"
            );
         }

         j.load();
      }
   }

   private static q font(String var0, String var1) throws IOException {
      return new q(var0, "assets/uwuclient/fonts/" + var1, ATLAS, WORKERS);
   }

   private static final class z implements ThreadFactory {
      private final AtomicInteger counter = new AtomicInteger();

      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, "uwu client Glyph Worker #" + this.counter.incrementAndGet());
         var2.setDaemon(true);
         var2.setPriority(4);
         return var2;
      }
   }
}
