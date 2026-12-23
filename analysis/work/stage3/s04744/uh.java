package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class uh extends ug<ahD> {
   protected float Ow;
   protected agC OL;
   protected ahE OM;
   protected Hr Ox;
   protected Hr Oy;

   public uh(String var1, float var2, agC var3, ahE var4, ahD var5) {
      super(var1, var5);
      this.Ow = var2;
      this.OL = var3;
      this.OM = var4;
   }

   @Override
   public Collection<zu<?>> wI() {
      return new ArrayList<>(
         Arrays.asList(
            this.Ox = new Hr(LC.b("Minutes"), null)
               .bT("replay-edit-popup-entry")
               .aM(1.0F)
               .D(0.0F, (int)this.Ow / 60.0F)
               .aN((int)(this.value.getTime() / 60000L))
               .a(new DecimalFormat("0")),
            this.Oy = new Hr(LC.b("Seconds"), null)
               .bT("replay-edit-popup-entry")
               .aM(0.1F)
               .D(0.0F, 60.0F)
               .aN((float)this.value.getTime() / 1000.0F % 60.0F)
               .a(new DecimalFormat("0.0"))
         )
      );
   }

   @Override
   public void save() {
      long var1 = (int)this.Ox.getValue() * 60000 + (int)(this.Oy.getValue() * 1000.0F);
      this.OL.a(this.OM, this.value, var1);
   }
}
