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

public interface A0 {
   void m0();

   void m1();

   void m2();

   void m3();

   void m4();

   void m5();

   void m6();

   void m7();

   void m8(class_11900 var1);

   void m9(WorldRenderContext var1);

   void m10();

   void m11();

   void m12();

   void m13();

   void m14();

   void m15();

   void m16();

   void m17(class_310 var1);

   void m18();

   void m19();

   void m20(class_310 var1);

   void m21(class_310 var1);

   void m22(class_310 var1);

   void m23(class_310 var1);

   void m24();

   void m25(class_310 var1);

   void m26(class_310 var1);

   void m27(class_310 var1);

   void m28(class_310 var1);

   void m29(class_310 var1, boolean var2);

   boolean m30();

   List m31(q var1, String var2, float var3, float var4, float var5);

   int m32(int var1);

   void m33(w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8);

   String m34(q var1, String var2, float var3, float var4, float var5);

   void m35();

   void m36();

   void m37(h var1);

   boolean m38();

   boolean m39();

   boolean m40();

   boolean m41();

   int m42();

   boolean m43();

   void m44();

   void m45(float var1, float var2);

   void m46();

   void m47(h var1, float var2, float var3);

   float m48();

   int m49();

   String m50(String var1);

   void m51();

   void m52();

   void m53();

   void m54();

   void m55(float var1, float var2, float var3);

   void m56();

   void m57();

   void m58(float var1, float var2);

   void m59(double var1);

   boolean m60();

   void m61(double var1, double var3, float[] var5);

   boolean m62(double var1, double var3, double var5, float var7, float var8, float[] var9);

   void m63(class_1309 var1, double var2, double var4);

   void m64();

   boolean m65(class_310 var1);

   boolean m66(class_310 var1);

   boolean m67(class_746 var1);

   class_1309 m68();

   float m69();

   float m70(double var1, double var3, double var5);

   float m71(float var1, float var2, float var3);

   o.l m72(o.l var1, Collection var2);

   GpuBuffer m73();

   void m74(int var1);

   class_243 m75(class_746 var1);

   float m76(class_746 var1);

   float m77(class_746 var1);

   void m78(class_746 var1, float var2, float var3, float var4);

   void m79();

   void m80(class_746 var1, float var2);

   void m81();

   boolean m82(String var1);

   InputStream m83(String var1);

   String[] m84();

   int[] m85(String var1);

   boolean m86(class_10055 var1);

   boolean m87();

   String m88(String var1);

   String m89(long var1);

   String m90(double var1, String var3, String var4);

   String m91(LocalDate var1);

   void m92(h var1, float var2);

   float m93(w var1, String var2, float var3, float var4, float var5, int var6);

   void m94();

   void m95();

   void m96(class_746 var1, float var2, float var3, float var4, float var5, float var6);

   void m97(class_746 var1, float var2, float var3, float var4, float var5, float var6);

   boolean m98();

   String m99();

   float m100(int var1);

   int m101(int var1, int var2);

   float m102();

   boolean m103(String var1);

   String m104(String var1, boolean var2);

   String m105(String var1);

   boolean m106(v var1);

   Map m107();

   void m108(w var1, String var2, class_2960 var3, float var4, float var5, float var6, float var7);

   void m109(w var1, float var2, float var3, float var4, int var5);

   double m110(o.l var1, Collection var2);

   double m111(o.l var1, Collection var2, int var3);

   void m112(w var1, float var2, float var3, float var4, float var5, String var6, float var7, float var8);

   String m113(int var1);

   int m114(int var1);

   d.z m115();

   void m116(class_437 var1);

   void m117(boolean var1);

   boolean m118(w var1, class_1799 var2, float var3, float var4, float var5);

   boolean m119(v var1);

   boolean m120();

   boolean m121();

   void m122(class_437 var1);

   boolean m123();

   void m124();

   void m125();

   String m126();

   String m127();

   void m128(w var1, float var2, float var3, float var4, String var5);

   boolean m129();

