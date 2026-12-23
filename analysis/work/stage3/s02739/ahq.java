package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public class ahq implements ahE {
   private final ahH ML;
   private Map<Long, ahD> bft = new TreeMap<>();
   private List<ahG> abQ = new LinkedList<>();
   private boolean active = true;

   public ahq(ahH var1) {
      this.ML = var1;
   }

   @Override
   public ahH aAW() {
      return this.ML;
   }

   @Override
   public Collection<ahD> aAX() {
      return Collections.unmodifiableCollection(this.bft.values());
   }

   @Override
   public Collection<ahG> aAY() {
      return Collections.unmodifiableCollection(this.abQ);
   }

   @Override
   public void update() {
      this.update(false);
   }

   @Override
   public void aAZ() {
      this.update(true);
   }

   private void update(boolean var1) {
      this.aBa();
      ahy var2 = null;
      Object var3 = new HashMap();

      for (ahG var5 : this.abQ) {
         if (var5.aBd() != var2) {
            var2 = var5.aBd();
            if (var1 || var2.isDirty()) {
               var3 = var2.n((Map<ahN, ahx>)var3);
            }
         }
      }
   }

   @Override
   public <T> aim<T> a(ahL<T> var1, long var2) {
      ahG var4 = this.C(var2);
      if (var4 != null) {
         ahy var5 = var4.aBd();
         if (var5 != null && var5.aBn().contains(var1)) {
            return var5.a(var1, var2);
         }
      }

      return aim.aCm();
   }

   @Override
   public ahD A(long var1) {
      ahp var3 = new ahp(var1);
      this.b(var3);
      return var3;
   }

   @Override
   public ahD B(long var1) {
      return this.bft.get(var1);
   }

   @Override
   public void b(ahD var1) {
      if (this.bft.containsKey(var1.getTime())) {
         throw new IllegalStateException("A keyframe at " + var1.getTime() + " already exists.");
      } else {
         this.bft.put(var1.getTime(), var1);
         if (this.abQ.isEmpty()) {
            if (this.bft.size() >= 2) {
               Iterator var4 = this.bft.values().iterator();
               this.abQ.add(new ahr((ahD)var4.next(), (ahD)var4.next()));
            }
         } else {
            ListIterator var2 = this.abQ.listIterator();
            ahG var3 = (ahG)var2.next();
            if (var1.getTime() < var3.aBb().getTime()) {
               var2.previous();
               var2.add(new ahr(var1, var3.aBb(), var3.aBd()));
            } else {
               while (var3.aBb().getTime() > var1.getTime() || var3.aBc().getTime() < var1.getTime()) {
                  if (!var2.hasNext()) {
                     var2.add(new ahr(var3.aBc(), var1, var3.aBd()));
                     return;
                  }

                  var3 = (ahG)var2.next();
               }

               var2.remove();
               var2.add(new ahr(var3.aBb(), var1, var3.aBd()));
               var2.add(new ahr(var1, var3.aBc(), var3.aBd()));
               var3.b(null);
            }
         }
      }
   }

   @Override
   public void a(ahD var1, boolean var2) {
      if (this.bft.get(var1.getTime()) != var1) {
         throw new IllegalArgumentException("The keyframe " + var1 + " is not part of this timeline.");
      } else {
         this.bft.remove(var1.getTime());
         if (this.abQ.size() >= 2) {
            ListIterator var6 = this.abQ.listIterator();

            while (var6.hasNext()) {
               ahG var7 = (ahG)var6.next();
               if (var7.aBc() == var1) {
                  var6.remove();
                  if (var6.hasNext()) {
                     ahG var5 = (ahG)var6.next();
                     var6.remove();
                     var6.add(new ahr(var7.aBb(), var5.aBc(), (var2 ? var7 : var5).aBd()));
                     var5.b(null);
                  }

                  var7.b(null);
                  return;
               }

               if (var7.aBb() == var1) {
                  var7.b(null);
                  var6.remove();
                  return;
               }
            }

            throw new AssertionError("No segment for keyframe found!");
         } else {
            for (ahG var4 : this.abQ) {
               var4.b(null);
            }

            this.abQ.clear();
         }
      }
   }

   @Override
   public void setActive(boolean var1) {
      this.active = var1;
   }

   @Override
   public boolean isActive() {
      return this.active;
   }

   private ahG C(long var1) {
      for (ahG var4 : this.abQ) {
         if (var4.aBb().getTime() <= var1 && var4.aBc().getTime() >= var1) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public void aBa() {
      ArrayList var1 = new ArrayList();
      Iterator var2 = this.bft.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         long var4 = ((ahD)var3.getValue()).getTime();
         if (sA.e(var4)) {
            var1.add(var3.getValue());
            var2.remove();
         }
      }

      if (var1.size() > 0) {
         Iterator var6 = this.abQ.iterator();

         while (var6.hasNext()) {
            ahG var7 = (ahG)var6.next();
            if (var1.contains(var7.aBb()) || var1.contains(var7.aBc())) {
               var6.remove();
            }
         }
      }
   }
}
