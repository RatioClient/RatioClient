package net.badlion.a;
import mc.*;

public class DT extends DP {
   private final im adf;
   private final aGa adi;
   private int adj = 0;

   public DT(im var1, aGa var2) {
      this("", var1, var2);
   }

   public DT(String var1, im var2, aGa var3) {
      super(var1, var3.getUsername(), var3.Fm(), l(var3), var3.bxo().getIconColor(), var3.bxo().getTextColor(), var3.bxr());
      this.adf = var2;
      this.adi = var3;
      this.adb.y(((AJ)new AJ(gP.vy, gP.vx, var3.isFavorite(), new DU(this)).bT("friends-menu-friends-container-entry-favorite")).bx(true));
      this.adc.d(new zu[]{new AC("friends-menu-friends-container-entry", gP.yC).f(new DV(this, var2, var3))});
      this.c(Kc.TICK);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2) && var3 == 1) {
         this.adf.a(this.adi, var1, var2);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (++this.adj == 100) {
         String var1 = l(this.adi);
         if (!var1.equals(this.add.getText())) {
            this.add.ca(var1);
            this.adj = 0;
         }
      }
   }

   private void DG() {
      db.getInstance().eZ().n(this.adi);
   }

   public static String l(aGa var0) {
      if (var0.getServer() != null && !var0.getServer().isEmpty()) {
         return LC.b("Playing {0}", var0.getServer());
      } else {
         if ((var0.bxo() == aGe.OFFLINE || var0.bxo() == aGe.INVISIBLE) && var0.bxq() > 0L) {
            String var1 = net.badlion.clientcommon.util.ct.aO(System.currentTimeMillis() - var0.bxq());
            if (var1 != null && !var1.isEmpty()) {
               return LC.b("Offline for {0}", var1);
            }
         }

         return var0.bxo().toString();
      }
   }
}
