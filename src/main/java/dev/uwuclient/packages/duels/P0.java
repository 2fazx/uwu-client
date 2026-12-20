package dev.uwuclient.packages.duels;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.ModuleContext;
import dev.uwuclient.loader.api.ModuleEntrypoint;
import dev.uwuclient.loader.api.winter.A2;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.packages.duels.ej.g;
import dev.uwuclient.packages.duels.ep.b;
import dev.uwuclient.packages.duels.h.a;
import dev.uwuclient.packages.duels.h.v;
import dev.uwuclient.packages.duels.o_.n;
import dev.uwuclient.packages.duels.o_.t.w;
import dev.uwuclient.packages.duels.o_.u.h;
import dev.uwuclient.packages.duels.oa.j;
import dev.uwuclient.packages.duels.oa.p;
import dev.uwuclient.packages.duels.oa.r;
import dev.uwuclient.packages.duels.oa.x;
import dev.uwuclient.packages.duels.oe.l;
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

public final class P0 implements A2, ModuleEntrypoint, AutoCloseable {
   private AutoCloseable $px$6caa06ca479146c5910c26588029d70e(ModuleContext var1) {
      return this;
   }

   @Override
   public void close() {
   }

   @Override
   public void m0() {
      l.letGo();
   }

   @Override
   public boolean m1(class_310 var1) {
      return p.playing(var1);
   }

   @Override
   public boolean m2(class_746 var1) {
      return x.clickedThisTick(var1);
   }

