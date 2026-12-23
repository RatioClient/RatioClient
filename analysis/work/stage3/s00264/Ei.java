package net.badlion.a;
import mc.*;

public class Ei<T extends Ei<?>> extends Ay<T> {
   private final String text;
   protected Ae<?> CF;
   protected Ah<?> adx;

   public Ei(String var1, String var2) {
      this(var1, var2, null);
   }

   public Ei(String var1, String var2, String var3) {
      this.text = var2;
      this.bT("gsm-result-container");
      if (var1 != null && !var1.isEmpty()) {
         this.y(this.CF = new Ae<Ae<Ae<Ae<?>>>>(var1).bT("gsm-result-icon").bx(true).a(Ae.a.BOTH));
      }

      this.d(new zu[]{(zu)((Ah)new Ah(var2).bT("gsm-result-text")).N(true)});
      if (this.adx != null) {
         this.y(this.adx);
      }

      if (var3 != null && !var3.isEmpty()) {
         this.y(((Ae)new Ae(gP.vD).bT("gsm-hover-tooltip-help-icon")).bx(true).a(Ae.a.BOTH).y(new II(var3).bT("hover-tooltip-text")));
      }
   }

   public String getText() {
      return this.text;
   }

   @Override
   public void onClick() {
      if (this.Hv instanceof hL) {
         db.minecraft.k(null);
      }

      super.onClick();
      this.Hv.close();
   }
}
