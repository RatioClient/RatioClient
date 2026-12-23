package net.badlion.a;
import mc.*;

import java.util.Objects;

public abstract class Qg<V> extends PY {
   private final Um<V> aHp;
   private final Ui<V> aHq;
   private Ui<V> aHu;
   private String text;
   private float aHv;

   public Qg(Qa var1, int var2, int var3, Um<V> var4, Ui<V> var5) {
      super(var1, var2, var3);
      this.aHp = var4;
      this.aHq = var5;
   }

   public abstract void u(V var1);

   public abstract V TP();

   protected abstract void bS(float var1);

   public void bT(float var1) {
      this.aHv = var1;
      this.t(this.TP());
   }

   public void TQ() {
      Object var1 = this.TP();
      this.bS(this.aHv);
      Object var2 = this.TP();
      if (!Objects.equals(var1, var2)) {
         this.t(var2);
         if (this.aHq != null) {
            this.aHq.onChange((V)var2);
         }
      }
   }

   public void TR() {
      if (this.aHu != null) {
         this.aHu.onChange(this.TP());
      }
   }

   public void t(Object var1) {
      Um var2 = this.aHp;
      if (var2 != null) {
         this.text = var2.format(var1);
      } else {
         this.text = String.valueOf(var1);
      }
   }

   public String getText() {
      if (this.text == null) {
         this.t(this.TP());
      }

      return this.text;
   }

   public void e(Ui<V> var1) {
      this.aHu = var1;
   }

   public float TS() {
      return this.aHv;
   }
}
