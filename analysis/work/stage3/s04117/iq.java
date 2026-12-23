package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class iq extends yM {
   private final zt Bc;
   private final zt Bd;
   private final List<Gp> Be = new ArrayList<>();
   private zp Bf;
   private boolean Bg;
   private boolean Bh;
   private dS Bi;

   public iq() {
      this.aI(false);
      this.aG(false);
      this.aH(false);
      this.aP(true);
      this.Bi = db.getInstance().fu().hF();
      this.Bc = new zt().bT("notification-menu").d(new zu[]{this.Bd = new zt().bT("notification-menu-column").l(this.Be)});
      this.p(this.Bc);
      if (this.Bi == dS.BOTTOM_LEFT || this.Bi == dS.BOTTOM_RIGHT) {
         this.Bd.bT("notification-menu-bottom");
      }

      if (this.Bi == dS.TOP_RIGHT || this.Bi == dS.BOTTOM_RIGHT) {
         this.Bd.bT("notification-menu-right");
      }

      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void I(int var1, int var2) {
      super.I(var1, var2);
      if (this.Bf != null) {
         this.Bf.ao(db.minecraft.UH() - 100);
      }
   }

   @Override
   public void tick() {
      dE var1 = db.getInstance().fu();
      boolean var2 = false;
      boolean var3 = var1.hH().booleanValue();
      boolean var4 = var1.hG().booleanValue();
      dS var5 = var1.hF();
      if (var4 != this.Bh || var3 != this.Bg) {
         for (zu var7 : this.Be) {
            var7.bU("notification-element-rounded");
            var7.bU("notification-element-outline");
            var7.bU("notification-element-outline-squared");
            if (var4) {
               var7.bT("notification-element-rounded");
            }

            if (var3) {
               if (var4) {
                  var7.bT("notification-element-outline");
               } else {
                  var7.bT("notification-element-outline-squared");
               }
            }

            var7.nx();
         }

         this.Bh = var4;
         this.Bg = var3;
         var2 = true;
      }

      if (var5 != this.Bi) {
         if (var5 != dS.BOTTOM_LEFT && var5 != dS.BOTTOM_RIGHT) {
            this.Bd.bU("notification-menu-bottom");
         } else if (!this.Bd.getClasses().contains("notification-menu-bottom")) {
            this.Bd.bT("notification-menu-bottom");
         }

         if (var5 != dS.TOP_RIGHT && var5 != dS.BOTTOM_RIGHT) {
            this.Bd.bU("notification-menu-right");
         } else if (!this.Bd.getClasses().contains("notification-menu-right")) {
            this.Bd.bT("notification-menu-right");
         }

         this.Bi = var5;
         var2 = true;
      }

      if (var2) {
         this.Bc.Bl();
      }

      super.tick();
   }

   public void a(aHH var1) {
      Gp var2 = this.b(var1);
      if (this.Bh) {
         var2.bT("notification-element-rounded");
      }

      if (this.Bg) {
         if (this.Bh) {
            var2.bT("notification-element-outline");
         } else {
            var2.bT("notification-element-outline-squared");
         }
      }

      this.Be.add(var2);
      this.Bd.y(var2);
      var2.k(this);
      this.Bd.Bl();
   }

   public void a(Gp var1) {
      this.Bd.x(var1);
      var1.rE();
      this.Be.remove(var1);
      this.Bd.Bl();
   }

   protected Gp b(aHH var1) {
      return db.eX() ? new Gp("lite", var1) : new Gp(var1);
   }
}
