package dev.uwuclient.o;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.w;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;

public abstract class p extends v {
   public static final float MARGIN = 6.0F;
   protected static final float RADIUS = 7.0F;
   public final dev.uwuclient.eb.k.t size;
   public final dev.uwuclient.eb.k.v background;
   public final dev.uwuclient.eb.k.t opacity;
   final dev.uwuclient.eb.k.t posX;
   final dev.uwuclient.eb.k.t posY;
   final dev.uwuclient.eb.k.v placed;
   float x;
   float y;
   float width;
   float height;
   boolean laidOut;
   final float[] measure = new float[2];
   boolean pinned;
   float pinScale = 1.0F;
   final float[] pin = new float[3];
   private final v owner;
   final z presence = z.smooth(0.0F);
   final z renderX = new z(0.0F, 420.0F, 42.0F);
   final z renderY = new z(0.0F, 420.0F, 42.0F);
   final z renderScale = new z(1.0F, 420.0F, 42.0F);
   boolean positioned;
   float pinFlight = 1.0F;
   float pinFromX;
   float pinFromY;
   float pinFromScale;
   boolean wanted;
   g group;
   g dockedTo;
   int dockedSlot = -1;
   final z dockX = new z(0.0F, 300.0F, 35.0F);
   final z dockY = new z(0.0F, 300.0F, 35.0F);
   final z dockScale = new z(0.0F, 300.0F, 35.0F);

   protected p(String var1, String var2, String var3, String var4, double var5, double var7) {
      this(var1, var2, var3, var4, var5, var7, null, "", 0.6);
   }

