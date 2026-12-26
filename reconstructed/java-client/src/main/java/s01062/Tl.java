package net.badlion.a;
import mc.*;


import java.util.Collection;

class Tl implements SZ.a<aNs> {
    final SZ aJK;
   private final Collection aJT;
   private final aNn aJU;
    final Uh aHG;
   Tl(SZ var1, Collection var2, aNn var3, Uh var4) {
      this.aJK = var1;
      this.aJT = var2;
      this.aJU = var3;
      this.aHG = var4;
   }

   public boolean a(Qa var1, PP.a var2, aNs var3) {
      switch (var3.cTc) {
         case OPTION:
            aMR var4 = null;

            for (aMR var14 : (Iterable<aMR>) this.aJT) {
               if (var14.fieldName.equals(var3.name)) {
                  var4 = var14;
                  break;
               }
            }

            if (var4 != null) {
               SZ.a(this.aJK, var1, var2, var4, this.aJU.cSX.contains(var4.fieldName), this.aHG);
            }

            return true;
         case SCREEN:
            aNr var5 = this.aJU.cSW.get(var3.name);
            String var6 = SZ.a(this.aJK, "screen." + var3.name, var3.name, this.aHG);
            String var15 = SZ.a(this.aJK, "screen." + var3.name + ".comment", null, this.aHG);
            String[] var8 = null;
            if (var15 != null) {
               var8 = var15.split("\\.\\s+");
            }

            SZ.a(this.aJK, var1, var2, var6, var8, new Tm(this, var5));
            if (var5 == null) {
               SZ.b(this.aJK).Tp().setDisabled(true);
            }

            return true;
         case PROFILE:
            if (this.aJU.cSY.isEmpty()) {
               return false;
            }

            aMT var9 = new aMT(SZ.c(this.aJK));
            String[] var10 = this.aJU.cSY.keySet().toArray(new String[0]);
            String var11 = var9.bGR();
            if (var11 == null) {
               var11 = "Custom";
               String[] var12 = new String[this.aJU.cSY.size() + 1];
               System.arraycopy(var10, 0, var12, 0, var10.length);
               var12[var12.length - 1] = var11;
               var10 = var12;
            }

            SZ.b(this.aJK).b(var1, var2, var10, new Tn(this), new To(this, var9));
            String var7 = SZ.a(this.aJK, "profile.comment", null, this.aHG);
            if (var7 != null) {
               SZ.b(this.aJK).a(false, var7.split("\\.\\s+"));
            }

            ((Qd)SZ.b(this.aJK).Tp()).s(var11);
            return true;
         case EMPTY:
            return true;
         default:
            return false;
      }
   }
}
