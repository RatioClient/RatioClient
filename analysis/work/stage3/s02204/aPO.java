package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class aPO implements Wn {
   private final avt cVY;

   public aPO(avt var1) {
      this.cVY = var1;
   }

   public avt bJv() {
      return this.cVY;
   }

   @Override
   public void j(Xl var1) {
      this.cVY.a((eu)var1.ajt());
   }

   @Override
   public void p(String var1, int var2) {
      this.cVY.a(new fa(var1), var2);
   }

   @Override
   public void afx() {
      this.cVY.b();
   }

   @Override
   public List<Xl> dn(int var1) {
      ArrayList var2 = new ArrayList();
      List var3 = this.cVY.h;

      for (int var4 = 0; var4 < var1; var4++) {
         try {
            ava var5 = (ava)var3.get(var4);
            var2.add(new aQu(var5.a()));
         } catch (IndexOutOfBoundsException var6) {
            break;
         }
      }

      return var2;
   }

   @Override
   public boolean afy() {
      return this.cVY.e();
   }

   @Override
   public Xt afz() {
      return new aQw(this.cVY.h);
   }

   @Override
   public Xu ba(int var1, int var2) {
      eu var3 = this.cVY.a(var1, var2);
      return var3 == null ? null : new aQx(var3.b());
   }

   @Override
   public void ep(String var1) {
      this.cVY.a(var1);
   }
}
