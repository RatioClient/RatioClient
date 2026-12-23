package net.badlion.a;
import mc.*;
import mc.awz;
import mc.axr;
import mc.axs;
import mc.axu;
import mc.ns;


import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.Pair;

public class aOX extends Vp<axu> {
   public void a(axu var1, String var2, ml var3) {
      this.a(var1, var2, -1.0F, var3);
   }

   public void a(axu var1, String var2, float var3, ml var4) {
      this.a(var1, var2, var3, null, var4);
   }

   public void a(axu var1, String var2, float var3, Pair<String, At.a> var4, ml var5) {
      if (var1 == null || var1 instanceof awz || var1 instanceof axs || var1 instanceof axr || var1 instanceof ct) {
         if (this.aLm == null) {
            this.aLn.set(false);
            this.aLm = this.a(var2, this.aLn, var3, var4, var5);
            db.getInstance().fI().a(this.aLm, true);
         } else {
            if (this.a(var3, var4)) {
               this.aLm.setCancelled(true);
               this.aLm = this.a(var2, this.aLn, var3, var4, var5);
               db.getInstance().fI().b(this.aLm, true);
            }

            if (Launch.showQuicklaunchLoadingScreen && var3 <= -1.0F) {
               var3 = 100.0F;
            }

            if (this.aLm.rx() && var3 > -1.0F) {
               this.aLm.ad(ns.a(var3, 0.0F, 100.0F) / 100.0F);
            }
         }

         if (this.aLm != null) {
            this.aLm.aP(var2);
         }
      }
   }

   @Override
   public mk a(String var1, AtomicBoolean var2, float var3, Pair<String, At.a> var4, ml var5) {
      return new cR().a(var1, var2, var3 > -1.0F, var4, false, var5);
   }

   public boolean b(axu var1) {
      return var1 == null ? true : !(var1 instanceof awz) && !(var1 instanceof axs) && !(var1 instanceof axr) && !(var1 instanceof ct);
   }

   @Override
   public boolean v(axu var1) {
      return this.b(var1);
   }

   public At.a a(awz var1) {
      return new aOY(this, var1);
   }
}
