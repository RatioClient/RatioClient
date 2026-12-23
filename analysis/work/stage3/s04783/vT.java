package net.badlion.a;
import mc.*;

class vT implements At.a {
   vT(vP var1) {
      this.QB = var1;
   }

   @Override
   public void onClick() {
      if (this.QB.QA != null) {
         awF var1 = awW.s(vP.a.a(this.QB.QA));
         if (var1 != null) {
            awP var2 = awE.ckT.createWorld(var1);
            var2.ek();
            if (awE.ckW != null) {
               awE.ckW.ek();
               awE.ckT.getRenderSchematic().ec();
               awE.ckT.getPrinter().a(null);
            }

            awE.ckW = var2;
            awE.c(var2);
            awE.ckT.getRenderSchematic().b(var2);
            awE.ckT.getPrinter().a(var2);
            if (WF.aif()) {
               db.getInstance()
                  .fI()
                  .a(
                     new qk(
                        LC.b("Schematica"),
                        LC.b("Schematica is not compatible with Shaders, we recommend you disable Shaders while building"),
                        LC.b("Disable Shaders"),
                        LC.b("Ok"),
                        var0 -> {
                           if (var0) {
                              WF.aig();
                           }
                        }
                     ),
                     true
                  );
            }
         }
      }
   }
}
