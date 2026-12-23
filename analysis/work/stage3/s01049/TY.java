package net.badlion.a;
import mc.*;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class TY {
   private final List<TV<?>> aKG = new ArrayList<>();
   private final List<TQ> elements;
   public final Rectangle bounds;

   public TY(List<TQ> var1) {
      this.elements = var1;
      int var2 = Integer.MAX_VALUE;
      int var3 = Integer.MIN_VALUE;
      int var4 = Integer.MAX_VALUE;
      int var5 = Integer.MIN_VALUE;

      for (TQ var7 : var1) {
         var2 = Math.min(var7.aKv, var2);
         var3 = Math.max(var7.aKv + var7.width, var3);
         var4 = Math.min(var7.aKw, var4);
         var5 = Math.max(var7.aKw + var7.height, var5);
      }

      this.bounds = new Rectangle(var2, var4, var3 - var2, var5 - var4);
   }

   public TY Uy() {
      this.aKG.add(new TV<>(TV.c.REMOVE, TV.aKA));
      return this;
   }

   public TY b(PY... var1) {
      if (this.getElements().size() != var1.length) {
         throw new IllegalArgumentException("Can't replace a subset of " + this.getElements().size() + " elements with " + var1.length + " elements!");
      } else {
         this.aKG.add(new TV<>(TV.c.REPLACE, new TV.a(var1)));
         return this;
      }
   }

   public TY c(PY... var1) {
      this.aKG.add(new TV<>(TV.c.INSERT_BEFORE, new TV.a(var1)));
      return this;
   }

   public TY d(PY... var1) {
      this.aKG.add(new TV<>(TV.c.INSERT_AFTER, new TV.a(var1)));
      return this;
   }

   public List<TV<?>> Uz() {
      return this.aKG;
   }

   public List<TQ> getElements() {
      return this.elements;
   }
}
