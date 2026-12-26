package net.badlion.a;
import mc.*;


import com.mlomb.freetypejni.Library;
import java.util.List;

class KR implements Runnable {
    final KN aqz;
   private final List aqC;
   KR(KN var1, List var2) {
      this.aqz = var1;
      this.aqC = var2;
   }

   @Override
   public void run() {
      try {
         Library var1 = KN.LB();
         MN var2 = MN.a(var1, KN.a.a((KN.a)this.aqC.get(0)));
         KN.a var3 = (KN.a)this.aqC.get(1);
         MN var4 = var3 == null ? null : MN.a(var1, KN.a.a(var3));
         KN.a var5 = (KN.a)this.aqC.get(2);
         MN var6 = var5 == null ? null : MN.a(var1, KN.a.a(var5));
         KN.a var7 = (KN.a)this.aqC.get(3);
         MN var8 = var7 == null ? null : MN.a(var1, KN.a.a(var7));
         if (var2 == null) {
            return;
         }

         MP var9 = new MP(var2, var4, var6, var8, 0);
         db.minecraft.q(new KS(this, var9));
      } catch (Exception var10) {
         KN.LC().error("Failed to load font : " + var10.getMessage(), var10);
      }
   }
}
