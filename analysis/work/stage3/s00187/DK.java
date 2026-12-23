package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

public class DK extends Ab<DK> {
   private final net.badlion.clientcommon.util.cx<File> acV;
   private final File acW;
   private File file;

   public DK(File var1, File var2, net.badlion.clientcommon.util.cx<File> var3) {
      this.acW = var1;
      this.file = var2;
      this.acV = var3;
      this.bT("file-navigation-container");
      this.DE();
   }

   public void setFile(File var1) {
      if (this.Hv != null) {
         for (zu var3 : this.getChildren()) {
            var3.rE();
         }
      }

      this.getChildren().clear();
      this.file = var1;
      this.DE();
      if (this.Hv != null) {
         for (zu var5 : this.getChildren()) {
            var5.k(this.Hv);
         }

         this.Bl();
      }
   }

   private void DE() {
      ArrayList var1 = new ArrayList();
      var1.add(new DF(this.file, true, this.acV));
      if (!this.file.equals(this.acW)) {
         for (File var2 = this.file.getParentFile(); var2 != null; var2 = var2.getParentFile()) {
            var1.add(new DF(var2, false, this.acV));
            if (var2.equals(this.acW)) {
               break;
            }
         }
      }

      var1.add(new Ae(gP.vd).bT("file-navigation-folder-icon"));
      Collections.reverse(var1);
      this.l(var1);
   }
}
