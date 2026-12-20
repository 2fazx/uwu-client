package dev.uwuclient.loader.api.winter;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.fabric.W0;
import java.util.function.IntSupplier;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2604;
import net.minecraft.class_2680;
import net.minecraft.class_2739;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.joml.Matrix4fc;

public final class B2 {
   public static void m0() {
      ((A2)W0.current("duels")).m0();
   }

   public static boolean m1(class_310 var0) {
      return ((A2)W0.current("duels")).m1(var0);
   }

   public static boolean m2(class_746 var0) {
      return ((A2)W0.current("duels")).m2(var0);
   }

   public static boolean m3(class_746 var0, class_1309 var1, boolean var2, boolean var3, boolean var4) {
      return ((A2)W0.current("duels")).m3(var0, var1, var2, var3, var4);
   }

   public static boolean m4(class_1297 var0, boolean var1) {
      return ((A2)W0.current("duels")).m4(var0, var1);
   }

   public static boolean m5(class_1657 var0) {
      return ((A2)W0.current("duels")).m5(var0);
   }

   public static boolean m6(class_746 var0, class_1297 var1) {
      return ((A2)W0.current("duels")).m6(var0, var1);
   }

   public static class_3966 m7(class_746 var0, float var1, float var2, class_1297 var3, double var4) {
      return ((A2)W0.current("duels")).m7(var0, var1, var2, var3, var4);
   }

   public static boolean m8(class_746 var0, class_1309 var1, boolean var2, boolean var3) {
      return ((A2)W0.current("duels")).m8(var0, var1, var2, var3);
   }

   public static boolean m9(class_746 var0, class_1297 var1, boolean var2) {
      return ((A2)W0.current("duels")).m9(var0, var1, var2);
   }

   public static void m10() {
      ((A2)W0.current("duels")).m10();
   }

   public static boolean m11() {
      return ((A2)W0.current("duels")).m11();
   }

   public static void m12(class_310 var0, class_746 var1, t var2) {
      ((A2)W0.current("duels")).m12(var0, var1, var2);
   }

   public static void m13(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      ((A2)W0.current("duels")).m13(var0, var1, var2, var3, var4, var5);
   }

   public static void m14(class_746 var0) {
      ((A2)W0.current("duels")).m14(var0);
   }

   public static void m15(boolean var0) {
      ((A2)W0.current("duels")).m15(var0);
   }

   public static void m16(float var0, float var1) {
      ((A2)W0.current("duels")).m16(var0, var1);
   }

   public static float m17(class_746 var0) {
      return ((A2)W0.current("duels")).m17(var0);
   }

   public static float m18() {
      return ((A2)W0.current("duels")).m18();
   }

   public static float m19(class_746 var0) {
      return ((A2)W0.current("duels")).m19(var0);
   }

   public static boolean m20(class_310 var0) {
      return ((A2)W0.current("duels")).m20(var0);
   }

   public static boolean m21(class_310 var0, class_746 var1) {
      return ((A2)W0.current("duels")).m21(var0, var1);
   }

   public static void m22(class_746 var0) {
      ((A2)W0.current("duels")).m22(var0);
   }

   public static void m23() {
      ((A2)W0.current("duels")).m23();
   }

   public static void m24() {
      ((A2)W0.current("duels")).m24();
   }

   public static void m25() {
      ((A2)W0.current("duels")).m25();
   }

   public static void m26() {
      ((A2)W0.current("duels")).m26();
   }

   public static void m27(class_310 var0) {
      ((A2)W0.current("duels")).m27(var0);
   }

   public static boolean m28(class_1799 var0) {
      return ((A2)W0.current("duels")).m28(var0);
   }

   public static boolean m29(class_310 var0, class_746 var1, class_243 var2, class_238 var3) {
      return ((A2)W0.current("duels")).m29(var0, var1, var2, var3);
   }

