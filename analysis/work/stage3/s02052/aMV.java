package net.badlion.a;
import mc.*;

import java.util.Iterator;
import java.util.List;

public class aMV {
   private final List<String> dH;

   public aMV(List<String> var1) {
      this.dH = var1;
   }

   public void j(int var1, String var2) {
      while (var1 > this.dH.size()) {
         this.dH.add(null);
      }

      this.dH.add(var1, var2);
   }

   public void a(int var1, List<String> var2) {
      for (String var4 : var2) {
         this.j(var1++, var4);
      }
   }

   public void k(int var1, String var2) {
      this.dH.set(var1, var2);
   }

   public void remove(int var1) {
      this.k(var1, null);
   }

   public String get(int var1) {
      return this.dH.get(var1);
   }

   public int size() {
      return this.dH.size();
   }

   public List<String> aSy() {
      return this.dH;
   }

   public void bGS() {
      Iterator var1 = this.dH.iterator();

      while (var1.hasNext()) {
         String var2 = (String)var1.next();
         if (var2 == null || var2.trim().isEmpty()) {
            var1.remove();
         }
      }
   }
}
