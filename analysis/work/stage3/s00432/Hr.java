package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import org.apache.commons.lang3.mutable.MutableInt;

public class Hr extends Hp<Hr> {
   private String prefix;
   private DecimalFormat ajj = new DecimalFormat("0.0");
   private final MutableInt ajk = new MutableInt(-1);
   private net.badlion.clientcommon.util.co<String> ajl;

   public Hr(String var1, Iq.a var2) {
      super(var2, false);
      this.prefix = var1;
   }

   @Override
   public void f(IR var1) {
      float var2 = (this.value - this.aeQ) / (this.aeR - this.aeQ);
      if (!Double.isNaN(var2) && !Double.isInfinite(var2)) {
         Ji var3 = this.nv().oe();
         gI.b(this.x, this.y, this.width * var2, this.height, var3.IA() ? var3.IB() : 0.0F, new aCN(1627389951));
      }

      String var6;
      if (this.ajl == null) {
         var6 = this.prefix + ": " + this.ajj.format(this.value);
      } else {
         var6 = this.ajl.get();
      }

      Jm var4 = this.nv().om();
      float var5 = db.customFontManager.a(var4.Jj(), var4.Ji(), var6);
      db.customFontManager
         .a(
            this.Hv,
            this.Wf,
            this.ajk,
            var4.Jj(),
            this.x + (this.width - var5) * 0.5F,
            this.y + this.height * 0.5F,
            var4.Ji(),
            var6,
            MO.DESCENT,
            MO.ASCENT,
            255,
            255,
            255,
            255
         );
   }

   @Override
   public void C(float var1, float var2) {
   }

   public Hr cz(String var1) {
      this.prefix = var1;
      return this;
   }

   public Hr a(DecimalFormat var1) {
      this.ajj = var1;
      return this;
   }

   public Hr p(net.badlion.clientcommon.util.co<String> var1) {
      this.ajl = var1;
      return this;
   }
}
