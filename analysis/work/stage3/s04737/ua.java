package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;

public class ua extends ug<ahC> {
   private final float Ow;
   private Hr Ox;
   private Hr Oy;
   private String Oz = "";

   public ua(float var1, ahC var2) {
      super(LC.b("Edit Jump Frame"), var2);
      this.Ow = var1;
      this.Oz = var2.getTarget();
   }

   @Override
   public Collection<zu<?>> wI() {
      return Arrays.asList(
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
            .a(new DecimalFormat("0.0")),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Target timeline")).bT("replay-edit-popup-entry-text"),
                  new Hf(this.value.getTarget(), false, new ub(this)).bT("replay-edit-popup-entry-partial")
               }
            )
      );
   }

   @Override
   public void save() {
      this.value.setTime((int)this.Ox.getValue() * 60000 + (int)(this.Oy.getValue() * 1000.0F));
      this.value.setTarget(this.Oz);
   }
}
