package net.uwuclient.offline;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.Proxy.Type;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class OfflineNetwork implements PreLaunchEntrypoint {
   private static final AtomicBoolean INSTALLED = new AtomicBoolean(false);

   public void onPreLaunch() {
      install();
   }

   public static void install() {
      if (INSTALLED.compareAndSet(false, true)) {
         ProxySelector.setDefault(new ProxySelector() {
            @Override
            public List<Proxy> select(URI var1) {
               if (var1 == null) {
                  return List.of(Proxy.NO_PROXY);
               } else {
                  String var2 = var1.getScheme();
                  if (var2 != null && (var2.equalsIgnoreCase("http") || var2.equalsIgnoreCase("https"))) {
                     String var3 = var1.getHost();
                     if (var3 == null) {
                        return List.of(Proxy.NO_PROXY);
                     } else {
                        String var4 = var3.toLowerCase(Locale.ROOT);
                        return !var4.equals("uwuclient.com") && !var4.endsWith(".uwuclient.com") ? List.of(Proxy.NO_PROXY) : OfflineNetwork.blocked();
                     }
                  } else {
                     return List.of(Proxy.NO_PROXY);
                  }
               }
            }

            @Override
            public void connectFailed(URI var1, SocketAddress var2, IOException var3) {
            }
         });
      }
   }

   private static List<Proxy> blocked() {
      return List.of(new Proxy(Type.HTTP, new InetSocketAddress(InetAddress.getLoopbackAddress(), 1)));
   }
}