   public static void m30(class_310 var0) {
      ((A2)W0.current("duels")).m30(var0);
   }

   public static void m31(class_746 var0, t var1) {
      ((A2)W0.current("duels")).m31(var0, var1);
   }

   public static String m32(char var0) {
      return ((A2)W0.current("duels")).m32(var0);
   }

   public static boolean m33() {
      return ((A2)W0.current("duels")).m33();
   }

   public static boolean m34() {
      return ((A2)W0.current("duels")).m34();
   }

   public static boolean m35() {
      return ((A2)W0.current("duels")).m35();
   }

   public static void m36() {
      ((A2)W0.current("duels")).m36();
   }

   public static void m37() {
      ((A2)W0.current("duels")).m37();
   }

   public static void m38(class_746 var0) {
      ((A2)W0.current("duels")).m38(var0);
   }

   public static boolean m39() {
      return ((A2)W0.current("duels")).m39();
   }

   public static boolean m40(class_310 var0, class_746 var1) {
      return ((A2)W0.current("duels")).m40(var0, var1);
   }

   public static boolean m41(class_310 var0, class_746 var1) {
      return ((A2)W0.current("duels")).m41(var0, var1);
   }

   public static void m42(class_310 var0) {
      ((A2)W0.current("duels")).m42(var0);
   }

   public static boolean m43() {
      return ((A2)W0.current("duels")).m43();
   }

   public static boolean m44() {
      return ((A2)W0.current("duels")).m44();
   }

   public static void m45(class_746 var0) {
      ((A2)W0.current("duels")).m45(var0);
   }

   public static float m46() {
      return ((A2)W0.current("duels")).m46();
   }

   public static class_10185 m47(class_10185 var0) {
      return ((A2)W0.current("duels")).m47(var0);
   }

   public static class_241 m48(class_10185 var0) {
      return ((A2)W0.current("duels")).m48(var0);
   }

   public static boolean m49() {
      return ((A2)W0.current("duels")).m49();
   }

   public static void m50(class_310 var0) {
      ((A2)W0.current("duels")).m50(var0);
   }

   public static boolean m51() {
      return ((A2)W0.current("duels")).m51();
   }

   public static boolean m52() {
      return ((A2)W0.current("duels")).m52();
   }

   public static void m53(float var0) {
      ((A2)W0.current("duels")).m53(var0);
   }

   public static void m54() {
      ((A2)W0.current("duels")).m54();
   }

   public static int m55(class_310 var0, class_746 var1, int var2, int var3, IntSupplier var4) {
      return ((A2)W0.current("duels")).m55(var0, var1, var2, var3, var4);
   }

   public static boolean m56(class_310 var0, class_746 var1, int var2, IntSupplier var3) {
      return ((A2)W0.current("duels")).m56(var0, var1, var2, var3);
   }

   public static boolean m57(class_310 var0, class_746 var1, int var2, IntSupplier var3) {
      return ((A2)W0.current("duels")).m57(var0, var1, var2, var3);
   }

   public static boolean m58(class_310 var0, class_746 var1, int var2, IntSupplier var3) {
      return ((A2)W0.current("duels")).m58(var0, var1, var2, var3);
   }

   public static void m59(class_310 var0) {
      ((A2)W0.current("duels")).m59(var0);
   }

   public static void m60(class_310 var0) {
      ((A2)W0.current("duels")).m60(var0);
   }

   public static void m61(class_310 var0) {
      ((A2)W0.current("duels")).m61(var0);
   }

   public static void m62(class_310 var0) {
      ((A2)W0.current("duels")).m62(var0);
   }

   public static void m63(class_310 var0) {
      ((A2)W0.current("duels")).m63(var0);
   }

   public static void m64(class_310 var0) {
      ((A2)W0.current("duels")).m64(var0);
   }

   public static void m65(class_310 var0) {
      ((A2)W0.current("duels")).m65(var0);
   }

