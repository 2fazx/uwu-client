package dev.uwuclient.e.i;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.ByteByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import java.util.Locale;

final class a {
   static final int S_OK = 0;
   static final int S_FALSE = 1;
   private static final int CHANGED_MODE = -2147417850;
   static final Memory IID_ASYNC_INFO = guid("00000036-0000-0000-C000-000000000046");
   static final Memory IID_STREAM = guid("0000000C-0000-0000-C000-000000000046");
   private static final NativeLibrary COMBASE = NativeLibrary.getInstance("combase");
   private static final NativeLibrary OLE32 = NativeLibrary.getInstance("ole32");
   private static final NativeLibrary KERNEL32 = NativeLibrary.getInstance("kernel32");
   private static final NativeLibrary SHCORE = NativeLibrary.getInstance("shcore");
   private static final Function RO_INITIALIZE = COMBASE.getFunction("RoInitialize", 63);
   private static final Function RO_GET_ACTIVATION_FACTORY = COMBASE.getFunction("RoGetActivationFactory", 63);
   private static final Function CREATE_STRING = COMBASE.getFunction("WindowsCreateString", 63);
   private static final Function DELETE_STRING = COMBASE.getFunction("WindowsDeleteString", 63);
   private static final Function STRING_BUFFER = COMBASE.getFunction("WindowsGetStringRawBuffer", 63);
   private static final Function CO_CREATE_INSTANCE = OLE32.getFunction("CoCreateInstance", 63);
   private static final Function CO_TASK_MEM_FREE = OLE32.getFunction("CoTaskMemFree", 63);
   private static final Function PRECISE_TIME = KERNEL32.getFunction("GetSystemTimePreciseAsFileTime", 63);
   private static final Function STREAM_OVER_RANDOM_ACCESS = SHCORE.getFunction("CreateStreamOverRandomAccessStream", 63);

   private a() {
   }

   static void initThread() throws a.q {
      int var0 = RO_INITIALIZE.invokeInt(new Object[]{1});
      if (var0 < 0 && var0 != -2147417850) {
         throw new a.q("RoInitialize", var0);
      }
   }

   static Pointer activationFactory(String var0, Memory var1) throws a.q {
      Pointer var2 = hstring(var0);

      Pointer var4;
      try {
         PointerByReference var3 = new PointerByReference();
         check(RO_GET_ACTIVATION_FACTORY.invokeInt(new Object[]{var2, var1, var3}), "RoGetActivationFactory " + var0);
         var4 = nonNull(var3.getValue(), "RoGetActivationFactory " + var0);
      } finally {
         deleteString(var2);
      }

      return var4;
   }

   static Pointer createInstance(Memory var0, Memory var1) throws a.q {
      PointerByReference var2 = new PointerByReference();
      check(CO_CREATE_INSTANCE.invokeInt(new Object[]{var0, null, 23, var1, var2}), "CoCreateInstance");
      return nonNull(var2.getValue(), "CoCreateInstance");
   }

   static int call(Pointer var0, int var1, Object... var2) {
      Pointer var3 = var0.getPointer(0L).getPointer((long)var1 * Native.POINTER_SIZE);
      Object[] var4 = new Object[var2.length + 1];
      var4[0] = var0;
      System.arraycopy(var2, 0, var4, 1, var2.length);
      return Function.getFunction(var3, 63).invokeInt(var4);
   }

   static void check(int var0, String var1) throws a.q {
      if (var0 < 0) {
         throw new a.q(var1, var0);
      }
   }

   private static Pointer nonNull(Pointer var0, String var1) throws a.q {
      if (var0 == null) {
         throw new a.q(var1 + " returned null", -2147467261);
      } else {
         return var0;
      }
   }

   static void release(Pointer var0) {
      if (var0 != null) {
         call(var0, 2);
      }
   }

   static Pointer queryInterface(Pointer var0, Memory var1) throws a.q {
      PointerByReference var2 = new PointerByReference();
      check(call(var0, 0, var1, var2), "QueryInterface");
      return nonNull(var2.getValue(), "QueryInterface");
   }

