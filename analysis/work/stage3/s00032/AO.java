package net.badlion.a;
import mc.*;

public class AO<T extends AO<?>> extends Ay<T> {
   private final Ah<?> CG;

   public AO(String var1) {
      this("", var1);
   }

   public AO(String var1, String var2) {
      this.bT("transparent-text-button-btn").y(this.CG = new Ah<Ah<?>>(var2).bT("transparent-text-button-text"));
      if (var1 != null && !var1.isEmpty()) {
         this.bT(var1 + "-btn");
         this.CG.bT(var1 + "-btn-text");
      }
   }

   public void setLabel(String var1) {
      this.CG.ca(var1);
   }

   public Ah<?> Ce() {
      return this.CG;
   }
}
