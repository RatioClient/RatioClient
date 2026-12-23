package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class aht implements ahy {
   private List<ahG> abQ = new LinkedList<>();
   private boolean auz;
   private final Set<ahL> bfA = new HashSet<>();

   @Override
   public Collection<ahL> aBn() {
      return Collections.unmodifiableCollection(this.bfA);
   }

   @Override
   public void f(ahL var1) {
      if (this.bfA.add(var1)) {
         this.auz = true;
      }
   }

   @Override
   public void g(ahL var1) {
      if (this.bfA.remove(var1)) {
         this.auz = true;
      }
   }

   @Override
   public void c(ahG var1) {
      this.abQ.add(var1);
      this.auz = true;
   }

   @Override
   public void d(ahG var1) {
      this.abQ.remove(var1);
      this.auz = true;
   }

   @Override
   public List<ahG> Df() {
      return Collections.unmodifiableList(this.abQ);
   }

   @Override
   public Map<ahN, ahx> n(Map<ahN, ahx> var1) {
      if (this.abQ.isEmpty()) {
         throw new IllegalStateException("No segments have been added yet.");
      } else {
         Collections.sort(this.abQ, new ahu(this));
         Iterator var2 = this.abQ.iterator();
         ahG var3 = (ahG)var2.next();

         while (var2.hasNext()) {
            if (var3.aBc() != (var3 = (ahG)var2.next()).aBb()) {
               throw new IllegalStateException("Segments are not continuous.");
            }
         }

         return this.o(var1);
      }
   }

   protected abstract Map<ahN, ahx> o(Map<ahN, ahx> var1);

   @Override
   public boolean isDirty() {
      return this.auz;
   }

   protected boolean c(ahy var1) {
      if (var1.aBn().size() != this.aBn().size()) {
         return false;
      } else {
         for (ahL var3 : this.aBn()) {
            if (!var1.aBn().contains(var3)) {
               return false;
            }
         }

         return true;
      }
   }

   protected boolean b(ahD var1, ahD var2) {
      if (var1 != null && var2 != null) {
         int var3 = var1.d(agD.bdZ).orElse(0);
         int var4 = var2.d(agD.bdZ).orElse(0);
         return var3 != var4;
      } else {
         return false;
      }
   }
}
