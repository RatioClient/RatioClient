package net.badlion.a;
import mc.*;

import java.util.Comparator;

enum xo {
   NAME_ASC(LC.cW("A-Z"), new xp()),
   NAME_DESC(LC.cW("Z-A"), new xq());

   private final String name;
   private final Comparator<aAn> skinComparator;

   private xo(String var3, Comparator<aAn> var4) {
      this.name = var3;
      this.skinComparator = var4;
   }

   @Override
   public String toString() {
      return LC.translate(this.name);
   }

   public Comparator<aAn> skinComparator() {
      return this.skinComparator;
   }
}