   CharSequence m130(CharSequence var1);

   void m131();

   int m132(int var1);

   void m133(
      w var1, z var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, boolean var13
   );

   boolean m134(t.r var1);

   void m135(w var1, t.r var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12);

   String m136();

   String m137();

   class_2561 m138(class_2561 var1);

   float m139(float var1);

   class_2561 m140();

   class_2561 m141(class_2561 var1, String var2);

   float m142(float var1, float var2, float var3);

   float m143(float var1);

   float m144(float var1);

   Vector3f m145(int var1, float var2, float var3, float var4, Vector3f var5);

   float m146(float var1);

   float m147(float var1);

   float m148(float var1);

   float m149(float var1);

   float m150(float var1);

   Vector3f m151(int var1, float var2, float var3, float var4, Quaternionf var5, Vector3f var6);

   float m152(float var1);

   void m153(float var1, float var2, float var3, Vector3f var4, Vector3f var5);

   float m154(float var1);

   float m155(float var1);

   float m156(float var1);

   float m157(float var1);

   float m158(float var1);

   float m159(float var1);

   float m160(float var1);

   Vector3f m161(int var1, float var2, float var3, float var4, float var5, float var6, Vector3f var7);

   float m162(float var1);

   float m163(float var1);

   float m164(float var1);

   float m165(float var1);

   float m166(float var1);

   float m167(int var1, float var2);

   float m168(float var1);

   float m169(float var1);

   float m170(float var1);

   float m171(float var1);

   float m172(float var1);

   float m173(int var1, float var2, float var3, float var4, float var5, Vector3f var6);

   float m174(int var1, float var2);

   void m175(class_1799 var1);

   void m176(boolean var1);

   void m177(boolean var1);

   float[] m178(class_1268 var1);

   boolean m179();

   boolean m180();

   void m181();

   class_1268 m182();

   boolean m183(class_1268 var1, float var2);

   float m184(class_1268 var1);

   double m185();

   void m186(class_1268 var1, boolean var2, double var3, c.j var5);

   float m187(float[] var1);

   float m188(float var1, float var2);

   void m189();

   void m190();

   void m191();

   void m192();

   void m193();

   void m194();

   void m195(float var1);

   int m196();

   int m197(int var1);

   int m198();

   float m199(int var1);

   void m200(w var1, float var2, float var3, float var4, int var5);

   long m201();

   float m202();

   class_1309 m203();

   float m204();

   dev.uwuclient.o.v.o m205();

   boolean m206(class_1297 var1, float[] var2);

   class_10707 m207(class_1309 var1);

   m m208(class_1309 var1);

   void m209();

   int m210();

   void m211(int var1);

   boolean m212();

   void m213(class_4587 var1, class_1268 var2, int var3, float var4);

   Matrix4f m214(class_1268 var1, int var2, float var3, Matrix4f var4);

   void m215();

   void m216(String var1, float var2, float var3);

   boolean m217();

   int m218(int var1, String var2);

   void m219();

   void m220(class_4184 var1, Matrix4fc var2, Matrix4fc var3);

   boolean m221();

   void m222(class_572 var1, class_10055 var2, class_4587 var3, class_11659 var4, int var5, int var6);

   void m223(class_1297 var1, byte var2);

   void m224(class_1297 var1, class_6880 var2, int var3);

   void m225(class_1297 var1, int var2);

   void m226(class_1297 var1, int var2, int var3);

   void m227(class_6880 var1, double var2, double var4, double var6);

   boolean m228();

   boolean m229(class_10042 var1);

   class_2960 m230(class_2960 var1, class_10042 var2, class_583 var3);

   void m231();

   boolean m232();

   void m233();

   void m234(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4);

   void m235(class_12076 var1);

   int m236(class_310 var1, int var2);

   void m237();

   void m238(class_310 var1);

   boolean m239();

   class_10185 m240(class_10185 var1);

   void m241(class_636 var1, class_2338 var2, class_2350 var3);

