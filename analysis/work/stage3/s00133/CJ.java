package net.badlion.a;
import mc.*;

import com.google.common.base.Joiner;
import java.util.ArrayList;

public class CJ extends Ay<CJ> {
   private final String abq;
   private final aFS abr;

   public CJ(aFS var1) {
      this.abr = var1;
      this.abq = "datapack-thumbnail-" + this.abr.getId();
      ArrayList var2 = new ArrayList();

      for (aFT var4 : var1.anF()) {
         if (var4 != null) {
            var2.add(var4.getNiceName());
         }
      }

      Ae var5;
      this.bT("data-pack-element")
         .d(
            new zu[]{
               var5 = (Ae)new Ae(this.abq).bT("data-pack-preview"),
               new Ah(var1.getName()).bT("data-pack-name"),
               new Ah(LC.b("Published By {0}", var1.amY())).bT("data-pack-sub"),
               new Ah(LC.b("Tags: {0}", Joiner.on(", ").join(var2))).bT("data-pack-sub"),
               new Ah(LC.b("Versions: {0}", Joiner.on(", ").join(var1.bxd()))).bT("data-pack-sub"),
               new zt()
                  .bT("data-pack-numbers")
                  .d(
                     new zu[]{
                        ((Ae)new Ae(gP.yU).bT("data-pack-number-icon")).bx(true).a(Ae.a.BOTH),
                        new Ah(String.valueOf(var1.bxf())).bT("data-pack-number"),
                        ((Ae)new Ae(gP.yV).bT("data-pack-number-icon data-pack-middle-number-icon")).bx(true).a(Ae.a.BOTH),
                        new Ah(String.valueOf(var1.anN())).bT("data-pack-number data-pack-middle-number"),
                        ((Ae)new Ae(gP.yW).bT("data-pack-number-icon")).bx(true).a(Ae.a.BOTH),
                        new Ah(String.valueOf(var1.bxe())).bT("data-pack-number")
                     }
                  )
            }
         );
      String var6 = var1.Fe().get(0);
      if (var6 != null && !var6.isEmpty()) {
         var5.d(new CK(this, var6, var1));
      }
   }

   @Override
   public void onClick() {
      ((kB)this.Hv).a(this.abr);
   }
}
