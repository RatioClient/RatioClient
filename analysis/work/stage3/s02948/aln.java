package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class aln<T extends net.badlion.a.aln<?>> extends Ab<T> implements zV.b {
   private static final aCN bro = new aCN(-65536);
   private final Av acq;
   private final FH buM;
   private final MutableBoolean buN;
   private final List<Pair<String, zu<?>>> buO;
   private final StringBuilder agL = new StringBuilder();
   private final Runnable buP;
   private boolean buQ = true;
   private boolean buR = false;

   public aln(float var1, FH var2, MutableBoolean var3, Runnable var4, List<Pair<String, zu<?>>> var5) {
      this.buN = var3;
      this.buM = var2;
      this.buP = var4;
      this.y(var2);
      this.agL.append(zV.Xn).append(var2.ED());
      ArrayList var6 = new ArrayList();
      if (this.buN != null) {
         this.y(this.acq = new Av(-180.0F, this.isOpen(), () -> {
            this.bX(!this.isOpen());
            this.buP.run();
         }).bT("dropdown-icon"));
      } else {
         this.acq = null;
      }

      if (!var5.isEmpty()) {
         var6.add(Pair.of("", new CX().bT("bettermap-settings-nested-dropdown-divider")));
         var6.addAll(var5);

         for (Pair var8 : var5) {
            if (var8.getRight() instanceof FH) {
               this.agL.append(zV.Xn).append(((FH)var8.getRight()).ED());
            }

            if (var8.getRight() instanceof zV.b) {
               this.agL.append(zV.Xn).append(((zV.b)var8.getRight()).BS());
            }
         }
      } else if (this.acq != null) {
         this.acq.bT("red-color");
      }

      this.bT("bettermap-settings-nested-dropdown");
      this.h(var1, 0.0F, var1, Float.MAX_VALUE);
      this.buO = var6;
      if (this.buN == null || this.isOpen()) {
         for (Pair var10 : this.buO) {
            this.y((zu<?>)var10.getRight());
         }
      }

      this.a(new Kc[]{Kc.MOUSE_CLICK});
   }

   protected boolean isOpen() {
      return this.buN.getValue();
   }

   private void bX(boolean var1) {
      if (this.buN == null) {
         if (this.acq != null) {
            this.acq.ar(-180.0F);
         }
      } else {
         this.buN.setValue(var1);
         this.acq.ar(this.isOpen() ? -180.0F : 0.0F);
      }
   }

   @Override
   public void aK(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         var1 = var1.toLowerCase(Locale.ROOT);
         ArrayList var2 = new ArrayList();
         boolean var3 = this.buM.ED().toLowerCase(Locale.ROOT).contains(var1);

         for (Pair var5 : this.buO) {
            String var6 = (String)var5.getLeft();
            if (var5.getRight() instanceof zV.b) {
               var6 = ((zV.b)var5.getRight()).BS();
            }

            if (var3 || var6.toLowerCase(Locale.ROOT).contains(var1) || ((String)var5.getLeft()).equals("")) {
               var2.add(var5.getRight());
            }
         }

         for (zu var11 : var2) {
            if (var11 instanceof zV.b) {
               zV.b var14 = (zV.b)var11;
               if (var3) {
                  var14.reset();
               } else {
                  var14.aK(var1);
               }
            }
         }

         for (Pair var12 : this.buO) {
            this.x((zu<?>)var12.getRight());
            ((zu)var12.getRight()).rE();
         }

         for (zu var13 : var2) {
            this.y(var13);
         }

         this.aKH();
      } else {
         this.reset();
      }
   }

   @Override
   public String BS() {
      return this.agL.toString();
   }

   @Override
   public void reset() {
      for (Pair var2 : this.buO) {
         if (var2.getRight() instanceof zV.b) {
            ((zV.b)var2.getRight()).reset();
         }
      }

      for (Pair var5 : this.buO) {
         if (((zu)var5.getRight()).Bd() != null) {
            ((zu)var5.getRight()).Bd().x((zu<?>)var5.getRight());
            ((zu)var5.getRight()).rE();
         }
      }

      if (this.buN == null || this.isOpen()) {
         for (Pair var6 : this.buO) {
            if (((zu)var6.getRight()).Bd() != null) {
               ((zu)var6.getRight()).Bd().x((zu<?>)var6.getRight());
               ((zu)var6.getRight()).rE();
            }

            this.y((zu<?>)var6.getRight());
         }
      }

      this.buQ = true;
      if (this.acq != null) {
         this.acq.a(gM.DEFAULT_COLOR);
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.buN != null && var3 == 0 && this.H(var1, var2)) {
         if (this.isOpen() && this.buO.size() > 0) {
            zu var4 = (zu)this.buO.get(0).getRight();
            if (var4.y < var2) {
               return false;
            }
         }

         if (!this.buQ) {
            return true;
         } else {
            this.bX(!this.isOpen());
            this.buP.run();
            return true;
         }
      } else {
         return false;
      }
   }

   public void aKH() {
      this.buQ = false;
      if (this.acq != null) {
         this.acq.a(bro);
      }
   }

   public void aKI() {
      this.buR = true;
      if (this.acq != null) {
         this.acq.a(bro);
      }

      if (this.isOpen()) {
         for (Pair var2 : this.buO) {
            this.x((zu<?>)var2.getRight());
            ((zu)var2.getRight()).rE();
         }
      }
   }

   public void aKJ() {
      this.buR = false;
      if (this.acq != null && this.buQ) {
         this.acq.a(aCN.afV);
      }

      if (this.isOpen()) {
         for (Pair var2 : this.buO) {
            this.y((zu<?>)var2.getRight());
         }
      }
   }
}
