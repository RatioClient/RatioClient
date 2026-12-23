package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public abstract class JF<T> {
   protected List<T> aml = new ArrayList<>();
   protected List<T> amm = new ArrayList<>();

   public void add(T var1) {
      this.amm.add((T)var1);
   }

   public void render() {
      if (this.aml.size() != this.amm.size() || !this.amm.containsAll(this.aml)) {
         this.JQ();
      }

      this.JP();
      this.aml = this.amm;
      this.amm = new ArrayList<>();
   }

   protected abstract void JP();

   protected abstract void JQ();
}
