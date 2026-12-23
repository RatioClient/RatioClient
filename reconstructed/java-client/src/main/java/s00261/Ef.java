package net.badlion.a;
import mc.*;


public class Ef<T extends Ef<?>> extends zu<T> {
   private final EN<?> adu = new EN(LC.b("Search..."), null, null, new Eg(this));
   private final Ec<?> adv = new Ec(false);

   public Ef() {
      this.adv.bT("escape-menu-search-field-container");
      this.y(this.adv);
      this.adu.Eg().q(new Eh(this));
      this.adu.bT("escape-menu-search-field-input");
      this.adu.Ek();
      this.adu.c(new yX(zc.LEFT, 50L));
      this.y(this.adu);
   }

   static Ec a(Ef var0) {
      return var0.adv;
   }

   static EN b(Ef var0) {
      return var0.adu;
   }

   public Ec<?> DI() {
      return this.adv;
   }
}
