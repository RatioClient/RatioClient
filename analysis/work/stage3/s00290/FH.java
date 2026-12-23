package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableMap;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class FH extends zu<FH> {
   private Ah<?> agu = null;
   private final aND agv = new aND(0.0F, 20.0F);
   private boolean Yl = false;
   private Ah<?> agw;
   private net.badlion.clientcommon.util.cx<Boolean> agx;
   private String optionName;
   private final String fieldName;
   private final boolean agy;
   private final Yq GR;
   private final boolean agz;
   private final zu<?> agA;
   private int adj;
   private boolean agB;
   private boolean agC;
   private final net.badlion.clientcommon.util.cx<Boolean> agD;

   public FH(float var1, String var2, zu<?> var3) {
      this(var1, var2, (String)null, var3);
   }

   public FH(float var1, String var2, Yq var3, String var4, zu<?> var5) {
      this(var1, var2, null, null, var3, var4, var5);
   }

   public FH(float var1, String var2, String var3, Yq var4, String var5, zu<?> var6) {
      this(var1, var2, var3, null, var4, var5, var6);
   }

   public FH(float var1, String var2, String var3, zu<?> var4) {
      this(var1, var2, var3, null, null, "", var4);
   }

   public FH(float var1, String var2, MutableBoolean var3, zu<?> var4) {
      this(var1, var2, null, var3, null, "", var4);
   }

   public FH(float var1, String var2, String var3, MutableBoolean var4, zu<?> var5) {
      this(var1, var2, var3, var4, null, "", var5);
   }

   public FH(float var1, String var2, String var3, MutableBoolean var4, Yq var5, String var6, zu<?> var7) {
      this(var1, var2, var3, var4, null, var5, var6, var7);
   }

   public FH(float var1, String var2, String var3, MutableBoolean var4, net.badlion.clientcommon.util.cx<Boolean> var5, Yq var6, String var7, zu<?> var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, false);
   }

   public FH(
      float var1, String var2, String var3, MutableBoolean var4, net.badlion.clientcommon.util.cx<Boolean> var5, Yq var6, String var7, zu<?> var8, boolean var9
   ) {
      this.optionName = var2;
      this.fieldName = var7;
      this.GR = var6;
      this.agD = var5;
      this.agz = var9;
      this.agA = var8;
      String var10 = "smm";
      if (db.getInstance().fu().hl() == nd.CENTER) {
         var1 -= 32.0F;
         var10 = "cmm";
      } else {
         var1 -= 24.0F;
      }

      nd var11 = db.getInstance().fu().hl();
      JC.b(var8, var1);
      this.c(new String[]{"mod-option-parent", var10 + "-mod-option-parent"}).h(var1, 0.0F, var1, Float.MAX_VALUE);
      Kj var12 = var8.nk();
      var12.a(null, new Ki(var1), var8, Kj.a.WIDTH);
      Object var13 = var6 == null ? ImmutableMap.of() : db.getInstance().getModProfileManager().aom().get(var6.getClass());
      this.agy = var13 != null && var13.containsKey(var7) && !db.getInstance().fu().a(var6, var7);
      this.agw = new Ah<Ah<Ah<?>>>(var2 + (this.agy ? acv.RED + "  NEW" : ""))
         .c(new String[]{"mod-option-text", var10 + "-mod-option-text"})
         .aa(JC.a(var1, var8));
      if (db.eX()) {
         if (this.agz) {
            this.agw.bT("lite-secondary-mod-option-text");
         } else {
            this.agw.bT("lite-mod-option-text");
         }
      }

      this.y(this.agw);
      if (var8 instanceof Iv) {
         Iv var14 = (Iv)var8;
         boolean var15 = var14.Gw() != null;
         if (var15) {
            this.y(((AC)new AC(gP.vL).f(var14.Gw())).bT("mod-option-slider-input-value-reset"));
         }

         this.y(var14.cA(var15));
         Iq.a var16 = var14.Go();
         var14.b(new FI(this, var16, var14));
         var14.Gv().Eg().bT("mod-option-slider-input-value-input");
         var14.Gv().Eg().r(new FJ(this, var14));
      } else if (var8 instanceof Iq) {
         Iq var18 = (Iq)var8;
         if (!db.eX()) {
            this.y(this.agu = new Ah<Ah<?>>(this.a(var18)).bT("mod-option-slider-value"));
         }

         Iq.a var20 = var18.Go();
         var18.a(new FK(this, var20));
      }

      this.H(var8);
      Aq var19 = null;
      if (var8 instanceof Aw) {
         this.x(this.agw);
         this.d(new zu[]{var8, this.agw});
      } else {
         if (var4 != null) {
            if (db.eX()) {
               this.x(this.agw);
               this.d(new zu[]{var19 = new Aw(new MutableBoolean(var4.getValue()), var3x -> {
                  boolean var4x = var3x.booleanValue();
                  var8.bj(!var4x);
                  var4.setValue(var4x);
                  if (var8 instanceof AY) {
                     aCN var5x = var8.getColor();
                     var5x.setEnabled(var4x);
                     ((AY)var8).forceUpdate();
                     var8.nL();
                  }

                  if (this.agD != null) {
                     this.agD.update(var4x);
                  }
               }).bT("mod-option-switch"), this.agw});
               var8.ob();
            } else {
               this.y(var19 = new Ar((Function<Boolean, Boolean>)(var3x -> {
                  var8.bj(!var3x);
                  var4.setValue(var3x);
                  if (var8 instanceof AY) {
                     aCN var4x = var8.getColor();
                     var4x.setEnabled(var3x);
                     ((AY)var8).forceUpdate();
                     var8.nL();
                  }

                  if (this.agD != null) {
                     this.agD.update(var3x);
                  }

                  return var3x;
               }), var4.getValue()).bT("mod-option-sub-checkbox"));
            }
         } else {
            var8.ob();
         }

         this.y(var8);
      }

      var8.bj(var4 != null && !var4.getValue());
      var8.nx();
      if (var3 != null && !var3.isEmpty()) {
         IJ.a var21;
         if (db.eX()) {
            var21 = IJ.a.MOUSE_BOTTOM;
         } else {
            var21 = var11 == nd.CENTER ? IJ.a.DOWN : IJ.a.LEFT;
         }

         this.a(this, var3, var21);
      }

      if (db.eX()) {
         this.agw.e(new FL(this));
         this.agx = new FM(this, var19, var8);
      }

      if (this.agy) {
         this.c(Kc.TICK);
      }

      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER});
   }

   @Override
   public void a(IR var1) {
      this.agv.update();
      super.a(var1);
   }

   @Override
   public void tick() {
      if (!this.agB) {
         this.adj++;
         if (this.adj > 35) {
            this.agB = true;
            if (!db.getInstance().fu().a(this.GR, this.fieldName)) {
               db.getInstance().fu().b(this.GR, this.fieldName);
            }
         }

         super.tick();
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.agw != null && this.agx != null && this.agw.H(var1, var2)) {
         this.agx.update(true);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = false;
      } else if (this.agw != null) {
         this.Yl = this.agw.H(var1, var2);
      }

      this.agv.g(this.Yl ? 1.0F : 0.0F);
      return super.d(var1, var2, var3 || this.Yl);
   }

   protected String a(Iu<?> var1) {
      if (var1.AG() < 0.1F) {
         return String.format(Locale.ROOT, "%.2f", var1.getValue());
      } else {
         return var1.AG() < 1.0F ? String.format(Locale.ROOT, "%.1f", var1.getValue()) : "" + (int)var1.getValue();
      }
   }

   private void H(zu<?> var1) {
      if (var1 instanceof Aw) {
         Aw var2 = (Aw)var1;
         if (var2.BZ() instanceof net.badlion.clientcommon.util.az) {
            net.badlion.clientcommon.util.az var3 = (net.badlion.clientcommon.util.az)var2.BZ();
            if (var3.bBu()) {
               String var4;
               if (var3.getForceReason() != null) {
                  var4 = LC.translate(var3.getForceReason());
               } else if (var3.booleanValue()) {
                  var4 = LC.b("This option is force enabled");
               } else {
                  var4 = LC.b("This option is force disabled");
               }

               IJ.a var5 = db.eX() ? IJ.a.MOUSE_BOTTOM : IJ.a.DOWN;
               this.a(var1, var4, var5);
            }
         }
      }

      for (zu var7 : var1.getChildren()) {
         this.H(var7);
      }
   }

   protected void a(zu<?> var1, String var2, IJ.a var3) {
      II var4 = new II(var2, "modoption").a(var3).cI(true).cB(true);
      if (db.eX()) {
         for (zu var6 : var1.getChildren()) {
            if (var6 instanceof Ah) {
               var6.y(var4);
            }
         }
      } else {
         var1.y(var4);
      }
   }

   public FH ck(boolean var1) {
      this.agC = var1;
      return this;
   }

   public String ED() {
      return this.optionName;
   }

   public void cp(String var1) {
      this.optionName = var1;
      this.agw.ca(var1);
   }

   public boolean EE() {
      return this.agy;
   }

   public String getFieldName() {
      return this.fieldName;
   }

   public zu<?> EF() {
      return this.agA;
   }

   public boolean EG() {
      return this.agC;
   }

   public Ah<?> EH() {
      return this.agw;
   }
}
