package net.badlion.a;
import mc.*;

public class En extends Ei<En> {
   public En(wF var1, String var2) {
      super(db.eX() ? var1.getLiteTexture() : var1.getTexture(), var2 == null ? var1.getName() : var2);
      Class var3 = wx.rb();
      this.f(new Eo(this, var3, var1));
      this.adx = new Ah<Ah<Ah<?>>>(var1.getName()).bT("gsm-result-more-info").N(true);
   }
}
