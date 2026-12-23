package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class aPl implements VC {
   private boq cVc;

   public aPl(boq var1) {
      this.cVc = var1;
   }

   @Override
   public List<VD> a(XX var1, Xe var2, long var3) {
      List var5;
      if (var2 == null) {
         var5 = this.cVc.a();
      } else {
         var5 = this.cVc.a(cq.values()[var2.ordinal()]);
      }

      ArrayList var6 = new ArrayList();

      for (bgg var8 : var5) {
         var6.add(new aPm(var8));
      }

      return var6;
   }

   @Override
   public Object getModel() {
      return this.cVc;
   }
}
