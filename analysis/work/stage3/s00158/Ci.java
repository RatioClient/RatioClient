package net.badlion.a;
import mc.*;

public class Ci extends zu<Ci> {
   private final boolean aan;
   private boolean selected = false;
   private boolean Hx = false;
   private final Ae<?> CF;
   private final Ah<?> CG;

   public Ci(boolean var1, String var2, String var3) {
      this.aan = var1;
      this.c(Kc.RENDER);
      this.bT("cosmetic-wheel-element")
         .d(new zu[]{this.CF = new Ae<Ae<Ae<?>>>(var3).bT("cosmetic-wheel-icon").bx(true), this.CG = new Ah<Ah<Ah<?>>>(var2).bT("cosmetic-wheel-name").P(true)});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      if (!this.Hx && !this.selected) {
         if (this.CG.getClasses().contains("cosmetic-wheel-hovered")) {
            if (this.aan) {
               this.CF.bU("cosmetic-wheel-hovered");
               this.CF.nx();
            }

            this.CG.bU("cosmetic-wheel-hovered");
            this.CG.nx();
         }
      } else if (!this.CG.getClasses().contains("cosmetic-wheel-hovered")) {
         if (this.aan) {
            this.CF.bT("cosmetic-wheel-hovered");
            this.CF.nx();
         }

         this.CG.bT("cosmetic-wheel-hovered");
         this.CG.nx();
      }
   }

   public Ae<?> Ca() {
      return this.CF;
   }

   public Ah<?> Ce() {
      return this.CG;
   }

   public void bv(boolean var1) {
      this.Hx = var1;
   }

   public void setSelected(boolean var1) {
      this.selected = var1;
   }
}
