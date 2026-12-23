package net.badlion.a;
import mc.*;

public class El extends Ei<El> {
   public El(String var1, String var2, Yq var3, boolean var4) {
      super(var3.getIconTextureKey(), var1, var2);
      this.adx = new Ah<Ah<Ah<?>>>(LC.b("{0} mod", var3.getDisplayName())).bT("gsm-result-more-info").N(true);
      this.f(new Em(this, var3, var4));
   }
}
