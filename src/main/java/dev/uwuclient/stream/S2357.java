package dev.uwuclient.stream;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import java.nio.IntBuffer;
import java.util.Locale;
import net.minecraft.class_1041;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWNativeWin32;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.opengl.GL45C;
import org.lwjgl.opengl.WGL;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.windows.GDI32;
import org.lwjgl.system.windows.PIXELFORMATDESCRIPTOR;
import org.lwjgl.system.windows.User32;

final class S2357 {
   static final boolean VISIBLE_TO_CAPTURE = Boolean.getBoolean("uwuclient.stream.visible");
   static final boolean SWAP = Boolean.getBoolean("uwuclient.stream.swap");
   private static final int GWL_EXSTYLE = -20;
   private static final int GWLP_HWNDPARENT = -8;
   private static final long WS_EX_TRANSPARENT = 32L;
   private static final long WS_EX_TOOLWINDOW = 128L;
   private static final long WS_EX_APPWINDOW = 262144L;
   private static final long WS_EX_LAYERED = 524288L;
   private static final long WS_EX_NOACTIVATE = 134217728L;
   private static final long CLICK_THROUGH = 134742176L;
   private static final int LWA_ALPHA = 2;
   private static final int WDA_EXCLUDEFROMCAPTURE = 17;
   private final long handle;
   private final long hwnd;
   private final long dc;
   private int x = Integer.MIN_VALUE;
   private int y = Integer.MIN_VALUE;
   private int width;
   private int height;
   private boolean shown;
   private static final int CHECKED_FIRST = 5;
   private static final int CHECK_EVERY = 240;
   private int blits;
   static boolean flush = !"false".equals(System.getProperty("uwuclient.stream.flush"));
   static boolean dsaAllowed;
   private static long timeSwitch;
   private static long timeDraw;
   private static long timeFlush;
   private static long timeBack;
   private static long timedBlits;

   private S2357(long var1, long var3, long var5) {
      this.handle = var1;
      this.hwnd = var3;
      this.dc = var5;
   }

