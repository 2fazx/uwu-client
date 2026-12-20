package dev.uwuclient.e.i;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.FloatByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

final class n {
   private static final Memory CLSID_ENUMERATOR = a.guid("BCDE0395-E52F-467C-8E3D-C4579291692E");
   private static final Memory IID_ENUMERATOR = a.guid("A95664D2-9614-4F35-A746-DE8DB63617E6");
   private static final Memory IID_SESSION_MANAGER = a.guid("77AA99A0-1BD6-484F-8BC7-2C654C9A9B6F");
   private static final Memory IID_SESSION_CONTROL = a.guid("BFB7FF88-7239-4FC9-8FA2-07C950BE9C6D");
   private static final Memory IID_SIMPLE_VOLUME = a.guid("87CE5498-68D6-44E5-9215-6DA47EF883D8");
   private static final Memory IID_METER = a.guid("C02216F6-8C67-4B5B-9D00-D008E73E0064");
   private static final int RENDER = 0;
   private static final int ACTIVE = 1;
   private static final int EXPIRED = 2;
   private Pointer enumerator;
   private final List<n.u> sessions = new ArrayList<>();

   boolean open() {
      return this.enumerator != null;
   }

   void start() throws a.q {
      a.initThread();
      this.enumerator = a.createInstance(CLSID_ENUMERATOR, IID_ENUMERATOR);
   }

   void close() {
      this.releaseSessions();
      a.release(this.enumerator);
      this.enumerator = null;
   }

   boolean found() {
      return !this.sessions.isEmpty();
   }

   private void releaseSessions() {
      for (n.u var2 : this.sessions) {
         a.release(var2.meter());
         a.release(var2.volume());
         a.release(var2.control());
      }

      this.sessions.clear();
   }

   void find(Set<String> var1) throws a.q {
      this.releaseSessions();
      Pointer var2 = this.enumerator;
      if (var2 != null && !var1.isEmpty()) {
         PointerByReference var3 = new PointerByReference();
         a.check(a.call(var2, 3, 0, 1, var3), "EnumAudioEndpoints");
         Pointer var4 = var3.getValue();
         if (var4 != null) {
            try {
               int var5 = a.getInt(var4, 3, "Devices.Count");

               for (int var6 = 0; var6 < var5; var6++) {
                  PointerByReference var7 = new PointerByReference();
                  if (a.call(var4, 4, var6, var7) >= 0 && var7.getValue() != null) {
                     try {
                        this.findOn(var7.getValue(), var1);
                     } finally {
                        a.release(var7.getValue());
                     }
                  }
               }
            } finally {
               a.release(var4);
            }
         }
      }
   }

   private void findOn(Pointer var1, Set<String> var2) throws a.q {
      PointerByReference var3 = new PointerByReference();
      if (a.call(var1, 3, IID_SESSION_MANAGER, 23, null, var3) >= 0 && var3.getValue() != null) {
         Pointer var4 = var3.getValue();

         try {
            Pointer var5 = a.getObject(var4, 5, "GetSessionEnumerator");
            if (var5 != null) {
               try {
                  int var6 = a.getInt(var5, 3, "Sessions.Count");

                  for (int var7 = 0; var7 < var6; var7++) {
                     PointerByReference var8 = new PointerByReference();
                     if (a.call(var5, 4, var7, var8) >= 0 && var8.getValue() != null) {
                        try {
                           this.consider(var8.getValue(), var2);
                        } finally {
                           a.release(var8.getValue());
                        }
                     }
                  }

                  return;
               } finally {
                  a.release(var5);
               }
            }
         } finally {
            a.release(var4);
         }
      }
   }

   private void consider(Pointer var1, Set<String> var2) throws a.q {
      Pointer var3 = a.queryInterface(var1, IID_SESSION_CONTROL);
      boolean var4 = false;

      try {
         if (a.getInt(var3, 3, "Session.State") == 2 || !var2.contains(executable(var3))) {
            return;
         }

         Pointer var5 = a.queryInterface(var3, IID_SIMPLE_VOLUME);
         Pointer var6 = null;

         try {
            var6 = a.queryInterface(var3, IID_METER);
         } catch (a.q var11) {
         }

         this.sessions.add(new n.u(var3, var5, var6));
         var4 = true;
      } finally {
         if (!var4) {
            a.release(var3);
         }
      }
   }

   private static String executable(Pointer var0) {
      PointerByReference var1 = new PointerByReference();
      if (a.call(var0, 12, var1) >= 0) {
         String var2 = a.taskString(var1.getValue()).toLowerCase(Locale.ROOT);
         int var3 = var2.lastIndexOf(".exe");
         if (var3 > 0) {
            int var4 = Math.max(var2.lastIndexOf(92, var3), var2.lastIndexOf(124, var3)) + 1;
            return var2.substring(var4, var3 + 4);
         }
      }

      IntByReference var5 = new IntByReference();
      return a.call(var0, 14, var5) >= 0 && var5.getValue() != 0
         ? ProcessHandle.of(var5.getValue() & 4294967295L)
            .flatMap(var0x -> var0x.info().command())
            .map(var0x -> var0x.substring(Math.max(var0x.lastIndexOf(92), var0x.lastIndexOf(47)) + 1).toLowerCase(Locale.ROOT))
            .orElse("")
         : "";
   }

   boolean alive() throws a.q {
      for (n.u var2 : this.sessions) {
         if (a.getInt(var2.control(), 3, "Session.State") == 2) {
            return false;
         }
      }

      return true;
   }

   float volume() throws a.q {
      if (this.sessions.isEmpty()) {
         return -1.0F;
      } else {
         FloatByReference var1 = new FloatByReference();
         a.check(a.call(this.sessions.getFirst().volume(), 4, var1), "GetMasterVolume");
         return var1.getValue();
      }
   }

   boolean muted() throws a.q {
      return this.sessions.isEmpty() ? false : a.getInt(this.sessions.getFirst().volume(), 6, "GetMute") != 0;
   }

   void setVolume(float var1) throws a.q {
      float var2 = Math.max(0.0F, Math.min(1.0F, var1));

      for (n.u var4 : this.sessions) {
         a.check(a.call(var4.volume(), 3, var2, null), "SetMasterVolume");
      }
   }

   void setMuted(boolean var1) throws a.q {
      for (n.u var3 : this.sessions) {
         a.check(a.call(var3.volume(), 5, var1 ? 1 : 0, null), "SetMute");
      }
   }

   float peak() throws a.q {
      float var1 = 0.0F;
      FloatByReference var2 = new FloatByReference();

      for (n.u var4 : this.sessions) {
         if (var4.meter() != null && a.call(var4.meter(), 3, var2) >= 0) {
            var1 = Math.max(var1, var2.getValue());
         }
      }

      return var1;
   }

   private record u(Pointer control, Pointer volume, Pointer meter) {
   }
}