   public static class_10185 m66(class_10185 var0) {
      return ((A2)W0.current("duels")).m66(var0);
   }

   public static void m67(class_638 var0, class_2338 var1, class_2680 var2) {
      ((A2)W0.current("duels")).m67(var0, var1, var2);
   }

   public static void m68(class_638 var0, int var1) {
      ((A2)W0.current("duels")).m68(var0, var1);
   }

   public static void m69() {
      ((A2)W0.current("duels")).m69();
   }

   public static void m70(class_1297 var0, byte var1) {
      ((A2)W0.current("duels")).m70(var0, var1);
   }

   public static void m71(class_1297 var0, class_6880 var1, int var2) {
      ((A2)W0.current("duels")).m71(var0, var1, var2);
   }

   public static void m72(class_243 var0) {
      ((A2)W0.current("duels")).m72(var0);
   }

   public static boolean m73() {
      return ((A2)W0.current("duels")).m73();
   }

   public static void m74(class_1657 var0, class_1297 var1) {
      ((A2)W0.current("duels")).m74(var0, var1);
   }

   public static void m75(class_310 var0) {
      ((A2)W0.current("duels")).m75(var0);
   }

   public static void m76(float var0) {
      ((A2)W0.current("duels")).m76(var0);
   }

   public static void m77(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      ((A2)W0.current("duels")).m77(var0, var1, var2, var3);
   }

   public static void m78(boolean var0) {
      ((A2)W0.current("duels")).m78(var0);
   }

   public static void m79(class_1657 var0, class_1297 var1) {
      ((A2)W0.current("duels")).m79(var0, var1);
   }

   public static void m80(class_310 var0) {
      ((A2)W0.current("duels")).m80(var0);
   }

   public static boolean m81(class_310 var0, Operation var1) {
      return ((A2)W0.current("duels")).m81(var0, var1);
   }

   public static void m82(class_310 var0) {
      ((A2)W0.current("duels")).m82(var0);
   }

   public static void m83(class_310 var0) {
      ((A2)W0.current("duels")).m83(var0);
   }

   public static class_10185 m84(class_10185 var0) {
      return ((A2)W0.current("duels")).m84(var0);
   }

   public static void m85(class_310 var0) {
      ((A2)W0.current("duels")).m85(var0);
   }

   public static void m86() {
      ((A2)W0.current("duels")).m86();
   }

   public static boolean m87() {
      return ((A2)W0.current("duels")).m87();
   }

   public static void m88(class_310 var0) {
      ((A2)W0.current("duels")).m88(var0);
   }

   public static void m89(class_310 var0) {
      ((A2)W0.current("duels")).m89(var0);
   }

   public static class_10185 m90(class_10185 var0) {
      return ((A2)W0.current("duels")).m90(var0);
   }

   public static void m91(class_310 var0) {
      ((A2)W0.current("duels")).m91(var0);
   }

   public static boolean m92() {
      return ((A2)W0.current("duels")).m92();
   }

   public static void m93(class_310 var0) {
      ((A2)W0.current("duels")).m93(var0);
   }

   public static void m94(class_310 var0) {
      ((A2)W0.current("duels")).m94(var0);
   }

   public static void m95(class_2561 var0) {
      ((A2)W0.current("duels")).m95(var0);
   }

   public static class_10185 m96(class_10185 var0) {
      return ((A2)W0.current("duels")).m96(var0);
   }

   public static void m97(class_310 var0) {
      ((A2)W0.current("duels")).m97(var0);
   }

   public static void m98() {
      ((A2)W0.current("duels")).m98();
   }

   public static void m99(class_2604 var0) {
      ((A2)W0.current("duels")).m99(var0);
   }

   public static void m100(class_2739 var0) {
      ((A2)W0.current("duels")).m100(var0);
   }

   public static void m101(class_2739 var0) {
      ((A2)W0.current("duels")).m101(var0);
   }

