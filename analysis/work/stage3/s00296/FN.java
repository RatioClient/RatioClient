package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.Map.Entry;

public class FN extends zt implements zV.b {
   private final Ys agJ;
   private final zV agK;
   private final StringBuilder agL = new StringBuilder();
   private final aND Yv = new aND(0.0F, 20.0F);
   private boolean Yl = false;
   private Ah<?> CG;
   private Av agM;
   private AO<?> agN;
   private final String category;
   private final FN.a agO;
   private final boolean agP;
   private final String textureKey;
   private boolean toggled;
   private boolean agQ;
   private String CU;
   private Ab<?> agR;
   private boolean agS;

   public FN(Ys var1, nc var2, String var3, float var4) {
      this(var1, var2, var3, var4, null, FN.a.BUTTON, true, var1.getToggledCategories().contains(var3));
   }

   public FN(Ys var1, nc var2, String var3, float var4, String var5, boolean var6) {
      this(var1, var2, var3, var4, var5, FN.a.NORMAL, var6, var1.getToggledCategories().contains(var3));
   }

   public FN(Ys var1, nc var2, String var3, float var4, String var5, boolean var6, boolean var7) {
      this(var1, var2, var3, var4, var5, FN.a.NORMAL, var6, var7);
   }

   public FN(Ys var1, nc var2, String var3, float var4, String var5, FN.a var6, boolean var7, boolean var8) {
      this(var1, var2, var3, var4, var5, FN.a.NORMAL, var7, var8, null);
   }

   public FN(Ys var1, nc var2, String var3, float var4, String var5, FN.a var6, boolean var7, boolean var8, String var9) {
      this.agJ = var1;
      this.category = var3;
      this.agP = var7;
      this.textureKey = var5;
      if (!var7) {
         var8 = false;
      }

      this.toggled = var8;
      this.agL.append(var3);
      if (db.eX()) {
         this.agO = FN.a.NORMAL;
      } else {
         this.agO = var6;
      }

      if (this.agO == FN.a.NORMAL) {
         if (this.agP) {
            this.y(this.agM = new Av(0.0F, 90.0F, !this.toggled, new FO(this)).bT("mod-options-category-toggle"));
         }

         this.bT("mod-options-category")
            .h(var4, 1.0F, var4, Float.MAX_VALUE)
            .d(
               new zu[]{
                  var5 != null ? new Ae(var5).bT("mod-options-category-icon") : null, this.CG = new Ah(var3).e(new FP(this)).bT("mod-options-category-label")
               }
            );
      } else {
         this.bT("mod-options-category-button")
            .h(var4, 1.0F, var4, Float.MAX_VALUE)
            .d(
               new zu[]{
                  this.agN = new AO<AO<AO<AO<?>>>>(this.EI())
                     .bT("mod-options-category-button-btn")
                     .bT(var2 instanceof mx ? "cmm-mod-options-category-button-btn" : "")
                     .f(new FQ(this))
               }
            );
      }

      this.agK = new zV();
      if (var9 != null) {
         this.agK.bT(var9);
      } else if (var2 instanceof mE) {
         this.agK.bT("mod-options-category-options-column");
      } else {
         this.agK.bT("mod-options-category-options-row");
         this.a(new Kc[]{Kc.RENDER});
         var4 -= 16.0F;
      }

      this.agK.h(var4, 1.0F, var4, Float.MAX_VALUE);
      if (!this.toggled) {
         this.y(this.agK);
      }

      if (this.agP && this.agO == FN.a.NORMAL) {
         this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.MOUSE_HOVER});
      }
   }

   @Override
   public void aK(String var1) {
      if (!var1.isEmpty() && this.toggled) {
         this.bI(false);
         this.agQ = true;
      }

      this.agK.aK(var1);
      this.CU = var1;
   }

   @Override
   public String BS() {
      return this.agL.toString();
   }

   @Override
   public void reset() {
      if (this.agK.isRegistered()) {
         this.agK.reset();
      }

      if (this.agQ) {
         this.bI(false);
      }

      this.CU = null;
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = false;
      } else {
         this.Yl = this.CG.H(var1, var2);
      }

      this.Yv.g(this.Yl ? 1.0F : 0.0F);
      return this.Yl;
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (!this.agP || this.agO != FN.a.NORMAL) {
         return false;
      } else if (var3 == 0 && this.CG != null && this.CG.H(var1, var2)) {
         this.bI(true);
         this.agM.toggle();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(IR var1) {
      this.Yv.update();
      super.a(var1);
   }

   @Override
   public void tick() {
      if (!this.agS) {
         boolean var1 = false;

         for (zu var3 : this.EJ().getElements()) {
            if (var3 instanceof FH) {
               FH var4 = (FH)var3;
               if (var4.getFieldName() != null && !var4.getFieldName().isEmpty()) {
                  dE var5 = db.getInstance().fu();
                  if (!var5.a(this.agJ, var4.getFieldName())) {
                     var1 = false;
                     break;
                  }

                  var1 = true;
               }
            }
         }

         if (var1) {
            this.EK();
         }

         super.tick();
      }
   }

   public void a(String var1, zu<?> var2) {
      if (var2 instanceof zV.b) {
         var1 = ((zV.b)var2).BS();
      }

      this.agK.a(new zV.a(var1, var2));
      this.agL.append(zV.Xn).append(var1);
   }

   public void bI(boolean var1) {
      this.toggled = !this.toggled;
      this.agQ = false;
      if (this.toggled) {
         this.agK.rE();
         this.x(this.agK);
         this.agJ.getToggledCategories().add(this.category);
      } else {
         this.y(this.agK);
         this.agK.k(this.Hv);
         if (this.CU != null) {
            this.agK.aK(this.CU);
         } else {
            this.agK.reset();
         }

         this.agJ.getToggledCategories().remove(this.category);
      }

      if (this.agO == FN.a.BUTTON) {
         this.agN.setLabel(this.EI());
      } else {
         this.agM.bC(this.toggled);
      }

      if (var1) {
         this.Bl();
      }
   }

   public boolean BY() {
      return this.toggled;
   }

   public void bC(boolean var1) {
      if (var1 != this.toggled) {
         this.agM.onClick();
      }
   }

   private String EI() {
      return this.toggled ? LC.b("Show {0}", this.category) : LC.b("Hide {0}", this.category);
   }

   public String mq() {
      return this.category;
   }

   public String getTextureKey() {
      return this.textureKey;
   }

   public zV EJ() {
      return this.agK;
   }

   public void EK() {
      this.agS = true;
      if (this.agR != null) {
         this.agR.rE();
         this.agN.x(this.agR);
         this.agN.Bl();
      }
   }

   public void EL() {
      this.c(Kc.TICK);
      this.agN
         .d(new zu[]{this.agR = new Ab<Ab<Ab<?>>>().bT("cmm-new-mod-tag-container").d(new zu[]{new Ah(LC.b("New")).bT("cmm-new-mod-tag-container-text")})});
      this.agN.Bl();
   }

   public static boolean a(Yq var0, Map<zu<?>, String> var1) {
      for (Entry var3 : var1.entrySet()) {
         if (var3.getKey() instanceof FH) {
            FH var4 = (FH)var3.getKey();
            boolean var5 = var4.EE() && !db.getInstance().fu().a(var0, var4.ED());
            if (var5) {
               return true;
            }
         }
      }

      return false;
   }

   public static enum a {
      NORMAL,
      BUTTON;
   }
}