   void m242(class_636 var1, class_2338 var2, class_2350 var3);

   void m243(class_746 var1);

   void m244(class_243 var1, float var2, float var3);

   void m245(class_746 var1);

   void m246();

   void m247(class_4587 var1, float var2, class_746 var3);

   float m248(float var1);

   float m249(float var1);

   class_1799 m250(class_1268 var1);

   float m251(class_1799 var1);

   void m252(float var1);

   boolean m253();

   float m254(class_1268 var1, float var2);

   void m255(class_4587 var1, class_1268 var2, int var3);

   boolean m256(
      class_742 var1, class_1268 var2, class_1799 var3, float var4, float var5, float var6, class_4587 var7, class_11659 var8, int var9, class_898 var10
   );

   boolean m257(class_4587 var1, class_1268 var2, int var3);

   boolean m258();

   boolean m259();

   void m260(class_1268 var1, int var2);

   void m261();

   void m262(class_5912 var1);

   void m263();

   void m264(class_1309 var1);

   void m265(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4);

   void m266(class_310 var1, int var2, class_11908 var3);

   void m267(int var1);

   void m268(int var1);

   void m269(class_1657 var1, class_1297 var2);

   boolean m270(class_10444 var1, class_1799 var2, class_811 var3, class_11566 var4);

   boolean m271(class_6880 var1, double var2, double var4, double var6);

   void m272();

   void m273();

   void m274(Matrix4fc var1);

   void m275(class_12074 var1);

   boolean m276(boolean var1, class_243 var2);

   boolean m277(class_4665 var1, class_4597 var2, class_10017 var3, Quaternionf var4);

   boolean m278();

   float m279();

   void m280(boolean var1);

   boolean m281();

   void m282();

   void m283(class_4184 var1, Matrix4fc var2, Matrix4fc var3);

   boolean m284(class_10055 var1);

   float m285(float var1);

   float m286(float var1);

   float m287(float var1);

   float m288();

   class_243 m289(float var1);

   float m290(float var1);

   float m291();

   float m292(float var1);

   t.r m293();

   float[] m294();

   boolean m295();

   class_243 m296(float var1, float var2, float var3, float var4);

   boolean m297();

   class_243 m298(float var1);

   class_243 m299(float var1);

   class_243 m300(float var1);

   float m301(float var1);

   float m302();

   boolean m303();

   boolean m304(class_310 var1);

   boolean m305();

   float m306();

   boolean m307();

   class_241 m308(class_241 var1);

   boolean m309(class_1297 var1);

   class_243 m310(class_1297 var1);

   class_243 m311(class_1297 var1, class_243 var2);

   class_239 m312(class_1297 var1, float var2, Supplier var3);

   void m313();

   void m314(class_4184 var1, Matrix4fc var2, Matrix4fc var3);

   void m315(Matrix4f var1, Matrix4f var2);

   void m316();

   double m317();

   void m318(class_2338 var1);

   void m319(class_2338 var1, boolean var2);

   void m320(class_3965 var1);

   void m321(class_3965 var1, class_1269 var2);

   void m322(class_1297 var1, class_10017 var2);

   void m323(class_1297 var1, class_10017 var2);

   void m324();

   void m325(class_4184 var1, Matrix4fc var2, Matrix4fc var3);

   void m326(class_4184 var1, Matrix4fc var2, Matrix4fc var3);

   boolean m327(class_1309 var1);

   boolean m328(class_10017 var1, class_4587 var2);

   boolean m329();

   void m330(Args var1);

   void m331(class_304 var1, boolean var2);

   boolean m332();

   boolean m333();

   boolean m334();

   void m335(class_11890 var1, class_10055 var2);

   void m336();

   void m337();

   void m338(class_1297 var1, int var2);

   void m339(class_1297 var1, byte var2);

   void m340();

   void m341();

   void m342(class_1297 var1, class_10017 var2);

   class_11659 m343(class_10017 var1, class_11659 var2);

   class_11659 m344(class_11659 var1);

   void m345();