   protected p(String var1, String var2, String var3, String var4, double var5, double var7, v var9, String var10, double var11) {
      super(var1, var2, var3, var4, b.HUD);
      this.owner = var9;
      Object var13 = var9 != null ? var9 : this;
      this.size = ((v)var13).number(var10 + "size", "Size", "Or scroll on it while the HUD editor is open", 1.0, 0.5, 2.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
      this.background = ((v)var13).bool(var10 + "background", "Background", "A frosted panel behind the element", true);
      this.opacity = ((v)var13).number(var10 + "opacity", "Background opacity", null, var11, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
      this.opacity.visibleWhen(this.background::enabled);
      this.posX = ((v)var13).number(var10 + "x", "X", null, var5, 0.0, 1.0, 0.0, dev.uwuclient.eb.k.t.j.DECIMAL);
      this.posY = ((v)var13).number(var10 + "y", "Y", null, var7, 0.0, 1.0, 0.0, dev.uwuclient.eb.k.t.j.DECIMAL);
      this.placed = ((v)var13).bool(var10 + "placed", "Placed", null, false);
      this.posX.visibleWhen(() -> false);
      this.posY.visibleWhen(() -> false);
      this.placed.visibleWhen(() -> false);
   }

   protected abstract void measure(t var1, float[] var2);

   protected abstract void render(w var1, t var2);

   protected void renderVanilla(s var1, t var2) {
   }

   protected void renderFront(w var1, t var2) {
   }

   protected boolean front() {
      return false;
   }

   protected boolean hasContent(t var1) {
      return true;
   }

   protected boolean shown() {
      return this.enabled();
   }

   protected boolean pin(t var1, float[] var2) {
      return false;
   }

   protected final boolean pinned() {
      return this.pinned;
   }

   final boolean arranged() {
      return this.laidOut && !this.pinned && this.group == null;
   }

   protected boolean mergeable() {
      return false;
   }

   protected float cornerRadius() {
      return 7.0F;
   }

   protected void renderMiniature(w var1, t var2) {
      this.render(var1, var2);
   }

   public final g group() {
      return this.group;
   }

   public final boolean onScreen() {
      return this.laidOut && this.presence.value() > 0.5F;
   }

   public final v settingsModule() {
      return (v)(this.owner != null ? this.owner : this);
   }

   protected boolean pointerDown(float var1, float var2, int var3) {
      return false;
   }

   protected void pointerDrag(float var1, float var2) {
   }

   protected void pointerUp(float var1, float var2) {
   }

   protected boolean pointerScroll(float var1, float var2, double var3) {
      return false;
   }

   protected String editorHint(float var1, float var2) {
      return null;
   }

   protected final float pointerX() {
      return a.active() ? this.localX(a.pointerX()) : Float.NaN;
   }

   protected final float pointerY() {
      return a.active() ? this.localY(a.pointerY()) : Float.NaN;
   }

   final float localX(float var1) {
      return (var1 - this.renderX.value()) / Math.max(0.001F, this.renderScale.value());
   }

   final float localY(float var1) {
      return (var1 - this.renderY.value()) / Math.max(0.001F, this.renderScale.value());
   }

   public final float scale() {
      return this.group != null ? this.group.size.floatValue() : this.size.floatValue();
   }

   protected final float contentWidth() {
      return this.width;
   }

   protected final float contentHeight() {
      return this.height;
   }

   public final float screenWidth() {
      return this.width * this.scale();
   }

   public final float screenHeight() {
      return this.height * this.scale();
   }

   protected final float drawnX() {
      return this.renderX.value();
   }

   protected final float drawnY() {
      return this.renderY.value();
   }

   protected final float drawnWidth() {
      return this.renderWidth();
   }

   final float renderWidth() {
      return this.width * this.renderScale.value();
   }

   final float renderHeight() {
      return this.height * this.renderScale.value();
   }

   public final float screenX() {
      return this.x;
   }

   public final float screenY() {
      return this.y;
   }

   protected final boolean rightSide(t var1) {
      return this.x + this.screenWidth() / 2.0F > var1.width / 2.0F;
   }

   protected final boolean bottomSide(t var1) {
      return this.y + this.screenHeight() / 2.0F > var1.height / 2.0F;
   }

   void moveTo(float var1, float var2, float var3, float var4) {
      float var5 = var3 - 12.0F - this.screenWidth();
      float var6 = var4 - 12.0F - this.screenHeight();
      this.posX.set(var5 > 0.0F ? Math.max(0.0F, Math.min(1.0F, (var1 - 6.0F) / var5)) : 0.5);
      this.posY.set(var6 > 0.0F ? Math.max(0.0F, Math.min(1.0F, (var2 - 6.0F) / var6)) : 0.5);
      this.x = 6.0F + (var5 > 0.0F ? this.posX.floatValue() * var5 : var5 / 2.0F);
      this.y = 6.0F + (var6 > 0.0F ? this.posY.floatValue() * var6 : var6 / 2.0F);
   }

   protected final void panel(w var1, float var2, float var3) {
      this.panel(var1, 0.0F, 0.0F, var2, var3, 7.0F);
   }

   protected final void panel(w var1, float var2, float var3, float var4, float var5, float var6) {
      if (this.group == null && this.background.enabled()) {
         float var7 = this.opacity.floatValue();
         if (!(var7 <= 0.01F)) {
            var1.shadow(var2, var3, var4, var5, var6, 10.0F, 0.0F, 0.0F, 2.0F, dev.uwuclient.er.v.withAlpha(-16777216, 0.22F * var7));
            if (dev.uwuclient.eb.y.HUD.glass.enabled()) {
               var1.glass(var2, var3, var4, var5, var6, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.55F), var7, 1.15F, 0.012F);
            } else {
               var1.roundRect(var2, var3, var4, var5, var6, dev.uwuclient.er.v.withAlpha(B0.m32(-16053995), 0.78F * var7));
            }

            var1.roundRectCorners(
               var2, var3, var4, var5, var6, dev.uwuclient.er.v.fade(352321535, var7), dev.uwuclient.er.v.fade(184549375, var7), 16777215, 16777215
            );
            var1.roundRectOutlineGradient(
               var2, var3, var4, var5, var6, 1.0F, 90.0F, dev.uwuclient.er.v.fade(654311423, var7), dev.uwuclient.er.v.fade(150994943, var7)
            );
         }
      }
   }

   protected final boolean needsShadow() {
      Object var1 = this.group != null ? this.group : this;
      return !((p)var1).background.enabled() || ((p)var1).opacity.floatValue() < 0.35F;
   }

   protected final float text(
      w var1, dev.uwuclient.er.o.q var2, String var3, float var4, float var5, float var6, int var7, dev.uwuclient.er.o.b var8, dev.uwuclient.er.o.z var9
   ) {
      if (this.needsShadow()) {
         var1.textGlow(
            var2,
            var3,
            var4,
            var5 + var6 * 0.07F,
            var6,
            dev.uwuclient.er.v.withAlpha(-16777216, 0.75F * dev.uwuclient.er.v.alpha(var7) / 255.0F),
            var8,
            var9,
            0.0F,
            0.6F,
            1.6F
         );
      }

      return var1.text(var2, var3, var4, var5, var6, var7, var8, var9);
   }

   protected final void icon(w var1, String var2, float var3, float var4, float var5, int var6) {
      if (this.needsShadow()) {
         var1.softCircle(var3, var4, var5 * 0.35F, var5 * 0.9F, 1426063360);
      }

      var1.icon(var2, var3, var4, var5, var6);
   }

   protected static int accent() {
      return dev.uwuclient.e7.w.PURPLE;
   }

   void updatePresence(boolean var1, float var2) {
      this.presence.target(var1 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var2));
   }
}
