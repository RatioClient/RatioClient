package net.badlion.a;
import mc.*;

import java.util.LinkedHashSet;
import java.util.Set;

public class Mu {
   public static final Mu awC = new Mu();
   private final Set<Mt> awD = new LinkedHashSet<>();
   private final Py awA = new Py();

   private Mu() {
   }

   void a(Mt var1) {
      this.awD.add(var1);
   }

   void b(Mt var1) {
      this.awD.remove(var1);
   }

   Py NZ() {
      return this.awA;
   }

   public void resize(int var1, int var2) {
      for (Mt var4 : this.awD) {
         var4.resize(var1, var2);
      }
   }

   public void cleanUp() {
      for (Mt var2 : this.awD) {
         var2.cleanUp();
      }

      this.awD.clear();
   }

   public boolean isEnabled() {
      Yl var1 = db.getInstance().getActiveModProfile();
      boolean var2 = var1 != null && var1.getBetterframesConfig().getGuiPreRender().booleanValue();
      return var2 && Nf.isSupported();
   }
}
