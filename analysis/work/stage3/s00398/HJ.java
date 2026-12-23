package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class HJ extends zT<HJ> {
   private final List<HM> Ea = new ArrayList<>();
   private final At.a ajG;
   private final zt ajH;
   private final int minWidth;
   private final int ajI;
   private final int maxWidth;
   private final int ajJ;
   private HJ ajK;
   private final Ab<?> ajL;
   private zu<?> ajM;
   private long ajN;

   public HJ(int var1, int var2, At.a var3) {
      this(var1, var2, null, var3);
   }

   public HJ(HJ var1, int var2, int var3, At.a var4) {
      this(var2, var3, null, var4);
      this.ajK = var1;
   }

   public HJ(int var1, int var2, EC var3, At.a var4) {
      this(100, 50, var1, var2, var3, var4);
   }

   public HJ(int var1, int var2, int var3, int var4, At.a var5) {
      this(var1, var2, var3, var4, null, var5);
   }

   public HJ(int var1, int var2, int var3, int var4, EC var5, At.a var6) {
      this.ajG = var6;
      this.minWidth = var1;
      this.ajI = var2;
      this.maxWidth = var3;
      this.ajJ = var4;
      byte var7 = 0;
      this.bT("right-click-screen").h(var1, var2, var3, var4);
      this.ajL = new Ab<Ab<Ab<?>>>().bT("right-click-container").h(var1, var2, var3, var4);
      if (var5 != null) {
         this.ajL.y(((Ab)new Ab().bT("right-click-search")).y(var5.bT("right-click-search-input")));
         var7 = 56;
      }

      this.ajL.y(this.ajH = new zt().bT("right-click-sub").h(var1, var2 - var7, var3, var4 - var7));
      this.y(this.ajL);
      this.ajL.bn(false);
      this.aH(5);
      this.a(new Kc[]{Kc.LOSE_FOCUS, Kc.RENDER, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (!this.H(var1, var2)) {
         return false;
      } else {
         for (zu var5 : this.children) {
            if (var5.AW().contains(Kc.MOUSE_CLICK)) {
               var5.m(var1, var2, var3);
            }
         }

         for (zu var7 : this.Ea) {
            var7.m(var1, var2, var3);
         }

         return true;
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (!var3 && this.H(var1, var2)) {
         for (zu var5 : this.children) {
            if (var5.AW().contains(Kc.MOUSE_HOVER)) {
               var5.d(var1, var2, false);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void c(IR var1) {
      super.c(var1);
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, -1.0F);
   }

   @Override
   public void nO() {
      super.nO();
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 1.0F);
   }

   @Override
   public void init() {
      super.init();
      this.ajN = System.currentTimeMillis();
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
   }

   public HJ a(At.a var1, zu<?>... var2) {
      return this.a(net.badlion.a.zw.c.FLEX_START, var1, var2);
   }

   public HJ a(int var1, At.a var2, zu<?>... var3) {
      return this.a(net.badlion.a.zw.c.FLEX_START, var1, var2, var3);
   }

   public HJ a(net.badlion.a.zw.c var1, At.a var2, zu<?>... var3) {
      return this.a(var1, 0, var2, var3);
   }

   public HJ a(net.badlion.a.zw.c var1, int var2, At.a var3, zu<?>... var4) {
      HM var5 = new HM(this);
      this.a(var5, var1, var2, var4);
      var5.h(this.minWidth, this.ajI, 1000.0F, 1000.0F);
      var5.l(new HK(this, var3));
      return this;
   }

   public HJ g(zu<?>... var1) {
      return this.a(net.badlion.a.zw.c.FLEX_START, var1);
   }

   public HJ a(int var1, zu<?>... var2) {
      return this.a(net.badlion.a.zw.c.FLEX_START, var1, var2);
   }

   public HJ a(net.badlion.a.zw.c var1, zu<?>... var2) {
      return this.a(var1, 0, var2);
   }

   public HJ a(net.badlion.a.zw.c var1, int var2, zu<?>... var3) {
      HJ var4 = new HJ(this, this.maxWidth, this.ajJ, new HL(this)).bT("right-click-right-margin").g(this.Wf + 1, true);
      HN var5 = new HN(this, var4);
      this.a(var5, var1, var2, var3);
      var5.h(this.minWidth, this.ajI, 1000.0F, 1000.0F);
      var5.y(new Ae(gP.uY).bT("right-click-sub-option-arrow"));
      return var4;
   }

   public HJ FZ() {
      return this.aL(2.0F);
   }

   public HJ aL(float var1) {
      this.ajH.y(new CX().bT("right-click-divider").a(new Kg()).N(var1));
      return this;
   }

   public HJ J(zu<?> var1) {
      this.ajM = var1;
      return this;
   }

   public List<HM> Ga() {
      return this.Ea;
   }

   public Ab<?> Gb() {
      return this.ajL;
   }

   public zt Gc() {
      return this.ajH;
   }

   @Override
   public boolean H(int var1, int var2) {
      return this.ajL.H(var1, var2);
   }

   public void Gd() {
      for (zu var2 : this.ajH.getChildren()) {
         var2.rE();
      }

      this.ajH.getChildren().clear();
      this.Ea.clear();
   }

   @Override
   public void o(int var1, int var2, int var3) {
      if (this.ajN + 100L <= System.currentTimeMillis()) {
         if (this.ajM == null || !this.ajM.H(var1, var2)) {
            if (this.ajG != null && !this.H(var1, var2) && (this.ajK == null || !this.ajK.H(var1, var2))) {
               this.ajG.onClick();
            }
         }
      }
   }

   private void a(HM var1, net.badlion.a.zw.c var2, int var3, zu<?>... var4) {
      var1.bT("right-click-option").a(net.badlion.a.zw.b.ROW, var2, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE).W(var3).Y(var3);

      for (zu var8 : var4) {
         if (var8 != null) {
            var8.oc();
            var1.y(var8);
         }
      }

      this.ajH.y(var1);
      this.Ea.add(var1);
      List var9 = this.ajH.getChildren();
      if (var9.size() == 1) {
         var1.bT("right-click-option-top");
      } else {
         if (var9.size() > 2) {
            ((zu)var9.get(var9.size() - 2)).bU("right-click-option-bottom");
         }

         ((zu)var9.get(var9.size() - 1)).bT("right-click-option-bottom");
      }
   }
}
