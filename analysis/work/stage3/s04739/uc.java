package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class uc extends ug<agO> {
   private static final Logger LOGGER = LogManager.getLogger(uc.class);
   private EI<?> OB;
   private EI<?> OC;
   private EI<?> OD;
   private EI<?> OE;
   private EI<?> OF;
   private EI<?> OG;
   private EI<?> OH;
   private EI<?> OI;

   public uc(agO var1) {
      super(LC.b("Edit Marker"), var1);
   }

   @Override
   public Collection<zu<?>> wI() {
      return Arrays.asList(
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Name")).bT("replay-edit-popup-entry-text"),
                  this.OB = new EI<EI<?>>("", this.value.getName()).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Time Index")).bT("replay-edit-popup-entry-text"),
                  this.OC = new EI<EI<?>>("", String.valueOf(this.value.getTime())).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("X Position")).bT("replay-edit-popup-entry-text"),
                  this.OD = new EI<EI<?>>("", String.valueOf(this.value.getX())).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Y Position")).bT("replay-edit-popup-entry-text"),
                  this.OE = new EI<EI<?>>("", String.valueOf(this.value.getY())).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Z Position")).bT("replay-edit-popup-entry-text"),
                  this.OF = new EI<EI<?>>("", String.valueOf(this.value.lg())).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Camera Yaw")).bT("replay-edit-popup-entry-text"),
                  this.OG = new EI<EI<?>>("", String.valueOf(this.value.getYaw())).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Camera Pitch")).bT("replay-edit-popup-entry-text"),
                  this.OH = new EI<EI<?>>("", String.valueOf(this.value.getPitch())).bT("replay-edit-popup-entry-partial")
               }
            ),
         new zt()
            .bT("replay-edit-popup-entry")
            .d(
               new zu[]{
                  new Ah(LC.b("Camera Roll")).bT("replay-edit-popup-entry-text"),
                  this.OI = new EI<EI<?>>("", String.valueOf(this.value.aAz())).bT("replay-edit-popup-entry-partial")
               }
            )
      );
   }

   @Override
   public Collection<zu<?>> wJ() {
      return Arrays.asList(
         ((AO)new AO(LC.b("Remove")).f(new ud(this))).bT("replay-edit-popup-button"),
         ((AO)new AO(LC.b("Go To")).f(new ue(this))).bT("replay-edit-popup-button"),
         ((AO)new AO(LC.b("Save")).f(new uf(this))).bT("replay-edit-popup-button")
      );
   }

   @Override
   public void save() {
      try {
         this.value.setName(this.OB.Eg().DU());
         this.value.eW(Integer.parseInt(this.OC.Eg().DU()));
         this.value.B(Double.parseDouble(this.OD.Eg().DU()));
         this.value.C(Double.parseDouble(this.OE.Eg().DU()));
         this.value.D(Double.parseDouble(this.OF.Eg().DU()));
         this.value.cQ(Float.parseFloat(this.OG.Eg().DU()));
         this.value.setPitch(Float.parseFloat(this.OH.Eg().DU()));
         this.value.cR(Float.parseFloat(this.OI.Eg().DU()));
      } catch (Exception var2) {
         LOGGER.warn("Something went wrong trying to save an event marker!", var2);
      }
   }
}
