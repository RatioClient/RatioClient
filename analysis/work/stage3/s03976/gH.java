package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class gH<T extends gH<?>> extends gM<T> {
   private static final Logger LOGGER = LogManager.getLogger(gH.class);
   private static final Kw sS = new Ku(0.0F);
   public static final Kj sT = new Kp(0.0F);
   public float x;
   public float y;
   protected float sU;
   protected float sV;
   public float width;
   public float height;
   protected JZ sW = JZ.UNINITIALIZED;
   protected gH<?> sX;
   private final LinkedHashSet<String> sY = new LinkedHashSet<>();
   protected boolean sZ = true;
   private gM<?> ta = null;

   public abstract void a(IR var1);

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public float getWidth() {
      return this.width;
   }

   public float getHeight() {
      return this.height;
   }

   public void setWidth(float var1) {
      if (this.width != var1) {
         this.width = var1;
         if (this.sW == JZ.DONE) {
            this.a(JZ.READY);
         }
      }
   }

   public void x(float var1) {
      if (this.height != var1) {
         this.height = var1;
         if (this.sW == JZ.DONE) {
            this.a(JZ.READY);
         }
      }
   }

   @Override
   public Kw ni() {
      gM var1 = this.nv();
      Kw var2;
      if (var1.equals(this)) {
         var2 = super.ni();
      } else {
         var2 = var1.ni();
      }

      if (var2 == null) {
         var2 = sS;
      }

      return var2;
   }

   @Override
   public Kw nj() {
      gM var1 = this.nv();
      Kw var2;
      if (var1.equals(this)) {
         var2 = super.nj();
      } else {
         var2 = var1.nj();
      }

      if (var2 == null) {
         var2 = sS;
      }

      return var2;
   }

   @Override
   public Kj nk() {
      gM var1 = this.nv();
      Kj var2;
      if (var1.equals(this)) {
         var2 = super.nk();
      } else {
         var2 = var1.nk();
      }

      if (var2 == null) {
         var2 = sT;
      }

      return var2;
   }

   @Override
   public Kj nl() {
      gM var1 = this.nv();
      Kj var2;
      if (var1.equals(this)) {
         var2 = super.nl();
      } else {
         var2 = var1.nl();
      }

      if (var2 == null) {
         var2 = sT;
      }

      return var2;
   }

   @Override
   public JX nm() {
      gM var1 = this.nv();
      JX var2;
      if (var1.equals(this)) {
         var2 = super.nm();
      } else {
         var2 = var1.nm();
      }

      return var2;
   }

   @Override
   public JY nn() {
      gM var1 = this.nv();
      JY var2;
      if (var1.equals(this)) {
         var2 = super.nn();
      } else {
         var2 = var1.nn();
      }

      return var2;
   }

   public T a(gH<?> var1) {
      this.sX = var1;
      return (T)this;
   }

   public void no() {
   }

   public float np() {
      return this.sX == null ? this.ni().a(this, db.minecraft.UH(), Kj.a.WIDTH) : this.sX.sU + this.ni().a(this, db.minecraft.UH(), Kj.a.WIDTH);
   }

   public float nq() {
      return this.sX == null ? this.nj().a(this, db.minecraft.UI(), Kj.a.HEIGHT) : this.sX.sV + this.nj().a(this, db.minecraft.UI(), Kj.a.HEIGHT);
   }

   public void nr() {
      Kj var1 = this.nk();
      Kj var2 = this.nl();
      if (var1.isInitialized()) {
         this.width = var1.Ky();
      }

      if (var2.isInitialized()) {
         this.height = var2.Ky();
      }

      if (var1.isInitialized() && var2.isInitialized()) {
         this.a(JZ.READY);
      }
   }

   public void a(JZ var1) {
      this.sW = var1;
   }

   public JZ ns() {
      return this.sW;
   }

   public void setPositions() {
      if (this.sW == JZ.READY || this.sW == JZ.DONE) {
         gH var1 = this.sX;
         if (var1 instanceof net.badlion.a.zw) {
            var1 = var1.sX;
         }

         if (var1 == null || var1.ns() == JZ.DONE) {
            if (!(this instanceof net.badlion.a.zw) || ((net.badlion.a.zw)this).Bv()) {
               this.x = this.np();
               this.y = this.nq();
               this.sU = this.x;
               this.sV = this.y;
               this.a(JZ.DONE);
            }
         }
      }
   }

   public float nt() {
      return this.sU;
   }

   public float nu() {
      return this.sV;
   }

   public gM<?> nv() {
      if (this.ta == null) {
         this.sZ = true;
      }

      if (this.sZ) {
         this.b(db.getInstance().fI().zX().HX());
      }

      return this.ta;
   }

   public List<String> getClasses() {
      return new ArrayList<>(this.sY);
   }

   public T an(String var1) {
      this.sY.addAll(Arrays.asList(var1.split(" ")));
      this.sZ = true;
      return (T)this;
   }

   public T f(List<String> var1) {
      this.sY.addAll(var1);
      this.sZ = true;
      return (T)this;
   }

   public T b(String... var1) {
      this.sY.addAll(Arrays.asList(var1));
      this.sZ = true;
      return (T)this;
   }

   public T ao(String var1) {
      for (String var5 : var1.split(" ")) {
         this.sY.remove(var5);
      }

      this.sZ = true;
      return (T)this;
   }

   public T nw() {
      this.sY.clear();
      this.sZ = true;
      return (T)this;
   }

   public T nx() {
      this.sZ = true;
      this.b(db.getInstance().fI().zX().HX());
      return (T)this;
   }

   protected void b(IR var1) {
      if (this.sZ) {
         StringBuilder var2 = new StringBuilder();

         for (String var4 : this.sY) {
            var2.append(var4).append(" ");
         }

         Kj var6 = null;
         Kj var7 = null;
         if (this.ta != null) {
            var6 = this.ta.tW;
            var7 = this.ta.tX;
         }

         this.nS();
         Object var5 = var1.cC(var2.toString());
         if (var5 != null) {
            this.b((gM<?>)var5);
         } else {
            var5 = this;
         }

         this.a((gM<?>)var5);
         this.ta = (gM<?>)var5;
         if (var6 != null && var6.equals(this.ta.tW) && var6.isInitialized()) {
            ((gM)var5).tW = var6;
         }

         if (var7 != null && var7.equals(this.ta.tX) && var7.isInitialized()) {
            ((gM)var5).tX = var7;
         }

         this.sZ = false;
      }
   }

   protected void a(gM<?> var1) {
      if (var1.guiFont == null) {
         var1.guiFont = MT.OPEN_SANS_BOLD;
      }

      if (var1.color == null) {
         var1.color = gM.DEFAULT_COLOR;
      }

      if (var1.textData == null) {
         var1.textData = gM.tP;
      }

      if (var1.roundingData == null) {
         var1.roundingData = gM.tQ;
      }

      if (var1.outlineData == null) {
         var1.outlineData = gM.tR;
      }

      if (var1.nT() != null
         && !(this instanceof net.badlion.a.zw)
         && (var1.nT().Bx() == net.badlion.a.zw.d.SCROLL || var1.nT().Bw() == net.badlion.a.zw.d.SCROLL)) {
         Jj var2 = var1.nV();
         if (var2 == null) {
            try {
               var1.scrollbarData = tT.IR();
            } catch (CloneNotSupportedException var4) {
               LOGGER.catching(var4);
            }

            var1.E(6.0F);
            var1.B(8.0F);
         } else if (var2.nm() == null) {
            var1.B(8.0F);
            var1.E(6.0F);
         }
      }

      if (this instanceof Iq && var1.sliderData == null) {
         var1.sliderData = gM.tS;
      }

      if (this instanceof Ah) {
         if (var1.uo == null) {
            var1.uo = Ah.a.ZERO;
         }

         if (var1.un == null) {
            var1.un = Ah.a.ZERO;
         }
      }
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + "(classes=" + this.sY + ")";
   }
}
