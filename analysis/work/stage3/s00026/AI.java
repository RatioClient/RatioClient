package net.badlion.a;
import mc.*;

public class AI<T extends AI<?>> extends Ay<T> {
   private Ae<?> CF;
   private Ah<?> CG;

   public AI(String var1) {
      this("", (String)null, var1);
   }

   public AI(String var1, String var2) {
      this("", var1, var2);
   }

   public AI(gN var1, String var2) {
      this(var1.nz(), var2);
   }

   public AI(String var1, String var2, String var3) {
      this.bT("transparent-text-button-btn").bT(var1 + "-btn");
      if (var2 != null) {
         this.y(this.CF = new Ae<Ae<Ae<Ae<Ae<?>>>>>(var2).bT("transparent-icon-text-button-btn-icon").bT(var1 + "-btn-icon").bx(true).a(Ae.a.BOTH));
      }

      this.d(new zu[]{this.CG = new Ah<Ah<Ah<?>>>(var3).bT("transparent-text-button-text").bT(var1 + "-btn-text")});
   }

   public AI(String var1, gN var2, String var3) {
      this(var1, var2.nz(), var3);
   }

   public AI<T> e(String... var1) {
      this.CF.c(var1);
      return this;
   }

   public AI<T> c(Ae.a var1) {
      if (this.CF == null) {
         return this;
      } else {
         this.CF.bx(true).a(var1);
         return this;
      }
   }

   public void setText(String var1) {
      this.CG.ca(var1);
   }

   public Ae<?> Ca() {
      return this.CF;
   }
}
