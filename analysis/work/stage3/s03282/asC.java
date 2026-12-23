package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;

public class asC<T> {
   private final Deque<Collection<T>> bXm = new ArrayDeque<>();
   private Collection<T> bXn = new ArrayList<>();

   public asC(int var1) {
      for (int var2 = 0; var2 < var1 + 1; var2++) {
         this.bXm.add(new ArrayList<>());
      }
   }

   public void add(T var1) {
      this.bXm.getLast().add((T)var1);
   }

   public Collection<T> bbf() {
      this.bXn.clear();
      this.bXm.addLast(this.bXn);
      this.bXn = this.bXm.pollFirst();
      return this.bXn;
   }

   public void clear() {
      this.bXm.forEach(Collection::clear);
      this.bXn.clear();
   }
}
