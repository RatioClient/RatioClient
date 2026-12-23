package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class gM<T extends gM<?>> implements Cloneable {
   private static final Logger LOGGER = LogManager.getLogger(gM.class);
   public static final aCN DEFAULT_COLOR = new aCN(0);
   public static final Jm tP = new Jm(new aCN(-1));
   public static final Ji tQ = new Ji();
   public static final Jg tR = new Jg();
   public static final Jl tS = new Jl(new aCN(1712262927));
   public static final Jj tT = new Jj(new aCN(856624911), new aCN(-14826497), new Jg(1.0F, new aCN(872415231), 5.0F));
   private JV tU;
   protected net.badlion.a.zw.a tV;
   protected Jj scrollbarData;
   protected Kj tW;
   protected Kj tX;
   private JX margin;
   private JY tY;
   private Kw tZ;
   private Kw ua;
   protected Ji roundingData;
   protected List<Jk> ub;
   protected Jk uc;
   protected aCN color;
   protected aCN hoverColor;
   protected aCN ud;
   protected aCN ue;
   protected aCN uf;
   protected Boolean ug;
   protected Jm textData;
   protected Jm uh;
   protected Jm ui;
   protected Jg outlineData;
   protected Jg uj;
   protected Jl sliderData;
   protected Jn toggleData;
   protected Jo toggleSwitchData;
   protected Boolean uk = null;
   protected Boolean ul = null;
   protected Boolean um = null;
   protected Ah.a un;
   protected Ah.a uo;
   protected Boolean uq = null;
   protected Jm ur = null;
   protected float us;
   protected Float ut;
   protected Boolean uu = null;
   protected MT guiFont;

   public void nS() {
      if (tQ.equals(this.roundingData)) {
         this.roundingData = null;
      }

      if (DEFAULT_COLOR.equals(this.color)) {
         this.color = null;
      }

      if (tP.equals(this.textData)) {
         this.textData = null;
      }

      if (tR.equals(this.outlineData)) {
         this.outlineData = null;
      }

      if (tS.equals(this.sliderData)) {
         this.sliderData = null;
      }

      if (tT.equals(this.scrollbarData)) {
         this.scrollbarData = null;
      }
   }

   public gM<?> b(gM<?> var1) {
      try {
         if (this.tU != null) {
            var1.tU = this.tU.Kd();
         }

         if (this.tV != null) {
            var1.tV = this.tV;
         }

         if (this.scrollbarData != null && !gH.tT.equals(this.scrollbarData)) {
            var1.scrollbarData = this.scrollbarData;
         }

         if (this.tW != null && !gH.sT.equals(this.tW) && !(this.tW instanceof Kh)) {
            var1.tW = this.tW.KC();
         }

         if (this.tX != null && !gH.sT.equals(this.tX) && !(this.tX instanceof Kh)) {
            var1.tX = this.tX.KC();
         }

         if (this.margin != null) {
            if (var1.margin == null) {
               var1.margin = this.margin.Km();
            } else {
               this.margin.c(var1.margin);
            }
         }

         if (this.tY != null) {
            if (var1.tY == null) {
               var1.tY = this.tY.Kr();
            } else {
               this.tY.b(var1.tY);
            }
         }

         if (this.tZ != null) {
            var1.tZ = this.tZ;
         }

         if (this.ua != null) {
            var1.ua = this.ua;
         }

         if (this.roundingData != null) {
            var1.roundingData = this.roundingData.IK();
         }

         if (this.ub != null) {
            var1.ub = new ArrayList<>();

            for (Jk var3 : this.ub) {
               var1.ub.add(var3.Ja());
            }
         }

         if (this.uc != null) {
            var1.uc = this.uc.Ja();
         }

         if (this.color != null) {
            var1.color = this.color;
         }

         if (this.hoverColor != null) {
            var1.hoverColor = this.hoverColor;
         }

         if (this.ud != null) {
            var1.ud = this.ud;
         }

         if (this.ue != null) {
            var1.ue = this.ue;
         }

         if (this.uf != null) {
            var1.uf = this.uf;
         }

         if (this.ug != null) {
            var1.ug = this.ug;
         }

         if (this.textData != null) {
            var1.textData = this.textData.Jm();
         }

         if (this.uh != null) {
            var1.uh = this.uh.Jm();
         }

         if (this.ui != null) {
            var1.ui = this.ui.Jm();
         }

         if (this.outlineData != null) {
            var1.outlineData = this.outlineData.Iv();
         }

         if (this.uj != null) {
            var1.uj = this.uj.Iv();
         }

         if (this.sliderData != null) {
            var1.sliderData = this.sliderData.Jf();
         }

         if (this.toggleData != null) {
            var1.toggleData = this.toggleData.Jw();
         }

         if (this.toggleSwitchData != null) {
            var1.toggleSwitchData = this.toggleSwitchData.JB();
         }

         if (this.uk != null) {
            var1.uk = this.uk;
         }

         if (this.ul != null) {
            var1.ul = this.ul;
         }

         if (this.um != null) {
            var1.um = this.um;
         }

         if (this.uo != null) {
            var1.uo = this.uo;
         }

         if (this.un != null) {
            var1.un = this.un;
         }

         if (this.uq != null) {
            if (this.uq) {
               var1.uq = true;
               var1.ur = this.ur;
               var1.us = this.us;
               if (this.ut != null) {
                  var1.ut = this.ut;
               }
            } else {
               var1.uq = false;
            }
         }

         if (this.guiFont != null) {
            var1.guiFont = this.guiFont;
         }

         if (this.uu != null) {
            var1.uu = this.uu;
         }
      } catch (CloneNotSupportedException var4) {
         LOGGER.catching(var4);
      }

      if (this.guiFont != null) {
         var1.guiFont = this.guiFont;
      }

      return this;
   }

   public T a(JV var1) {
      this.tU = var1;
      return (T)this;
   }

   public JV nT() {
      return this.tU;
   }

   public T a(net.badlion.a.zw.a var1) {
      this.tV = var1;
      return (T)this;
   }

   public net.badlion.a.zw.a nU() {
      return this.tV;
   }

   public T a(Jj var1) {
      this.scrollbarData = var1;
      return (T)this;
   }

   public Jj nV() {
      return this.scrollbarData;
   }

   public T A(float var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.nm().c(new Kp(var1));
      return (T)this;
   }

   public T B(float var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.nm().e(new Kp(var1));
      return (T)this;
   }

   public T C(float var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.nm().d(new Kp(var1));
      return (T)this;
   }

   public T D(float var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.nm().f(new Kp(var1));
      return (T)this;
   }

   public T E(float var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.nm().c(new Kp(var1));
      this.scrollbarData.nm().d(new Kp(var1));
      return (T)this;
   }

   public T F(float var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.nm().f(new Kp(var1));
      this.scrollbarData.nm().e(new Kp(var1));
      return (T)this;
   }

   public T l(float var1, float var2) {
      return this.i(var1, var2, var1, var2);
   }

   public T g(float var1, float var2, float var3, float var4) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.nm().c(new Kp(var1));
      this.scrollbarData.nm().e(new Kp(var2));
      this.scrollbarData.nm().d(new Kp(var3));
      this.scrollbarData.nm().f(new Kp(var4));
      return (T)this;
   }

   public T K(boolean var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.cO(var1);
      return (T)this;
   }

   public T L(boolean var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.cP(var1);
      return (T)this;
   }

   public T ak(int var1) {
      if (this.scrollbarData == null) {
         this.scrollbarData = this.nW();
      }

      this.scrollbarData.bx(var1);
      return (T)this;
   }

   private Jj nW() {
      try {
         return tT.IR();
      } catch (CloneNotSupportedException var2) {
         LOGGER.catching(var2);
         return new Jj(new aCN(), new aCN());
      }
   }

   public T G(float var1) {
      this.tZ = new Ku(var1);
      return (T)this;
   }

   public T H(float var1) {
      this.ua = new Ku(var1);
      return (T)this;
   }

   public T m(float var1, float var2) {
      this.G(var1);
      this.H(var2);
      return (T)this;
   }

   public T I(float var1) {
      this.tZ = new Kv(var1);
      return (T)this;
   }

   public T J(float var1) {
      this.ua = new Kv(var1);
      return (T)this;
   }

   public T n(float var1, float var2) {
      this.a(new Kv(var1));
      this.b(new Kv(var2));
      return (T)this;
   }

   public T a(Ks.a var1) {
      this.tZ = new Ks(var1, true);
      return (T)this;
   }

   public T b(Ks.a var1) {
      this.ua = new Ks(var1, false);
      return (T)this;
   }

   public T a(Ks.a var1, Ks.a var2) {
      this.a(var1);
      this.b(var2);
      return (T)this;
   }

   public T a(Kw var1) {
      this.tZ = var1;
      return (T)this;
   }

   public T b(Kw var1) {
      this.ua = var1;
      return (T)this;
   }

   public T a(Kw var1, Kw var2) {
      this.tZ = var1;
      this.ua = var2;
      return (T)this;
   }

   public Kw ni() {
      return this.tZ;
   }

   public Kw nj() {
      return this.ua;
   }

   public T a(Kj var1) {
      this.tW = var1;
      return (T)this;
   }

   public T b(Kj var1) {
      this.tX = var1;
      return (T)this;
   }

   public T a(Kj var1, Kj var2) {
      this.tW = var1;
      this.tX = var2;
      return (T)this;
   }

   public T K(float var1) {
      this.tW = new Ko(var1);
      return (T)this;
   }

   public T L(float var1) {
      this.tX = new Ko(var1);
      return (T)this;
   }

   public T o(float var1, float var2) {
      this.tW = new Ko(var1);
      this.tX = new Ko(var2);
      return (T)this;
   }

   public T M(float var1) {
      this.tW = new Kp(var1);
      return (T)this;
   }

   public T N(float var1) {
      this.tX = new Kp(var1);
      return (T)this;
   }

   public T p(float var1, float var2) {
      this.tW = new Kp(var1);
      this.tX = new Kp(var2);
      return (T)this;
   }

   public T a(Kj var1, Kj var2, Kj var3, Kj var4) {
      this.tW = new Kn(var1, var3);
      this.tX = new Kn(var2, var4);
      return (T)this;
   }

   public T q(float var1, float var2) {
      return this.a(new Kn(new Kp(var1), new Kp(var2)));
   }

   public T r(float var1, float var2) {
      return this.b(new Kn(new Kp(var1), new Kp(var2)));
   }

   public T s(float var1, float var2) {
      return this.h(var1, var2, Float.MAX_VALUE, Float.MAX_VALUE);
   }

   public T h(float var1, float var2, float var3, float var4) {
      return this.b(new Kp(var1), new Kp(var2), new Kp(var3), new Kp(var4));
   }

   public T b(Kj var1, Kj var2, Kj var3, Kj var4) {
      this.a(var1, var2, var3, var4);
      return (T)this;
   }

   public Kj nk() {
      return this.tW;
   }

   public Kj nl() {
      return this.tX;
   }

   public T a(JX var1) {
      this.margin = var1;
      return (T)this;
   }

   public T O(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.c(new Kp(var1));
      return (T)this;
   }

   public T P(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.e(new Kp(var1));
      return (T)this;
   }

   public T Q(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.d(new Kp(var1));
      return (T)this;
   }

   public T R(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.f(new Kp(var1));
      return (T)this;
   }

   public T t(float var1, float var2) {
      return this.i(var1, var2, var1, var2);
   }

   public T i(float var1, float var2, float var3, float var4) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.c(new Kp(var1));
      this.margin.e(new Kp(var2));
      this.margin.d(new Kp(var3));
      this.margin.f(new Kp(var4));
      return (T)this;
   }

   public T S(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.c(new Ko(var1));
      return (T)this;
   }

   public T T(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.e(new Ko(var1));
      return (T)this;
   }

   public T U(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.d(new Ko(var1));
      return (T)this;
   }

   public T V(float var1) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.f(new Ko(var1));
      return (T)this;
   }

   public T u(float var1, float var2) {
      return this.j(var1, var2, var1, var2);
   }

   public T j(float var1, float var2, float var3, float var4) {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.c(new Ko(var1));
      this.margin.e(new Ko(var2));
      this.margin.d(new Ko(var3));
      this.margin.f(new Ko(var4));
      return (T)this;
   }

   public T nX() {
      this.nY();
      this.nZ();
      this.oa();
      this.ob();
      return (T)this;
   }

   public T nY() {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.c(new Kg());
      return (T)this;
   }

   public T nZ() {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.e(new Kg());
      return (T)this;
   }

   public T oa() {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.d(new Kg());
      return (T)this;
   }

   public T ob() {
      if (this.margin == null) {
         this.margin = new JX();
      }

      this.margin.f(new Kg());
      return (T)this;
   }

   public T oc() {
      return (T)this.nY().oa();
   }

   public T od() {
      return (T)this.nZ().ob();
   }

   public JX nm() {
      return this.margin;
   }

   public T a(JY var1) {
      this.tY = var1;
      return (T)this;
   }

   public T W(float var1) {
      if (this.tY == null) {
         this.tY = new JY();
      }

      this.tY.g(new Kp(var1));
      return (T)this;
   }

   public T X(float var1) {
      if (this.tY == null) {
         this.tY = new JY();
      }

      this.tY.i(new Kp(var1));
      return (T)this;
   }

   public T Y(float var1) {
      if (this.tY == null) {
         this.tY = new JY();
      }

      this.tY.h(new Kp(var1));
      return (T)this;
   }

   public T Z(float var1) {
      if (this.tY == null) {
         this.tY = new JY();
      }

      this.tY.j(new Kp(var1));
      return (T)this;
   }

   public T v(float var1, float var2) {
      return this.k(var1, var2, var1, var2);
   }

   public T k(float var1, float var2, float var3, float var4) {
      if (this.tY == null) {
         this.tY = new JY();
      }

      this.tY.g(new Kp(var1));
      this.tY.i(new Kp(var2));
      this.tY.h(new Kp(var3));
      this.tY.j(new Kp(var4));
      return (T)this;
   }

   public JY nn() {
      return this.tY;
   }

   public Ji oe() {
      return this.roundingData;
   }

   public T a(Ji var1) {
      this.roundingData = var1;
      return (T)this;
   }

   public List<Jk> of() {
      return this.ub;
   }

   public T a(Jk var1) {
      if (this.ub == null) {
         this.ub = new ArrayList<>();
      }

      this.ub.add(var1);
      return (T)this;
   }

   public T a(Jk... var1) {
      if (this.ub == null) {
         this.ub = new ArrayList<>();
      }

      this.ub.addAll(Arrays.asList(var1));
      return (T)this;
   }

   public Jk og() {
      return this.uc;
   }

   public T b(Jk var1) {
      this.uc = var1;
      return (T)this;
   }

   public aCN getColor() {
      return this.color;
   }

   public T a(aCN var1) {
      this.color = var1;
      return (T)this;
   }

   public aCN oh() {
      return this.hoverColor;
   }

   public T b(aCN var1) {
      this.hoverColor = var1;
      return (T)this;
   }

   public aCN oi() {
      return this.ud;
   }

   public T c(aCN var1) {
      this.ud = var1;
      return (T)this;
   }

   public aCN oj() {
      return this.ue;
   }

   public T d(aCN var1) {
      this.ue = var1;
      return (T)this;
   }

   public aCN ok() {
      return this.uf;
   }

   public T e(aCN var1) {
      this.uf = var1;
      return (T)this;
   }

   public boolean ol() {
      return this.ug != null && this.ug;
   }

   public T M(boolean var1) {
      this.ug = var1;
      return (T)this;
   }

   public Jm om() {
      return this.textData;
   }

   public T a(Jm var1) {
      this.textData = var1;
      return (T)this;
   }

   public Jm on() {
      return this.uh;
   }

   public T b(Jm var1) {
      this.uh = var1;
      return (T)this;
   }

   public Jm oo() {
      return this.ui;
   }

   public T c(Jm var1) {
      this.ui = var1;
      return (T)this;
   }

   public Jg op() {
      return this.outlineData;
   }

   public T a(Jg var1) {
      this.outlineData = var1;
      return (T)this;
   }

   public T oq() {
      return this.a(new Jg(false));
   }

   public Jg or() {
      return this.uj;
   }

   public T b(Jg var1) {
      this.uj = var1;
      return (T)this;
   }

   public Jl os() {
      return this.sliderData;
   }

   public T a(Jl var1) {
      this.sliderData = var1;
      return (T)this;
   }

   public Jn ot() {
      return this.toggleData;
   }

   public T a(Jn var1) {
      this.toggleData = var1;
      return (T)this;
   }

   public Jo ou() {
      return this.toggleSwitchData;
   }

   public T a(Jo var1) {
      this.toggleSwitchData = var1;
      return (T)this;
   }

   public boolean ov() {
      return this.uk != null && this.uk;
   }

   public T N(boolean var1) {
      this.uk = var1;
      return (T)this;
   }

   public boolean ow() {
      return this.ul != null && this.ul;
   }

   public T O(boolean var1) {
      this.ul = var1;
      return (T)this;
   }

   public boolean ox() {
      return this.um != null && this.um;
   }

   public T P(boolean var1) {
      this.um = var1;
      return (T)this;
   }

   public T a(Ah.a var1) {
      return this.a(var1, var1);
   }

   public T a(Ah.a var1, Ah.a var2) {
      this.uo = var1;
      this.un = var2;
      return (T)this;
   }

   public Ah.a oy() {
      return this.uo;
   }

   public Ah.a oz() {
      return this.un;
   }

   public T oA() {
      return this.d(null);
   }

   public T aa(float var1) {
      return this.a(null, var1);
   }

   public T d(Jm var1) {
      return this.a(var1, Float.MAX_VALUE);
   }

   public T a(Jm var1, float var2) {
      this.uq = true;
      this.ur = var1;
      this.us = var2;
      return (T)this;
   }

   public T ab(float var1) {
      this.ut = var1;
      return (T)this;
   }

   public boolean oB() {
      return this.uq != null && this.uq;
   }

   public Jm oC() {
      return this.ur;
   }

   public float oD() {
      return this.us;
   }

   public float oE() {
      return this.ut != null ? this.ut : 0.0F;
   }

   public T Q(boolean var1) {
      this.uu = var1;
      return (T)this;
   }

   public boolean oF() {
      return this.uu != null && this.uu;
   }

   public List<String> oG() {
      ArrayList var1 = new ArrayList();
      if (this.tZ != null) {
         var1.add("X: " + this.tZ.KA());
      }

      if (this.ua != null) {
         var1.add("Y: " + this.ua.KA());
      }

      if (this.tW != null) {
         var1.add("Width: " + this.tW.KA());
      }

      if (this.tX != null) {
         var1.add("Height: " + this.tX.KA());
      }

      if (this.tU != null) {
         var1.add("Flex Direction: " + this.tU.Ka().name());
         var1.add("Flex Justify: " + this.tU.Kb().name());
         var1.add("Flex Overflow: " + this.tU.Bw().name() + " " + this.tU.Bx().name());
      }

      if (this.tV != null) {
         var1.add("Display: " + this.tV.name());
      }

      if (this.scrollbarData != null) {
         var1.addAll(this.scrollbarData.oG());
      }

      if (this.color != null) {
         var1.add("Color: " + this.color.brh());
      }

      if (this.hoverColor != null) {
         var1.add("Hover Color: " + this.hoverColor.brh());
      }

      if (this.ud != null) {
         var1.add("Select Color: " + this.ud.brh());
      }

      if (this.ue != null) {
         var1.add("Select Hover Color: " + this.ue.brh());
      }

      if (this.uf != null) {
         var1.add("Inactive Color: " + this.uf.brh());
      }

      if (this.ug != null) {
         var1.add("Follow Parent Width: " + this.ug);
      }

      if (this.textData != null) {
         var1.add("Text Data: " + this.textData.Jj().name() + " Size: " + this.textData.Ji());
         var1.add("Font Color: " + this.textData.getTextColor().brh() + " Shadow: " + this.textData.Jg());
         var1.add("MC Font Rendering: " + this.textData.Jl());
      }

      if (this.ui != null) {
         var1.add("Hover Text Data: " + this.ui.Jj().name() + " Size: " + this.ui.Ji());
         var1.add("Hover Font Color: " + this.ui.getTextColor().brh() + " Shadow: " + this.ui.Jg());
      }

      if (this.guiFont != null) {
         var1.add("Gui Font: " + this.guiFont.name());
      }

      if (this.outlineData != null) {
         var1.addAll(this.outlineData.oG());
      }

      if (this.roundingData != null) {
         var1.addAll(this.roundingData.oG());
      }

      if (this.margin != null) {
         var1.addAll(this.margin.oG());
      }

      if (this.tY != null) {
         var1.addAll(this.tY.oG());
      }

      if (this.sliderData != null) {
         var1.addAll(this.sliderData.oG());
      }

      if (this.toggleSwitchData != null) {
         var1.addAll(this.toggleSwitchData.oG());
      }

      if (this.uo != null) {
         var1.add("Horizontal Justify: " + this.uo);
      }

      if (this.un != null) {
         var1.add("Vertical Justify: " + this.un);
      }

      if (this.uk != null) {
         var1.add("Line Wrapping: " + this.uk);
      }

      if (this.ul != null) {
         var1.add("Ignore New Lines: " + this.ul);
      }

      if (this.um != null) {
         var1.add("Truncate: " + this.um);
      }

      if (this.uq != null && this.uq) {
         var1.add("Compute Bounds: Max width: " + this.us);
         if (this.ut != null) {
            var1.add("Compute Bounds: Min width: " + this.ut);
         }
      }

      if (this.uc != null) {
         var1.add("Shadow Color: " + this.uc.IW().brh());
         var1.add("Shadow Offsets: " + this.uc.IU() + " " + this.uc.IV());
         var1.add("Shadow Extra: " + this.uc.IY() + " " + this.uc.IZ());
      }

      if (this.ub != null && !this.ub.isEmpty()) {
         for (Jk var3 : this.ub) {
            var1.add("Shadow Color: " + var3.IW().brh());
            var1.add("Shadow Offsets: " + var3.IU() + " " + var3.IV());
            var1.add("Shadow Extra: " + var3.IY() + " " + var3.IZ());
         }
      }

      return var1;
   }

   public gM<?> oH() {
      gM var1 = new gM();
      this.b(var1);
      return var1;
   }
}
