package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class vY extends yM {
   private static final Logger LOGGER = LogManager.getLogger(vY.class);
   @aBV
   public static final String QF = LC.b("Materials");
   private final zt QG;
   private awJ QH = awJ.NAME_ASC;
   private final List<awO> QI;
   private String fileName = "Schematica-materials";

   public vY() {
      this.aM(true);
      this.QI = awE.ckT.getMaterials(db.minecraft.UP(), awE.ckW, db.minecraft.kA());
      HQ var1 = (HQ)new HQ(QF, LC.b("List of materials needed for schematic"))
         .d(
            new zu[]{
               new zt()
                  .bT("schematica-menu-material-header")
                  .d(
                     new zu[]{
                        new Ah(LC.translate("Material")).bT("schematica-menu-material-label"),
                        new AK("{0}", this.QH, awJ.values(), new vZ(this), new wa(this)).bT("schematica-menu-material-button")
                     }
                  ),
               this.QG = new zt().bT("schematica-menu-material-container").l(this.xu()),
               ((Ab)new Ab().bT("schematica-menu-material-footer-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Name")).f(new wb(this))).bT("schematica-menu-material-footer-button"),
                        ((AO)new AO(LC.b("Save To File")).f(new wd(this))).bT("schematica-menu-material-footer-button"),
                        ((AO)new AO(LC.b("Done")).f(new we(this))).bT("schematica-menu-material-footer-button")
                     }
                  )
            }
         );
      this.p(var1);
      this.zy().v(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public void xt() {
      this.QG.rE();
      this.QG.getChildren().clear();
      this.QG.l(this.xu());
      this.QG.k(this);
      this.QG.Bl();
   }

   public List<zu<?>> xu() {
      ArrayList var1 = new ArrayList();
      this.QH.sort(this.QI);

      for (awO var3 : this.QI) {
         var1.add(new HO(var3));
      }

      return var1;
   }
}
