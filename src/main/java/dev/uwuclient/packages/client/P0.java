package dev.uwuclient.packages.client;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.loader.api.ModuleContext;
import dev.uwuclient.loader.api.ModuleEntrypoint;
import dev.uwuclient.loader.api.winter.A0;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.o.v.m;
import dev.uwuclient.or.h;
import dev.uwuclient.packages.client.b.s;
import dev.uwuclient.packages.client.e7.x;
import dev.uwuclient.packages.client.e7.e.c;
import dev.uwuclient.packages.client.e7.i.v;
import dev.uwuclient.packages.client.e8.p;
import dev.uwuclient.packages.client.eh.k;
import dev.uwuclient.packages.client.er.r;
import dev.uwuclient.packages.client.ey.l;
import dev.uwuclient.packages.client.j.j;
import dev.uwuclient.packages.client.o.b;
import dev.uwuclient.packages.client.o.y;
import dev.uwuclient.packages.client.o.v.i;
import dev.uwuclient.packages.client.o2.f;
import dev.uwuclient.packages.client.ok.w;
import dev.uwuclient.packages.client.on.q;
import dev.uwuclient.packages.client.op.n;
import dev.uwuclient.packages.client.qr.e;
import dev.uwuclient.packages.client.qs.d;
import dev.uwuclient.packages.client.qs.g;
import dev.uwuclient.packages.client.qs.xk;
import dev.uwuclient.packages.client.qs.xu;
import dev.uwuclient.packages.client.t.z;
import dev.uwuclient.packages.client.w.o;
import dev.uwuclient.packages.client.w.t;
import dev.uwuclient.packages.client.w.u;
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

public final class P0 implements A0, ModuleEntrypoint, AutoCloseable {
   private AutoCloseable $px$5b5248648cc1458a955b0f25929033df(ModuleContext var1) {
      return this;
   }

   @Override
   public void close() {
   }

   @Override
   public void m0() {
      x.snap();
   }

   @Override
   public void m1() {
      q.init();
   }

   @Override
   public void m2() {
      n.init();
   }

   @Override
   public void m3() {
      b.register();
   }

   @Override
   public void m4() {
      i.init();
   }

   @Override
   public void m5() {
      w.init();
   }

   @Override
   public void m6() {
      dev.uwuclient.packages.client.ok.n.init();
   }

   @Override
   public void m7() {
      dev.uwuclient.packages.client.oh.q.init();
   }

   @Override
   public void m8(class_11900 var1) {
      d.init(var1);
   }

   @Override
   public void m9(WorldRenderContext var1) {
      dev.uwuclient.packages.client.qs.n.render(var1);
   }

   @Override
   public void m10() {
      k.close();
   }

   @Override
   public void m11() {
      g.stop();
   }

   @Override
   public void m12() {
      o.stop();
   }

   @Override
   public void m13() {
      u.close();
   }

   @Override
   public void m14() {
      dev.uwuclient.packages.client.w.g.close();
   }

   @Override
   public void m15() {
      t.close();
   }

   @Override
   public void m16() {
      dev.uwuclient.packages.client.qs.n.close();
   }

   @Override
   public void m17(class_310 var1) {
      p.stop(var1);
   }

   @Override
   public void m18() {
      s.reset();
   }

   @Override
   public void m19() {
      dev.uwuclient.packages.client.o3.s.drawWorldMask();
   }

   @Override
   public void m20(class_310 var1) {
      v.request(var1);
   }

   @Override
   public void m21(class_310 var1) {
      s.endTick(var1);
   }

   @Override
   public void m22(class_310 var1) {
      dev.uwuclient.packages.client.eh.x.tick(var1);
   }

   @Override
   public void m23(class_310 var1) {
      y.tick(var1);
   }

   @Override
   public void m24() {
      d.tick();
   }

   @Override
   public void m25(class_310 var1) {
      xk.tick(var1);
   }

   @Override
   public void m26(class_310 var1) {
      dev.uwuclient.packages.client.u.d.tick(var1);
   }

   @Override
   public void m27(class_310 var1) {
      p.tick(var1);
   }

   @Override
   public void m28(class_310 var1) {
      o.tick(var1);
   }

   @Override
   public void m29(class_310 var1, boolean var2) {
      v.tick(var1, var2);
   }

   @Override
   public boolean m30() {
      return f.russian();
   }

   @Override
   public List m31(dev.uwuclient.er.o.q var1, String var2, float var3, float var4, float var5) {
      return dev.uwuclient.packages.client.er.o.i.wrap(var1, var2, var3, var4, var5);
   }

   @Override
   public int m32(int var1) {
      return x.tint(var1);
   }

