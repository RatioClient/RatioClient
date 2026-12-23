package net.badlion.a;
import mc.*;

public class Fl<T extends Fl<?>> extends Ab<T> {
   public Fl() {
      this("");
   }

   public Fl(String var1) {
      this.bT("logo")
         .bT(var1 + "-logo")
         .d(
            new zu[]{
               ((Ae)((Ae)new Ae(gP.uA).bT("logo-icon")).bT(var1 + "-logo-icon")).bx(true).a(Ae.a.HORIZONTAL),
               ((Ah)new Ah("BADLION CLIENT").bT("logo-text")).bT(var1 + "-logo-text")
            }
         );
   }
}
