package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.Iterator;

public class vC extends yM {
   public static final File Qf = new File(db.minecraft.UE() + "/schematics");
   @aBV
   public static final String Qg = LC.b("Export Schematic");
   @aBV
   public static final String Qh = LC.b("Save Selection As Schematic");
   private final EJ Qi;
   private final EJ Qj;
   private final EJ Qk;
   private final EJ Ql;
   private final EJ Qm;
   private final EJ Qn;
   private final AO<?> Qo;
   private final AO<?> Qp;
   private String filename;
   private final EI<?> Qq;
   private String format;
   private Iterator<String> Qr;

   public vC() {
      this.aM(true);
      this.Qr = null;
      this.format = this.xp();
      this.filename = "";
      HQ var1 = (HQ)new HQ(Qg, LC.translate("Export a part of the world to schematic"))
         .d(
            new zu[]{
               new zt()
                  .bT("schematica-menu-export-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("schematica-menu-export-point-container")
                           .d(
                              new zu[]{
                                 ((AO)((AO)new AO(LC.b("Red Point")).bT("schematica-menu-export-button")).bT("schematica-menu-export-red-point-button"))
                                    .f(new vD(this)),
                                 new zt()
                                    .bT("schematica-menu-export-point-numbers-container")
                                    .d(
                                       new zu[]{
                                          this.Qi = new EJ("X", new vH(this)).cl(String.valueOf(awE.ckX.getX())).Bc(),
                                          this.Qj = new EJ("Y", new vI(this)).cl(String.valueOf(awE.ckX.getY())).Bc(),
                                          this.Qk = new EJ("Z", new vJ(this)).cl(String.valueOf(awE.ckX.getZ())).Bc()
                                       }
                                    )
                              }
                           ),
                        new zt()
                           .bT("schematica-menu-export-point-container")
                           .d(
                              new zu[]{
                                 ((AO)((AO)new AO(LC.b("Blue Point")).bT("schematica-menu-export-button")).bT("schematica-menu-export-blue-point-button"))
                                    .f(new vK(this)),
                                 ((Ab)new Ab().bT("schematica-menu-export-point-numbers-container"))
                                    .d(
                                       new zu[]{
                                          this.Ql = new EJ("X", new vL(this)).cl(String.valueOf(awE.ckY.getX())).Bc(),
                                          this.Qm = new EJ("Y", new vM(this)).cl(String.valueOf(awE.ckY.getY())).Bc(),
                                          this.Qn = new EJ("Z", new vN(this)).cl(String.valueOf(awE.ckY.getZ())).Bc()
                                       }
                                    )
                              }
                           ),
                        ((Ab)new Ab().bT("schematica-menu-export-save-container"))
                           .d(
                              new zu[]{
                                 new Ah(Qh).bT("schematica-menu-export-save-title"),
                                 this.Qp = new AO<AO<AO<?>>>(LC.b("Format: Alpha (standard)")).bT("schematica-menu-export-save-button").f(new vO(this)),
                                 this.Qq = new EI<EI<?>>(LC.b("File Name"), new vE(this)).bT("schematica-menu-export-save-input-field"),
                                 this.Qo = new AO<AO<AO<?>>>(awE.ckU ? LC.b("Hide Selection") : LC.b("Show Selection"))
                                    .bT("schematica-menu-export-save-button")
                                    .f(new vF(this)),
                                 ((AO)((AO)new AO(LC.b("Save")).bT("schematica-menu-export-save-button")).bT("schematica-menu-export-save-button-save"))
                                    .f(new vG(this))
                              }
                           )
                     }
                  )
            }
         );
      this.p(var1);
      this.zy().v(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private String xp() {
      if (this.Qr != null) {
         if (!this.Qr.hasNext()) {
            this.Qr = awW.clq.keySet().iterator();
         }

         return this.Qr.next();
      } else {
         assert awW.clq.size() > 0 : LC.b("No formats are defined!");

         assert awW.clq.containsKey(awW.clr) : LC.b("The default format does not exist!");

         this.Qr = awW.clq.keySet().iterator();

         while (!this.Qr.next().equals(awW.clr)) {
         }

         return awW.clr;
      }
   }
}