   static Pointer getObject(Pointer var0, int var1, String var2) throws a.q {
      PointerByReference var3 = new PointerByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static Pointer getRequired(Pointer var0, int var1, String var2) throws a.q {
      return nonNull(getObject(var0, var1, var2), var2);
   }

   static int getInt(Pointer var0, int var1, String var2) throws a.q {
      IntByReference var3 = new IntByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static long getLong(Pointer var0, int var1, String var2) throws a.q {
      LongByReference var3 = new LongByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static boolean getBoolean(Pointer var0, int var1, String var2) throws a.q {
      ByteByReference var3 = new ByteByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue() != 0;
   }

   static String getString(Pointer var0, int var1, String var2) throws a.q {
      PointerByReference var3 = new PointerByReference();
      check(call(var0, var1, var3), var2);
      Pointer var4 = var3.getValue();

      String var5;
      try {
         var5 = string(var4);
      } finally {
         deleteString(var4);
      }

      return var5;
   }

   static int getReferenceInt(Pointer var0, int var1, String var2, int var3) throws a.q {
      Pointer var4 = getObject(var0, var1, var2);
      if (var4 == null) {
         return var3;
      } else {
         int var5;
         try {
            var5 = getInt(var4, 6, var2 + ".Value");
         } finally {
            release(var4);
         }

         return var5;
      }
   }

   static int getReferenceBoolean(Pointer var0, int var1, String var2) throws a.q {
      Pointer var3 = getObject(var0, var1, var2);
      if (var3 == null) {
         return -1;
      } else {
         int var4;
         try {
            var4 = getBoolean(var3, 6, var2 + ".Value") ? 1 : 0;
         } finally {
            release(var3);
         }

         return var4;
      }
   }

   static Pointer awaitObject(Pointer var0, long var1, String var3) throws a.q {
      Pointer var5;
      try {
         waitFor(var0, var1, var3);
         PointerByReference var4 = new PointerByReference();
         check(call(var0, 8, var4), var3 + " results");
         var5 = var4.getValue();
      } finally {
         release(var0);
      }

      return var5;
   }

   static boolean awaitBoolean(Pointer var0, long var1, String var3) throws a.q {
      boolean var5;
      try {
         waitFor(var0, var1, var3);
         ByteByReference var4 = new ByteByReference();
         check(call(var0, 8, var4), var3 + " results");
         var5 = var4.getValue() != 0;
      } finally {
         release(var0);
      }

      return var5;
   }

   private static void waitFor(Pointer var0, long var1, String var3) throws a.q {
      Pointer var4 = queryInterface(var0, IID_ASYNC_INFO);

      try {
         long var5 = System.nanoTime() + var1 * 1000000L;
         IntByReference var7 = new IntByReference();
         int var8 = 0;

         while (true) {
            check(call(var4, 7, var7), var3 + " status");
            int var9 = var7.getValue();
            if (var9 == 1) {
               return;
            }

            if (var9 == 2 || var9 == 3) {
               IntByReference var10 = new IntByReference();
               call(var4, 8, var10);
               throw new a.q(var3, var9 == 2 ? -2147023673 : var10.getValue());
            }

            if (System.nanoTime() > var5) {
               call(var4, 9);
               throw new a.q(var3 + " (timed out)", -2147023436);
            }

            if (var8 < 20) {
               Thread.onSpinWait();
            } else {
               try {
                  Thread.sleep(1L);
               } catch (InterruptedException var14) {
                  Thread.currentThread().interrupt();
                  call(var4, 9);
                  throw new a.q(var3 + " (interrupted)", -2147023673);
               }
            }

            var8++;
         }
      } finally {
         release(var4);
      }
   }

   static Memory guid(String var0) {
      String var1 = var0.replace("-", "");
      Memory var2 = new Memory(16L);
      var2.setInt(0L, (int)Long.parseLong(var1.substring(0, 8), 16));
      var2.setShort(4L, (short)Integer.parseInt(var1.substring(8, 12), 16));
      var2.setShort(6L, (short)Integer.parseInt(var1.substring(12, 16), 16));

      for (int var3 = 0; var3 < 8; var3++) {
         var2.setByte(8 + var3, (byte)Integer.parseInt(var1.substring(16 + var3 * 2, 18 + var3 * 2), 16));
      }

      return var2;
   }

   static Pointer hstring(String var0) throws a.q {
      char[] var1 = var0.toCharArray();
      Memory var2 = new Memory((var1.length + 1) * 2L);
      var2.write(0L, var1, 0, var1.length);
      var2.setChar(var1.length * 2L, '\u0000');
      PointerByReference var3 = new PointerByReference();
      check(CREATE_STRING.invokeInt(new Object[]{var2, var1.length, var3}), "WindowsCreateString");
      return var3.getValue();
   }

   static String string(Pointer var0) {
      if (var0 == null) {
         return "";
      } else {
         IntByReference var1 = new IntByReference();
         Pointer var2 = STRING_BUFFER.invokePointer(new Object[]{var0, var1});
         return var2 != null && var1.getValue() > 0 ? new String(var2.getCharArray(0L, var1.getValue())) : "";
      }
   }

   static void deleteString(Pointer var0) {
      if (var0 != null) {
         DELETE_STRING.invokeInt(new Object[]{var0});
      }
   }

   static String taskString(Pointer var0) {
      if (var0 == null) {
         return "";
      } else {
         String var1;
         try {
            var1 = var0.getWideString(0L);
         } finally {
            CO_TASK_MEM_FREE.invoke(new Object[]{var0});
         }

         return var1;
      }
   }

   static long preciseFileTime() {
      LongByReference var0 = new LongByReference();
      PRECISE_TIME.invoke(new Object[]{var0});
      return var0.getValue();
   }

   static Pointer streamOver(Pointer var0) throws a.q {
      PointerByReference var1 = new PointerByReference();
      check(STREAM_OVER_RANDOM_ACCESS.invokeInt(new Object[]{var0, IID_STREAM, var1}), "CreateStreamOverRandomAccessStream");
      return nonNull(var1.getValue(), "CreateStreamOverRandomAccessStream");
   }

   static final class q extends Exception {
      final int hr;

      q(String var1, int var2) {
         super(String.format(Locale.ROOT, "%s failed: 0x%08X", var1, var2));
         this.hr = var2;
      }
   }
}
