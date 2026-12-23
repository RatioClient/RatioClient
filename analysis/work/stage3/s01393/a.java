package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class a {
   private final Set<f> boxes = new HashSet<>();
   private int ca;
   private int cb;

   public boolean a(f var1) {
      boolean var2 = this.boxes.add(var1);
      if (var2) {
         var1.handleResize(this.ca, this.cb);
      }

      return var2;
   }

   public void d(Collection<f> var1) {
      for (f var3 : var1) {
         this.a(var3);
      }
   }

   public boolean b(f var1) {
      return this.boxes.remove(var1);
   }

   public void aF() {
      this.boxes.clear();
   }

   public List<f> cr() {
      return new ArrayList<>(this.boxes);
   }

   public void j(int var1, int var2) {
      int var3 = (int)Math.ceil(var1 / 3.0F);
      int var4 = (int)Math.ceil(var2 / 3.0F);

      for (l var8 : l.values()) {
         var8.handleResize(var3, var4);
      }

      for (f var10 : this.boxes) {
         var10.handleResize(var3, var4);
      }

      this.ca = var3;
      this.cb = var4;
   }

   public static k<?> cs() {
      return new k<net.badlion.a.b>().a("box", net.badlion.a.b.class).a("grouped", h.class).a("computed", d.class);
   }
}
