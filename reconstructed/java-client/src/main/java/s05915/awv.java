package mc;
import mc.a;
import mc.auh.a;
import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.aBZ;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.iE;
import net.badlion.a.nc;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.I;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class awv extends axu {
   private static final Logger f = LogManager.getLogger();
   private String g = "";
   private int h = -1;
   private boolean i;
   private boolean r;
   private int s;
   private List<String> t = Lists.newArrayList();
   public avw a;
   private String u = "";

   public awv() {
   }

   public awv(String var1) {
      this.u = var1;
   }

   @Override
   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.h = this.j.q.d().c().size();
      this.a = new avw(0, this.q, 4, this.m - 12, this.l - 37, 12);
      this.a.f(db.getInstance().getActiveModProfile().getChat().bdI());
      this.a.a(false);
      this.a.b(true);
      this.a.a(this.u);
      this.a.d(false);
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
      this.j.q.d().d();
   }

   @Override
   public void e() {
      this.a.a();
   }

   @Override
   protected void a(char var1, int var2) {
      this.r = false;
      if (var2 == 15) {
         this.a();
      } else {
         this.i = false;
      }

      if (var2 == 1) {
         this.j.a((axu)null);
         yQ.bc(false);
      } else if (var2 == 28 || var2 == 156) {
         String var3 = this.a.b().trim();
         if (var3.length() > 0) {
            this.f(var3);
         }

         this.j.a((axu)null);
         yQ.bc(false);
      } else if (var2 == 200) {
         this.b(-1);
      } else if (var2 == 208) {
         this.b(1);
      } else if (var2 == 201) {
         this.j.q.d().b(this.j.q.d().i() - 1);
      } else if (var2 == 209) {
         this.j.q.d().b(-this.j.q.d().i() + 1);
      } else {
         this.a.a(var1, var2);
      }
   }

   @Override
   public void k() {
      super.k();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         if (var1 > 1) {
            var1 = 1;
         }

         if (var1 < -1) {
            var1 = -1;
         }

         if (!r()) {
            var1 *= 7;
         }

         this.j.q.d().b(var1);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (var3 == 0) {
         eu var4 = this.j.q.d().a(Mouse.getX(), Mouse.getY());
         if (this.a(var4)) {
            return;
         }

         if (var1 > this.l - 29 && var1 < this.l - 17 && var2 > this.m - 14 && var2 < this.m - 2) {
            db.minecraft.k(db.jd.abP().acM());
            db.jF.b(aBZ.BLC);
            db.getInstance().fI().k(iE.class);
         }

         if (var1 > this.l - 14 && var1 < this.l - 2 && var2 > this.m - 14 && var2 < this.m - 2) {
            db.minecraft.k(db.jd.abP().acM());
            yM var5 = db.getInstance().fI().k(nc.rb());
            if (var5 != null) {
               ((nc)var5).d(db.getInstance().getWrapper().getActiveModProfile().getChat());
            }
         }
      }

      this.a.a(var1, var2, var3);
      super.a(var1, var2, var3);
   }

   @Override
   protected void a(String var1, boolean var2) {
      if (var2) {
         this.a.a(var1);
      } else {
         this.a.b(var1);
      }
   }

   public void a() {
      if (this.i) {
         this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
         if (this.s >= this.t.size()) {
            this.s = 0;
         }
      } else {
         int var1 = this.a.a(-1, this.a.i(), false);
         this.t.clear();
         this.s = 0;
         String var2 = this.a.b().substring(var1).toLowerCase();
         String var3 = this.a.b().substring(0, this.a.i());
         this.a(var3, var2);
         if (this.t.isEmpty()) {
            return;
         }

         this.i = true;
         this.a.b(var1 - this.a.i());
      }

      if (this.t.size() > 1) {
         StringBuilder var7 = new StringBuilder();

         for (String var9 : this.t) {
            if (var7.length() > 0) {
               var7.append(", ");
            }

            var7.append(var9);
         }

         try {
            I.cam = true;
            this.j.q.d().a(new fa(var7.toString()), 1);
         } finally {
            I.cam = false;
         }
      }

      this.a.b(this.t.get(this.s++));
   }

   private void a(String var1, String var2) {
      if (var1.length() >= 1) {
         List<String> var3 = db.minecraft.Vl().dT(var1);
         if (!var3.isEmpty()) {
            this.r = true;
            this.a(var3.toArray(new String[0]));
            return;
         }

         cj var4 = null;
         if (this.j.s != null && this.j.s.a == a.b) {
            var4 = this.j.s.a();
         }

         this.j.h.a.a(new id(var1, var4));
         this.r = true;
      }
   }

   public void b(int var1) {
      int var2 = this.h + var1;
      int var3 = this.j.q.d().c().size();
      var2 = ns.a(var2, 0, var3);
      if (var2 != this.h) {
         if (var2 == var3) {
            this.h = var3;
            this.a.a(this.g);
         } else {
            if (this.h == var3) {
               this.g = this.a.b();
            }

            this.a.a(this.j.q.d().c().get(var2));
            this.h = var2;
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      a(2, this.m - 14, this.l - 32, this.m - 2, Integer.MIN_VALUE);
      this.a.g();
      eu var4 = this.j.q.d().a(Mouse.getX(), Mouse.getY());
      if (var4 != null && var4.b().i() != null) {
         this.a(var4, var1, var2);
      }

      a(this.l - 29, this.m - 14, this.l - 17, this.m - 2, Integer.MIN_VALUE);
      db.jl.c(gP.ys);
      boolean var5 = var1 > this.l - 29 && var1 < this.l - 17 && var2 > this.m - 14 && var2 < this.m - 2;
      if (var5) {
         db.iW.color(0.17F, 0.68F, 0.86F, 1.0F);
      } else {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      a(this.l - 27, this.m - 12, 0.0F, 0.0F, 8, 8, 8.0F, 8.0F);
      if (db.jF.MK()) {
         gI.b(this.l - 27 + 8, this.m - 16, 4.0F, 4.0F, 2.0F, new aCN(-65536));
      }

      a(this.l - 14, this.m - 14, this.l - 2, this.m - 2, Integer.MIN_VALUE);
      db.jl.c(gP.vv);
      var5 = var1 > this.l - 14 && var1 < this.l - 2 && var2 > this.m - 14 && var2 < this.m - 2;
      if (var5) {
         db.iW.color(0.17F, 0.68F, 0.86F, 1.0F);
      } else {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      a(this.l - 12, this.m - 12, 0.0F, 0.0F, 8, 8, 8.0F, 8.0F);
      super.a(var1, var2, var3);
   }

   public void a(String[] var1) {
      var1 = net.badlion.clientcommon.hooks.m.a(var1, this.a.b());
      if (this.r) {
         this.i = false;
         this.t.clear();

         for (String var5 : var1) {
            if (var5.length() > 0) {
               this.t.add(var5);
            }
         }

         String var7 = this.a.b().substring(this.a.a(-1, this.a.i(), false));
         String var8 = StringUtils.getCommonPrefix(var1);
         if (var8.length() > 0 && !var7.equalsIgnoreCase(var8)) {
            this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
            this.a.b(var8);
         } else if (this.t.size() > 0) {
            this.i = true;
            this.a();
            this.s = 0;
         }
      }
   }

   @Override
   public boolean d() {
      return false;
   }
}