   static S2357 open(class_1041 var0) {
      if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")) {
         throw new IllegalStateException("Works on Windows only");
      } else {
         long var1 = GLFWNativeWin32.glfwGetWin32Window(var0.method_4490());
         long var3 = WGL.wglGetCurrentDC();
         if (var1 != 0L && var3 != 0L && WGL.wglGetCurrentContext() != 0L) {
            int[] var5 = rect(var0.method_4490());
            GLFW.glfwDefaultWindowHints();
            GLFW.glfwWindowHint(139265, 0);
            GLFW.glfwWindowHint(131076, 0);
            GLFW.glfwWindowHint(131077, 0);
            GLFW.glfwWindowHint(131073, 0);
            GLFW.glfwWindowHint(131084, 0);
            GLFW.glfwWindowHint(131075, 0);
            GLFW.glfwWindowHint(131078, 0);
            GLFW.glfwWindowHint(131085, 1);
            long var6 = GLFW.glfwCreateWindow(Math.max(1, var5[2]), Math.max(1, var5[3]), "", 0L, 0L);
            GLFW.glfwDefaultWindowHints();
            if (var6 == 0L) {
               throw new IllegalStateException("The window could not be made");
            } else {
               try {
                  long var8 = GLFWNativeWin32.glfwGetWin32Window(var6);
                  if (var8 == 0L) {
                     throw new IllegalStateException("The window has no Windows handle");
                  } else {
                     clickThrough(var8);
                     if (!VISIBLE_TO_CAPTURE) {
                        long var10 = User32.getLibrary().getFunctionAddress("SetWindowDisplayAffinity");
                        if (var10 == 0L || JNI.callPI(var8, 17, var10) == 0) {
                           throw new IllegalStateException("Windows cannot hide this window from recordings (Windows 10 version 2004 or newer is needed)");
                        }
                     }

                     User32.SetWindowLongPtr(var8, -8, var1);
                     long var13 = User32.GetDC(var8);
                     if (var13 != 0L && samePixels(var3, var13)) {
                        qo.LOGGER.info("Stream Pro: window made ({})", VISIBLE_TO_CAPTURE ? "not hidden from recordings: test" : "hidden from recordings");
                        return new S2357(var6, var8, var13);
                     } else {
                        throw new IllegalStateException("The game cannot draw into the window");
                     }
                  }
               } catch (RuntimeException var12) {
                  GLFW.glfwDestroyWindow(var6);
                  throw var12;
               }
            }
         } else {
            throw new IllegalStateException("The game's window is not ready");
         }
      }
   }

   private static boolean samePixels(long var0, long var2) {
      int var4 = GDI32.GetPixelFormat(var0);
      if (var4 <= 0) {
         return false;
      } else if (GDI32.GetPixelFormat(var2) == var4) {
         return true;
      } else {
         MemoryStack var5 = MemoryStack.stackPush();

         boolean var10;
         label51: {
            try {
               PIXELFORMATDESCRIPTOR var6 = PIXELFORMATDESCRIPTOR.calloc(var5);
               if (GDI32.DescribePixelFormat(var0, var4, var6) == 0) {
                  var10 = false;
                  break label51;
               }

               var10 = GDI32.SetPixelFormat(var2, var4, var6);
            } catch (Throwable var9) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var5 != null) {
               var5.close();
            }

            return var10;
         }

         if (var5 != null) {
            var5.close();
         }

         return var10;
      }
   }

   private static void clickThrough(long var0) {
      long var2 = User32.GetWindowLongPtr(var0, -20);
      long var4 = (var2 | 134742176L) & -262145L;
      if (var2 != var4) {
         User32.SetWindowLongPtr(var0, -20, var4);
         User32.SetLayeredWindowAttributes(var0, 0, (byte)-1, 2);
      }
   }

   void close() {
      try {
         User32.ReleaseDC(this.hwnd, this.dc);
      } catch (RuntimeException var2) {
         qo.LOGGER.warn("Stream Pro: the window did not close cleanly", var2);
      }

      GLFW.glfwDestroyWindow(this.handle);
   }

   void follow(class_1041 var1) {
      int[] var2 = rect(var1.method_4490());
      if (var2[2] > 0 && var2[3] > 0) {
         if (var2[0] != this.x || var2[1] != this.y) {
            this.x = var2[0];
            this.y = var2[1];
            GLFW.glfwSetWindowPos(this.handle, this.x, this.y);
         }

         if (var2[2] != this.width || var2[3] != this.height) {
            this.width = var2[2];
            this.height = var2[3];
            GLFW.glfwSetWindowSize(this.handle, this.width, this.height);
         }

         if (!this.shown) {
            clickThrough(this.hwnd);
            GLFW.glfwShowWindow(this.handle);
            this.shown = true;
         }
      }
   }

   boolean shown() {
      return this.shown;
   }

   boolean blit(CommandEncoder var1, GpuTextureView var2) {
      if (this.shown && this.width > 0 && this.height > 0) {
         long var3 = WGL.wglGetCurrentContext();
         long var5 = WGL.wglGetCurrentDC();
         if (var3 != 0L && var5 != 0L) {
            boolean var7 = this.blits < 5 || this.blits % 240 == 0;
            this.blits++;
            long var8 = System.nanoTime();
            if (!WGL.wglMakeCurrent(this.dc, var3)) {
               throw new IllegalStateException("OpenGL cannot draw into the window");
            } else {
               long var10 = System.nanoTime();
               long var12 = var10;
               long var14 = var10;
               String var16 = null;

               try {
                  if (var7) {
                     clearErrors();
                  }

                  if (!SWAP && !drawToFront(true)) {
                     var16 = "the graphics driver does not let it draw into the window's visible buffer";
                  } else {
                     var1.presentTexture(var2);
                     if (!SWAP) {
                        drawToFront(false);
                     }
                  }

                  var12 = System.nanoTime();
                  if (var16 == null) {
                     if (SWAP) {
                        GDI32.SwapBuffers(this.dc);
                     } else if (flush) {
                        GL11C.glFlush();
                     }

                     if (var7) {
                        int var17 = GL11C.glGetError();
                        if (var17 != 0) {
                           var16 = "OpenGL error 0x" + Integer.toHexString(var17) + " while drawing into the window";
                        }
                     }
                  }

                  var14 = System.nanoTime();
               } finally {
                  WGL.wglMakeCurrent(var5, var3);
                  long var20 = System.nanoTime();
                  timeSwitch += var10 - var8;
                  timeDraw += var12 - var10;
                  timeFlush += var14 - var12;
                  timeBack += var20 - var14;
                  timedBlits++;
               }

               if (var16 != null) {
                  throw new IllegalStateException(var16);
               } else {
                  return true;
               }
            }
         } else {
            throw new IllegalStateException("No OpenGL context");
         }
      } else {
         return false;
      }
   }

   private static void clearErrors() {
      int var0 = 0;

      while (var0 < 16 && GL11C.glGetError() != 0) {
         var0++;
      }
   }

   static String timings() {
      double var0 = Math.max(1L, timedBlits) * 1000000.0;
      String var2 = String.format(
         Locale.ROOT,
         "switch %.3f, draw %.3f, flush %.3f, back %.3f ms%s",
         timeSwitch / var0,
         timeDraw / var0,
         timeFlush / var0,
         timeBack / var0,
         dsaAllowed ? ", DSA (test)" : ""
      );
      timedBlits = 0L;
      timeBack = 0L;
      timeFlush = 0L;
      timeDraw = 0L;
      timeSwitch = 0L;
      return var2;
   }

   private static boolean drawToFront(boolean var0) {
      int var1 = var0 ? 1028 : 1029;
      if (dsaAllowed && GL.getCapabilities().glNamedFramebufferDrawBuffer != 0L) {
         GL45C.glNamedFramebufferDrawBuffer(0, var1);
         return true;
      } else {
         int var2 = GL11C.glGetInteger(36006);
         if (var2 != 0) {
            GL30C.glBindFramebuffer(36009, 0);
         }

         GL11C.glDrawBuffer(var1);
         int var3 = GL11C.glGetInteger(3073);
         if (var2 != 0) {
            GL30C.glBindFramebuffer(36009, var2);
         }

         return var3 == var1 || var3 == (var0 ? 1024 : 1026);
      }
   }

   private static int[] rect(long var0) {
      MemoryStack var2 = MemoryStack.stackPush();

      int[] var6;
      try {
         IntBuffer var3 = var2.mallocInt(1);
         IntBuffer var4 = var2.mallocInt(1);
         int[] var5 = new int[4];
         GLFW.glfwGetWindowPos(var0, var3, var4);
         var5[0] = var3.get(0);
         var5[1] = var4.get(0);
         GLFW.glfwGetWindowSize(var0, var3, var4);
         var5[2] = var3.get(0);
         var5[3] = var4.get(0);
         var6 = var5;
      } catch (Throwable var8) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var2 != null) {
         var2.close();
      }

      return var6;
   }

   long hwnd() {
      return this.hwnd;
   }
}
