package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.Pair;

public abstract class Vp<Screen> {
   public mk aLm;
   public AtomicBoolean aLn = new AtomicBoolean(true);

   public abstract void a(Screen var1, String var2, ml var3);

   public abstract void a(Screen var1, String var2, float var3, ml var4);

   public abstract void a(Screen var1, String var2, float var3, Pair<String, At.a> var4, ml var5);

   public mk abI() {
      return this.aLm;
   }

   protected abstract mk a(String var1, AtomicBoolean var2, float var3, Pair<String, At.a> var4, ml var5);

   public abstract boolean v(Screen var1);

   public boolean isFinished() {
      return this.aLn.get();
   }

   public void abJ() {
      this.aLn.set(true);
      this.aLm = null;
      if (db.getInstance().fI().p(mk.class)) {
         db.getInstance().fI().o(mk.class);
      }
   }

   public boolean a(float var1, Pair<String, At.a> var2) {
      return !Launch.showQuicklaunchLoadingScreen
         && (this.aLm.rx() && var1 == -1.0F || !this.aLm.rx() && var1 > -1.0F || this.aLm.ry() && var2 == null || !this.aLm.ry() && var2 != null);
   }
}
