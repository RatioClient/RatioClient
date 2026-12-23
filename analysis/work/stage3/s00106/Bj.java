package net.badlion.a;
import mc.*;

public class Bj extends Ay<Bj> {
   private net.badlion.clientcommon.util.cx<Boolean> Ln;

   public Bj() {
      this.c(Kc.MOUSE_HOVER);
      this.bT("cosmetics-outfit-menu-outfit-container")
         .d(
            new zu[]{
               new zt()
                  .bT("cosmetics-outfit-menu-add-outfit-anchor")
                  .d(
                     new zu[]{
                        ((Ae)new Ae(gP.vt).bT("cosmetics-outfit-menu-add-outfit-icon")).bx(true),
                        new Ah(LC.b("Add Outfit")).bT("cosmetics-outfit-menu-add-outfit-label")
                     }
                  )
            }
         );
   }

   @Override
   public void onClick() {
      if (this.Ln != null) {
         this.Ln.update(true);
      }
   }

   public Bj j(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.Ln = var1;
      return this;
   }
}
