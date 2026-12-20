package dev.uwuclient.loader.api.winter;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.e.l.p;
import dev.uwuclient.eb.v;
import dev.uwuclient.ec.s;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.q;
import dev.uwuclient.f.c;
import dev.uwuclient.loader.fabric.W0;
import dev.uwuclient.o.v.m;
import dev.uwuclient.o4.o;
import dev.uwuclient.ok.d;
import dev.uwuclient.on.z;
import dev.uwuclient.or.h;
import dev.uwuclient.qs.t;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_10185;
import net.minecraft.class_10444;
import net.minecraft.class_10707;
import net.minecraft.class_11566;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_11908;
import net.minecraft.class_12074;
import net.minecraft.class_12076;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_572;
import net.minecraft.class_583;
import net.minecraft.class_5912;
import net.minecraft.class_636;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_811;
import net.minecraft.class_898;
import net.minecraft.class_9909;
import net.minecraft.class_9960;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public final class B0 {
   public static void m0() {
      ((A0)W0.current("client")).m0();
   }

   public static void m1() {
      ((A0)W0.current("client")).m1();
   }

   public static void m2() {
      ((A0)W0.current("client")).m2();
   }

   public static void m3() {
      ((A0)W0.current("client")).m3();
   }

   public static void m4() {
      ((A0)W0.current("client")).m4();
   }

   public static void m5() {
      ((A0)W0.current("client")).m5();
   }

   public static void m6() {
      ((A0)W0.current("client")).m6();
   }

   public static void m7() {
      ((A0)W0.current("client")).m7();
   }

   public static void m8(class_11900 var0) {
      ((A0)W0.current("client")).m8(var0);
   }

   public static void m9(WorldRenderContext var0) {
      ((A0)W0.current("client")).m9(var0);
   }

   public static void m10() {
      ((A0)W0.current("client")).m10();
   }

   public static void m11() {
      ((A0)W0.current("client")).m11();
   }

   public static void m12() {
      ((A0)W0.current("client")).m12();
   }

   public static void m13() {
      ((A0)W0.current("client")).m13();
   }

   public static void m14() {
      ((A0)W0.current("client")).m14();
   }

   public static void m15() {
      ((A0)W0.current("client")).m15();
   }

   public static void m16() {
      ((A0)W0.current("client")).m16();
   }

   public static void m17(class_310 var0) {
      ((A0)W0.current("client")).m17(var0);
   }

   public static void m18() {
      ((A0)W0.current("client")).m18();
   }

   public static void m19() {
      ((A0)W0.current("client")).m19();
   }

   public static void m20(class_310 var0) {
      ((A0)W0.current("client")).m20(var0);
   }

   public static void m21(class_310 var0) {
      ((A0)W0.current("client")).m21(var0);
   }

   public static void m22(class_310 var0) {
      ((A0)W0.current("client")).m22(var0);
   }

   public static void m23(class_310 var0) {
      ((A0)W0.current("client")).m23(var0);
   }

   public static void m24() {
      ((A0)W0.current("client")).m24();
   }

   public static void m25(class_310 var0) {
      ((A0)W0.current("client")).m25(var0);
   }

   public static void m26(class_310 var0) {
      ((A0)W0.current("client")).m26(var0);
   }

   public static void m27(class_310 var0) {
      ((A0)W0.current("client")).m27(var0);
   }

   public static void m28(class_310 var0) {
      ((A0)W0.current("client")).m28(var0);
   }

   public static void m29(class_310 var0, boolean var1) {
      ((A0)W0.current("client")).m29(var0, var1);
   }

   public static boolean m30() {
      return ((A0)W0.current("client")).m30();
   }

   public static List m31(q var0, String var1, float var2, float var3, float var4) {
      return ((A0)W0.current("client")).m31(var0, var1, var2, var3, var4);
   }

   public static int m32(int var0) {
      return ((A0)W0.current("client")).m32(var0);
   }

   public static void m33(w var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      ((A0)W0.current("client")).m33(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static String m34(q var0, String var1, float var2, float var3, float var4) {
      return ((A0)W0.current("client")).m34(var0, var1, var2, var3, var4);
   }

   public static void m35() {
      ((A0)W0.current("client")).m35();
   }

   public static void m36() {
      ((A0)W0.current("client")).m36();
   }

   public static void m37(h var0) {
      ((A0)W0.current("client")).m37(var0);
   }

   public static boolean m38() {
      return ((A0)W0.current("client")).m38();
   }

   public static boolean m39() {
      return ((A0)W0.current("client")).m39();
   }

   public static boolean m40() {
      return ((A0)W0.current("client")).m40();
   }

   public static boolean m41() {
      return ((A0)W0.current("client")).m41();
   }

   public static int m42() {
      return ((A0)W0.current("client")).m42();
   }

   public static boolean m43() {
      return ((A0)W0.current("client")).m43();
   }

   public static void m44() {
      ((A0)W0.current("client")).m44();
   }

   public static void m45(float var0, float var1) {
      ((A0)W0.current("client")).m45(var0, var1);
   }

   public static void m46() {
      ((A0)W0.current("client")).m46();
   }

   public static void m47(h var0, float var1, float var2) {
      ((A0)W0.current("client")).m47(var0, var1, var2);
   }

   public static float m48() {
      return ((A0)W0.current("client")).m48();
   }

   public static int m49() {
      return ((A0)W0.current("client")).m49();
   }

   public static String m50(String var0) {
      return ((A0)W0.current("client")).m50(var0);
   }

   public static void m51() {
      ((A0)W0.current("client")).m51();
   }

   public static void m52() {
      ((A0)W0.current("client")).m52();
   }

   public static void m53() {
      ((A0)W0.current("client")).m53();
   }

   public static void m54() {
      ((A0)W0.current("client")).m54();
   }

   public static void m55(float var0, float var1, float var2) {
      ((A0)W0.current("client")).m55(var0, var1, var2);
   }

   public static void m56() {
      ((A0)W0.current("client")).m56();
   }

   public static void m57() {
      ((A0)W0.current("client")).m57();
   }

   public static void m58(float var0, float var1) {
      ((A0)W0.current("client")).m58(var0, var1);
   }

   public static void m59(double var0) {
      ((A0)W0.current("client")).m59(var0);
   }

   public static boolean m60() {
      return ((A0)W0.current("client")).m60();
   }

   public static void m61(double var0, double var2, float[] var4) {
      ((A0)W0.current("client")).m61(var0, var2, var4);
   }

   public static boolean m62(double var0, double var2, double var4, float var6, float var7, float[] var8) {
      return ((A0)W0.current("client")).m62(var0, var2, var4, var6, var7, var8);
   }

   public static void m63(class_1309 var0, double var1, double var3) {
      ((A0)W0.current("client")).m63(var0, var1, var3);
   }

   public static void m64() {
      ((A0)W0.current("client")).m64();
   }

   public static boolean m65(class_310 var0) {
      return ((A0)W0.current("client")).m65(var0);
   }

   public static boolean m66(class_310 var0) {
      return ((A0)W0.current("client")).m66(var0);
   }

   public static boolean m67(class_746 var0) {
      return ((A0)W0.current("client")).m67(var0);
   }

   public static class_1309 m68() {
      return ((A0)W0.current("client")).m68();
   }

   public static float m69() {
      return ((A0)W0.current("client")).m69();
   }

   public static float m70(double var0, double var2, double var4) {
      return ((A0)W0.current("client")).m70(var0, var2, var4);
   }

   public static float m71(float var0, float var1, float var2) {
      return ((A0)W0.current("client")).m71(var0, var1, var2);
   }

   public static o.l m72(o.l var0, Collection var1) {
      return ((A0)W0.current("client")).m72(var0, var1);
   }

   public static GpuBuffer m73() {
      return ((A0)W0.current("client")).m73();
   }

   public static void m74(int var0) {
      ((A0)W0.current("client")).m74(var0);
   }

   public static class_243 m75(class_746 var0) {
      return ((A0)W0.current("client")).m75(var0);
   }

   public static float m76(class_746 var0) {
      return ((A0)W0.current("client")).m76(var0);
   }

   public static float m77(class_746 var0) {
      return ((A0)W0.current("client")).m77(var0);
   }

   public static void m78(class_746 var0, float var1, float var2, float var3) {
      ((A0)W0.current("client")).m78(var0, var1, var2, var3);
   }

   public static void m79() {
      ((A0)W0.current("client")).m79();
   }

   public static void m80(class_746 var0, float var1) {
      ((A0)W0.current("client")).m80(var0, var1);
   }

   public static void m81() {
      ((A0)W0.current("client")).m81();
   }

   public static boolean m82(String var0) {
      return ((A0)W0.current("client")).m82(var0);
   }

   public static InputStream m83(String var0) {
      return ((A0)W0.current("client")).m83(var0);
   }

   public static String[] m84() {
      return ((A0)W0.current("client")).m84();
   }

   public static int[] m85(String var0) {
      return ((A0)W0.current("client")).m85(var0);
   }

   public static boolean m86(class_10055 var0) {
      return ((A0)W0.current("client")).m86(var0);
   }

   public static boolean m87() {
      return ((A0)W0.current("client")).m87();
   }

   public static String m88(String var0) {
      return ((A0)W0.current("client")).m88(var0);
   }

   public static String m89(long var0) {
      return ((A0)W0.current("client")).m89(var0);
   }

   public static String m90(double var0, String var2, String var3) {
      return ((A0)W0.current("client")).m90(var0, var2, var3);
   }

   public static String m91(LocalDate var0) {
      return ((A0)W0.current("client")).m91(var0);
   }

   public static void m92(h var0, float var1) {
      ((A0)W0.current("client")).m92(var0, var1);
   }

   public static float m93(w var0, String var1, float var2, float var3, float var4, int var5) {
      return ((A0)W0.current("client")).m93(var0, var1, var2, var3, var4, var5);
   }

   public static void m94() {
      ((A0)W0.current("client")).m94();
   }

   public static void m95() {
      ((A0)W0.current("client")).m95();
   }

   public static void m96(class_746 var0, float var1, float var2, float var3, float var4, float var5) {
      ((A0)W0.current("client")).m96(var0, var1, var2, var3, var4, var5);
   }

   public static void m97(class_746 var0, float var1, float var2, float var3, float var4, float var5) {
      ((A0)W0.current("client")).m97(var0, var1, var2, var3, var4, var5);
   }

   public static boolean m98() {
      return ((A0)W0.current("client")).m98();
   }

   public static String m99() {
      return ((A0)W0.current("client")).m99();
   }

   public static float m100(int var0) {
      return ((A0)W0.current("client")).m100(var0);
   }

   public static int m101(int var0, int var1) {
      return ((A0)W0.current("client")).m101(var0, var1);
   }

   public static float m102() {
      return ((A0)W0.current("client")).m102();
   }

   public static boolean m103(String var0) {
      return ((A0)W0.current("client")).m103(var0);
   }

   public static String m104(String var0, boolean var1) {
      return ((A0)W0.current("client")).m104(var0, var1);
   }

   public static String m105(String var0) {
      return ((A0)W0.current("client")).m105(var0);
   }

   public static boolean m106(v var0) {
      return ((A0)W0.current("client")).m106(var0);
   }

   public static Map m107() {
      return ((A0)W0.current("client")).m107();
   }

   public static void m108(w var0, String var1, class_2960 var2, float var3, float var4, float var5, float var6) {
      ((A0)W0.current("client")).m108(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void m109(w var0, float var1, float var2, float var3, int var4) {
      ((A0)W0.current("client")).m109(var0, var1, var2, var3, var4);
   }

   public static double m110(o.l var0, Collection var1) {
      return ((A0)W0.current("client")).m110(var0, var1);
   }

   public static double m111(o.l var0, Collection var1, int var2) {
      return ((A0)W0.current("client")).m111(var0, var1, var2);
   }

   public static void m112(w var0, float var1, float var2, float var3, float var4, String var5, float var6, float var7) {
      ((A0)W0.current("client")).m112(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static String m113(int var0) {
      return ((A0)W0.current("client")).m113(var0);
   }

   public static int m114(int var0) {
      return ((A0)W0.current("client")).m114(var0);
   }

   public static d.z m115() {
      return ((A0)W0.current("client")).m115();
   }

   public static void m116(class_437 var0) {
      ((A0)W0.current("client")).m116(var0);
   }

   public static void m117(boolean var0) {
      ((A0)W0.current("client")).m117(var0);
   }

   public static boolean m118(w var0, class_1799 var1, float var2, float var3, float var4) {
      return ((A0)W0.current("client")).m118(var0, var1, var2, var3, var4);
   }

   public static boolean m119(v var0) {
      return ((A0)W0.current("client")).m119(var0);
   }

   public static boolean m120() {
      return ((A0)W0.current("client")).m120();
   }

   public static boolean m121() {
      return ((A0)W0.current("client")).m121();
   }

   public static void m122(class_437 var0) {
      ((A0)W0.current("client")).m122(var0);
   }

   public static boolean m123() {
      return ((A0)W0.current("client")).m123();
   }

   public static void m124() {
      ((A0)W0.current("client")).m124();
   }

   public static void m125() {
      ((A0)W0.current("client")).m125();
   }

   public static String m126() {
      return ((A0)W0.current("client")).m126();
   }

   public static String m127() {
      return ((A0)W0.current("client")).m127();
   }

   public static void m128(w var0, float var1, float var2, float var3, String var4) {
      ((A0)W0.current("client")).m128(var0, var1, var2, var3, var4);
   }

   public static boolean m129() {
      return ((A0)W0.current("client")).m129();
   }

   public static CharSequence m130(CharSequence var0) {
      return ((A0)W0.current("client")).m130(var0);
   }

   public static void m131() {
      ((A0)W0.current("client")).m131();
   }

   public static int m132(int var0) {
      return ((A0)W0.current("client")).m132(var0);
   }

   public static void m133(
      w var0, z var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, boolean var12
   ) {
      ((A0)W0.current("client")).m133(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public static boolean m134(t.r var0) {
      return ((A0)W0.current("client")).m134(var0);
   }

   public static void m135(
      w var0, t.r var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      ((A0)W0.current("client")).m135(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public static String m136() {
      return ((A0)W0.current("client")).m136();
   }

   public static String m137() {
      return ((A0)W0.current("client")).m137();
   }

   public static class_2561 m138(class_2561 var0) {
      return ((A0)W0.current("client")).m138(var0);
   }

   public static float m139(float var0) {
      return ((A0)W0.current("client")).m139(var0);
   }

   public static class_2561 m140() {
      return ((A0)W0.current("client")).m140();
   }

   public static class_2561 m141(class_2561 var0, String var1) {
      return ((A0)W0.current("client")).m141(var0, var1);
   }

   public static float m142(float var0, float var1, float var2) {
      return ((A0)W0.current("client")).m142(var0, var1, var2);
   }

   public static float m143(float var0) {
      return ((A0)W0.current("client")).m143(var0);
   }

   public static float m144(float var0) {
      return ((A0)W0.current("client")).m144(var0);
   }

   public static Vector3f m145(int var0, float var1, float var2, float var3, Vector3f var4) {
      return ((A0)W0.current("client")).m145(var0, var1, var2, var3, var4);
   }

   public static float m146(float var0) {
      return ((A0)W0.current("client")).m146(var0);
   }

   public static float m147(float var0) {
      return ((A0)W0.current("client")).m147(var0);
   }

   public static float m148(float var0) {
      return ((A0)W0.current("client")).m148(var0);
   }

   public static float m149(float var0) {
      return ((A0)W0.current("client")).m149(var0);
   }

   public static float m150(float var0) {
      return ((A0)W0.current("client")).m150(var0);
   }

   public static Vector3f m151(int var0, float var1, float var2, float var3, Quaternionf var4, Vector3f var5) {
      return ((A0)W0.current("client")).m151(var0, var1, var2, var3, var4, var5);
   }

   public static float m152(float var0) {
      return ((A0)W0.current("client")).m152(var0);
   }

   public static void m153(float var0, float var1, float var2, Vector3f var3, Vector3f var4) {
      ((A0)W0.current("client")).m153(var0, var1, var2, var3, var4);
   }

   public static float m154(float var0) {
      return ((A0)W0.current("client")).m154(var0);
   }

   public static float m155(float var0) {
      return ((A0)W0.current("client")).m155(var0);
   }

   public static float m156(float var0) {
      return ((A0)W0.current("client")).m156(var0);
   }

   public static float m157(float var0) {
      return ((A0)W0.current("client")).m157(var0);
   }

   public static float m158(float var0) {
      return ((A0)W0.current("client")).m158(var0);
   }

   public static float m159(float var0) {
      return ((A0)W0.current("client")).m159(var0);
   }

   public static float m160(float var0) {
      return ((A0)W0.current("client")).m160(var0);
   }

   public static Vector3f m161(int var0, float var1, float var2, float var3, float var4, float var5, Vector3f var6) {
      return ((A0)W0.current("client")).m161(var0, var1, var2, var3, var4, var5, var6);
   }

   public static float m162(float var0) {
      return ((A0)W0.current("client")).m162(var0);
   }

   public static float m163(float var0) {
      return ((A0)W0.current("client")).m163(var0);
   }

   public static float m164(float var0) {
      return ((A0)W0.current("client")).m164(var0);
   }

   public static float m165(float var0) {
      return ((A0)W0.current("client")).m165(var0);
   }

   public static float m166(float var0) {
      return ((A0)W0.current("client")).m166(var0);
   }

   public static float m167(int var0, float var1) {
      return ((A0)W0.current("client")).m167(var0, var1);
   }

   public static float m168(float var0) {
      return ((A0)W0.current("client")).m168(var0);
   }

   public static float m169(float var0) {
      return ((A0)W0.current("client")).m169(var0);
   }

   public static float m170(float var0) {
      return ((A0)W0.current("client")).m170(var0);
   }

   public static float m171(float var0) {
      return ((A0)W0.current("client")).m171(var0);
   }

   public static float m172(float var0) {
      return ((A0)W0.current("client")).m172(var0);
   }

   public static float m173(int var0, float var1, float var2, float var3, float var4, Vector3f var5) {
      return ((A0)W0.current("client")).m173(var0, var1, var2, var3, var4, var5);
   }

   public static float m174(int var0, float var1) {
      return ((A0)W0.current("client")).m174(var0, var1);
   }

   public static void m175(class_1799 var0) {
      ((A0)W0.current("client")).m175(var0);
   }

   public static void m176(boolean var0) {
      ((A0)W0.current("client")).m176(var0);
   }

   public static void m177(boolean var0) {
      ((A0)W0.current("client")).m177(var0);
   }

   public static float[] m178(class_1268 var0) {
      return ((A0)W0.current("client")).m178(var0);
   }

   public static boolean m179() {
      return ((A0)W0.current("client")).m179();
   }

   public static boolean m180() {
      return ((A0)W0.current("client")).m180();
   }

   public static void m181() {
      ((A0)W0.current("client")).m181();
   }

   public static class_1268 m182() {
      return ((A0)W0.current("client")).m182();
   }

   public static boolean m183(class_1268 var0, float var1) {
      return ((A0)W0.current("client")).m183(var0, var1);
   }

   public static float m184(class_1268 var0) {
      return ((A0)W0.current("client")).m184(var0);
   }

   public static double m185() {
      return ((A0)W0.current("client")).m185();
   }

   public static void m186(class_1268 var0, boolean var1, double var2, c.j var4) {
      ((A0)W0.current("client")).m186(var0, var1, var2, var4);
   }

   public static float m187(float[] var0) {
      return ((A0)W0.current("client")).m187(var0);
   }

   public static float m188(float var0, float var1) {
      return ((A0)W0.current("client")).m188(var0, var1);
   }

   public static void m189() {
      ((A0)W0.current("client")).m189();
   }

   public static void m190() {
      ((A0)W0.current("client")).m190();
   }

   public static void m191() {
      ((A0)W0.current("client")).m191();
   }

   public static void m192() {
      ((A0)W0.current("client")).m192();
   }

   public static void m193() {
      ((A0)W0.current("client")).m193();
   }

   public static void m194() {
      ((A0)W0.current("client")).m194();
   }

   public static void m195(float var0) {
      ((A0)W0.current("client")).m195(var0);
   }

   public static int m196() {
      return ((A0)W0.current("client")).m196();
   }

   public static int m197(int var0) {
      return ((A0)W0.current("client")).m197(var0);
   }

   public static int m198() {
      return ((A0)W0.current("client")).m198();
   }

   public static float m199(int var0) {
      return ((A0)W0.current("client")).m199(var0);
   }

   public static void m200(w var0, float var1, float var2, float var3, int var4) {
      ((A0)W0.current("client")).m200(var0, var1, var2, var3, var4);
   }

   public static long m201() {
      return ((A0)W0.current("client")).m201();
   }

   public static float m202() {
      return ((A0)W0.current("client")).m202();
   }

   public static class_1309 m203() {
      return ((A0)W0.current("client")).m203();
   }

   public static float m204() {
      return ((A0)W0.current("client")).m204();
   }

   public static dev.uwuclient.o.v.o m205() {
      return ((A0)W0.current("client")).m205();
   }

   public static boolean m206(class_1297 var0, float[] var1) {
      return ((A0)W0.current("client")).m206(var0, var1);
   }

   public static class_10707 m207(class_1309 var0) {
      return ((A0)W0.current("client")).m207(var0);
   }

   public static m m208(class_1309 var0) {
      return ((A0)W0.current("client")).m208(var0);
   }

   public static void m209() {
      ((A0)W0.current("client")).m209();
   }

   public static int m210() {
      return ((A0)W0.current("client")).m210();
   }

   public static void m211(int var0) {
      ((A0)W0.current("client")).m211(var0);
   }

   public static boolean m212() {
      return ((A0)W0.current("client")).m212();
   }

   public static void m213(class_4587 var0, class_1268 var1, int var2, float var3) {
      ((A0)W0.current("client")).m213(var0, var1, var2, var3);
   }

   public static Matrix4f m214(class_1268 var0, int var1, float var2, Matrix4f var3) {
      return ((A0)W0.current("client")).m214(var0, var1, var2, var3);
   }

   public static void m215() {
      ((A0)W0.current("client")).m215();
   }

   public static void m216(String var0, float var1, float var2) {
      ((A0)W0.current("client")).m216(var0, var1, var2);
   }

   public static boolean m217() {
      return ((A0)W0.current("client")).m217();
   }

   public static int m218(int var0, String var1) {
      return ((A0)W0.current("client")).m218(var0, var1);
   }

   public static void m219() {
      ((A0)W0.current("client")).m219();
   }

   public static void m220(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      ((A0)W0.current("client")).m220(var0, var1, var2);
   }

   public static boolean m221() {
      return ((A0)W0.current("client")).m221();
   }

   public static void m222(class_572 var0, class_10055 var1, class_4587 var2, class_11659 var3, int var4, int var5) {
      ((A0)W0.current("client")).m222(var0, var1, var2, var3, var4, var5);
   }

   public static void m223(class_1297 var0, byte var1) {
      ((A0)W0.current("client")).m223(var0, var1);
   }

   public static void m224(class_1297 var0, class_6880 var1, int var2) {
      ((A0)W0.current("client")).m224(var0, var1, var2);
   }

   public static void m225(class_1297 var0, int var1) {
      ((A0)W0.current("client")).m225(var0, var1);
   }

   public static void m226(class_1297 var0, int var1, int var2) {
      ((A0)W0.current("client")).m226(var0, var1, var2);
   }

   public static void m227(class_6880 var0, double var1, double var3, double var5) {
      ((A0)W0.current("client")).m227(var0, var1, var3, var5);
   }

   public static boolean m228() {
      return ((A0)W0.current("client")).m228();
   }

   public static boolean m229(class_10042 var0) {
      return ((A0)W0.current("client")).m229(var0);
   }

   public static class_2960 m230(class_2960 var0, class_10042 var1, class_583 var2) {
      return ((A0)W0.current("client")).m230(var0, var1, var2);
   }

   public static void m231() {
      ((A0)W0.current("client")).m231();
   }

   public static boolean m232() {
      return ((A0)W0.current("client")).m232();
   }

   public static void m233() {
      ((A0)W0.current("client")).m233();
   }

   public static void m234(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      ((A0)W0.current("client")).m234(var0, var1, var2, var3);
   }

   public static void m235(class_12076 var0) {
      ((A0)W0.current("client")).m235(var0);
   }

   public static int m236(class_310 var0, int var1) {
      return ((A0)W0.current("client")).m236(var0, var1);
   }

   public static void m237() {
      ((A0)W0.current("client")).m237();
   }

   public static void m238(class_310 var0) {
      ((A0)W0.current("client")).m238(var0);
   }

   public static boolean m239() {
      return ((A0)W0.current("client")).m239();
   }

   public static class_10185 m240(class_10185 var0) {
      return ((A0)W0.current("client")).m240(var0);
   }

   public static void m241(class_636 var0, class_2338 var1, class_2350 var2) {
      ((A0)W0.current("client")).m241(var0, var1, var2);
   }

   public static void m242(class_636 var0, class_2338 var1, class_2350 var2) {
      ((A0)W0.current("client")).m242(var0, var1, var2);
   }

   public static void m243(class_746 var0) {
      ((A0)W0.current("client")).m243(var0);
   }

   public static void m244(class_243 var0, float var1, float var2) {
      ((A0)W0.current("client")).m244(var0, var1, var2);
   }

   public static void m245(class_746 var0) {
      ((A0)W0.current("client")).m245(var0);
   }

   public static void m246() {
      ((A0)W0.current("client")).m246();
   }

   public static void m247(class_4587 var0, float var1, class_746 var2) {
      ((A0)W0.current("client")).m247(var0, var1, var2);
   }

   public static float m248(float var0) {
      return ((A0)W0.current("client")).m248(var0);
   }

   public static float m249(float var0) {
      return ((A0)W0.current("client")).m249(var0);
   }

   public static class_1799 m250(class_1268 var0) {
      return ((A0)W0.current("client")).m250(var0);
   }

   public static float m251(class_1799 var0) {
      return ((A0)W0.current("client")).m251(var0);
   }

   public static void m252(float var0) {
      ((A0)W0.current("client")).m252(var0);
   }

   public static boolean m253() {
      return ((A0)W0.current("client")).m253();
   }

   public static float m254(class_1268 var0, float var1) {
      return ((A0)W0.current("client")).m254(var0, var1);
   }

   public static void m255(class_4587 var0, class_1268 var1, int var2) {
      ((A0)W0.current("client")).m255(var0, var1, var2);
   }

   public static boolean m256(
      class_742 var0, class_1268 var1, class_1799 var2, float var3, float var4, float var5, class_4587 var6, class_11659 var7, int var8, class_898 var9
   ) {
      return ((A0)W0.current("client")).m256(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static boolean m257(class_4587 var0, class_1268 var1, int var2) {
      return ((A0)W0.current("client")).m257(var0, var1, var2);
   }

   public static boolean m258() {
      return ((A0)W0.current("client")).m258();
   }

   public static boolean m259() {
      return ((A0)W0.current("client")).m259();
   }

   public static void m260(class_1268 var0, int var1) {
      ((A0)W0.current("client")).m260(var0, var1);
   }

   public static void m261() {
      ((A0)W0.current("client")).m261();
   }

   public static void m262(class_5912 var0) {
      ((A0)W0.current("client")).m262(var0);
   }

   public static void m263() {
      ((A0)W0.current("client")).m263();
   }

   public static void m264(class_1309 var0) {
      ((A0)W0.current("client")).m264(var0);
   }

   public static void m265(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      ((A0)W0.current("client")).m265(var0, var1, var2, var3);
   }

   public static void m266(class_310 var0, int var1, class_11908 var2) {
      ((A0)W0.current("client")).m266(var0, var1, var2);
   }

   public static void m267(int var0) {
      ((A0)W0.current("client")).m267(var0);
   }

   public static void m268(int var0) {
      ((A0)W0.current("client")).m268(var0);
   }

   public static void m269(class_1657 var0, class_1297 var1) {
      ((A0)W0.current("client")).m269(var0, var1);
   }

   public static boolean m270(class_10444 var0, class_1799 var1, class_811 var2, class_11566 var3) {
      return ((A0)W0.current("client")).m270(var0, var1, var2, var3);
   }

   public static boolean m271(class_6880 var0, double var1, double var3, double var5) {
      return ((A0)W0.current("client")).m271(var0, var1, var3, var5);
   }

   public static void m272() {
      ((A0)W0.current("client")).m272();
   }

   public static void m273() {
      ((A0)W0.current("client")).m273();
   }

   public static void m274(Matrix4fc var0) {
      ((A0)W0.current("client")).m274(var0);
   }

   public static void m275(class_12074 var0) {
      ((A0)W0.current("client")).m275(var0);
   }

   public static boolean m276(boolean var0, class_243 var1) {
      return ((A0)W0.current("client")).m276(var0, var1);
   }

   public static boolean m277(class_4665 var0, class_4597 var1, class_10017 var2, Quaternionf var3) {
      return ((A0)W0.current("client")).m277(var0, var1, var2, var3);
   }

   public static boolean m278() {
      return ((A0)W0.current("client")).m278();
   }

   public static float m279() {
      return ((A0)W0.current("client")).m279();
   }

   public static void m280(boolean var0) {
      ((A0)W0.current("client")).m280(var0);
   }

   public static boolean m281() {
      return ((A0)W0.current("client")).m281();
   }

   public static void m282() {
      ((A0)W0.current("client")).m282();
   }

   public static void m283(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      ((A0)W0.current("client")).m283(var0, var1, var2);
   }

   public static boolean m284(class_10055 var0) {
      return ((A0)W0.current("client")).m284(var0);
   }

   public static float m285(float var0) {
      return ((A0)W0.current("client")).m285(var0);
   }

   public static float m286(float var0) {
      return ((A0)W0.current("client")).m286(var0);
   }

   public static float m287(float var0) {
      return ((A0)W0.current("client")).m287(var0);
   }

   public static float m288() {
      return ((A0)W0.current("client")).m288();
   }

   public static class_243 m289(float var0) {
      return ((A0)W0.current("client")).m289(var0);
   }

   public static float m290(float var0) {
      return ((A0)W0.current("client")).m290(var0);
   }

   public static float m291() {
      return ((A0)W0.current("client")).m291();
   }

   public static float m292(float var0) {
      return ((A0)W0.current("client")).m292(var0);
   }

   public static t.r m293() {
      return ((A0)W0.current("client")).m293();
   }

   public static float[] m294() {
      return ((A0)W0.current("client")).m294();
   }

   public static boolean m295() {
      return ((A0)W0.current("client")).m295();
   }

   public static class_243 m296(float var0, float var1, float var2, float var3) {
      return ((A0)W0.current("client")).m296(var0, var1, var2, var3);
   }

   public static boolean m297() {
      return ((A0)W0.current("client")).m297();
   }

   public static class_243 m298(float var0) {
      return ((A0)W0.current("client")).m298(var0);
   }

   public static class_243 m299(float var0) {
      return ((A0)W0.current("client")).m299(var0);
   }

   public static class_243 m300(float var0) {
      return ((A0)W0.current("client")).m300(var0);
   }

   public static float m301(float var0) {
      return ((A0)W0.current("client")).m301(var0);
   }

   public static float m302() {
      return ((A0)W0.current("client")).m302();
   }

   public static boolean m303() {
      return ((A0)W0.current("client")).m303();
   }

   public static boolean m304(class_310 var0) {
      return ((A0)W0.current("client")).m304(var0);
   }

   public static boolean m305() {
      return ((A0)W0.current("client")).m305();
   }

   public static float m306() {
      return ((A0)W0.current("client")).m306();
   }

   public static boolean m307() {
      return ((A0)W0.current("client")).m307();
   }

   public static class_241 m308(class_241 var0) {
      return ((A0)W0.current("client")).m308(var0);
   }

   public static boolean m309(class_1297 var0) {
      return ((A0)W0.current("client")).m309(var0);
   }

   public static class_243 m310(class_1297 var0) {
      return ((A0)W0.current("client")).m310(var0);
   }

   public static class_243 m311(class_1297 var0, class_243 var1) {
      return ((A0)W0.current("client")).m311(var0, var1);
   }

   public static class_239 m312(class_1297 var0, float var1, Supplier var2) {
      return ((A0)W0.current("client")).m312(var0, var1, var2);
   }

   public static void m313() {
      ((A0)W0.current("client")).m313();
   }

   public static void m314(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      ((A0)W0.current("client")).m314(var0, var1, var2);
   }

   public static void m315(Matrix4f var0, Matrix4f var1) {
      ((A0)W0.current("client")).m315(var0, var1);
   }

   public static void m316() {
      ((A0)W0.current("client")).m316();
   }

   public static double m317() {
      return ((A0)W0.current("client")).m317();
   }

   public static void m318(class_2338 var0) {
      ((A0)W0.current("client")).m318(var0);
   }

   public static void m319(class_2338 var0, boolean var1) {
      ((A0)W0.current("client")).m319(var0, var1);
   }

   public static void m320(class_3965 var0) {
      ((A0)W0.current("client")).m320(var0);
   }

   public static void m321(class_3965 var0, class_1269 var1) {
      ((A0)W0.current("client")).m321(var0, var1);
   }

   public static void m322(class_1297 var0, class_10017 var1) {
      ((A0)W0.current("client")).m322(var0, var1);
   }

   public static void m323(class_1297 var0, class_10017 var1) {
      ((A0)W0.current("client")).m323(var0, var1);
   }

   public static void m324() {
      ((A0)W0.current("client")).m324();
   }

   public static void m325(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      ((A0)W0.current("client")).m325(var0, var1, var2);
   }

   public static void m326(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      ((A0)W0.current("client")).m326(var0, var1, var2);
   }

   public static boolean m327(class_1309 var0) {
      return ((A0)W0.current("client")).m327(var0);
   }

   public static boolean m328(class_10017 var0, class_4587 var1) {
      return ((A0)W0.current("client")).m328(var0, var1);
   }

   public static boolean m329() {
      return ((A0)W0.current("client")).m329();
   }

   public static void m330(Args var0) {
      ((A0)W0.current("client")).m330(var0);
   }

   public static void m331(class_304 var0, boolean var1) {
      ((A0)W0.current("client")).m331(var0, var1);
   }

   public static boolean m332() {
      return ((A0)W0.current("client")).m332();
   }

   public static boolean m333() {
      return ((A0)W0.current("client")).m333();
   }

   public static boolean m334() {
      return ((A0)W0.current("client")).m334();
   }

   public static void m335(class_11890 var0, class_10055 var1) {
      ((A0)W0.current("client")).m335(var0, var1);
   }

   public static void m336() {
      ((A0)W0.current("client")).m336();
   }

   public static void m337() {
      ((A0)W0.current("client")).m337();
   }

   public static void m338(class_1297 var0, int var1) {
      ((A0)W0.current("client")).m338(var0, var1);
   }

   public static void m339(class_1297 var0, byte var1) {
      ((A0)W0.current("client")).m339(var0, var1);
   }

   public static void m340() {
      ((A0)W0.current("client")).m340();
   }

   public static void m341() {
      ((A0)W0.current("client")).m341();
   }

   public static void m342(class_1297 var0, class_10017 var1) {
      ((A0)W0.current("client")).m342(var0, var1);
   }

   public static class_11659 m343(class_10017 var0, class_11659 var1) {
      return ((A0)W0.current("client")).m343(var0, var1);
   }

   public static class_11659 m344(class_11659 var0) {
      return ((A0)W0.current("client")).m344(var0);
   }

   public static void m345() {
      ((A0)W0.current("client")).m345();
   }

   public static void m346(int var0, int var1, float var2) {
      ((A0)W0.current("client")).m346(var0, var1, var2);
   }

   public static void m347() {
      ((A0)W0.current("client")).m347();
   }

   public static void m348(class_1799 var0) {
      ((A0)W0.current("client")).m348(var0);
   }

   public static void m349(Matrix4f var0, Matrix4f var1) {
      ((A0)W0.current("client")).m349(var0, var1);
   }

   public static void m350() {
      ((A0)W0.current("client")).m350();
   }

   public static class_4588 m351(int var0, class_1921 var1) {
      return ((A0)W0.current("client")).m351(var0, var1);
   }

   public static boolean m352(String var0) {
      return ((A0)W0.current("client")).m352(var0);
   }

   public static boolean m353(class_2558 var0) {
      return ((A0)W0.current("client")).m353(var0);
   }

   public static class_2561 m354(class_640 var0, class_2561 var1) {
      return ((A0)W0.current("client")).m354(var0, var1);
   }

   public static void m355(class_1297 var0, double var1) {
      ((A0)W0.current("client")).m355(var0, var1);
   }

   public static void m356(class_1297 var0) {
      ((A0)W0.current("client")).m356(var0);
   }

   public static void m357(boolean var0) {
      ((A0)W0.current("client")).m357(var0);
   }

   public static void m358(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      ((A0)W0.current("client")).m358(var0, var1, var2, var3);
   }

   public static void m359(class_243 var0, float var1) {
      ((A0)W0.current("client")).m359(var0, var1);
   }

   public static void m360(class_310 var0) {
      ((A0)W0.current("client")).m360(var0);
   }

   public static void m361(class_310 var0) {
      ((A0)W0.current("client")).m361(var0);
   }

   public static void m362(class_310 var0) {
      ((A0)W0.current("client")).m362(var0);
   }

   public static void m363() {
      ((A0)W0.current("client")).m363();
   }

   public static void m364(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      ((A0)W0.current("client")).m364(var0, var1, var2, var3);
   }

   public static void m365(boolean var0) {
      ((A0)W0.current("client")).m365(var0);
   }

   public static float m366(float var0) {
      return ((A0)W0.current("client")).m366(var0);
   }

   public static float m367(float var0) {
      return ((A0)W0.current("client")).m367(var0);
   }

   public static void m368(class_1309 var0, class_10042 var1, float var2) {
      ((A0)W0.current("client")).m368(var0, var1, var2);
   }

   public static void m369(class_746 var0) {
      ((A0)W0.current("client")).m369(var0);
   }

   public static class_10185 m370(class_10185 var0, float var1, float var2) {
      return ((A0)W0.current("client")).m370(var0, var1, var2);
   }

   public static class_241 m371(class_10185 var0) {
      return ((A0)W0.current("client")).m371(var0);
   }

   public static float m372(class_746 var0, float var1) {
      return ((A0)W0.current("client")).m372(var0, var1);
   }

   public static float m373(class_746 var0, float var1) {
      return ((A0)W0.current("client")).m373(var0, var1);
   }

   public static void m374(class_746 var0) {
      ((A0)W0.current("client")).m374(var0);
   }

   public static boolean m375(class_1297 var0) {
      return ((A0)W0.current("client")).m375(var0);
   }

   public static void m376(class_1657 var0, boolean var1) {
      ((A0)W0.current("client")).m376(var0, var1);
   }

   public static void m377(class_310 var0) {
      ((A0)W0.current("client")).m377(var0);
   }

   public static void m378(class_310 var0) {
      ((A0)W0.current("client")).m378(var0);
   }

   public static class_10185 m379(class_10185 var0) {
      return ((A0)W0.current("client")).m379(var0);
   }

   public static void m380() {
      ((A0)W0.current("client")).m380();
   }

   public static void m381() {
      ((A0)W0.current("client")).m381();
   }

   public static void m382(Matrix4f var0, Matrix4f var1) {
      ((A0)W0.current("client")).m382(var0, var1);
   }

   public static void m383(Matrix4fc var0, Matrix4fc var1) {
      ((A0)W0.current("client")).m383(var0, var1);
   }

   public static void m384(Matrix4fc var0, Matrix4fc var1) {
      ((A0)W0.current("client")).m384(var0, var1);
   }

   public static void m385(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      ((A0)W0.current("client")).m385(var0, var1, var2);
   }

   public static void m386(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      ((A0)W0.current("client")).m386(var0, var1, var2);
   }

   public static void m387(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      ((A0)W0.current("client")).m387(var0, var1, var2);
   }

   public static boolean m388(long var0) {
      return ((A0)W0.current("client")).m388(var0);
   }

   public static void m389() {
      ((A0)W0.current("client")).m389();
   }

   public static float m390(float var0) {
      return ((A0)W0.current("client")).m390(var0);
   }

   public static void m391(Supplier var0) {
      ((A0)W0.current("client")).m391(var0);
   }

   public static void m392() {
      ((A0)W0.current("client")).m392();
   }

   public static boolean m393() {
      return ((A0)W0.current("client")).m393();
   }

   public static void m394() {
      ((A0)W0.current("client")).m394();
   }

   public static void m395() {
      ((A0)W0.current("client")).m395();
   }

   public static void m396() {
      ((A0)W0.current("client")).m396();
   }

   public static String m397(float var0) {
      return ((A0)W0.current("client")).m397(var0);
   }

   public static boolean m398(class_2583 var0, int var1) {
      return ((A0)W0.current("client")).m398(var0, var1);
   }

   public static String m399(double var0) {
      return ((A0)W0.current("client")).m399(var0);
   }

   public static void m400() {
      ((A0)W0.current("client")).m400();
   }

   public static void m401(class_1309 var0, double var1, double var3) {
      ((A0)W0.current("client")).m401(var0, var1, var3);
   }

   public static void m402(class_1309 var0, double var1, double var3) {
      ((A0)W0.current("client")).m402(var0, var1, var3);
   }

   public static void m403(class_1309 var0, double var1) {
      ((A0)W0.current("client")).m403(var0, var1);
   }

   public static String m404(LocalDate var0) {
      return ((A0)W0.current("client")).m404(var0);
   }

   public static String m405(LocalDate var0) {
      return ((A0)W0.current("client")).m405(var0);
   }

   public static boolean m406(w var0, float var1, float var2, float var3, float var4, int var5) {
      return ((A0)W0.current("client")).m406(var0, var1, var2, var3, var4, var5);
   }

   public static boolean m407(w var0, GameProfile var1, float var2, float var3, float var4, float var5, int var6) {
      return ((A0)W0.current("client")).m407(var0, var1, var2, var3, var4, var5, var6);
   }

   public static boolean m408(w var0, s var1, float var2, float var3, float var4, float var5, int var6) {
      return ((A0)W0.current("client")).m408(var0, var1, var2, var3, var4, var5, var6);
   }

   public static String m409(String var0) {
      return ((A0)W0.current("client")).m409(var0);
   }

   public static String m410(double var0) {
      return ((A0)W0.current("client")).m410(var0);
   }

   public static String m411(long var0) {
      return ((A0)W0.current("client")).m411(var0);
   }

   public static dev.uwuclient.ok.o m412() {
      return ((A0)W0.current("client")).m412();
   }

   public static boolean m413() {
      return ((A0)W0.current("client")).m413();
   }

   public static boolean m414() {
      return ((A0)W0.current("client")).m414();
   }

   public static String m415(double var0) {
      return ((A0)W0.current("client")).m415(var0);
   }

   public static String m416(double var0) {
      return ((A0)W0.current("client")).m416(var0);
   }

   public static String m417(double var0) {
      return ((A0)W0.current("client")).m417(var0);
   }

   public static d m418() {
      return ((A0)W0.current("client")).m418();
   }

   public static LocalDate m419() {
      return ((A0)W0.current("client")).m419();
   }

   public static String m420(double var0) {
      return ((A0)W0.current("client")).m420(var0);
   }

   public static String m421(LocalDate var0) {
      return ((A0)W0.current("client")).m421(var0);
   }

   public static String m422(double var0) {
      return ((A0)W0.current("client")).m422(var0);
   }

   public static void m423() {
      ((A0)W0.current("client")).m423();
   }

   public static void m424(float var0) {
      ((A0)W0.current("client")).m424(var0);
   }

   public static void m425() {
      ((A0)W0.current("client")).m425();
   }

   public static void m426(ByteBuffer var0, int var1) {
      ((A0)W0.current("client")).m426(var0, var1);
   }

   public static ByteBuffer m427(String var0) {
      return ((A0)W0.current("client")).m427(var0);
   }

   public static void m428() {
      ((A0)W0.current("client")).m428();
   }

   public static float m429() {
      return ((A0)W0.current("client")).m429();
   }

   public static Vector3f m430(dev.uwuclient.e8.x.d var0, int var1, float var2, Vector3f var3) {
      return ((A0)W0.current("client")).m430(var0, var1, var2, var3);
   }

   public static void m431(dev.uwuclient.e8.x.d var0, int var1, Vector3f var2, float var3, Vector3f var4, float var5) {
      ((A0)W0.current("client")).m431(var0, var1, var2, var3, var4, var5);
   }

   public static Vector3f m432(Quaternionf var0, Vector3f var1) {
      return ((A0)W0.current("client")).m432(var0, var1);
   }

   public static float m433(p.n var0, long var1, long var3) {
      return ((A0)W0.current("client")).m433(var0, var1, var3);
   }

   public static long m434(p var0, int var1, long var2) {
      return ((A0)W0.current("client")).m434(var0, var1, var2);
   }

   public static p m435(String var0) {
      return ((A0)W0.current("client")).m435(var0);
   }

   public static float m436() {
      return ((A0)W0.current("client")).m436();
   }

   public static int m437(String var0, int var1) {
      return ((A0)W0.current("client")).m437(var0, var1);
   }

   public static long m438(long var0, int var2) {
      return ((A0)W0.current("client")).m438(var0, var2);
   }

   public static void m439() {
      ((A0)W0.current("client")).m439();
   }

   public static void m440() {
      ((A0)W0.current("client")).m440();
   }

   public static boolean m441() {
      return ((A0)W0.current("client")).m441();
   }

   public static String m442() {
      return ((A0)W0.current("client")).m442();
   }

   public static float m443() {
      return ((A0)W0.current("client")).m443();
   }

   public static boolean m444() {
      return ((A0)W0.current("client")).m444();
   }

   public static void m445() {
      ((A0)W0.current("client")).m445();
   }

   public static void m446() {
      ((A0)W0.current("client")).m446();
   }

   public static void m447() {
      ((A0)W0.current("client")).m447();
   }

   public static void m448() {
      ((A0)W0.current("client")).m448();
   }

   public static void m449(float var0, float var1) {
      ((A0)W0.current("client")).m449(var0, var1);
   }

   public static void m450(float var0, float var1, float var2) {
      ((A0)W0.current("client")).m450(var0, var1, var2);
   }

   public static float m451() {
      return ((A0)W0.current("client")).m451();
   }

   public static void m452() {
      ((A0)W0.current("client")).m452();
   }

   public static boolean m453() {
      return ((A0)W0.current("client")).m453();
   }

   public static void m454(boolean var0) {
      ((A0)W0.current("client")).m454(var0);
   }

   public static boolean m455(List var0) {
      return ((A0)W0.current("client")).m455(var0);
   }
}
