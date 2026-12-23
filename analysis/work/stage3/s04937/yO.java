package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public class yO {
   private final Map<Kc, yO.a> Uq = new EnumMap<>(Kc.class);
   private final Object Ur = new Object();
   private Kd Us;
   private int Ut;
   private int Uu;
   private int Uv;
   private boolean eP;
   private Kd Uw;
   private long Ux;

   public void c(yM var1) {
      synchronized (this.Ur) {
         yO.a var3 = this.b(Kc.RENDER);
         if (var3 != null) {
            boolean var4 = false;

            for (Kd var6 : var3) {
               if (var6.a(Kc.RENDER)) {
                  if (var6.nP() instanceof IJ) {
                     if (var4) {
                        var6.nP().bj(true);
                        continue;
                     }

                     var4 = true;
                  }

                  var6.c(var1.TW);
                  int var7 = net.badlion.clientcommon.util.aF.cFW.cBs;
                  var6.a(var1.TW);
                  if (var7 != net.badlion.clientcommon.util.aF.cFW.cBs) {
                     throw new RuntimeException("A Developer messed up gg. Stack broke on " + var1.getClass().getSimpleName());
                  }

                  var6.nO();
               }
            }
         }
      }
   }

   private yO.a b(Kc var1) {
      yO.a var2 = this.Uq.get(var1);
      if (var2 != null) {
         var2.update();
      }

      return var2;
   }

   public boolean aZ(boolean var1) {
      if (this.Us != null) {
         int var2 = yQ.aD(db.minecraft.kY());
         int var3 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
         if (!db.minecraft.cG(this.Ut)) {
            if (!var1) {
               var1 = this.a(var2, var3, this.Ut, Kd.a.RELEASE);
               var1 |= this.m(var2, var3, this.Ut);
            }

            this.Us = null;
            this.eP = false;
         } else if (!this.eP && (Math.abs(this.Uu - var2) > 5 || Math.abs(this.Uv - var3) > 5)) {
            this.a(var2, var3, this.Ut, Kd.a.DRAG);
            this.eP = true;
            var1 = true;
         }
      }

      return var1;
   }

   public void J(boolean var1) {
      synchronized (this.Ur) {
         yO.a var3 = this.b(Kc.VISIBILITY);
         if (var3 != null) {
            for (Kd var5 : var3) {
               if (var5.a(Kc.VISIBILITY)) {
                  var5.J(var1);
               }
            }
         }
      }
   }

   public void tick() {
      synchronized (this.Ur) {
         yO.a var2 = this.b(Kc.TICK);
         if (var2 != null) {
            for (Kd var4 : var2) {
               if (var4.a(Kc.TICK)) {
                  var4.tick();
               }
            }
         }
      }
   }

   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      Kd var5 = null;
      synchronized (this.Ur) {
         yO.a var7 = this.b(Kc.MOUSE_ACTION);
         if (var7 != null) {
            ListIterator var8 = var7.listIterator(var7.size());

            while (var8.hasPrevious()) {
               Kd var9 = (Kd)var8.previous();
               if (var9.a(Kc.MOUSE_ACTION) && var9.a(var1, var2, var3, var4)) {
                  var5 = var9;
                  break;
               }
            }
         }

         yO.a var17 = this.b(Kc.MOUSE_CLICK);
         if (var5 == null && var17 != null) {
            for (Kd var10 : var17) {
               if (var10.a(Kc.MOUSE_CLICK) && var10.H(var1, var2)) {
                  var5 = var10;
                  break;
               }
            }
         }
      }

      if (var4 == Kd.a.PRESS) {
         synchronized (this.Ur) {
            yO.a var16 = this.b(Kc.LOSE_FOCUS);
            if (var16 != null) {
               for (Kd var20 : var16) {
                  if (var20.a(Kc.LOSE_FOCUS) && (this.Us == null || !this.Us.equals(var20))) {
                     var20.o(var1, var2, var3);
                  }
               }
            }
         }

         this.Ut = var3;
         this.Us = var5;
         this.Uu = var1;
         this.Uv = var2;
      }

      return var5 != null;
   }

   public boolean m(int var1, int var2, int var3) {
      long var4 = System.currentTimeMillis();
      if (this.Uw != null) {
         synchronized (this.Ur) {
            yO.a var7 = this.b(Kc.MOUSE_DOUBLE_CLICK);
            if (var7 != null && var7.c(this.Uw) && this.Ut == var3 && this.Ux > var4 - 250L && this.Uw.n(var1, var2, var3)) {
               this.Uw = null;
               return true;
            }
         }
      }

      this.Ux = var4;
      this.Uw = null;
      if (!this.eP) {
         synchronized (this.Ur) {
            yO.a var14 = this.b(Kc.MOUSE_CLICK);
            if (var14 != null) {
               ListIterator var8 = var14.listIterator(var14.size());

               while (var8.hasPrevious()) {
                  Kd var9 = (Kd)var8.previous();
                  if (var9.a(Kc.MOUSE_CLICK) && var9.m(var1, var2, var3)) {
                     this.Uw = var9;
                     break;
                  }
               }
            }
         }
      }

      return this.Uw != null;
   }

   public boolean e(int var1, int var2, boolean var3) {
      synchronized (this.Ur) {
         yO.a var5 = this.b(Kc.MOUSE_MOVE);
         if (var5 != null) {
            ListIterator var6 = var5.listIterator(var5.size());

            while (var6.hasPrevious()) {
               Kd var7 = (Kd)var6.previous();
               if (var7.a(Kc.MOUSE_MOVE)) {
                  var7.G(var1, var2);
               }
            }
         }

         var5 = this.b(Kc.MOUSE_HOVER);
         if (db.getInstance().fI().zU()) {
            var3 = true;
         }

         if (var5 != null) {
            ListIterator var11 = var5.listIterator(var5.size());

            while (var11.hasPrevious()) {
               Kd var12 = (Kd)var11.previous();
               if (var12.a(Kc.MOUSE_HOVER) && var12.d(var1, var2, var3)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public boolean aj(int var1) {
      synchronized (this.Ur) {
         yO.a var3 = this.b(Kc.MOUSE_SCROLL);
         if (var3 != null) {
            ListIterator var4 = var3.listIterator(var3.size());

            while (var4.hasPrevious()) {
               Kd var5 = (Kd)var4.previous();
               if (var5.a(Kc.MOUSE_SCROLL) && var5.aj(var1)) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      synchronized (this.Ur) {
         if (var3) {
            yO.a var6 = this.b(Kc.KEY_PRESS);
            if (var6 != null) {
               ListIterator var7 = var6.listIterator(var6.size());

               while (var7.hasPrevious()) {
                  Kd var8 = (Kd)var7.previous();
                  if (var8.a(Kc.KEY_PRESS) && var8.a(var1, var2, var4)) {
                     return true;
                  }
               }
            }
         } else {
            yO.a var11 = this.b(Kc.KEY_RELEASE);
            if (var11 != null) {
               ListIterator var12 = var11.listIterator(var11.size());

               while (var12.hasPrevious()) {
                  Kd var13 = (Kd)var12.previous();
                  if (var13.a(Kc.KEY_RELEASE) && var13.e(var1, var2)) {
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   public gG.a B(int var1, int var2) {
      synchronized (this.Ur) {
         yO.a var4 = this.b(Kc.CURSOR_TYPE);
         if (var4 != null) {
            ListIterator var6 = var4.listIterator(var4.size());

            while (var6.hasPrevious()) {
               Kd var7 = (Kd)var6.previous();
               if (var7.a(Kc.CURSOR_TYPE)) {
                  gG.a var5 = var7.B(var1, var2);
                  if (var5 != null) {
                     return var5;
                  }
               }
            }
         }

         return null;
      }
   }

   public void no() {
      synchronized (this.Ur) {
         yO.a var2 = this.b(Kc.LOSE_FOCUS);
         if (var2 != null) {
            for (Kd var4 : var2) {
               var4.o(-1, -1, -1);
            }
         }
      }
   }

   public void a(Kc var1, Kd var2) {
      synchronized (this.Ur) {
         yO.a var4 = this.Uq.get(var1);
         if (var4 == null) {
            var4 = new yO.a(null);
            this.Uq.put(var1, var4);
         }

         if (var4.a(var2)) {
            ;
         }
      }
   }

   public void b(Kc var1, Kd var2) {
      synchronized (this.Ur) {
         yO.a var4 = this.Uq.get(var1);
         if (var4 == null || !var4.b(var2)) {
            ;
         }
      }
   }

   public zu<?> O(int var1, int var2) {
      synchronized (this.Ur) {
         yO.a var4 = this.b(Kc.RENDER);
         if (var4 != null) {
            ListIterator var5 = var4.listIterator(var4.size());

            while (var5.hasPrevious()) {
               Kd var6 = (Kd)var5.previous();
               if (var6 != null && var6.a(Kc.RENDER) && var6 instanceof zu) {
                  zu var7 = (zu)var6;
                  if (var7.H(var1, var2)) {
                     return var7;
                  }
               }
            }
         }

         return null;
      }
   }

   private static final class a implements Iterable<Kd> {
      private final Set<Kd> Uy = new HashSet<>();
      private final List<Kd> listeners = new ArrayList<>();
      private final Set<Kd> Uz = new LinkedHashSet<>();
      private final Set<Kd> UA = new LinkedHashSet<>();

      private a() {
      }

      boolean a(Kd var1) {
         if (this.Uy.add(var1)) {
            if (!this.Uz.remove(var1)) {
               this.UA.add(var1);
            }

            return true;
         } else {
            return false;
         }
      }

      boolean b(Kd var1) {
         if (this.Uy.remove(var1)) {
            if (!this.UA.remove(var1)) {
               this.Uz.add(var1);
            }

            return true;
         } else {
            return false;
         }
      }

      void update() {
         this.listeners.addAll(this.UA);
         this.listeners.removeAll(this.Uz);
         this.UA.clear();
         this.Uz.clear();
      }

      boolean c(Kd var1) {
         return this.Uy.contains(var1);
      }

      ListIterator<Kd> listIterator(int var1) {
         return this.listeners.listIterator(var1);
      }

      int size() {
         return this.listeners.size();
      }

      @NotNull
      @Override
      public Iterator<Kd> iterator() {
         return this.listeners.iterator();
      }
   }
}
