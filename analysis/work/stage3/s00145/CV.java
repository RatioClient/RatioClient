package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;

public class CV extends zu<CV> {
   private final Ae<?> CF;
   private final zY<?> abK;
   private final zt abI;
   private final Jm textData;

   public CV(UE var1, List<UD> var2, Jm var3) {
      this.textData = var3;
      this.bT("data-pack-file-tree-folder");
      this.d(
         new zu[]{
            this.CF = new Ae<Ae<Ae<Ae<Ae<?>>>>>(gP.zd).bT("data-pack-file-tree-folder-icon").bj(true).p(var3.Ji(), var3.Ji()).a(var3.getTextColor()),
            this.abK = new zY<zY<zY<?>>>(net.badlion.clientcommon.util.ab.bBa()).bT("data-pack-file-tree-folder-name").a(var3),
            this.abI = new zt().bT("data-pack-file-tree-folder-childs")
         }
      );
      this.c(var1);
      this.a(var2, true);
   }

   public void c(UE var1) {
      if (var1 != null) {
         this.CF.f(false, true);
         this.abK.c(var1.Wt());
         this.abK.oA();
      } else {
         this.CF.f(true, true);
         this.abK.c(null);
      }
   }

   public void a(List<UD> var1, boolean var2) {
      if (!var2) {
         for (zu var4 : this.abI.getChildren()) {
            var4.rE();
         }

         this.abI.Bi();
      }

      if (var1 != null && var1.size() > 0) {
         Collections.sort(var1, CR.COMPARATOR);

         for (UD var6 : var1) {
            if (var6.Wp() == UD.a.DIRECTORY) {
               this.abI.y(new CR(var6, this.textData));
            } else {
               this.abI.y(new CO(var6, this.textData));
            }
         }
      }
   }
}
