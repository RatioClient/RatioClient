package net.badlion.a;

import mc.dn;

import mc.adm;
import mc.*;
import mc.akw;
import mc.cj;
import mc.zd;


public class aQq extends akw {
   private final WT cXg;
   private zd cXh;
   private boolean cvy;

   public aQq(zd var1, cj var2, adm var3) {
      this.cXh = var1;
      this.a(var2);
      this.a(var3);
      this.cXg = new WT(var2.n() >> 4, var2.p() >> 4);
   }

   @Override
   public void a(dn var1) {
   }

   @Override
   public void b(dn var1) {
   }

   public zd bJE() {
      if (this.cvy) {
         return this.cXh;
      } else {
         net.badlion.clientcommon.mods.render.w var1 = db.getInstance().getActiveModProfile().getBedColorChanger();
         XU var2 = var1.a(this.cXg);
         if (var2 != null) {
            this.cvy = true;
            this.cXh = zd.b(var2.id());
         }

         return this.cXh;
      }
   }

   public boolean bJF() {
      return (this.u() & 8) != 0;
   }

   @Override
   public double s() {
      return 999999.9;
   }
}
