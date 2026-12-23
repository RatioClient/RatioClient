package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public abstract class ahV {
   protected boolean bga = false;
   protected boolean bgb = false;
   protected afR jC;
   private ahX bgc;
   private ahU bgd;
   private UI bge;
   protected Set<UUID> bgf = new HashSet<>();

   public abstract void dQ();

   public abstract void dR();

   public abstract void dS();

   public abstract void b(afZ var1);

   public abstract void p(float var1);

   public ahX aBL() {
      return this.bgc;
   }

   public void a(ahX var1) {
      this.bgc = var1;
      if (var1 == null) {
         this.a(null);
         db.getInstance().fI().o(sA.class);
         dh var2 = db.getInstance().getWrapper();
         var2.getActiveModProfile().getReplay().azr();
      } else {
         this.aBM();
      }
   }

   public void aBM() {
      if (this.bgc != null) {
         this.a(new ahW(this.bgc));
      } else {
         this.a(null);
      }
   }

   public void q(UI var1) {
      if (var1 instanceof UP) {
         if (this.bgc != null || this.jC.ayv()) {
            this.a(new ahY(this.bgc));
            this.bge = var1;
            if (!var1.equals(db.minecraft.Vj())) {
               db.minecraft.d(var1);
               db.minecraft.Vg();
            }
         }
      }
   }

   public void eX(int var1) {
      this.q(this.bgc.F(var1));
   }

   public void aBN() {
      if (this.bgc != null) {
         UP var1 = db.minecraft.UP();
         db.minecraft.d(var1);
         this.aBM();
         this.bge = null;
      }
   }

   public ahU aBO() {
      return this.bgd;
   }

   public void a(ahU var1) {
      if (var1 == null && this.bgd != null || this.bgd != null && !var1.equals(this.bgd)) {
         this.bgd.disable();
      }

      this.bgd = var1;
   }

   public boolean aBP() {
      return this.bga;
   }

   public void a(UUID var1, boolean var2) {
      if (var2) {
         this.bgf.add(var1);
      } else {
         this.bgf.remove(var1);
      }
   }

   public boolean w(UUID var1) {
      return this.bgf.contains(var1);
   }

   public Set<UUID> aBQ() {
      return this.bgf;
   }

   public UI aBR() {
      return this.bge;
   }

   public static boolean aBS() {
      return db.getInstance().fC().ayv();
   }

   public void fa(boolean var1) {
      this.bgb = var1;
   }
}
