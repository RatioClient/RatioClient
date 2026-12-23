package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public abstract class gj {
   public static final String rQ = LC.cW("Badlion Keybinds");
   public final Map<String, List<gn>> rR = new HashMap<>();
   private boolean rS = false;

   public void clear() {
      this.rR.clear();
   }

   public void a(gn var1) {
      String var2 = this.a(var1.mr());
      aBS var3 = var1.mr().mm();
      if (var3 != null) {
         Xv.a var4 = null;
         if (var3.is1_14AndUp() && !db.getInstance().fr().is1_14AndUp()) {
            var4 = (Xv.a)Xv.aOg.inverse().get(var1.mr().mh());
         } else if (!var3.is1_14AndUp() && db.getInstance().fr().is1_14AndUp()) {
            var4 = (Xv.a)Xv.aOg.get(var1.mr().mh());
         }

         if (var4 != null) {
            var2 = this.a(var1.mr(), var4);
         }
      }

      synchronized (this) {
         Object var5 = this.rR.get(var2);
         if (var5 == null) {
            var5 = new ArrayList();
            this.rR.put(var2, (List<gn>)var5);
         }

         var5.add(var1);
      }
   }

   public void a(gn[] var1) {
      for (gn var5 : var1) {
         this.a(var5);
      }
   }

   public void f(Collection<gn> var1) {
      for (gn var3 : var1) {
         this.a(var3);
      }
   }

   public void b(gn var1) {
      Iterator var2 = this.rR.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         ((List)var3.getValue()).remove(var1);
         if (((List)var3.getValue()).size() == 0) {
            var2.remove();
         }
      }

      this.mb();
   }

   public void e(List<gn> var1) {
      for (gn var3 : var1) {
         this.b(var3);
      }
   }

   @Deprecated
   public gk[] lZ() {
      return new gk[0];
   }

   public Collection<String> ma() {
      HashSet var1 = new HashSet();

      for (List var3 : this.rR.values()) {
         for (gn var5 : var3) {
            var1.add(var5.mq());
         }
      }

      ArrayList var6 = new ArrayList(var1);
      Collections.sort(var6);
      return var6;
   }

   @Deprecated
   public boolean c(int var1, Object var2) {
      return this.b(new gm(db.jG.dL(var1), false, false, false), "") != null;
   }

   public String a(gm var1, String var2) {
      gn var3 = this.b(var1, var2);
      String var4;
      if (var3 != null) {
         var4 = var3.getName();
      } else {
         if (var1.mi().booleanValue() || var1.mj().booleanValue() || var1.mk().booleanValue()) {
            return null;
         }

         if (var1.mh() == Xv.a.KEY_UNKNOWN || var1.mo()) {
            return null;
         }

         var4 = db.jI.a(db.jG.j(var1.mh()), null);
      }

      return var4;
   }

   public gn b(gm var1, String var2) {
      if (var1.mh() == Xv.a.KEY_UNKNOWN) {
         return null;
      } else {
         synchronized (this) {
            for (List var5 : this.rR.values()) {
               for (gn var7 : var5) {
                  gm var8 = var7.mr();
                  if (var8 != null
                     && (!var1.mo() && !var8.mo() || var2.equals(var7.mq()))
                     && var8 != var1
                     && !var8.equals(var1)
                     && var8.mh().equals(var1.mh())
                     && var8.mi().getValue().equals(var1.mi().getValue())
                     && var8.mj().getValue().equals(var1.mj().getValue())
                     && var8.mk().getValue().equals(var1.mk().getValue())) {
                     return var7;
                  }
               }
            }

            return null;
         }
      }
   }

   public boolean b(int var1, WD var2) {
      if (var1 == 0) {
         return false;
      } else {
         return this.b(new gm(db.jG.dL(var1), false, false, false), "") != null ? true : this.c(var1, var2);
      }
   }

   public boolean c(gm var1, String var2) {
      if (var1.mh() == Xv.a.KEY_UNKNOWN) {
         return false;
      } else if (!var1.mi().booleanValue() && !var1.mj().booleanValue() && !var1.mk().booleanValue()) {
         boolean var3 = this.b(var1, var2) != null;
         if (!var3 && !var1.mo()) {
            var3 = this.c(db.jG.j(var1.mh()), null);
         }

         return var3;
      } else {
         return false;
      }
   }

   public boolean e(int var1, boolean var2) {
      boolean var3 = this.f(var1, var2);
      boolean var4 = this.c(var1, null);
      if (var3 && !var4) {
         this.rS = true;
      }

      return var3 && !var4;
   }

   private boolean f(int var1, boolean var2) {
      boolean var3 = net.badlion.clientcommon.util.aP.bBE();
      boolean var4 = net.badlion.clientcommon.util.aP.bBH();
      boolean var5 = net.badlion.clientcommon.util.aP.bBF();
      Xv.a var6 = db.jG.dL(var1);
      if (var6 == Xv.a.KEY_UNKNOWN) {
         return false;
      } else if (net.badlion.clientcommon.util.aP.bBI() && var6 != Xv.a.KEY_F3) {
         return false;
      } else {
         if (db.jG.l(var6)) {
            var3 = false;
         } else if (db.jG.m(var6)) {
            var4 = false;
         } else if (db.jG.n(var6)) {
            var5 = false;
         }

         String var7 = this.a(var3, var4, var5, var6);
         List var8 = this.rR.get(var7);
         if ((var3 || var5) && var8 == null) {
            var7 = this.a(false, var4, false, var6);
            var8 = this.rR.get(var7);
         }

         if (var8 == null) {
            return false;
         } else {
            for (gn var10 : var8) {
               if (var10 != null && var10.mr() != null && (!yQ.Ai() || var10.mu())) {
                  Function var11 = var10.ms();
                  if (var11 != null) {
                     Boolean var12 = (Boolean)var11.apply(var2);
                     if (var12 != null && var12) {
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      }
   }

   public String a(boolean var1, boolean var2, boolean var3, Xv.a var4) {
      String var5 = "";
      if (var1) {
         var5 = "BLC_CTRL_";
      } else if (var2) {
         var5 = "BLC_ALT_";
      } else if (var3) {
         var5 = "BLC_SHIFT_";
      }

      return var5 + var4.name();
   }

   public String a(gm var1, Xv.a var2) {
      if (var1.mi().getValue()) {
         return this.a(true, false, false, var2);
      } else if (var1.mj().getValue()) {
         return this.a(false, true, false, var2);
      } else {
         return var1.mk().getValue() ? this.a(false, false, true, var2) : this.a(false, false, false, var2);
      }
   }

   public String a(gm var1) {
      return this.a(var1, var1.mh());
   }

   public void mb() {
      ArrayList var1 = new ArrayList();
      synchronized (this) {
         for (List var4 : this.rR.values()) {
            var1.addAll(var4);
         }

         this.rR.clear();
      }

      for (gn var7 : var1) {
         this.a(var7);
      }
   }

   public void mc() {
   }

   public void md() {
      ImmutableList var1 = ImmutableList.copyOf(this.rR.values());
      UnmodifiableIterator var2 = var1.iterator();

      while (var2.hasNext()) {
         List var3 = (List)var2.next();

         for (gn var5 : var3) {
            var5.mr().reset();
         }
      }

      this.mb();
      db.getInstance().getModProfileManager().aoe();
   }

   public boolean c(int var1, WD var2) {
      return this.a(var1, var2) != null;
   }

   public abstract String a(int var1, WD var2);

   public abstract gk a(String var1, Xv.a var2);

   public abstract gk a(String var1, Xv.a var2, String var3);

   public abstract void cK();

   public boolean z(int var1) {
      return var1 == db.jG.j(Xv.a.KEY_ESCAPE);
   }

   public Collection<gn> me() {
      ArrayList var1 = new ArrayList();

      for (List var3 : this.rR.values()) {
         var1.addAll(var3);
      }

      return var1;
   }

   public boolean mf() {
      return this.rS;
   }

   public void mg() {
      this.rS = false;
   }
}