   @Override
   public boolean m3(class_746 var1, class_1309 var2, boolean var3, boolean var4, boolean var5) {
      return p.fightable(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean m4(class_1297 var1, boolean var2) {
      return p.spared(var1, var2);
   }

   @Override
   public boolean m5(class_1657 var1) {
      return r.attackedThisTick(var1);
   }

   @Override
   public boolean m6(class_746 var1, class_1297 var2) {
      return j.sentHits(var1, var2);
   }

   @Override
   public class_3966 m7(class_746 var1, float var2, float var3, class_1297 var4, double var5) {
      return j.pick(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean m8(class_746 var1, class_1309 var2, boolean var3, boolean var4) {
      return p.fightable(var1, var2, var3, var4);
   }

   @Override
   public boolean m9(class_746 var1, class_1297 var2, boolean var3) {
      return p.friendly(var1, var2, var3);
   }

   @Override
   public void m10() {
      a.release();
   }

   @Override
   public boolean m11() {
      return n.anyEnabled();
   }

   @Override
   public void m12(class_310 var1, class_746 var2, t var3) {
      a.takeForTravel(var1, var2, var3);
   }

   @Override
   public void m13(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      a.keys(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void m14(class_746 var1) {
      a.resetTravelView(var1);
   }

   @Override
   public void m15(boolean var1) {
      a.hurry(var1);
   }

   @Override
   public void m16(float var1, float var2) {
      a.look(var1, var2);
   }

   @Override
   public float m17(class_746 var1) {
      return a.offAngle(var1);
   }

   @Override
   public float m18() {
      return a.hurriedStiffness();
   }

   @Override
   public float m19(class_746 var1) {
      return a.offGoal(var1);
   }

   @Override
   public boolean m20(class_310 var1) {
      return n.behind(var1);
   }

   @Override
   public boolean m21(class_310 var1, class_746 var2) {
      return x.ready(var1, var2);
   }

   @Override
   public void m22(class_746 var1) {
      x.clicked(var1);
   }

   @Override
   public void m23() {
      dev.uwuclient.packages.duels.o_.m.n.stop();
   }

   @Override
   public void m24() {
      dev.uwuclient.packages.duels.o_.x.r.stop();
   }

   @Override
   public void m25() {
      dev.uwuclient.packages.duels.o_.h.x.stop();
   }

   @Override
   public void m26() {
      w.stop();
   }

   @Override
   public void m27(class_310 var1) {
      dev.uwuclient.packages.duels.oa.n.click(var1);
   }

   @Override
   public boolean m28(class_1799 var1) {
      return p.weapon(var1);
   }

   @Override
   public boolean m29(class_310 var1, class_746 var2, class_243 var3, class_238 var4) {
      return p.visible(var1, var2, var3, var4);
   }

   @Override
   public void m30(class_310 var1) {
      a.tick(var1);
   }

   @Override
   public void m31(class_746 var1, t var2) {
      a.take(var1, var2);
   }

   @Override
   public String m32(char var1) {
      return a.key(var1);
   }

   @Override
   public boolean m33() {
      return dev.uwuclient.packages.duels.eg.t.controlling();
   }

   @Override
   public boolean m34() {
      return dev.uwuclient.packages.duels.o_.m.n.controlling();
   }

   @Override
   public boolean m35() {
      return g.active();
   }

   @Override
   public void m36() {
      dev.uwuclient.packages.duels.ed.t.reset();
   }

   @Override
   public void m37() {
      b.forget();
   }

   @Override
   public void m38(class_746 var1) {
      v.beginTick(var1);
   }

   @Override
   public boolean m39() {
      return v.active();
   }

   @Override
   public boolean m40(class_310 var1, class_746 var2) {
      return v.owns(var1, var2);
   }

   @Override
   public boolean m41(class_310 var1, class_746 var2) {
      return v.tick(var1, var2);
   }

   @Override
   public void m42(class_310 var1) {
      v.reset(var1);
   }

   @Override
   public boolean m43() {
      return v.blocking();
   }

   @Override
   public boolean m44() {
      return a.jumpHeld();
   }

   @Override
   public void m45(class_746 var1) {
      a.snap(var1);
   }

   @Override
   public float m46() {
      return a.goalYaw();
   }

   @Override
   public class_10185 m47(class_10185 var1) {
      return a.shape(var1);
   }

   @Override
   public class_241 m48(class_10185 var1) {
      return a.moveVector(var1);
   }

   @Override
   public boolean m49() {
      return a.holdsView();
   }

   @Override
   public void m50(class_310 var1) {
      a.frame(var1);
   }

   @Override
   public boolean m51() {
      return v.swappingArmour();
   }

   @Override
   public boolean m52() {
      return v.clicked();
   }

   @Override
   public void m53(float var1) {
      a.lookPitch(var1);
   }

   @Override
   public void m54() {
      h.stop();
   }

   @Override
   public int m55(class_310 var1, class_746 var2, int var3, int var4, IntSupplier var5) {
      return v.hand(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean m56(class_310 var1, class_746 var2, int var3, IntSupplier var4) {
      return v.wear(var1, var2, var3, var4);
   }

   @Override
   public boolean m57(class_310 var1, class_746 var2, int var3, IntSupplier var4) {
      return v.totem(var1, var2, var3, var4);
   }

   @Override
   public boolean m58(class_310 var1, class_746 var2, int var3, IntSupplier var4) {
      return v.takeOff(var1, var2, var3, var4);
   }

   @Override
   public void m59(class_310 var1) {
      l.tick(var1);
   }

   @Override
   public void m60(class_310 var1) {
      l.frame(var1);
   }

   @Override
   public void m61(class_310 var1) {
      dev.uwuclient.packages.duels.eg.t.frame(var1);
   }

   @Override
   public void m62(class_310 var1) {
      dev.uwuclient.packages.duels.o_.m.n.frame(var1);
   }

   @Override
   public void m63(class_310 var1) {
      dev.uwuclient.packages.duels.es.w.tick(var1);
   }

   @Override
   public void m64(class_310 var1) {
      dev.uwuclient.packages.duels.o_.m.n.beforeTick(var1);
   }

   @Override
   public void m65(class_310 var1) {
      dev.uwuclient.packages.duels.o_.m.n.beforeKeys(var1);
   }

   @Override
   public class_10185 m66(class_10185 var1) {
      return dev.uwuclient.packages.duels.o_.m.n.input(var1);
   }

   @Override
   public void m67(class_638 var1, class_2338 var2, class_2680 var3) {
      dev.uwuclient.packages.duels.o_.m.n.onServerBlock(var1, var2, var3);
   }

   @Override
   public void m68(class_638 var1, int var2) {
      dev.uwuclient.packages.duels.o_.m.n.onAnswer(var1, var2);
   }

   @Override
   public void m69() {
      dev.uwuclient.packages.duels.o_.m.n.corrected();
   }

   @Override
   public void m70(class_1297 var1, byte var2) {
      dev.uwuclient.packages.duels.o_.m.n.onEntityEvent(var1, var2);
   }

   @Override
   public void m71(class_1297 var1, class_6880 var2, int var3) {
      dev.uwuclient.packages.duels.o_.m.n.onDamage(var1, var2, var3);
   }

   @Override
   public void m72(class_243 var1) {
      dev.uwuclient.packages.duels.o_.m.n.onKnockback(var1);
   }

   @Override
   public boolean m73() {
      return dev.uwuclient.packages.duels.o_.m.n.controllingMovement();
   }

   @Override
   public void m74(class_1657 var1, class_1297 var2) {
      dev.uwuclient.packages.duels.ed.t.beforeAttack(var1, var2);
   }

   @Override
   public void m75(class_310 var1) {
      dev.uwuclient.packages.duels.ed.t.endTick(var1);
   }

   @Override
   public void m76(float var1) {
      dev.uwuclient.packages.duels.ed.j.render(var1);
   }

   @Override
   public void m77(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4) {
      dev.uwuclient.packages.duels.ed.j.beginFrame(var1, var2, var3, var4);
   }

   @Override
   public void m78(boolean var1) {
      dev.uwuclient.packages.duels.ed.t.sprintSent(var1);
   }

   @Override
   public void m79(class_1657 var1, class_1297 var2) {
      r.onAttack(var1, var2);
   }

   @Override
   public void m80(class_310 var1) {
      b.tick(var1);
   }

   @Override
   public boolean m81(class_310 var1, Operation var2) {
      return b.click(var1, var2);
   }

   @Override
   public void m82(class_310 var1) {
      h.beforeTick(var1);
   }

   @Override
   public void m83(class_310 var1) {
      h.beforeKeys(var1);
   }

   @Override
   public class_10185 m84(class_10185 var1) {
      return h.input(var1);
   }

   @Override
   public void m85(class_310 var1) {
      h.frame(var1);
   }

   @Override
   public void m86() {
      h.movedByServer();
   }

   @Override
   public boolean m87() {
      return h.controlling();
   }

   @Override
   public void m88(class_310 var1) {
      dev.uwuclient.packages.duels.o_.x.r.beforeTick(var1);
   }

   @Override
   public void m89(class_310 var1) {
      dev.uwuclient.packages.duels.o_.x.r.beforeKeys(var1);
   }

   @Override
   public class_10185 m90(class_10185 var1) {
      return dev.uwuclient.packages.duels.o_.x.r.input(var1);
   }

   @Override
   public void m91(class_310 var1) {
      dev.uwuclient.packages.duels.o_.x.r.frame(var1);
   }

   @Override
   public boolean m92() {
      return dev.uwuclient.packages.duels.o_.x.r.driving();
   }

   @Override
   public void m93(class_310 var1) {
      dev.uwuclient.packages.duels.o_.h.x.beforeTick(var1);
   }

   @Override
   public void m94(class_310 var1) {
      dev.uwuclient.packages.duels.o_.h.x.beforeKeys(var1);
   }

   @Override
   public void m95(class_2561 var1) {
      dev.uwuclient.packages.duels.o_.h.x.heard(var1);
   }

   @Override
   public class_10185 m96(class_10185 var1) {
      return dev.uwuclient.packages.duels.o_.h.x.input(var1);
   }

   @Override
   public void m97(class_310 var1) {
      dev.uwuclient.packages.duels.o_.h.x.frame(var1);
   }

   @Override
   public void m98() {
      dev.uwuclient.packages.duels.o_.h.x.movedByServer();
   }

   @Override
   public void m99(class_2604 var1) {
      dev.uwuclient.packages.duels.o_.h.x.entityAdded(var1);
   }

   @Override
   public void m100(class_2739 var1) {
      dev.uwuclient.packages.duels.o_.h.x.entityDataArrived(var1);
   }

   @Override
   public void m101(class_2739 var1) {
      dev.uwuclient.packages.duels.o_.h.x.entityData(var1);
   }

   @Override
   public void m102(long var1) {
      dev.uwuclient.packages.duels.o_.h.x.timeArrived(var1);
   }

   @Override
   public void m103(int var1) {
      dev.uwuclient.packages.duels.o_.h.x.damageEvent(var1);
   }

   @Override
   public void m104(class_6880 var1, double var2, double var4, double var6) {
      dev.uwuclient.packages.duels.o_.h.x.sound(var1, var2, var4, var6);
   }

   @Override
   public void m105(long var1) {
      dev.uwuclient.packages.duels.o_.h.x.pong(var1);
   }

   @Override
   public boolean m106() {
      return dev.uwuclient.packages.duels.o_.h.x.controlling();
   }

   @Override
   public void m107(class_310 var1) {
      dev.uwuclient.packages.duels.o_.p.tick(var1);
   }

   @Override
   public void m108(class_310 var1) {
      dev.uwuclient.packages.duels.o_.p.beforeKeys(var1);
   }

   @Override
   public class_10185 m109(class_10185 var1) {
      return dev.uwuclient.packages.duels.o_.p.input(var1);
   }

   @Override
   public void m110(class_310 var1) {
      dev.uwuclient.packages.duels.o_.p.frame(var1);
   }

   @Override
   public void m111(class_2561 var1, boolean var2) {
      dev.uwuclient.packages.duels.o_.p.heard(var1, var2);
   }

   @Override
   public void m112(class_310 var1) {
      w.beforeTick(var1);
   }

   @Override
   public void m113(class_310 var1) {
      w.beforeKeys(var1);
   }

   @Override
   public class_10185 m114(class_10185 var1) {
      return w.input(var1);
   }

   @Override
   public void m115(class_310 var1) {
      w.frame(var1);
   }

   @Override
   public boolean m116() {
      return w.driving();
   }

   @Override
   public void m117(class_310 var1) {
      dev.uwuclient.packages.duels.eg.t.beforeTick(var1);
   }

   @Override
   public void m118(class_310 var1) {
      dev.uwuclient.packages.duels.eg.t.beforeKeys(var1);
   }

   @Override
   public boolean m119() {
      return dev.uwuclient.packages.duels.eg.t.mining();
   }

   @Override
   public boolean m120() {
      return dev.uwuclient.packages.duels.eg.t.holdingUse();
   }

   @Override
   public boolean m121() {
      return dev.uwuclient.packages.duels.o_.m.n.holdingUse();
   }

   @Override
   public class_10185 m122(class_10185 var1) {
      return dev.uwuclient.packages.duels.eg.t.input(var1);
   }

   @Override
   public void m123(class_638 var1, int var2) {
      dev.uwuclient.packages.duels.eg.t.onAnswer(var1, var2);
   }

   @Override
   public void m124() {
      dev.uwuclient.packages.duels.eg.t.corrected();
   }

   @Override
   public void m125(class_1657 var1, class_1297 var2) {
      g.onAttack(var1, var2);
   }

   @Override
   public class_10185 m126(class_10185 var1) {
      return g.shape(var1);
   }

   @Override
   public class_241 m127(class_10185 var1) {
      return g.moveVector(var1);
   }

   @Override
   public boolean m128(class_746 var1, class_1309 var2) {
      return r.shielded(var1, var2);
   }

   @Override
   public boolean m129(class_1799 var1) {
      return r.breaksShields(var1);
   }

   @Override
   public void m130(class_1657 var1, class_1297 var2, int var3) {
      r.shieldBroken(var1, var2, var3);
   }

   @Override
   public boolean m131(class_746 var1, class_1309 var2, int var3) {
      return r.shielded(var1, var2, var3);
   }

   @Override
   public int m132(class_746 var1, class_1309 var2, boolean var3, boolean var4, boolean var5) {
      return r.ticksToCount(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean m133() {
      return b.waiting();
   }

   @Override
   public void m134() {
      dev.uwuclient.packages.duels.eg.t.stop();
   }

   @Override
   public boolean m135() {
      return p.unattended();
   }

   @Override
   public boolean m136() {
      return a.driving();
   }

   @Override
   public void m137() {
      g.cancel();
   }

   @Override
   public AutoCloseable start(ModuleContext var1) throws Exception {
      return NativeModuleVault.start(this, var1, "I7apjG2SYMyccvqr7jnKZyZRuiAbGCRvrCBgXpdN/t2Zoos8yB9VXKncg6nD9PzKBTe9VE5y5RffXD/N+zN16A==");
   }

}
