package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

public class av extends axu implements PO {
   private boolean eK;
   private String title;
   private Uk eL;
   private final PX eM = new PX();
   private final Uo eN = new Uo(this.dd(), this.eM);
   private final Un eO = new Un();
   private boolean eP;
   private String id = null;

   @Override
   public void b() {
      this.n.clear();
      this.o.clear();
      this.eP = false;

      for (PY var2 : this.eM) {
         Qa var3 = var2.Tu();
         var3.TI().cA(0);
         int var4 = var3.aL(var2.getWidth(), this.l);
         int var5 = var3.aM(var2.getHeight(), this.m);
         if (var2 instanceof Qd) {
            Qd var6 = (Qd)var2;
            var6.t(var6.TK());
            this.n.add(new avs(var6.getId(), var4, var5, var6.getWidth(), var6.getHeight(), var6.getText()));
         }

         if (var2 instanceof Qg) {
            Qg var7 = (Qg)var2;
            var7.t(var7.TP());
            this.n.add(new aB(var7, var4, var5));
         }
      }

      this.db();
      this.eM.d(new aw(this));
      super.b();
   }

   @Override
   public void e() {
      super.e();
      this.db();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (this.eK || db.minecraft.UP() == null) {
         this.c();
      }

      if (this.title != null) {
         this.a(this.q, this.title, this.l / 2, 15, 16777215);
      }

      this.eM.a(Qf.class, new ax(this));
      super.a(var1, var2, var3);
      this.eM.a(Qe.class, new ay(this));
      this.eM.d(new az(this, var1, var2));
      this.eN.aO(var1, var2);
      this.eO.a(this, this.l, this.m);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(var1, var2, var3);
      if (var3 == 1) {
         this.eM.a(Qd.class, new aA(this));
      }

      this.eP = true;
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      super.b(var1, var2, var3);
      this.eP = false;
   }

   @Override
   protected void a(avs var1) {
      super.a(var1);
      PY var2 = this.eM.a(var1.k, PY.class);
      if (var2 instanceof Qd) {
         Qd var3 = (Qd)var2;
         var3.TN();
         var1.j = var3.getText();
      }
   }

   private void db() {
      for (avs var2 : this.n) {
         PY var3 = this.eM.cy(var2.k);
         var2.l = !var3.Tw();
      }
   }

   @Override
   public void setTitle(String var1) {
      this.title = var1;
   }

   @Override
   public void a(PY var1) {
      this.eM.b(var1);
   }

   @Override
   public PY dc() {
      return this.eM.Tt();
   }

   @Override
   public void m(boolean var1) {
      this.eK = var1;
   }

   @Override
   public PY B(int var1) {
      return this.eM.a(var1, PY.class);
   }

   @Override
   public Wr dd() {
      return new aPS(this);
   }

   @Override
   public void m() {
      super.m();
      if (this.eL != null) {
         this.eL.c(this);
      }
   }

   @Override
   public void a(Uk var1) {
      this.eL = var1;
   }

   @Override
   public Uk de() {
      return this.eL;
   }

   @Override
   public void a(Ul var1) {
      this.eO.a(var1);
   }

   @Override
   public PW C(int var1) {
      au var2 = new au(var1, this);
      this.eM.b(var2);
      return var2;
   }

   @Override
   public int getWidth() {
      return this.l;
   }

   @Override
   public int getHeight() {
      return this.m;
   }

   @Override
   public PX df() {
      return this.eM;
   }

   @Override
   public void setId(String var1) {
      this.id = var1;
   }

   @Nullable
   @Override
   public String getId() {
      return this.id;
   }

   public avs D(int var1) {
      for (avs var3 : this.n) {
         if (var3.k == var1) {
            return var3;
         }
      }

      return null;
   }

   public PX dg() {
      return this.eM;
   }
}