   void m346(int var1, int var2, float var3);

   void m347();

   void m348(class_1799 var1);

   void m349(Matrix4f var1, Matrix4f var2);

   void m350();

   class_4588 m351(int var1, class_1921 var2);

   boolean m352(String var1);

   boolean m353(class_2558 var1);

   class_2561 m354(class_640 var1, class_2561 var2);

   void m355(class_1297 var1, double var2);

   void m356(class_1297 var1);

   void m357(boolean var1);

   void m358(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4);

   void m359(class_243 var1, float var2);

   void m360(class_310 var1);

   void m361(class_310 var1);

   void m362(class_310 var1);

   void m363();

   void m364(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4);

   void m365(boolean var1);

   float m366(float var1);

   float m367(float var1);

   void m368(class_1309 var1, class_10042 var2, float var3);

   void m369(class_746 var1);

   class_10185 m370(class_10185 var1, float var2, float var3);

   class_241 m371(class_10185 var1);

   float m372(class_746 var1, float var2);

   float m373(class_746 var1, float var2);

   void m374(class_746 var1);

   boolean m375(class_1297 var1);

   void m376(class_1657 var1, boolean var2);

   void m377(class_310 var1);

   void m378(class_310 var1);

   class_10185 m379(class_10185 var1);

   void m380();

   void m381();

   void m382(Matrix4f var1, Matrix4f var2);

   void m383(Matrix4fc var1, Matrix4fc var2);

   void m384(Matrix4fc var1, Matrix4fc var2);

   void m385(class_9909 var1, class_9960 var2, GpuBufferSlice var3);

   void m386(class_9909 var1, class_9960 var2, GpuBufferSlice var3);

   void m387(class_9909 var1, class_9960 var2, GpuBufferSlice var3);

   boolean m388(long var1);

   void m389();

   float m390(float var1);

   void m391(Supplier var1);

   void m392();

   boolean m393();

   void m394();

   void m395();

   void m396();

   String m397(float var1);

   boolean m398(class_2583 var1, int var2);

   String m399(double var1);

   void m400();

   void m401(class_1309 var1, double var2, double var4);

   void m402(class_1309 var1, double var2, double var4);

   void m403(class_1309 var1, double var2);

   String m404(LocalDate var1);

   String m405(LocalDate var1);

   boolean m406(w var1, float var2, float var3, float var4, float var5, int var6);

   boolean m407(w var1, GameProfile var2, float var3, float var4, float var5, float var6, int var7);

   boolean m408(w var1, s var2, float var3, float var4, float var5, float var6, int var7);

   String m409(String var1);

   String m410(double var1);

   String m411(long var1);

   dev.uwuclient.ok.o m412();

   boolean m413();

   boolean m414();

   String m415(double var1);

   String m416(double var1);

   String m417(double var1);

   d m418();

   LocalDate m419();

   String m420(double var1);

   String m421(LocalDate var1);

   String m422(double var1);

   void m423();

   void m424(float var1);

   void m425();

   void m426(ByteBuffer var1, int var2);

   ByteBuffer m427(String var1);

   void m428();

   float m429();

   Vector3f m430(dev.uwuclient.e8.x.d var1, int var2, float var3, Vector3f var4);

   void m431(dev.uwuclient.e8.x.d var1, int var2, Vector3f var3, float var4, Vector3f var5, float var6);

   Vector3f m432(Quaternionf var1, Vector3f var2);

   float m433(p.n var1, long var2, long var4);

   long m434(p var1, int var2, long var3);

   p m435(String var1);

   float m436();

   int m437(String var1, int var2);

   long m438(long var1, int var3);

   void m439();

   void m440();

   boolean m441();

   String m442();

   float m443();

   boolean m444();

   void m445();

   void m446();

   void m447();

   void m448();

   void m449(float var1, float var2);

   void m450(float var1, float var2, float var3);

   float m451();

   void m452();

   boolean m453();

   void m454(boolean var1);

   boolean m455(List var1);
}
