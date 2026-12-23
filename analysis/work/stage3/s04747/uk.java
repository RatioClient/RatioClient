package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;

public class uk extends uh {
   private Hr OQ;
   private Hr OS;

   public uk(float var1, agC var2, ahE var3, ahD var4) {
      super(LC.b("Edit Time Keyframe"), var1, var2, var3, var4);
   }

   @Override
   public Collection<zu<?>> wI() {
      Collection var1 = super.wI();
      int var2 = this.value.d(agD.bdX).get();
      var1.addAll(
         Arrays.asList(
            this.OQ = new Hr(LC.b("Timeline Minutes"), null)
               .bT("replay-edit-popup-entry")
               .aM(1.0F)
               .D(0.0F, (int)this.Ow / 60.0F)
               .aN(var2 / 60000.0F)
               .a(new DecimalFormat("0")),
            this.OS = new Hr(LC.b("Timeline Seconds"), null)
               .bT("replay-edit-popup-entry")
               .aM(0.1F)
               .D(0.0F, 60.0F)
               .aN(var2 / 1000.0F % 60.0F)
               .a(new DecimalFormat("0.0"))
         )
      );
      return var1;
   }

   @Override
   public void save() {
      this.value.b(agD.bdX, (int)this.OQ.getValue() * 60000 + (int)(this.OS.getValue() * 1000.0F));
      super.save();
   }
}
