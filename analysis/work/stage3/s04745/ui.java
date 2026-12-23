package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class ui extends uh {
   private static final Logger LOGGER = LogManager.getLogger(ui.class);
   private EI<?> OD;
   private EI<?> OE;
   private EI<?> OF;
   private EI<?> OG;
   private EI<?> OH;
   private EI<?> OI;
   private Dz<XT> OO;
   public Dz<String> OP;

   public ui(float var1, agC var2, ahE var3, ahD var4) {
      super(LC.b("Edit Position Keyframe"), var1, var2, var3, var4);
      ahG var5 = this.OL.a(this.OM, var4);
      if (var5 != null) {
         ahy var6 = var5.aBd();
         this.OP.i(this.a(var6));
      }
   }

   @Override
   public Collection<zu<?>> wI() {
      Collection var1 = super.wI();
      Vector3d var2 = new Vector3d((Vector3dc)this.value.d(agD.bdV).get());
      agu var3 = new agu((Vector3fc)this.value.d(agD.bdW).get());
      Integer var4 = this.value.d(agD.bdZ).orElse(0);
      var1.addAll(
         Arrays.asList(
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("X Position")).bT("replay-edit-popup-entry-text"),
                     this.OD = new EI<EI<?>>("", String.valueOf(var2.x)).bT("replay-edit-popup-entry-partial")
                  }
               ),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("Y Position")).bT("replay-edit-popup-entry-text"),
                     this.OE = new EI<EI<?>>("", String.valueOf(var2.y)).bT("replay-edit-popup-entry-partial")
                  }
               ),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("Z Position")).bT("replay-edit-popup-entry-text"),
                     this.OF = new EI<EI<?>>("", String.valueOf(var2.z)).bT("replay-edit-popup-entry-partial")
                  }
               ),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("Camera Yaw")).bT("replay-edit-popup-entry-text"),
                     this.OG = new EI<EI<?>>("", String.valueOf(var3.aAc())).bT("replay-edit-popup-entry-partial")
                  }
               ),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("Camera Pitch")).bT("replay-edit-popup-entry-text"),
                     this.OH = new EI<EI<?>>("", String.valueOf(var3.aAd())).bT("replay-edit-popup-entry-partial")
                  }
               ),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("Camera Roll")).bT("replay-edit-popup-entry-text"),
                     this.OI = new EI<EI<?>>("", String.valueOf(var3.aAe())).bT("replay-edit-popup-entry-partial")
                  }
               ),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("Dimension")).bT("replay-edit-popup-entry-text"),
                     this.OO = new Dz<>(XT.fromMinecraftId(var4), XT.values()).bT("replay-edit-popup-entry-partial")
                  }
               ),
            new zt()
               .bT("replay-edit-popup-entry")
               .d(
                  new zu[]{
                     new Ah(LC.b("Interpolation")).bT("replay-edit-popup-entry-text"),
                     this.OP = new Dz<>("Linear", new String[]{"Linear", "Cubic Spline", "Catmull-Rom Spline"}).bT("replay-edit-popup-entry-partial")
                  }
               )
         )
      );
      return var1;
   }

   @Override
   public void save() {
      Vector3d var1 = new Vector3d((Vector3dc)this.value.d(agD.bdV).get());
      agu var2 = new agu((Vector3fc)this.value.d(agD.bdW).get());
      Integer var3 = this.value.d(agD.bdZ).orElse(0);

      try {
         var1.x = Double.parseDouble(this.OD.Eg().getText());
         var1.y = Double.parseDouble(this.OE.Eg().getText());
         var1.z = Double.parseDouble(this.OF.Eg().getText());
         var2.cQ(Float.parseFloat(this.OG.Eg().getText()));
         var2.setPitch(Float.parseFloat(this.OH.Eg().getText()));
         var2.cR(Float.parseFloat(this.OI.Eg().getText()));
         var3 = this.OO.getSelectedValue().getId();
      } catch (Exception var6) {
         LOGGER.warn("Something went wrong trying to save a position keyframe!", var6);
      }

      this.value.b(agD.bdV, var1);
      this.value.b(agD.bdW, var2);
      this.value.b(agD.bdZ, var3);
      Object var4;
      if (this.OP.getSelectedValue().equalsIgnoreCase("Cubic Spline")) {
         var4 = new ahw();
      } else if (this.OP.getSelectedValue().equalsIgnoreCase("Catmull-Rom Spline")) {
         var4 = new net.badlion.a.ahv(0.5);
      } else {
         var4 = new ahz();
      }

      ((ahy)var4).f(agD.bdV);
      ((ahy)var4).f(agD.bdW);
      ahG var5 = this.OL.a(this.OM, this.value);
      if (var5 != null) {
         this.OL.a(var5, (ahy)var4);
      }

      super.save();
      this.OL.a(this.OM);
      this.OM.aAZ();
   }

   private String a(ahy var1) {
      if (var1 instanceof ahw) {
         return "Cubic Spline";
      } else {
         return var1 instanceof net.badlion.a.ahv ? "Catmull-Rom Spline" : "Linear";
      }
   }
}
