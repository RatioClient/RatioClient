package net.badlion.a;
import mc.*;


import java.io.File;

public class DF extends Ab<DF> {
   static void a(DF var0) {
      var0.DC();
   }

   static Av b(DF var0) {
      return var0.acR;
   }

   static net.badlion.clientcommon.util.cx<File> c(DF var0) {
      return var0.acQ;
   }

   private final File file;
   private final net.badlion.clientcommon.util.cx<File> acQ;
   private Av acR;
   private HJ Dw;

   public DF(File var1, boolean var2, net.badlion.clientcommon.util.cx<File> var3) {
      this.file = var1;
      this.acQ = var3;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.LOSE_FOCUS});
      this.bT("file-navigation-folder-entry-container");
      this.y(new Ah(this.file.getName()).bT((db.eX() ? "lite-" : "") + "file-navigation-folder-entry-name"));
      boolean var4 = !var2;
      if (var2) {
         File[] var5 = this.file.listFiles();
         if (var5 != null) {
            for (File var9 : var5) {
               if (var9.isDirectory()) {
                  var4 = true;
                  break;
               }
            }
         }
      }

      if (var4) {
         this.y(this.acR = new Av(90.0F, true, new DG(this)).bT("file-navigation-folder-entry-right-arrow"));
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.acR != null && this.acR.H(var1, var2)) {
         this.DC();
         return true;
      } else if (this.H(var1, var2)) {
         if (this.acQ != null) {
            this.acQ.update(this.file);
         }

         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   private void DC() {
      if (this.Dw != null) {
         this.Dw.rE();
         this.Hv.getElements().remove(this.Dw);
         this.Dw = null;
      }

      if (this.acR.BY()) {
         this.Dw = new HJ(100, 32, 500, 500, new DH(this))
            .a(new Ku(this.acR.getX()), new Ku(this.acR.getY() + 30.0F))
            .bT("file-navigation-folder-right-click-container")
            .bT("right-click-right-margin");
         this.Dw.J(this.acR);
         File[] var1 = this.file.listFiles();
         if (var1 != null) {
            for (File var5 : var1) {
               if (var5.isDirectory()) {
                  this.Dw
                     .a(
                        new DI(this, var5),
                        new Ae(gP.vd).bT("file-navigation-folder-right-click-icon"),
                        new Ah(var5.getName()).bT("file-navigation-folder-right-click-text")
                     );
               }
            }
         }

         this.Hv.p(this.Dw);
         this.Dw.k(this.Hv);
         this.Dw.Bl();
      }
   }
}
