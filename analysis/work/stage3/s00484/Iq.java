package net.badlion.a;
import mc.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Iq<T extends Iq<?>> extends zu<T> implements Iu<T> {
   public boolean akU;
   public float VJ = -1.0F;
   protected float aeQ;
   protected float aeR;
   protected boolean sliding;
   protected Iq.a akV;
   protected float value;

   public Iq(Iq.a var1) {
      this.akV = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_ACTION, Kc.CURSOR_TYPE});
   }

   @Override
   public float AG() {
      return this.VJ;
   }

   public T aM(float var1) {
      this.VJ = var1;
      return (T)this;
   }

   @Override
   public float getValue() {
      return this.value;
   }

   public T aN(float var1) {
      this.value = XG.v(var1, this.aeQ, this.aeR);
      if (this.akU) {
         this.value = Math.round(this.value);
      } else if (this.VJ != -1.0F) {
         float var2 = this.aeQ + Math.round((var1 - this.aeQ) / this.VJ) * this.VJ;
         BigDecimal var3 = new BigDecimal((double)var2).setScale(5, RoundingMode.HALF_EVEN);
         this.value = XG.v(var3.floatValue(), this.aeQ, this.aeR);
      }

      return (T)this;
   }

   @Override
   public long getLongValue() {
      return (long)(this.value * 1000.0F);
   }

   public T a(float var1, float var2, boolean var3) {
      this.D(var1, var2);
      this.akU = var3;
      return (T)this;
   }

   public T D(float var1, float var2) {
      this.aeQ = var1;
      this.aeR = var2;
      this.value = XG.v(this.value, this.aeQ, this.aeR);
      return (T)this;
   }

   public T a(Iq.a var1) {
      this.akV = var1;
      return (T)this;
   }

   @Override
   public Iq.a Go() {
      return this.akV;
   }

   @Override
   public float Gp() {
      return this.aeR;
   }

   @Override
   public float Gq() {
      return this.aeQ;
   }

   @Override
   public boolean Gr() {
      return this.sliding;
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (super.a(var1, var2, var3, var4)) {
         return true;
      } else if (var4 == Kd.a.PRESS && var3 == 0 && this.ag(var1, var2)) {
         this.sliding = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return !this.sliding && !net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.width, this.height + 5.0F) ? super.B(var1, var2) : gG.a.HAND;
   }

   @Override
   public void a(IR var1) {
      if (this.sliding) {
         this.ah(this.Bm(), this.Bn());
         if (!db.minecraft.cG(0)) {
            this.FM();
            this.sliding = false;
            if (this.akV != null) {
               this.akV.slide(this, this.value);
            }
         }
      }
   }

   protected boolean ag(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.width, this.height + 5.0F);
   }

   protected void ah(int var1, int var2) {
      float var3 = XG.v((var1 - this.Gs()) / this.Gt(), 0.0F, 1.0F);
      float var4 = this.aeQ + (this.aeR - this.aeQ) * var3;
      if (var4 != this.value) {
         this.aN(var4);
         if (this.akV != null) {
            this.akV.slide(this, this.value);
         }
      }
   }

   protected float Gs() {
      return this.x;
   }

   protected float Gt() {
      return this.width;
   }

   protected void FM() {
   }

   public interface a {
      void slide(Iq<?> var1, float var2);
   }

   public static enum b {
      ROUNDED,
      SQUARE;
   }
}
