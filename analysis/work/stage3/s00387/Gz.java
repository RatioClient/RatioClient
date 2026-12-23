package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Gz extends Ab<Gz> {
   private final List<zu<?>> Jj = new ArrayList<>();
   private final zu<?> AG;
   private final zt aii;
   private final GE aij;
   private final boolean aik;

   public Gz(int var1) {
      this(true, var1);
   }

   public Gz(int var1, boolean var2) {
      this(true, var1, var2);
   }

   public Gz(boolean var1, int var2) {
      this(var1, var2, false);
   }

   public Gz(boolean var1, int var2, boolean var3) {
      this.aik = var3;
      this.bT("page-element")
         .d(
            new zu[]{
               this.AG = new zt().bT("page-element-content"),
               this.aii = new zt().bT("page-element-navigation").y(this.aij = new GE(var1, var2).bT("page-element-navigation-element").H(new GA(this)))
            }
         );
      if (this.aik) {
         this.c(Kc.MOUSE_SCROLL);
      }
   }

   private void Fg() {
      Iterator var1 = this.AG.getChildren().iterator();

      while (var1.hasNext()) {
         zu var2 = (zu)var1.next();
         var2.rE();
         var1.remove();
      }

      int var4 = this.aij.Fk();
      if (var4 != 0) {
         zu var3 = this.Jj.get(var4 - 1);
         this.AG.y(var3);
         if (this.Hv != null) {
            var3.k(this.Hv);
            this.AG.Bl();
         }
      }
   }

   public Gz I(zu<?> var1) {
      this.Jj.add(var1);
      this.aij.br(this.Jj.size());
      this.Fg();
      return this;
   }

   public Gz f(zu<?>... var1) {
      return this.q(Arrays.asList(var1));
   }

   public Gz q(Collection<zu<?>> var1) {
      this.Jj.addAll(var1);
      this.aij.br(this.Jj.size());
      this.Fg();
      return this;
   }

   public Gz Fh() {
      for (zu var2 : this.Jj) {
         var2.nQ();
      }

      this.Jj.clear();
      return this;
   }

   @Override
   public boolean aj(int var1) {
      if (this.aik && this.Hv.tj() && this.Hv.tk()) {
         JD var2 = db.getInstance().fI().Ae();
         if (this.H(var2.getX(), var2.getY())) {
            boolean var3 = var1 < 0;
            if (var3) {
               if (this.aij.Fk() + 1 <= this.aij.Fl()) {
                  this.aij.bq(this.aij.Fk() + 1);
               }
            } else if (this.aij.Fk() > 1) {
               this.aij.bq(this.aij.Fk() - 1);
            }
         }
      }

      return super.aj(var1);
   }

   public zu<?> Et() {
      return this.AG;
   }

   public zt Fi() {
      return this.aii;
   }

   public GE Fj() {
      return this.aij;
   }
}
