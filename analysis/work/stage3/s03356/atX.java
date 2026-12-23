package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.Map;
import net.badlion.clientcommon.event.Event;

public class atX extends net.badlion.clientcommon.mods.render.bF {
   private transient String cgz = "";
   private transient boolean cgA = true;
   private transient boolean cgB = true;
   private transient WJ cgC = db.jd.dY("blc/textures/slideout/mods/showtimeicon/left_icon_active.png");
   private transient WJ cgD = db.jd.dY("blc/textures/slideout/mods/showtimeicon/left_icon_inactive.png");
   private transient WJ cgE = db.jd.dY("blc/textures/slideout/mods/showtimeicon/right_icon_active.png");
   private transient WJ cgF = db.jd.dY("blc/textures/slideout/mods/showtimeicon/right_icon_inactive.png");
   private transient aCN labelColor = new aCN(-1);
   private transient aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   private static int width = 140;
   private static int height = 34;

   public atX() {
      super(LC.cW("ShowTimeIcon"), "", false);
      this.h(new net.badlion.a.b(l.TOP_CENTER, 0.5F, 0.0F, width, height, 1920, 1080));
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
   }

   @Override
   public void reset() {
      this.labelColor = new aCN(-1);
      this.backgroundColor = new aCN(Integer.MIN_VALUE);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      this.labelColor.init();
      this.backgroundColor.init();
      return super.getSettings(var1, var2);
   }

   @Override
   public void onEvent(Event var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
         if (var1 instanceof fC && this.isEnabled() && this.bhD()) {
            this.kM(this.he(db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhx().bhb()));
            this.aDY();
            int var2 = net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(40, 43, 51, 229));
            int var3 = this.cgA
               ? net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(50, 82, 246, 229))
               : net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(97, 97, 97, 229));
            int var4 = this.cgB
               ? net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(223, 47, 48, 229))
               : net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(97, 97, 97, 229));
            db.iY.f(0, 0, width, height - 4, var2);
            db.iY.f(0, height - 4, width / 4, height, var3);
            db.iY.f(width / 4 * 3, height - 4, width, height, var4);
            db.iY.i(width / 4, height - 4, width / 4 * 3, height, var3, var4);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.aea();
            byte var5 = 30;
            if (this.cgA && this.cgC != null) {
               db.jl.a(this.cgC);
               db.iY.b(5, 5, 0.0F, 0.0F, var5, 19, var5, 19, var5, 19.0F);
            } else if (!this.cgA && this.cgD != null) {
               db.jl.a(this.cgD);
               db.iY.b(5, 5, 0.0F, 0.0F, var5, 19, var5, 19, var5, 19.0F);
            }

            if (this.cgB && this.cgE != null) {
               db.jl.a(this.cgE);
               db.iY.b(105, 5, 0.0F, 0.0F, var5, 19, var5, 19, var5, 19.0F);
            } else if (!this.cgB && this.cgF != null) {
               db.jl.a(this.cgF);
               db.iY.b(105, 5, 0.0F, 0.0F, var5, 19, var5, 19, var5, 19.0F);
            }

            int var6 = 40 + (60 - db.badlionFontRenderer.a(this.cgz, 24.0F, net.badlion.clientcommon.util.h.a.HEADER)) / 2;
            db.badlionFontRenderer.a(var6, 2.0F, this.cgz, 24.0F, net.badlion.clientcommon.util.h.a.HEADER, this.labelColor, true);
            this.aDZ();
         }

         super.onEvent(var1);
      }
   }

   private String he(int var1) {
      return String.format(Locale.ROOT, "%02d:%02d", var1 / 60, var1 % 60);
   }

   public void gy(boolean var1) {
      this.cgA = var1;
   }

   public void gz(boolean var1) {
      this.cgB = var1;
   }

   public void kM(String var1) {
      this.cgz = var1;
   }

   public aCN bhB() {
      return this.labelColor;
   }

   @Override
   public aCN Ic() {
      return this.backgroundColor;
   }

   public void bhC() {
      this.cgA = true;
      this.cgB = true;
      this.cgz = "";
   }

   private boolean bhD() {
      return db.getInstance().getWrapper().getActiveModProfile().getChooseMap() != null
         && db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhx() != null;
   }
}