   @Override
   public void m33(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      c.surface(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public String m34(dev.uwuclient.er.o.q var1, String var2, float var3, float var4, float var5) {
      return dev.uwuclient.packages.client.er.o.i.ellipsize(var1, var2, var3, var4, var5);
   }

   @Override
   public void m35() {
      f.pause();
   }

   @Override
   public void m36() {
      f.resume();
   }

   @Override
   public void m37(h var1) {
      dev.uwuclient.packages.client.or.x.play(var1);
   }

   @Override
   public boolean m38() {
      return dev.uwuclient.packages.client.qs.f.capturing();
   }

   @Override
   public boolean m39() {
      return dev.uwuclient.packages.client.oj.o.inUse();
   }

   @Override
   public boolean m40() {
      return dev.uwuclient.packages.client.qr.p.active();
   }

   @Override
   public boolean m41() {
      return xk.mounted();
   }

   @Override
   public int m42() {
      return x.generation();
   }

   @Override
   public boolean m43() {
      return l.hidesHud();
   }

   @Override
   public void m44() {
      dev.uwuclient.packages.client.ey.c.open();
   }

   @Override
   public void m45(float var1, float var2) {
      dev.uwuclient.packages.client.ey.c.frame(var1, var2);
   }

   @Override
   public void m46() {
      dev.uwuclient.packages.client.ey.c.close();
   }

   @Override
   public void m47(h var1, float var2, float var3) {
      dev.uwuclient.packages.client.or.x.play(var1, var2, var3);
   }

   @Override
   public float m48() {
      return dev.uwuclient.packages.client.ey.c.progress();
   }

   @Override
   public int m49() {
      return x.accent();
   }

   @Override
   public String m50(String var1) {
      return f.tr(var1);
   }

   @Override
   public void m51() {
      dev.uwuclient.packages.client.ey.c.head();
   }

   @Override
   public void m52() {
      dev.uwuclient.packages.client.ey.c.back();
   }

   @Override
   public void m53() {
      dev.uwuclient.packages.client.ey.c.ground();
   }

   @Override
   public void m54() {
      dev.uwuclient.packages.client.ey.c.wide();
   }

   @Override
   public void m55(float var1, float var2, float var3) {
      dev.uwuclient.packages.client.ey.c.aim(var1, var2, var3);
   }

   @Override
   public void m56() {
      dev.uwuclient.packages.client.ey.c.portrait();
   }

   @Override
   public void m57() {
      dev.uwuclient.packages.client.ey.c.clearAround();
   }

   @Override
   public void m58(float var1, float var2) {
      dev.uwuclient.packages.client.ey.c.drag(var1, var2);
   }

   @Override
   public void m59(double var1) {
      dev.uwuclient.packages.client.ey.c.zoom(var1);
   }

   @Override
   public boolean m60() {
      return dev.uwuclient.packages.client.o.l.fresh();
   }

   @Override
   public void m61(double var1, double var3, float[] var5) {
      dev.uwuclient.packages.client.o.l.across(var1, var3, var5);
   }

   @Override
   public boolean m62(double var1, double var3, double var5, float var7, float var8, float[] var9) {
      return dev.uwuclient.packages.client.o.l.project(var1, var3, var5, var7, var8, var9);
   }

   @Override
   public void m63(class_1309 var1, double var2, double var4) {
      j.preview(var1, var2, var4);
   }

   @Override
   public void m64() {
      e.letGo();
   }

   @Override
   public boolean m65(class_310 var1) {
      return dev.uwuclient.packages.client.ow.u.here(var1);
   }

   @Override
   public boolean m66(class_310 var1) {
      return dev.uwuclient.packages.client.oy.f.chatHidden(var1);
   }

   @Override
   public boolean m67(class_746 var1) {
      return dev.uwuclient.packages.client.oy.f.still(var1);
   }

   @Override
   public class_1309 m68() {
      return e.target();
   }

   @Override
   public float m69() {
      return dev.uwuclient.packages.client.o.l.focal();
   }

   @Override
   public float m70(double var1, double var3, double var5) {
      return dev.uwuclient.packages.client.o.l.distance(var1, var3, var5);
   }

   @Override
   public float m71(float var1, float var2, float var3) {
      return z.scale(var1, var2, var3);
   }

   @Override
   public dev.uwuclient.o4.o.l m72(dev.uwuclient.o4.o.l var1, Collection var2) {
      return dev.uwuclient.packages.client.o4.y.next(var1, var2);
   }

   @Override
   public GpuBuffer m73() {
      return x.uniforms();
   }

   @Override
   public void m74(int var1) {
      y.onClick(var1);
   }

   @Override
   public class_243 m75(class_746 var1) {
      return dev.uwuclient.packages.client.qr.p.look(var1);
   }

   @Override
   public float m76(class_746 var1) {
      return dev.uwuclient.packages.client.qr.p.yaw(var1);
   }

   @Override
   public float m77(class_746 var1) {
      return dev.uwuclient.packages.client.qr.p.pitch(var1);
   }

   @Override
   public void m78(class_746 var1, float var2, float var3, float var4) {
      dev.uwuclient.packages.client.qr.p.turnDirect(var1, var2, var3, var4);
   }

   @Override
   public void m79() {
      dev.uwuclient.packages.client.qr.p.claim();
   }

   @Override
   public void m80(class_746 var1, float var2) {
      dev.uwuclient.packages.client.qr.p.release(var1, var2);
   }

   @Override
   public void m81() {
      dev.uwuclient.packages.client.qr.p.reset();
   }

   @Override
   public boolean m82(String var1) {
      return dev.uwuclient.packages.client.ob.c.construction(var1);
   }

   @Override
   public InputStream m83(String var1) {
      try {
         return dev.uwuclient.packages.client.oj.e.open(var1);
      } catch (java.io.IOException var2) {
         throw new RuntimeException(var2);
      }
   }

   @Override
   public String[] m84() {
      return dev.uwuclient.packages.client.e0.v.names();
   }

   @Override
   public int[] m85(String var1) {
      return dev.uwuclient.packages.client.e0.v.colours(var1);
   }

   @Override
   public boolean m86(class_10055 var1) {
      return dev.uwuclient.packages.client.qs.n.inClosedCabin(var1);
   }

   @Override
   public boolean m87() {
      return dev.uwuclient.packages.client.ew.b.active();
   }

   @Override
   public String m88(String var1) {
      return f.shown(var1);
   }

   @Override
   public String m89(long var1) {
      return dev.uwuclient.packages.client.ok.j.countShort(var1);
   }

   @Override
   public String m90(double var1, String var3, String var4) {
      return f.plural(var1, var3, var4);
   }

   @Override
   public String m91(LocalDate var1) {
      return dev.uwuclient.packages.client.ok.j.date(var1);
   }

   @Override
   public void m92(h var1, float var2) {
      dev.uwuclient.packages.client.or.x.play(var1, var2);
   }

   @Override
   public float m93(dev.uwuclient.er.w var1, String var2, float var3, float var4, float var5, int var6) {
      return c.keyCap(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void m94() {
      q.reset();
   }

   @Override
   public void m95() {
      dev.uwuclient.packages.client.qr.p.hold();
   }

   @Override
   public void m96(class_746 var1, float var2, float var3, float var4, float var5, float var6) {
      dev.uwuclient.packages.client.qr.p.turnTowards(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void m97(class_746 var1, float var2, float var3, float var4, float var5, float var6) {
      dev.uwuclient.packages.client.qr.p.turnAuraTowards(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public boolean m98() {
      return dev.uwuclient.packages.client.ew.b.sneaking();
   }

   @Override
   public String m99() {
      return dev.uwuclient.packages.client.ew.b.trace();
   }

   @Override
   public float m100(int var1) {
      return z.lightness(var1);
   }

   @Override
   public int m101(int var1, int var2) {
      return z.readable(var1, var2);
   }

   @Override
   public float m102() {
      return dev.uwuclient.packages.client.o.l.partialTick();
   }

   @Override
   public boolean m103(String var1) {
      return dev.uwuclient.packages.client.ec.t.minecraft(var1);
   }

   @Override
   public String m104(String var1, boolean var2) {
      return dev.uwuclient.packages.client.ec.t.clean(var1, var2);
   }

   @Override
   public String m105(String var1) {
      return dev.uwuclient.packages.client.ec.t.minecraftProblem(var1);
   }

   @Override
   public boolean m106(dev.uwuclient.eb.v var1) {
      return l.showsYou(var1);
   }

   @Override
   public Map m107() {
      return dev.uwuclient.packages.client.ow.u.team();
   }

   @Override
   public void m108(dev.uwuclient.er.w var1, String var2, class_2960 var3, float var4, float var5, float var6, float var7) {
      dev.uwuclient.packages.client.o4.d.draw(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   public void m109(dev.uwuclient.er.w var1, float var2, float var3, float var4, int var5) {
      dev.uwuclient.packages.client.ek.j.camera(var1, var2, var3, var4, var5);
   }

   @Override
   public double m110(dev.uwuclient.o4.o.l var1, Collection var2) {
      return dev.uwuclient.packages.client.o4.y.expected(var1, var2);
   }

   @Override
   public double m111(dev.uwuclient.o4.o.l var1, Collection var2, int var3) {
      return dev.uwuclient.packages.client.o4.y.within(var1, var2, var3);
   }

   @Override
   public void m112(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, String var6, float var7, float var8) {
      c.iconTile(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public String m113(int var1) {
      return c.keyName(var1);
   }

   @Override
   public int m114(int var1) {
      return x.logoTint(var1);
   }

   @Override
   public dev.uwuclient.ok.d.z m115() {
      return w.live();
   }

   @Override
   public void m116(class_437 var1) {
      dev.uwuclient.packages.client.g.n.open(var1);
   }

   @Override
   public void m117(boolean var1) {
      w.setDemo(var1);
   }

   @Override
   public boolean m118(dev.uwuclient.er.w var1, class_1799 var2, float var3, float var4, float var5) {
      return dev.uwuclient.packages.client.er.f.draw(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean m119(dev.uwuclient.eb.v var1) {
      return dev.uwuclient.packages.client.o7.d.offered(var1);
   }

   @Override
   public boolean m120() {
      return dev.uwuclient.packages.client.eu.w.active();
   }

   @Override
   public boolean m121() {
      return dev.uwuclient.packages.client.eu.q.available();
   }

   @Override
   public void m122(class_437 var1) {
      dev.uwuclient.packages.client.eu.q.open(var1);
   }

   @Override
   public boolean m123() {
      return dev.uwuclient.packages.client.o7.d.there();
   }

   @Override
   public void m124() {
      dev.uwuclient.packages.client.o7.d.remove();
   }

   @Override
   public void m125() {
      dev.uwuclient.packages.client.o7.d.place();
   }

   @Override
   public String m126() {
      return s.version();
   }

   @Override
   public String m127() {
      return s.lastGameplayStatus();
   }

   @Override
   public void m128(dev.uwuclient.er.w var1, float var2, float var3, float var4, String var5) {
      dev.uwuclient.packages.client.e2.p.drawOrInitial(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean m129() {
      return dev.uwuclient.packages.client.e2.p.present();
   }

   @Override
   public CharSequence m130(CharSequence var1) {
      return f.display(var1);
   }

   @Override
   public void m131() {
      dev.uwuclient.packages.client.eu.w.picked();
   }

   @Override
   public int m132(int var1) {
      return x.follow(var1);
   }

   @Override
   public void m133(
      dev.uwuclient.er.w var1,
      dev.uwuclient.on.z var2,
      String var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      boolean var13
   ) {
      dev.uwuclient.packages.client.on.u.draw(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @Override
   public boolean m134(dev.uwuclient.qs.t.r var1) {
      return dev.uwuclient.packages.client.qs.j.ready(var1);
   }

   @Override
   public void m135(
      dev.uwuclient.er.w var1,
      dev.uwuclient.qs.t.r var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      dev.uwuclient.packages.client.qs.j.draw(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @Override
   public String m136() {
      return xk.boardKeyName();
   }

   @Override
   public String m137() {
      return xk.keyName();
   }

   @Override
   public class_2561 m138(class_2561 var1) {
      return dev.uwuclient.packages.client.ek.o.own(var1);
   }

   @Override
   public float m139(float var1) {
      return z.clamp01(var1);
   }

   @Override
   public class_2561 m140() {
      return dev.uwuclient.packages.client.ek.o.prefix();
   }

   @Override
   public class_2561 m141(class_2561 var1, String var2) {
      return dev.uwuclient.packages.client.ek.o.withRoles(var1, var2);
   }

   @Override
   public float m142(float var1, float var2, float var3) {
      return dev.uwuclient.packages.client.ou.k.smoothstep(var1, var2, var3);
   }

   @Override
   public float m143(float var1) {
      return dev.uwuclient.packages.client.ou.k.easeOut(var1);
   }

   @Override
   public float m144(float var1) {
      return dev.uwuclient.packages.client.ou.k.ghostRadius(var1);
   }

   @Override
   public Vector3f m145(int var1, float var2, float var3, float var4, Vector3f var5) {
      return dev.uwuclient.packages.client.ou.k.ghost(var1, var2, var3, var4, var5);
   }

   @Override
   public float m146(float var1) {
      return dev.uwuclient.packages.client.ou.k.circleRadius(var1);
   }

   @Override
   public float m147(float var1) {
      return dev.uwuclient.packages.client.ou.k.circleHeight(var1);
   }

   @Override
   public float m148(float var1) {
      return dev.uwuclient.packages.client.ou.k.easeOutBack(var1);
   }

   @Override
   public float m149(float var1) {
      return dev.uwuclient.packages.client.ou.k.markerSize(var1);
   }

   @Override
   public float m150(float var1) {
      return dev.uwuclient.packages.client.ou.k.crystalRadius(var1);
   }

   @Override
   public Vector3f m151(int var1, float var2, float var3, float var4, Quaternionf var5, Vector3f var6) {
      return dev.uwuclient.packages.client.ou.k.crystal(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public float m152(float var1) {
      return dev.uwuclient.packages.client.ou.k.orbitRadius(var1);
   }

   @Override
   public void m153(float var1, float var2, float var3, Vector3f var4, Vector3f var5) {
      dev.uwuclient.packages.client.ou.k.orbitAxes(var1, var2, var3, var4, var5);
   }

   @Override
   public float m154(float var1) {
      return dev.uwuclient.packages.client.ou.k.squareSize(var1);
   }

   @Override
   public float m155(float var1) {
      return dev.uwuclient.packages.client.ou.k.squareBreath(var1);
   }

   @Override
   public float m156(float var1) {
      return dev.uwuclient.packages.client.ou.k.squareCorners(var1);
   }

   @Override
   public float m157(float var1) {
      return dev.uwuclient.packages.client.ou.k.squareTurn(var1);
   }

   @Override
   public float m158(float var1) {
      return dev.uwuclient.packages.client.ou.k.squareInnerTurn(var1);
   }

   @Override
   public float m159(float var1) {
      return dev.uwuclient.packages.client.ou.k.squareInner(var1);
   }

   @Override
   public float m160(float var1) {
      return dev.uwuclient.packages.client.ou.k.helixRadius(var1);
   }

   @Override
   public Vector3f m161(int var1, float var2, float var3, float var4, float var5, float var6, Vector3f var7) {
      return dev.uwuclient.packages.client.ou.k.helix(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   public float m162(float var1) {
      return dev.uwuclient.packages.client.ou.k.focusMargin(var1);
   }

   @Override
   public float m163(float var1) {
      return dev.uwuclient.packages.client.ou.k.focusSnap(var1);
   }

   @Override
   public float m164(float var1) {
      return dev.uwuclient.packages.client.ou.k.focusBreath(var1);
   }

   @Override
   public float m165(float var1) {
      return dev.uwuclient.packages.client.ou.k.focusArms(var1);
   }

   @Override
   public float m166(float var1) {
      return dev.uwuclient.packages.client.ou.k.pulseReach(var1);
   }

   @Override
   public float m167(int var1, float var2) {
      return dev.uwuclient.packages.client.ou.k.pulseAge(var1, var2);
   }

   @Override
   public float m168(float var1) {
      return dev.uwuclient.packages.client.ou.k.pulseFade(var1);
   }

   @Override
   public float m169(float var1) {
      return dev.uwuclient.packages.client.ou.k.pulseSpread(var1);
   }

   @Override
   public float m170(float var1) {
      return dev.uwuclient.packages.client.ou.k.pulseSwell(var1);
   }

   @Override
   public float m171(float var1) {
      return dev.uwuclient.packages.client.ou.k.pulseHeart(var1);
   }

   @Override
   public float m172(float var1) {
      return dev.uwuclient.packages.client.ou.k.sparkleRadius(var1);
   }

   @Override
   public float m173(int var1, float var2, float var3, float var4, float var5, Vector3f var6) {
      return dev.uwuclient.packages.client.ou.k.sparkle(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public float m174(int var1, float var2) {
      return dev.uwuclient.packages.client.ou.k.sparkleTurn(var1, var2);
   }

   @Override
   public void m175(class_1799 var1) {
      dev.uwuclient.packages.client.f.f.setPreview(var1);
   }

   @Override
   public void m176(boolean var1) {
      dev.uwuclient.packages.client.f.f.setDemoSwing(var1);
   }

   @Override
   public void m177(boolean var1) {
      dev.uwuclient.packages.client.f.f.setDemoWalk(var1);
   }

   @Override
   public float[] m178(class_1268 var1) {
      return dev.uwuclient.packages.client.f.f.shown(var1);
   }

   @Override
   public boolean m179() {
      return dev.uwuclient.packages.client.f.f.demoSwing();
   }

   @Override
   public boolean m180() {
      return dev.uwuclient.packages.client.f.f.demoWalk();
   }

   @Override
   public void m181() {
      dev.uwuclient.packages.client.f.f.hitOnce();
   }

   @Override
   public class_1268 m182() {
      return dev.uwuclient.packages.client.f.f.lastSwung();
   }

   @Override
   public boolean m183(class_1268 var1, float var2) {
      return dev.uwuclient.packages.client.f.f.swingingWithin(var1, var2);
   }

   @Override
   public float m184(class_1268 var1) {
      return dev.uwuclient.packages.client.f.f.swingSeconds(var1);
   }

   @Override
   public double m185() {
      return dev.uwuclient.packages.client.f.f.clock();
   }

   @Override
   public void m186(class_1268 var1, boolean var2, double var3, dev.uwuclient.f.c.j var5) {
      dev.uwuclient.packages.client.f.f.swingAt(var1, var2, var3, var5);
   }

   @Override
   public float m187(float[] var1) {
      return dev.uwuclient.packages.client.o3.s.handLight(var1);
   }

   @Override
   public float m188(float var1, float var2) {
      return dev.uwuclient.packages.client.qr.t.nearest(var1, var2);
   }

   @Override
   public void m189() {
      q.render();
   }

   @Override
   public void m190() {
      n.render();
   }

   @Override
   public void m191() {
      dev.uwuclient.packages.client.og.o.render();
   }

   @Override
   public void m192() {
      dev.uwuclient.packages.client.ea.z.render();
   }

   @Override
   public void m193() {
      dev.uwuclient.packages.client.qs.k.render();
   }

   @Override
   public void m194() {
      dev.uwuclient.packages.client.o7.d.render();
   }

   @Override
   public void m195(float var1) {
      y.frame(var1);
   }

   @Override
   public int m196() {
      return f.revision();
   }

   @Override
   public int m197(int var1) {
      return y.cps(var1);
   }

   @Override
   public int m198() {
      return y.fps();
   }

   @Override
   public float m199(int var1) {
      return y.frameTime(var1);
   }

   @Override
   public void m200(dev.uwuclient.er.w var1, float var2, float var3, float var4, int var5) {
      dev.uwuclient.packages.client.ek.j.cameraShadow(var1, var2, var3, var4, var5);
   }

   @Override
   public long m201() {
      return y.sessionMillis();
   }

   @Override
   public float m202() {
      return y.speed();
   }

   @Override
   public class_1309 m203() {
      return i.target();
   }

   @Override
   public float m204() {
      return i.acquiredAt();
   }

   @Override
   public dev.uwuclient.o.v.o m205() {
      return dev.uwuclient.packages.client.o.v.u.mode();
   }

   @Override
   public boolean m206(class_1297 var1, float[] var2) {
      return dev.uwuclient.packages.client.t.e.bounds(var1, var2);
   }

   @Override
   public class_10707 m207(class_1309 var1) {
      return i.shield(var1);
   }

   @Override
   public m m208(class_1309 var1) {
      return i.stats(var1);
   }

   @Override
   public void m209() {
      j.clear();
   }

   @Override
   public int m210() {
      return v.key();
   }

   @Override
   public void m211(int var1) {
      v.setKey(var1);
   }

   @Override
   public boolean m212() {
      return dev.uwuclient.packages.client.f.f.swingsOwned();
   }

   @Override
   public void m213(class_4587 var1, class_1268 var2, int var3, float var4) {
      dev.uwuclient.packages.client.f.f.armPose(var1, var2, var3, var4);
   }

   @Override
   public Matrix4f m214(class_1268 var1, int var2, float var3, Matrix4f var4) {
      return dev.uwuclient.packages.client.f.f.placement(var1, var2, var3, var4);
   }

   @Override
   public void m215() {
      dev.uwuclient.packages.client.u.d.reset();
   }

   @Override
   public void m216(String var1, float var2, float var3) {
      dev.uwuclient.packages.client.u.s.play(var1, var2, var3);
   }

   @Override
   public boolean m217() {
      return dev.uwuclient.packages.client.u.d.held();
   }

   @Override
   public int m218(int var1, String var2) {
      return dev.uwuclient.packages.client.eh.x.nature(var1, var2);
   }

   @Override
   public void m219() {
      dev.uwuclient.packages.client.oc.p.render();
   }

   @Override
   public void m220(class_4184 var1, Matrix4fc var2, Matrix4fc var3) {
      dev.uwuclient.packages.client.oc.p.beginFrame(var1, var2, var3);
   }

   @Override
   public boolean m221() {
      return dev.uwuclient.packages.client.s.w.active();
   }

   @Override
   public void m222(class_572 var1, class_10055 var2, class_4587 var3, class_11659 var4, int var5, int var6) {
      dev.uwuclient.packages.client.s.w.submit(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void m223(class_1297 var1, byte var2) {
      i.onEntityEvent(var1, var2);
   }

   @Override
   public void m224(class_1297 var1, class_6880 var2, int var3) {
      i.onDamage(var1, var2, var3);
   }

   @Override
   public void m225(class_1297 var1, int var2) {
      q.onDamage(var1, var2);
   }

   @Override
   public void m226(class_1297 var1, int var2, int var3) {
      dev.uwuclient.packages.client.o3.s.onDamage(var1, var2, var3);
   }

   @Override
   public void m227(class_6880 var1, double var2, double var4, double var6) {
      i.onSound(var1, var2, var4, var6);
   }

   @Override
   public boolean m228() {
      return t.hideVanillaClouds();
   }

   @Override
   public boolean m229(class_10042 var1) {
      return k.applies(var1);
   }

   @Override
   public class_2960 m230(class_2960 var1, class_10042 var2, class_583 var3) {
      return k.texture(var1, var2, var3);
   }

   @Override
   public void m231() {
      k.clear();
   }

   @Override
   public boolean m232() {
      return dev.uwuclient.packages.client.v.d.hidesClouds();
   }

   @Override
   public void m233() {
      dev.uwuclient.packages.client.v.d.render();
   }

   @Override
   public void m234(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4) {
      dev.uwuclient.packages.client.v.d.beginFrame(var1, var2, var3, var4);
   }

   @Override
   public void m235(class_12076 var1) {
      dev.uwuclient.packages.client.v.d.sky(var1);
   }

   @Override
   public int m236(class_310 var1, int var2) {
      return dev.uwuclient.packages.client.y.n.delay(var1, var2);
   }

   @Override
   public void m237() {
      dev.uwuclient.packages.client.qs.n.renderSheets();
   }

   @Override
   public void m238(class_310 var1) {
      s.beforeTick(var1);
   }

   @Override
   public boolean m239() {
      return dev.uwuclient.packages.client.b.j.unattended();
   }

   @Override
   public class_10185 m240(class_10185 var1) {
      return s.input(var1);
   }

   @Override
   public void m241(class_636 var1, class_2338 var2, class_2350 var3) {
      s.beforeStart(var1, var2, var3);
   }

   @Override
   public void m242(class_636 var1, class_2338 var2, class_2350 var3) {
      s.beforeContinue(var1, var2, var3);
   }

   @Override
   public void m243(class_746 var1) {
      s.beforeTravel(var1);
   }

   @Override
   public void m244(class_243 var1, float var2, float var3) {
      s.serverAdjusted(var1, var2, var3);
   }

   @Override
   public void m245(class_746 var1) {
      s.afterMovement(var1);
   }

   @Override
   public void m246() {
      dev.uwuclient.packages.client.f.f.frame();
   }

   @Override
   public void m247(class_4587 var1, float var2, class_746 var3) {
      dev.uwuclient.packages.client.f.f.beginHands(var1, var2, var3);
   }

   @Override
   public float m248(float var1) {
      return dev.uwuclient.packages.client.f.f.swayPitch(var1);
   }

   @Override
   public float m249(float var1) {
      return dev.uwuclient.packages.client.f.f.swayYaw(var1);
   }

   @Override
   public class_1799 m250(class_1268 var1) {
      return dev.uwuclient.packages.client.f.f.preview(var1);
   }

   @Override
   public float m251(class_1799 var1) {
      return dev.uwuclient.packages.client.f.f.studioLowered(var1);
   }

   @Override
   public void m252(float var1) {
      dev.uwuclient.packages.client.f.f.traceLowered(var1);
   }

   @Override
   public boolean m253() {
      return dev.uwuclient.packages.client.f.f.emptyHandShown();
   }

   @Override
   public float m254(class_1268 var1, float var2) {
      return dev.uwuclient.packages.client.f.f.equip(var1, var2);
   }

   @Override
   public void m255(class_4587 var1, class_1268 var2, int var3) {
      dev.uwuclient.packages.client.f.f.place(var1, var2, var3);
   }

   @Override
   public boolean m256(
      class_742 var1, class_1268 var2, class_1799 var3, float var4, float var5, float var6, class_4587 var7, class_11659 var8, int var9, class_898 var10
   ) {
      return dev.uwuclient.packages.client.u.z.render(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   @Override
   public boolean m257(class_4587 var1, class_1268 var2, int var3) {
      return dev.uwuclient.packages.client.f.f.swingItem(var1, var2, var3);
   }

   @Override
   public boolean m258() {
      return dev.uwuclient.packages.client.f.f.cooldownDip();
   }

   @Override
   public boolean m259() {
      return dev.uwuclient.packages.client.f.f.instantSwitch();
   }

   @Override
   public void m260(class_1268 var1, int var2) {
      dev.uwuclient.packages.client.f.f.onSwing(var1, var2);
   }

   @Override
   public void m261() {
      dev.uwuclient.packages.client.u.d.onSwing();
   }

   @Override
   public void m262(class_5912 var1) {
      dev.uwuclient.packages.client.oh.y.preload(var1);
   }

   @Override
   public void m263() {
      j.render();
   }

   @Override
   public void m264(class_1309 var1) {
      j.onJump(var1);
   }

   @Override
   public void m265(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4) {
      j.beginFrame(var1, var2, var3, var4);
   }

   @Override
   public void m266(class_310 var1, int var2, class_11908 var3) {
      v.keyPress(var1, var2, var3);
   }

   @Override
   public void m267(int var1) {
      dev.uwuclient.packages.client.u.d.onKey(var1);
   }

   @Override
   public void m268(int var1) {
      s.onKey(var1);
   }

   @Override
   public void m269(class_1657 var1, class_1297 var2) {
      dev.uwuclient.packages.client.u.d.onAttack(var1, var2);
   }

   @Override
   public boolean m270(class_10444 var1, class_1799 var2, class_811 var3, class_11566 var4) {
      return dev.uwuclient.packages.client.u.v.update(var1, var2, var3, var4);
   }

   @Override
   public boolean m271(class_6880 var1, double var2, double var4, double var6) {
      return dev.uwuclient.packages.client.u.d.mutes(var1, var2, var4, var6);
   }

   @Override
   public void m272() {
      dev.uwuclient.packages.client.u.d.attackStarts();
   }

   @Override
   public void m273() {
      dev.uwuclient.packages.client.u.d.attackSwings();
   }

   @Override
   public void m274(Matrix4fc var1) {
      dev.uwuclient.packages.client.ev.y.beginFrame(var1);
   }

   @Override
   public void m275(class_12074 var1) {
      dev.uwuclient.packages.client.ev.y.extract(var1);
   }

   @Override
   public boolean m276(boolean var1, class_243 var2) {
      return dev.uwuclient.packages.client.ev.y.render(var1, var2);
   }

   @Override
   public boolean m277(class_4665 var1, class_4597 var2, class_10017 var3, Quaternionf var4) {
      return dev.uwuclient.packages.client.e3.i.renderEntityFlame(var1, var2, var3, var4);
   }

   @Override
   public boolean m278() {
      return dev.uwuclient.packages.client.e3.i.replacesOverlay();
   }

   @Override
   public float m279() {
      return dev.uwuclient.packages.client.e3.i.vanillaDrop();
   }

   @Override
   public void m280(boolean var1) {
      dev.uwuclient.packages.client.e3.i.render(var1);
   }

   @Override
   public boolean m281() {
      return dev.uwuclient.packages.client.e3.m.active();
   }

   @Override
   public void m282() {
      dev.uwuclient.packages.client.ez.o.render();
   }

   @Override
   public void m283(class_4184 var1, Matrix4fc var2, Matrix4fc var3) {
      dev.uwuclient.packages.client.ez.o.beginFrame(var1, var2, var3);
   }

   @Override
   public boolean m284(class_10055 var1) {
      return dev.uwuclient.packages.client.qs.n.isRider(var1);
   }

   @Override
   public float m285(float var1) {
      return xk.boarding(var1);
   }

   @Override
   public float m286(float var1) {
      return xk.cameraYawOffset(var1);
   }

   @Override
   public float m287(float var1) {
      return xk.yaw(var1);
   }

   @Override
   public float m288() {
      return dev.uwuclient.packages.client.qs.n.partialTick();
   }

   @Override
   public class_243 m289(float var1) {
      return dev.uwuclient.packages.client.qs.n.riderOffset(var1);
   }

   @Override
   public float m290(float var1) {
      return dev.uwuclient.packages.client.qs.n.riderPitch(var1);
   }

   @Override
   public float m291() {
      return dev.uwuclient.packages.client.qs.n.riderForward();
   }

   @Override
   public float m292(float var1) {
      return dev.uwuclient.packages.client.qs.n.riderBank(var1);
   }

   @Override
   public dev.uwuclient.qs.t.r m293() {
      return xk.spec();
   }

   @Override
   public float[] m294() {
      return xk.devCamera();
   }

   @Override
   public boolean m295() {
      return xk.visible();
   }

   @Override
   public class_243 m296(float var1, float var2, float var3, float var4) {
      return dev.uwuclient.packages.client.qs.n.worldPoint(var1, var2, var3, var4);
   }

   @Override
   public boolean m297() {
      return dev.uwuclient.packages.client.qs.n.cockpitActive();
   }

   @Override
   public class_243 m298(float var1) {
      return dev.uwuclient.packages.client.qs.n.cockpitPosition(var1);
   }

   @Override
   public class_243 m299(float var1) {
      return dev.uwuclient.packages.client.qs.n.seatEye(var1);
   }

   @Override
   public class_243 m300(float var1) {
      return dev.uwuclient.packages.client.qs.n.cameraOffset(var1);
   }

   @Override
   public float m301(float var1) {
      return xk.crank(var1);
   }

   @Override
   public float m302() {
      return xk.steering();
   }

   @Override
   public boolean m303() {
      return xk.driving();
   }

   @Override
   public boolean m304(class_310 var1) {
      return xk.controlsAvailable(var1);
   }

   @Override
   public boolean m305() {
      return xk.entering();
   }

   @Override
   public float m306() {
      return xk.inputScale();
   }

   @Override
   public boolean m307() {
      return xk.wantsHop();
   }

   @Override
   public class_241 m308(class_241 var1) {
      return xk.drivingInput(var1);
   }

   @Override
   public boolean m309(class_1297 var1) {
      return xu.applies(var1);
   }

   @Override
   public class_243 m310(class_1297 var1) {
      return xu.view(var1);
   }

   @Override
   public class_243 m311(class_1297 var1, class_243 var2) {
      return xu.eye(var1, var2);
   }

   @Override
   public class_239 m312(class_1297 var1, float var2, Supplier var3) {
      return xu.pick(var1, var2, var3);
   }

   @Override
   public void m313() {
      dev.uwuclient.packages.client.qs.n.beginWorld();
   }

   @Override
   public void m314(class_4184 var1, Matrix4fc var2, Matrix4fc var3) {
      dev.uwuclient.packages.client.qs.k.beginFrame(var1, var2, var3);
   }

   @Override
   public void m315(Matrix4f var1, Matrix4f var2) {
      dev.uwuclient.packages.client.qs.n.frameMatrices(var1, var2);
   }

   @Override
   public void m316() {
      dev.uwuclient.packages.client.qs.n.endWorld();
   }

   @Override
   public double m317() {
      return dev.uwuclient.packages.client.qs.l.mouseScale();
   }

   @Override
   public void m318(class_2338 var1) {
      dev.uwuclient.packages.client.ev.y.beforeBreak(var1);
   }

   @Override
   public void m319(class_2338 var1, boolean var2) {
      dev.uwuclient.packages.client.ev.y.afterBreak(var1, var2);
   }

   @Override
   public void m320(class_3965 var1) {
      dev.uwuclient.packages.client.ev.y.beforeUse(var1);
   }

   @Override
   public void m321(class_3965 var1, class_1269 var2) {
      dev.uwuclient.packages.client.ev.y.afterUse(var1, var2);
   }

   @Override
   public void m322(class_1297 var1, class_10017 var2) {
      dev.uwuclient.packages.client.ek.o.decorate(var1, var2);
   }

   @Override
   public void m323(class_1297 var1, class_10017 var2) {
      dev.uwuclient.packages.client.t.e.extract(var1, var2);
   }

   @Override
   public void m324() {
      dev.uwuclient.packages.client.t.e.render();
   }

   @Override
   public void m325(class_4184 var1, Matrix4fc var2, Matrix4fc var3) {
      dev.uwuclient.packages.client.t.e.beginFrame(var1, var2, var3);
   }

   @Override
   public void m326(class_4184 var1, Matrix4fc var2, Matrix4fc var3) {
      dev.uwuclient.packages.client.o.l.beginFrame(var1, var2, var3);
   }

   @Override
   public boolean m327(class_1309 var1) {
      return dev.uwuclient.packages.client.t.e.showOwn(var1);
   }

   @Override
   public boolean m328(class_10017 var1, class_4587 var2) {
      return dev.uwuclient.packages.client.t.e.capture(var1, var2);
   }

   @Override
   public boolean m329() {
      return dev.uwuclient.packages.client.qs.h.skipSecondaryFrame();
   }

   @Override
   public void m330(Args var1) {
      dev.uwuclient.packages.client.qs.h.mainFrame(var1);
   }

   @Override
   public void m331(class_304 var1, boolean var2) {
      dev.uwuclient.packages.client.qs.v.keyState(var1, var2);
   }

   @Override
   public boolean m332() {
      return dev.uwuclient.packages.client.qs.v.attack();
   }

   @Override
   public boolean m333() {
      return dev.uwuclient.packages.client.qs.v.blockAttackHold();
   }

   @Override
   public boolean m334() {
      return dev.uwuclient.packages.client.qs.v.use();
   }

   @Override
   public void m335(class_11890 var1, class_10055 var2) {
      l.pose(var1, var2);
   }

   @Override
   public void m336() {
      w.onBlockBroken();
   }

   @Override
   public void m337() {
      w.onBlockPlaced();
   }

   @Override
   public void m338(class_1297 var1, int var2) {
      w.onDamage(var1, var2);
   }

   @Override
   public void m339(class_1297 var1, byte var2) {
      w.onEntityEvent(var1, var2);
   }

   @Override
   public void m340() {
      w.onDeath();
   }

   @Override
   public void m341() {
      w.onChat();
   }

   @Override
   public void m342(class_1297 var1, class_10017 var2) {
      dev.uwuclient.packages.client.o3.s.extract(var1, var2);
   }

   @Override
   public class_11659 m343(class_10017 var1, class_11659 var2) {
      return dev.uwuclient.packages.client.o3.s.collector(var1, var2);
   }

   @Override
   public class_11659 m344(class_11659 var1) {
      return dev.uwuclient.packages.client.o3.s.handCollector(var1);
   }

   @Override
   public void m345() {
      dev.uwuclient.packages.client.o3.s.drawHandMask();
   }

   @Override
   public void m346(int var1, int var2, float var3) {
      dev.uwuclient.packages.client.o3.s.hudProjection(var1, var2, var3);
   }

   @Override
   public void m347() {
      dev.uwuclient.packages.client.o3.s.composite();
   }

   @Override
   public void m348(class_1799 var1) {
      dev.uwuclient.packages.client.o3.s.submittingItem(var1);
   }

   @Override
   public void m349(Matrix4f var1, Matrix4f var2) {
      dev.uwuclient.packages.client.o3.s.beginFrame(var1, var2);
   }

   @Override
   public void m350() {
      dev.uwuclient.packages.client.o3.s.endLevel();
   }

   @Override
   public class_4588 m351(int var1, class_1921 var2) {
      return dev.uwuclient.packages.client.o3.s.maskBuffer(var1, var2);
   }

   @Override
   public boolean m352(String var1) {
      return dev.uwuclient.packages.client.ek.v.intercept(var1);
   }

   @Override
   public boolean m353(class_2558 var1) {
      return dev.uwuclient.packages.client.ek.b.click(var1);
   }

   @Override
   public class_2561 m354(class_640 var1, class_2561 var2) {
      return dev.uwuclient.packages.client.ek.o.tab(var1, var2);
   }

   @Override
   public void m355(class_1297 var1, double var2) {
      dev.uwuclient.packages.client.e9.i.onLand(var1, var2);
   }

   @Override
   public void m356(class_1297 var1) {
      dev.uwuclient.packages.client.e9.i.onStep(var1);
   }

   @Override
   public void m357(boolean var1) {
      dev.uwuclient.packages.client.e9.i.render(var1);
   }

   @Override
   public void m358(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4) {
      dev.uwuclient.packages.client.e9.i.beginFrame(var1, var2, var3, var4);
   }

   @Override
   public void m359(class_243 var1, float var2) {
      dev.uwuclient.packages.client.e9.i.onBlast(var1, var2);
   }

   @Override
   public void m360(class_310 var1) {
      e.tick(var1);
   }

   @Override
   public void m361(class_310 var1) {
      e.attackTick(var1);
   }

   @Override
   public void m362(class_310 var1) {
      e.endTick(var1);
   }

   @Override
   public void m363() {
      dev.uwuclient.packages.client.qr.k.render();
   }

   @Override
   public void m364(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4) {
      dev.uwuclient.packages.client.qr.k.beginFrame(var1, var2, var3, var4);
   }

   @Override
   public void m365(boolean var1) {
      dev.uwuclient.packages.client.qr.p.setWorldPass(var1);
   }

   @Override
   public float m366(float var1) {
      return dev.uwuclient.packages.client.qr.p.sentYaw(var1);
   }

   @Override
   public float m367(float var1) {
      return dev.uwuclient.packages.client.qr.p.sentPitch(var1);
   }

   @Override
   public void m368(class_1309 var1, class_10042 var2, float var3) {
      dev.uwuclient.packages.client.qr.p.pose(var1, var2, var3);
   }

   @Override
   public void m369(class_746 var1) {
      dev.uwuclient.packages.client.qr.p.serverHasView(var1);
   }

   @Override
   public class_10185 m370(class_10185 var1, float var2, float var3) {
      return dev.uwuclient.packages.client.qr.h.correct(var1, var2, var3);
   }

   @Override
   public class_241 m371(class_10185 var1) {
      return dev.uwuclient.packages.client.qr.h.moveVector(var1);
   }

   @Override
   public float m372(class_746 var1, float var2) {
      return dev.uwuclient.packages.client.qr.p.packetYaw(var1, var2);
   }

   @Override
   public float m373(class_746 var1, float var2) {
      return dev.uwuclient.packages.client.qr.p.packetViewYaw(var1, var2);
   }

   @Override
   public void m374(class_746 var1) {
      dev.uwuclient.packages.client.qr.p.serverHasItemView(var1);
   }

   @Override
   public boolean m375(class_1297 var1) {
      return dev.uwuclient.packages.client.o7.d.is(var1);
   }

   @Override
   public void m376(class_1657 var1, boolean var2) {
      dev.uwuclient.packages.client.o7.d.hit(var1, var2);
   }

   @Override
   public void m377(class_310 var1) {
      dev.uwuclient.packages.client.op.k.tick(var1);
   }

   @Override
   public void m378(class_310 var1) {
      dev.uwuclient.packages.client.ew.b.beforeMovement(var1);
   }

   @Override
   public class_10185 m379(class_10185 var1) {
      return dev.uwuclient.packages.client.ew.b.shapeInput(var1);
   }

   @Override
   public void m380() {
      dev.uwuclient.packages.client.w.g.renderAfterLevel();
   }

   @Override
   public void m381() {
      u.renderAfterLevel();
   }

   @Override
   public void m382(Matrix4f var1, Matrix4f var2) {
      t.capture(var1, var2);
   }

   @Override
   public void m383(Matrix4fc var1, Matrix4fc var2) {
      dev.uwuclient.packages.client.w.g.capture(var1, var2);
   }

   @Override
   public void m384(Matrix4fc var1, Matrix4fc var2) {
      u.capture(var1, var2);
   }

   @Override
   public void m385(class_9909 var1, class_9960 var2, GpuBufferSlice var3) {
      t.addPass(var1, var2, var3);
   }

   @Override
   public void m386(class_9909 var1, class_9960 var2, GpuBufferSlice var3) {
      dev.uwuclient.packages.client.w.g.addPass(var1, var2, var3);
   }

   @Override
   public void m387(class_9909 var1, class_9960 var2, GpuBufferSlice var3) {
      u.addPass(var1, var2, var3);
   }

   @Override
   public boolean m388(long var1) {
      return dev.uwuclient.packages.client.e7.d.apply(var1);
   }

   @Override
   public void m389() {
      dev.uwuclient.packages.client.qs.l.frame();
   }

   @Override
   public float m390(float var1) {
      return dev.uwuclient.packages.client.qs.l.fov(var1);
   }

   @Override
   public void m391(Supplier var1) {
      f.bind(var1);
   }

   @Override
   public void m392() {
      xk.clear();
   }

   @Override
   public boolean m393() {
      return xk.canEnter();
   }

   @Override
   public void m394() {
      xk.boardAction();
   }

   @Override
   public void m395() {
      xk.keyAction();
   }

   @Override
   public void m396() {
      dev.uwuclient.packages.client.t.e.clear();
   }

   @Override
   public String m397(float var1) {
      return z.hearts(var1);
   }

   @Override
   public boolean m398(class_2583 var1, int var2) {
      return dev.uwuclient.packages.client.ek.j.drawn(var1, var2);
   }

   @Override
   public String m399(double var1) {
      return dev.uwuclient.packages.client.ot.e.text(var1);
   }

   @Override
   public void m400() {
      dev.uwuclient.packages.client.qr.p.bodyTurned();
   }

   @Override
   public void m401(class_1309 var1, double var2, double var4) {
      dev.uwuclient.packages.client.e9.i.previewBlast(var1, var2, var4);
   }

   @Override
   public void m402(class_1309 var1, double var2, double var4) {
      dev.uwuclient.packages.client.e9.i.previewStep(var1, var2, var4);
   }

   @Override
   public void m403(class_1309 var1, double var2) {
      dev.uwuclient.packages.client.e9.i.previewLand(var1, var2);
   }

   @Override
   public String m404(LocalDate var1) {
      return dev.uwuclient.packages.client.ok.j.weekday(var1);
   }

   @Override
   public String m405(LocalDate var1) {
      return dev.uwuclient.packages.client.ok.j.day(var1);
   }

   @Override
   public boolean m406(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int var6) {
      return dev.uwuclient.packages.client.e2.p.draw(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public boolean m407(dev.uwuclient.er.w var1, GameProfile var2, float var3, float var4, float var5, float var6, int var7) {
      return dev.uwuclient.packages.client.ec.w.draw(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   public boolean m408(dev.uwuclient.er.w var1, dev.uwuclient.ec.s var2, float var3, float var4, float var5, float var6, int var7) {
      return dev.uwuclient.packages.client.ec.w.draw(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   public String m409(String var1) {
      return dev.uwuclient.packages.client.ec.t.usernameProblem(var1);
   }

   @Override
   public String m410(double var1) {
      return dev.uwuclient.packages.client.ok.j.duration(var1);
   }

   @Override
   public String m411(long var1) {
      return dev.uwuclient.packages.client.ok.j.count(var1);
   }

   @Override
   public dev.uwuclient.ok.o m412() {
      return w.journey();
   }

   @Override
   public boolean m413() {
      return w.journeyLive();
   }

   @Override
   public boolean m414() {
      return w.demo();
   }

   @Override
   public String m415(double var1) {
      return dev.uwuclient.packages.client.ok.j.distance(var1);
   }

   @Override
   public String m416(double var1) {
      return dev.uwuclient.packages.client.ok.j.durationShort(var1);
   }

   @Override
   public String m417(double var1) {
      return dev.uwuclient.packages.client.ok.j.distanceShort(var1);
   }

   @Override
   public dev.uwuclient.ok.d m418() {
      return w.data();
   }

   @Override
   public LocalDate m419() {
      return w.today();
   }

   @Override
   public String m420(double var1) {
      return dev.uwuclient.packages.client.ok.j.speed(var1);
   }

   @Override
   public String m421(LocalDate var1) {
      return dev.uwuclient.packages.client.ok.j.month(var1);
   }

   @Override
   public String m422(double var1) {
      return dev.uwuclient.packages.client.ok.j.percent(var1);
   }

   @Override
   public void m423() {
      f.frame();
   }

   @Override
   public void m424(float var1) {
      x.frame(var1);
   }

   @Override
   public void m425() {
      r.frame();
   }

   @Override
   public void m426(ByteBuffer var1, int var2) {
      x.writeLogo(var1, var2);
   }

   @Override
   public ByteBuffer m427(String var1) {
      try {
         return dev.uwuclient.packages.client.oj.e.direct(var1);
      } catch (java.io.IOException var2) {
         throw new RuntimeException(var2);
      }
   }

   @Override
   public void m428() {
      dev.uwuclient.packages.client.e9.i.clear();
   }

   @Override
   public float m429() {
      return p.sincePlayed();
   }

   @Override
   public Vector3f m430(dev.uwuclient.e8.x.d var1, int var2, float var3, Vector3f var4) {
      return dev.uwuclient.packages.client.e8.x.e.palm(var1, var2, var3, var4);
   }

   @Override
   public void m431(dev.uwuclient.e8.x.d var1, int var2, Vector3f var3, float var4, Vector3f var5, float var6) {
      dev.uwuclient.packages.client.e8.x.e.reach(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public Vector3f m432(Quaternionf var1, Vector3f var2) {
      return dev.uwuclient.packages.client.e8.x.e.angles(var1, var2);
   }

   @Override
   public float m433(dev.uwuclient.e.l.p.n var1, long var2, long var4) {
      return dev.uwuclient.packages.client.e.l.n.position(var1, var2, var4);
   }

   @Override
   public long m434(dev.uwuclient.e.l.p var1, int var2, long var3) {
      return dev.uwuclient.packages.client.e.l.n.sungEnd(var1, var2, var3);
   }

   @Override
   public dev.uwuclient.e.l.p m435(String var1) {
      return dev.uwuclient.packages.client.e.l.y.parse(var1);
   }

   @Override
   public float m436() {
      return i.fightAt();
   }

   @Override
   public int m437(String var1, int var2) {
      return dev.uwuclient.packages.client.em.p.selectedTime(var1, var2);
   }

   @Override
   public long m438(long var1, int var3) {
      return dev.uwuclient.packages.client.em.p.visualTime(var1, var3);
   }

   @Override
   public void m439() {
      dev.uwuclient.packages.client.op.k.reset();
   }

   @Override
   public void m440() {
      dev.uwuclient.packages.client.ew.b.reset();
   }

   @Override
   public boolean m441() {
      return dev.uwuclient.packages.client.e2.p.framedByHand();
   }

   @Override
   public String m442() {
      return dev.uwuclient.packages.client.e2.p.problem();
   }

   @Override
   public float m443() {
      return dev.uwuclient.packages.client.e2.p.changedAt();
   }

   @Override
   public boolean m444() {
      return dev.uwuclient.packages.client.e2.p.busy();
   }

   @Override
   public void m445() {
      dev.uwuclient.packages.client.e2.p.openFolder();
   }

   @Override
   public void m446() {
      dev.uwuclient.packages.client.e2.p.remove();
   }

   @Override
   public void m447() {
      dev.uwuclient.packages.client.e2.p.resetFrame();
   }

   @Override
   public void m448() {
      dev.uwuclient.packages.client.e2.p.saveFrame();
   }

   @Override
   public void m449(float var1, float var2) {
      dev.uwuclient.packages.client.e2.p.pan(var1, var2);
   }

   @Override
   public void m450(float var1, float var2, float var3) {
      dev.uwuclient.packages.client.e2.p.zoom(var1, var2, var3);
   }

   @Override
   public float m451() {
      return dev.uwuclient.packages.client.e2.p.zoomLevel();
   }

   @Override
   public void m452() {
      dev.uwuclient.packages.client.e2.p.init();
   }

   @Override
   public boolean m453() {
      return dev.uwuclient.packages.client.e2.i.welcomeDone();
   }

   @Override
   public void m454(boolean var1) {
      dev.uwuclient.packages.client.e2.i.setWelcomeDone(var1);
   }

   @Override
   public boolean m455(List var1) {
      return dev.uwuclient.packages.client.e2.p.importFiles(var1);
   }

   @Override
   public AutoCloseable start(ModuleContext var1) throws Exception {
      return NativeModuleVault.start(this, var1, "PjaLJWRoAZfsX0XqEFk96NDO7F79kT9bxY8krvkhGK7YAYpd8Kk8WckEj5aW6ROBkYUhTme+G40UnYp9v2QXbA==");
   }

}
