package net.badlion.a;
import mc.*;


import java.util.Collections;
import java.util.Comparator;

public class CR extends zu<CR> {
   static aCN a(CR var0, Jm var1) {
      return var0.e(var1);
   }

   static void a(CR var0, boolean var1) {
      var0.bI(var1);
   }

   public static final Comparator<UD> COMPARATOR = new CS();
   private final UD abz;
   private final AJ<?> abH;
   private final zt abI;
   private final aND Yv = new aND(0.0F, 10.0F);
   private boolean Yl = false;
   private boolean sz = false;

   public CR(UD var1, Jm var2) {
      this.abz = var1;
      this.bT("data-pack-file-tree-folder");
      CT var3 = new CT(this, var2);
      this.d(
         new zu[]{
            this.abH = new AJ<AJ<AJ<AJ<?>>>>(gP.vd, gP.ve, var1.BY(), new CU(this)).bT("data-pack-file-tree-folder-icon").d(var3).p(var2.Ji(), var2.Ji()),
            (zu)((Ah)new Ah(var1.getName()).bT("data-pack-file-tree-folder-name")).e(var3).a(var2)
         }
      );
      this.abI = new zt().bT("data-pack-file-tree-folder-childs");
      if (var1.getChildren().size() > 0) {
         Collections.sort(var1.getChildren(), COMPARATOR);

         for (UD var5 : var1.getChildren()) {
            if (var5.Wp() == UD.a.DIRECTORY) {
               this.abI.y(new CR(var5, var2));
            } else {
               this.abI.y(new CO(var5, var2));
            }
         }
      }

      if (var1.BY()) {
         this.y(this.abI);
         this.sz = true;
      }

      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.MOUSE_HOVER, Kc.CURSOR_TYPE, Kc.RENDER});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.Yv.update();
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2) && !this.abI.H(var1, var2)) {
         if (var3 == 0) {
            this.bI(false);
            return true;
         }

         if (var3 == 1) {
            ((kW)this.Hv).a(this.abz, var1, var2);
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = this.abH.H(var1, var2);
      } else {
         this.Yl = this.H(var1, var2) && !this.abI.H(var1, var2);
      }

      this.Yv.g(this.Yl ? 1.0F : 0.0F);
      return this.Yl;
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.Yl ? gG.a.HAND : null;
   }

   private aCN e(Jm var1) {
      gM var2 = this.nv();
      aCN var4 = var1.getTextColor();
      aCN var3;
      if (var2.oh() != null) {
         var3 = var4.c(var2.oh(), this.Yv.bHo());
      } else {
         var3 = var4;
      }

      return var3;
   }

   private void bI(boolean var1) {
      this.sz ^= true;
      if (this.sz && this.abI.getChildren().size() > 0) {
         this.y(this.abI);
         this.abI.k(this.Hv);
      } else {
         this.x(this.abI);
         this.abI.rE();
      }

      this.abz.bC(this.sz);
      ((kW)this.Hv).qK();
      if (!var1) {
         this.abH.bH(this.sz);
      }
   }
}
