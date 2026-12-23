package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.AC;
import net.badlion.a.AY;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.EI;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.aHf;
import net.badlion.a.adL;
import net.badlion.a.awx;
import net.badlion.a.gP;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

class bw implements adL<aHf, Float, List<zu<?>>> {
   bw(bs var1) {
      this.ccz = var1;
   }

   public List<zu<?>> a(aHf var1, Float var2) {
      if (!(var1 instanceof awx)) {
         return new ArrayList<>();
      } else {
         awx var3 = (awx)var1;
         ArrayList var4 = new ArrayList();
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Potion Display Name")).bT("mod-list-options-option-sub-option-label"),
                     ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                        .f("mod-list-options-option-sub-option-input-container-text")
                        .ck(var3.bkE())
                        .z(new bx(this, var3))
                  }
               )
         );
         EI var5 = ((EI)new EI().z(new bz(this, var3)).c(new by(this)).bT("mod-list-options-option-sub-option-input-container"))
            .f("mod-list-options-option-sub-option-input-container-text")
            .ck(String.valueOf(var3.getOrder()));
         var5.Eg().bf(2);
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     (zu)((Ah)new Ah(LC.b("Potion Order")).bT("mod-list-options-option-sub-option-label")).P(10.0F),
                     new AC("mod-options", gP.vD).d(new zu[]{new II(LC.b("Order must be a digit, smallest digits will appear first.")).a(IJ.a.LEFT)}),
                     var5
                  }
               )
         );
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Potion Name Color")).bT("mod-list-options-option-sub-option-label"),
                     new Aw(new MutableBoolean(var3.bkG().isEnabled()), var1x -> var3.bkG().setEnabled(var1x.booleanValue()))
                        .bT("mod-list-options-option-sub-option-color-toggle-switch"),
                     new AY(var3.bkG()).bT("mod-list-options-option-sub-option-color-picker")
                  }
               )
         );
         var4.add(
            new zt()
               .bT("mod-list-options-option-sub-option-anchor")
               .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
               .d(
                  new zu[]{
                     new Ah(LC.b("Potion Timer Color")).bT("mod-list-options-option-sub-option-label"),
                     new Aw(new MutableBoolean(var3.bkI().isEnabled()), var1x -> var3.bkI().setEnabled(var1x.booleanValue()))
                        .bT("mod-list-options-option-sub-option-color-toggle-switch"),
                     new AY(var3.bkI()).bT("mod-list-options-option-sub-option-color-picker")
                  }
               )
         );
         return var4;
      }
   }
}
