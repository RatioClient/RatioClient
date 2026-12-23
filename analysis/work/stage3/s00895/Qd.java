package net.badlion.a;
import mc.*;

public class Qd<V> extends PY {
   private final V[] values;
   private final Um<V> aHp;
   private final Ui<V> aHq;
   private Ui<V> aHr;
   private Ui<String> aHs;
   private int valueIndex;
   private String text;

   public Qd(Qa var1, int var2, int var3, V[] var4, Um<V> var5, Ui<V> var6) {
      super(var1, var2, var3);
      this.values = (V[])var4;
      this.aHp = var5;
      this.aHq = var6;
   }

   public V TK() {
      return this.values != null && this.values.length != 0 ? this.values[this.valueIndex] : null;
   }

   public void cB(int var1) {
      if (this.values != null && this.values.length != 0) {
         this.valueIndex = Math.min(this.values.length - 1, Math.max(0, var1));
      }
   }

   public void s(V var1) {
      if (this.values != null && this.values.length != 0) {
         for (int var2 = 0; var2 < this.values.length; var2++) {
            if (this.values[var2].equals(var1) || var1 instanceof String && ((String)var1).equalsIgnoreCase((String)this.values[var2])) {
               this.valueIndex = var2;
               return;
            }
         }
      }
   }

   public void TL() {
      if (this.values != null && this.values.length != 0) {
         this.valueIndex++;
         this.valueIndex = this.valueIndex % this.values.length;
      }
   }

   public void TM() {
      if (this.values != null && this.values.length != 0) {
         int var1 = this.values.length;
         int var2 = (this.valueIndex - 1) % var1;
         if ((var2 ^ var1) < 0 && var2 != 0) {
            var2 += var1;
         }

         this.valueIndex = var2;
      }
   }

   public void TN() {
      this.TL();
      Ui var1 = this.aHq;
      if (var1 != null) {
         var1.onChange(this.TK());
      }

      this.t(this.TK());
   }

   public String getText() {
      if (this.text == null) {
         this.t(this.TK());
      }

      return this.text;
   }

   public void t(Object var1) {
      Um var2 = this.aHp;
      if (var2 != null) {
         this.text = var2.format(var1);
      } else {
         this.text = String.valueOf(var1);
      }

      if (this.aHs != null) {
         this.aHs.onChange(this.text);
      }
   }

   public Ui<V> TO() {
      return this.aHr;
   }

   public void c(Ui<V> var1) {
      this.aHr = var1;
   }

   public void d(Ui<String> var1) {
      this.aHs = var1;
   }
}
