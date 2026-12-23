package net.badlion.a;
import mc.*;

public class ayL extends CY implements zV.b {
   private static boolean cok = false;
   private final axS Fu;

   public ayL(float var1, axS var2, Runnable var3, Yq var4, Runnable var5) {
      this.Fu = var2;
      this.a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START)).h(var1, 0.0F, var1, Float.MAX_VALUE);
      this.a((var2x, var3x, var4x) -> {
         var5.run();
         db.jp.b(() -> this.Hv.zG().aV(16), 0L);
         return true;
      });
      this.c(
         (var2x, var3x, var4x) -> {
            db.jp.b(var3, 0L);
            if (!(var4x instanceof ayL)) {
               return false;
            } else {
               ayL var5x = (ayL)var4x;
               boolean var6 = var5x.Fu instanceof ayN || var2 instanceof ayN;
               axR var7x = ((ayI)var2x.BP()).bmV();
               axR var8 = var3x == null ? null : ((ayI)var3x.BP()).bmV();
               if (var6 && var5x.Fu != var2) {
                  if (!cok) {
                     cok = true;
                     db.getInstance()
                        .fJ()
                        .a(
                           new aHI()
                              .lM(LC.b("Copying instead of moving!"))
                              .lN(LC.b("When drag-dropping a waypoint into/outof a synced group it will copy instead of move!"))
                              .hw(true)
                              .a(aHH.a.WARNING)
                              .byS()
                        );
                  }

                  var7x = new axR(var7x);
               } else {
                  var2.b(var7x);
               }

               int var9 = var8 == null ? 0 : var5x.Fu.bmu().indexOf(var8) + 1;
               var5x.Fu.a(var9, var7x);
               return true;
            }
         }
      );
      this.b((var0, var1x, var2x) -> var2x instanceof ayL);

      for (axR var7 : this.Fu.bmu()) {
         this.d(new Da(ayI.a(var1, var7, this.Fu, var3, var4)));
      }
   }

   @Override
   public void aK(String var1) {
   }

   @Override
   public String BS() {
      return null;
   }

   @Override
   public void reset() {
   }

   public CY lh(String var1) {
      throw new UnsupportedOperationException();
   }

   public CY r(String... var1) {
      throw new UnsupportedOperationException();
   }
}