   public static void m102(long var0) {
      ((A2)W0.current("duels")).m102(var0);
   }

   public static void m103(int var0) {
      ((A2)W0.current("duels")).m103(var0);
   }

   public static void m104(class_6880 var0, double var1, double var3, double var5) {
      ((A2)W0.current("duels")).m104(var0, var1, var3, var5);
   }

   public static void m105(long var0) {
      ((A2)W0.current("duels")).m105(var0);
   }

   public static boolean m106() {
      return ((A2)W0.current("duels")).m106();
   }

   public static void m107(class_310 var0) {
      ((A2)W0.current("duels")).m107(var0);
   }

   public static void m108(class_310 var0) {
      ((A2)W0.current("duels")).m108(var0);
   }

   public static class_10185 m109(class_10185 var0) {
      return ((A2)W0.current("duels")).m109(var0);
   }

   public static void m110(class_310 var0) {
      ((A2)W0.current("duels")).m110(var0);
   }

   public static void m111(class_2561 var0, boolean var1) {
      ((A2)W0.current("duels")).m111(var0, var1);
   }

   public static void m112(class_310 var0) {
      ((A2)W0.current("duels")).m112(var0);
   }

   public static void m113(class_310 var0) {
      ((A2)W0.current("duels")).m113(var0);
   }

   public static class_10185 m114(class_10185 var0) {
      return ((A2)W0.current("duels")).m114(var0);
   }

   public static void m115(class_310 var0) {
      ((A2)W0.current("duels")).m115(var0);
   }

   public static boolean m116() {
      return ((A2)W0.current("duels")).m116();
   }

   public static void m117(class_310 var0) {
      ((A2)W0.current("duels")).m117(var0);
   }

   public static void m118(class_310 var0) {
      ((A2)W0.current("duels")).m118(var0);
   }

   public static boolean m119() {
      return ((A2)W0.current("duels")).m119();
   }

   public static boolean m120() {
      return ((A2)W0.current("duels")).m120();
   }

   public static boolean m121() {
      return ((A2)W0.current("duels")).m121();
   }

   public static class_10185 m122(class_10185 var0) {
      return ((A2)W0.current("duels")).m122(var0);
   }

   public static void m123(class_638 var0, int var1) {
      ((A2)W0.current("duels")).m123(var0, var1);
   }

   public static void m124() {
      ((A2)W0.current("duels")).m124();
   }

   public static void m125(class_1657 var0, class_1297 var1) {
      ((A2)W0.current("duels")).m125(var0, var1);
   }

   public static class_10185 m126(class_10185 var0) {
      return ((A2)W0.current("duels")).m126(var0);
   }

   public static class_241 m127(class_10185 var0) {
      return ((A2)W0.current("duels")).m127(var0);
   }

   public static boolean m128(class_746 var0, class_1309 var1) {
      return ((A2)W0.current("duels")).m128(var0, var1);
   }

   public static boolean m129(class_1799 var0) {
      return ((A2)W0.current("duels")).m129(var0);
   }

   public static void m130(class_1657 var0, class_1297 var1, int var2) {
      ((A2)W0.current("duels")).m130(var0, var1, var2);
   }

   public static boolean m131(class_746 var0, class_1309 var1, int var2) {
      return ((A2)W0.current("duels")).m131(var0, var1, var2);
   }

   public static int m132(class_746 var0, class_1309 var1, boolean var2, boolean var3, boolean var4) {
      return ((A2)W0.current("duels")).m132(var0, var1, var2, var3, var4);
   }

   public static boolean m133() {
      return ((A2)W0.current("duels")).m133();
   }

   public static void m134() {
      ((A2)W0.current("duels")).m134();
   }

   public static boolean m135() {
      return ((A2)W0.current("duels")).m135();
   }

   public static boolean m136() {
      return ((A2)W0.current("duels")).m136();
   }

   public static void m137() {
      ((A2)W0.current("duels")).m137();
   }
}
