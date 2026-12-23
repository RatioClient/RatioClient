package net.badlion.a;
import mc.*;

public class Rq extends ST {
   public Rq(Wr var1) {
      azX var2 = db.getInstance().fK();
      Uh var3 = PP.aGA;
      String var4 = var3.translate("options.on");
      String var5 = var3.translate("options.off");
      String[] var6 = new String[]{var4, var5};
      PP var7;
      this.a(var7 = db.jd.abS().Tn().dw(var3.translate("of.options.performanceTitle")));
      this.a(Rq.a.RENDER_REGIONS.toString(), Rq.a.RENDER_REGIONS.getDescription(), false, var6, var4);
      PY var8 = this.aJB.Tp();
      var8.setDisabled(true);
      var8.b(
         false,
         LC.b("Badlion Client accelerates terrain rendering by optimizing the{0}GPU load. This feature is always enabled and cannot be disabled.", "\n")
            .split("\n")
      );
      this.a(
         Rq.a.FAST_RENDER.toString(),
         Rq.a.FAST_RENDER.getDescription(),
         false,
         new Rr(this, var2, var4),
         var6,
         db.getInstance().fK().q(Rq.a.FAST_RENDER.optionName, false) ? var4 : var5
      );
      this.a(
         Rq.a.SMART_ANIMATIONS.toString(),
         Rq.a.SMART_ANIMATIONS.getDescription(),
         false,
         new Ru(this, var4, var2),
         var6,
         db.getInstance().fK().q(Rq.a.SMART_ANIMATIONS.optionName, false) ? var4 : var5
      );
      this.a(
         Rq.a.FAST_MATH.toString(),
         Rq.a.FAST_MATH.getDescription(),
         false,
         new Rv(this, var2, var4),
         var6,
         db.getInstance().fK().q(Rq.a.FAST_MATH.optionName, false) ? var4 : var5
      );
      this.a(Rq.a.SMOOTH_FPS.toString(), Rq.a.SMOOTH_FPS.getDescription(), false, var6, var4);
      PY var9 = this.aJB.Tp();
      var9.setDisabled(true);
      var9.b(
         false, LC.b("This optimization is already active and cannot be disabled{0}as Badlion Client natively stabilizes your framerate.", "\n").split("\n")
      );
      this.a(
         Rq.a.SMOOTH_WORLD.toString(),
         Rq.a.SMOOTH_WORLD.getDescription(),
         false,
         new Rw(this, var2, var4),
         var6,
         var2.q(Rq.a.SMOOTH_WORLD.optionName, false) ? var4 : var5
      );
      this.a(
         Rq.a.CHUNK_UPDATES.toString(),
         Rq.a.CHUNK_UPDATES.getDescription(),
         false,
         new Rx(this),
         new Ry(this, var2),
         new Integer[]{1, 2, 3, 4, 5},
         var2.C(Rq.a.CHUNK_UPDATES.optionName, 1)
      );
      this.a(
         Rq.a.DYNAMIC_UPDATES.toString(),
         Rq.a.DYNAMIC_UPDATES.getDescription(),
         false,
         new Rz(this, var2, var4),
         var6,
         var2.q(Rq.a.DYNAMIC_UPDATES.optionName, false) ? var4 : var5
      );
      this.a(
         Rq.a.LAZY_CHUNK_LOADING.toString(),
         Rq.a.LAZY_CHUNK_LOADING.getDescription(),
         false,
         new RA(this, var4, var2),
         var6,
         var2.q(Rq.a.LAZY_CHUNK_LOADING.optionName, false) ? var4 : var5
      );
      String[] var10 = new String[]{
         var3.translate("options.prioritizeChunkUpdates.none"),
         var3.translate("options.prioritizeChunkUpdates.byPlayer"),
         var3.translate("options.prioritizeChunkUpdates.nearby")
      };
      int var11 = db.minecraft.getGameSettings().ahH();
      if (var11 >= var10.length) {
         var11 = 0;
      }

      String var12 = var10[var11];
      this.a(Rq.a.CHUNK_BUILDER.toString(), Rq.a.CHUNK_BUILDER.getDescription(), false, new RB(this, var10), var10, var12);
      var7.a(var3.translate("gui.done"), new Qa(new SY(-100, 179)), PP.a.aGI, new Rt(this, var7, var1)).b(new Rs(this));
      PO var13 = var7.Tq();
      db.minecraft.k(var13.dd());
   }

   public static enum a {
      RENDER_REGIONS(PP.aGA.translate("of.options.RENDER_REGIONS"), "ofRenderRegions", PP.h("of.options.RENDER_REGIONS", 6)),
      FAST_RENDER(PP.aGA.translate("of.options.FAST_RENDER"), "ofFastRender", PP.h("of.options.FAST_RENDER", 6)),
      SMART_ANIMATIONS(PP.aGA.translate("of.options.SMART_ANIMATIONS"), "ofSmartAnimations", PP.h("of.options.SMART_ANIMATIONS", 7)),
      FAST_MATH(PP.aGA.translate("of.options.FAST_MATH"), "ofFastMath", PP.h("of.options.FAST_MATH", 6)),
      SMOOTH_FPS(PP.aGA.translate("of.options.SMOOTH_FPS"), "ofSmoothFps", PP.h("of.options.SMOOTH_FPS", 5)),
      SMOOTH_WORLD(PP.aGA.translate("of.options.SMOOTH_WORLD"), "ofSmoothWorld", PP.h("of.options.SMOOTH_WORLD", 5)),
      CHUNK_UPDATES(PP.aGA.translate("of.options.CHUNK_UPDATES"), "ofChunkUpdates", PP.h("of.options.CHUNK_UPDATES", 6)),
      DYNAMIC_UPDATES(PP.aGA.translate("of.options.CHUNK_UPDATES_DYNAMIC"), "ofChunkUpdatesDynamic", PP.h("of.options.CHUNK_UPDATES_DYNAMIC", 5)),
      LAZY_CHUNK_LOADING(PP.aGA.translate("of.options.LAZY_CHUNK_LOADING"), "ofLazyChunkLoading", PP.h("of.options.LAZY_CHUNK_LOADING", 7)),
      CHUNK_BUILDER(PP.aGA.translate("options.prioritizeChunkUpdates"), null, PP.h("options.prioritizeChunkUpdates", 5));

      private final String name;
      private final String optionName;
      private final String[] description;

      private a(String var3, String var4, String... var5) {
         this.name = var3;
         this.optionName = var4;
         this.description = var5;
      }

      public String[] getDescription() {
         return this.description;
      }

      @Override
      public String toString() {
         return this.name;
      }
   }
}
